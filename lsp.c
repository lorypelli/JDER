#include <err.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <sys/un.h>
#include <unistd.h>
#include <yyjson.h>

#define RPC "{\"jsonrpc\":\"2.0\","
#define RESULT "\"result\":"
#define TTY isatty(STDOUT_FILENO)
#define WIDTH 30
#define TIMEOUT 120
#define FINISHED "\"phase\":\"FINISHED\""
#define SUCCESS "\"status\":\"SUCCESS\""
#define PROCESSES "ps -axo command | grep -o -m1 '[-]-unix-socket [^ ]*'"
#define FILES "git grep -lz --untracked . '*.kt'"
#define post(...)                                                              \
    do {                                                                       \
        dprintf(fileno(server), "Content-Length: %d\r\n\r\n",                  \
                snprintf(NULL, 0, __VA_ARGS__));                               \
        dprintf(fileno(server), __VA_ARGS__);                                  \
    } while (0)

static FILE *server;
static char *message;

static void receive(const char *const expected) {
    do {
        size_t length = 0;
        fscanf(server, "Content-Length: %zu ", &length);
        message = realloc(message, length + 1);
        if (!length || fread(message, 1, length, server) != length)
            errx(1, "The server closed the connection");
        message[length] = '\0';
    } while (!strstr(message, expected));
}

static void progress(const size_t checked, const size_t total) {
    if (!TTY)
        return;
    for (size_t i = 0; i < WIDTH; i++)
        fputs((i + 1) * total <= checked * WIDTH ? "█" : "░", stdout);
    printf(" %zu/%zu\n", checked, total);
}

int main(void) {
    alarm(TIMEOUT);
    struct sockaddr_un address = {.sun_family = AF_UNIX};
    const void *const generic = &address;
    FILE *const processes = popen(PROCESSES, "r");
    if (fscanf(processes, "--unix-socket %103s", address.sun_path) != 1)
        errx(1, "Open the project in VS Code first");
    pclose(processes);
    server = fdopen(socket(AF_UNIX, SOCK_STREAM, 0), "r");
    if (connect(fileno(server), generic, sizeof address))
        err(1, "Cannot connect to the language server");
    char *const root = getcwd(NULL, 0);
    post(RPC "\"id\":0,\"method\":\"initialize\","
             "\"params\":{\"rootUri\":\"file://%s\",\"capabilities\":{}}}",
         root);
    receive(RESULT);
    post(RPC "\"method\":\"initialized\",\"params\":{}}");
    receive(FINISHED);
    if (!strstr(message, SUCCESS))
        errx(1, "Gradle import failed");
    char *file = NULL;
    size_t total = 0;
    size_t problems = 0;
    FILE *const list = popen(FILES, "r");
    for (size_t size = 0; getdelim(&file, &size, '\0', list) > 0; total++)
        post(RPC "\"id\":\"%s\",\"method\":\"textDocument/diagnostic\","
                 "\"params\":{\"textDocument\":{\"uri\":\"file://%s/%s\"}}}",
             file, root, file);
    pclose(list);
    free(file);
    free(root);
    const char *const erase = TTY ? "\x1b[A\x1b[K" : "";
    progress(0, total);
    for (size_t checked = 0; checked < total; checked++) {
        receive(RESULT);
        yyjson_doc *const reply = yyjson_read(message, strlen(message), 0);
        const yyjson_val *const response = yyjson_doc_get_root(reply);
        const yyjson_val *const result = yyjson_obj_get(response, "result");
        const yyjson_val *const items = yyjson_obj_get(result, "items");
        if (!yyjson_is_arr(items))
            errx(1, "Unknown response format");
        const char *const id = yyjson_get_str(yyjson_obj_get(response, "id"));
        yyjson_arr_iter iterator = yyjson_arr_iter_with(items);
        fputs(erase, stdout);
        for (const yyjson_val *item = yyjson_arr_iter_next(&iterator); item;
             item = yyjson_arr_iter_next(&iterator), problems++) {
            const yyjson_val *const range = yyjson_obj_get(item, "range");
            const yyjson_val *const start = yyjson_obj_get(range, "start");
            printf("%s:%d %s\n", id,
                   yyjson_get_int(yyjson_obj_get(start, "line")) + 1,
                   yyjson_get_str(yyjson_obj_get(item, "message")));
        }
        yyjson_doc_free(reply);
        progress(checked + 1, total);
    }
    printf("%s%zu files, %zu problems\n", erase, total, problems);
    return problems > 0;
}
