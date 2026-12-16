#include <err.h>
#include <stdarg.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <sys/un.h>
#include <unistd.h>

#define DIAGNOSTIC "{\"range\":{\"start\":{\"line\":"

FILE *input;
int server;

void post(const char *format, ...)
{
    char *body;
    va_list arguments;
    va_start(arguments, format);
    int length = vasprintf(&body, format, arguments);
    va_end(arguments);
    dprintf(server, "Content-Length: %d\r\n\r\n%s", length, body);
    free(body);
}

char *receive(void)
{
    size_t length;
    char *message;
    if (fscanf(input, "Content-Length: %zu ", &length) != 1 ||
        fread(message = calloc(length + 1, 1), 1, length, input) != length)
        errx(1, "The server closed the connection");
    return message;
}

void progress(int checked, int total)
{
    if (!isatty(STDOUT_FILENO)) return;
    for (int i = 0; i < 30; i++) printf("%s", i < checked * 30 / total ? "█" : "░");
    printf(" %d/%d\n", checked, total);
}

void erase_bar(void)
{
    if (isatty(STDOUT_FILENO)) printf("\x1b[A\x1b[K");
}

int main(void)
{
    alarm(120);
    struct sockaddr_un address = {.sun_family = AF_UNIX};
    FILE *processes = popen("ps -axo command | grep -o -m1 '[-]-unix-socket [^ ]*'", "r");
    if (fscanf(processes, "--unix-socket %103s", address.sun_path) != 1) errx(1, "Open the project in VS Code first");
    server = socket(AF_UNIX, SOCK_STREAM, 0);
    if (connect(server, (struct sockaddr *)&address, sizeof address)) err(1, "Cannot connect to the language server");
    input = fdopen(server, "r");
    char *root = getcwd(NULL, 0);
    post("{\"jsonrpc\":\"2.0\",\"id\":0,\"method\":\"initialize\","
         "\"params\":{\"rootUri\":\"file://%s\",\"capabilities\":{}}}",
         root);
    while (!strstr(receive(), "\"result\""));
    post("{\"jsonrpc\":\"2.0\",\"method\":\"initialized\",\"params\":{}}");
    char *imported;
    while (!strstr(imported = receive(), "\"phase\":\"FINISHED\""));
    if (!strstr(imported, "\"status\":\"SUCCESS\"")) errx(1, "Gradle import failed");
    char *file = NULL;
    size_t size = 0;
    int total = 0, checked = 0, problems = 0;
    for (FILE *list = popen("git grep -lz --untracked '' -- '*.kt'", "r"); getdelim(&file, &size, '\0', list) > 0; total++)
        post("{\"jsonrpc\":\"2.0\",\"id\":\"%s\",\"method\":\"textDocument/diagnostic\","
             "\"params\":{\"textDocument\":{\"uri\":\"file://%s/%s\"}}}",
             file, root, file);
    progress(0, total);
    while (checked < total)
    {
        char *message = receive();
        if (!strstr(message, "\"result\":")) continue;
        char *id = strstr(message, "\"id\":\"") + 6;
        if (!strstr(message, DIAGNOSTIC) && !strstr(message, "\"items\":[]")) errx(1, "Unknown response format");
        erase_bar();
        for (char *item = message; (item = strstr(item, DIAGNOSTIC)); item++)
        {
            printf("%.*s:%d ", (int)strcspn(id, "\""), id, atoi(item + strlen(DIAGNOSTIC)) + 1);
            char *text = strstr(item, "\"message\":\"") + 11;
            for (int length; text[length = strcspn(text, "\"\\")] == '\\'; text += length + 2)
                printf("%.*s%c", length, text, text[length + 1] == 'n' ? '\n' : text[length + 1]);
            printf("%.*s\n", (int)strcspn(text, "\""), text);
            problems++;
        }
        progress(++checked, total);
    }
    erase_bar();
    printf("%d files, %d problems\n", total, problems);
    return problems > 0;
}
