#include <err.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <sys/un.h>
#include <unistd.h>

#define RPC "{\"jsonrpc\":\"2.0\","
#define RESULT "\"result\":"
#define DIAGNOSTIC "{\"range\":{\"start\":{\"line\":"
#define TTY isatty(STDOUT_FILENO)
#define after(text, key) (strstr(text, key) + strlen(key))
#define post(...) \
    do \
    { \
        dprintf(fileno(server), "Content-Length: %d\r\n\r\n", snprintf(NULL, 0, __VA_ARGS__)); \
        dprintf(fileno(server), __VA_ARGS__); \
    } while (0)

static FILE *server;
static char *message;

static void receive(const char *expected)
{
    do
    {
        size_t length = 0;
        fscanf(server, "Content-Length: %zu ", &length);
        message = realloc(message, length + 1);
        if (!length || fread(message, 1, length, server) != length) errx(1, "The server closed the connection");
        message[length] = '\0';
    } while (!strstr(message, expected));
}

static void progress(int checked, int total)
{
    if (!TTY) return;
    for (int i = 0; i < 30; i++) fputs((i + 1) * total <= checked * 30 ? "█" : "░", stdout);
    printf(" %d/%d\n", checked, total);
}

int main(void)
{
    alarm(120);
    struct sockaddr_un address = {.sun_family = AF_UNIX};
    const void *const generic = &address;
    FILE *const processes = popen("ps -axo command | grep -o -m1 '[-]-unix-socket [^ ]*'", "r");
    if (fscanf(processes, "--unix-socket %103s", address.sun_path) != 1) errx(1, "Open the project in VS Code first");
    pclose(processes);
    server = fdopen(socket(AF_UNIX, SOCK_STREAM, 0), "r");
    if (connect(fileno(server), generic, sizeof address)) err(1, "Cannot connect to the language server");
    char *const root = getcwd(NULL, 0);
    post(RPC "\"id\":0,\"method\":\"initialize\","
         "\"params\":{\"rootUri\":\"file://%s\",\"capabilities\":{}}}",
         root);
    receive(RESULT);
    post(RPC "\"method\":\"initialized\",\"params\":{}}");
    receive("\"phase\":\"FINISHED\"");
    if (!strstr(message, "\"status\":\"SUCCESS\"")) errx(1, "Gradle import failed");
    char *file = NULL;
    int total = 0;
    int problems = 0;
    FILE *const list = popen("git grep -lz --untracked . '*.kt'", "r");
    for (size_t size = 0; getdelim(&file, &size, '\0', list) > 0; total++)
        post(RPC "\"id\":\"%s\",\"method\":\"textDocument/diagnostic\","
             "\"params\":{\"textDocument\":{\"uri\":\"file://%s/%s\"}}}",
             file, root, file);
    pclose(list);
    free(file);
    free(root);
    const char *const erase = TTY ? "\x1b[A\x1b[K" : "";
    progress(0, total);
    for (int checked = 0; checked < total; checked++)
    {
        receive(RESULT);
        char *const id = after(message, "\"id\":\"");
        const int length = strcspn(id, "\"");
        char *const first = strstr(message, DIAGNOSTIC);
        if (!first && !strstr(message, "\"items\":[]")) errx(1, "Unknown response format");
        fputs(erase, stdout);
        for (char *item = first; item; item = strstr(item + 1, DIAGNOSTIC), problems++)
        {
            printf("%.*s:%d ", length, id, atoi(item + strlen(DIAGNOSTIC)) + 1);
            for (char *text = after(item, "\"message\":\""); *text != '"'; text++)
                putchar(*text == '\\' && *++text == 'n' ? '\n' : *text);
            putchar('\n');
        }
        progress(checked + 1, total);
    }
    printf("%s%d files, %d problems\n", erase, total, problems);
    return problems > 0;
}
