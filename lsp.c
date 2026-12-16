#include <err.h>
#include <stdarg.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <sys/un.h>
#include <unistd.h>

#define DIAGNOSTIC "{\"range\":{\"start\":{\"line\":"

static FILE *server;
static char *message;

static void post(const char *format, ...)
{
    char *body;
    va_list arguments;
    va_start(arguments, format);
    int length = vasprintf(&body, format, arguments);
    va_end(arguments);
    dprintf(fileno(server), "Content-Length: %d\r\n\r\n%s", length, body);
    free(body);
}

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
    if (!isatty(STDOUT_FILENO)) return;
    for (int i = 0; i < 30; i++) printf("%s", i < checked * 30 / total ? "█" : "░");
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
    post("{\"jsonrpc\":\"2.0\",\"id\":0,\"method\":\"initialize\","
         "\"params\":{\"rootUri\":\"file://%s\",\"capabilities\":{}}}",
         root);
    receive("\"result\":");
    post("{\"jsonrpc\":\"2.0\",\"method\":\"initialized\",\"params\":{}}");
    receive("\"phase\":\"FINISHED\"");
    if (!strstr(message, "\"status\":\"SUCCESS\"")) errx(1, "Gradle import failed");
    char *file = NULL;
    size_t size = 0;
    int total = 0, problems = 0;
    FILE *const list = popen("git grep -lz --untracked '' -- '*.kt'", "r");
    for (; getdelim(&file, &size, '\0', list) > 0; total++)
        post("{\"jsonrpc\":\"2.0\",\"id\":\"%s\",\"method\":\"textDocument/diagnostic\","
             "\"params\":{\"textDocument\":{\"uri\":\"file://%s/%s\"}}}",
             file, root, file);
    pclose(list);
    free(file);
    free(root);
    const char *const erase = isatty(STDOUT_FILENO) ? "\x1b[A\x1b[K" : "";
    progress(0, total);
    for (int checked = 0; checked < total; checked++)
    {
        receive("\"result\":");
        char *const id = strstr(message, "\"id\":\"") + 6;
        if (!strstr(message, DIAGNOSTIC) && !strstr(message, "\"items\":[]")) errx(1, "Unknown response format");
        fputs(erase, stdout);
        for (char *item = message; (item = strstr(item, DIAGNOSTIC)); item++, problems++)
        {
            int length = strcspn(id, "\"");
            printf("%.*s:%d ", length, id, atoi(item + strlen(DIAGNOSTIC)) + 1);
            char *text = strstr(item, "\"message\":\"") + 11;
            for (; text[length = strcspn(text, "\"\\")] == '\\'; text += length + 2)
                printf("%.*s%c", length, text, text[length + 1] == 'n' ? '\n' : text[length + 1]);
            printf("%.*s\n", length, text);
        }
        progress(checked + 1, total);
    }
    printf("%s%d files, %d problems\n", erase, total, problems);
    return problems > 0;
}
