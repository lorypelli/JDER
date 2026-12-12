import { execSync } from 'node:child_process';
import { existsSync, readFileSync } from 'node:fs';
import { connect } from 'node:net';
import { pathToFileURL } from 'node:url';

const socket = /--unix-socket (\S+)/.exec(execSync('ps -axo command'))?.[1];
if (!socket) throw new Error('Open the project in VS Code first');

const server = connect(socket);
const pending = new Map();
const imported = Promise.withResolvers();
let buffer = Buffer.alloc(0);
let lastId = 0;

const send = (message) => {
    const body = JSON.stringify({ jsonrpc: '2.0', ...message });
    server.write(`Content-Length: ${Buffer.byteLength(body)}\r\n\r\n${body}`);
};

const request = (method, params) =>
    new Promise((done) => {
        const id = ++lastId;
        pending.set(id, done);
        send({ id, method, params });
    });

const parse = () => {
    const start = buffer.indexOf('\r\n\r\n') + 4;
    const end = start + Number(/Content-Length: (\d+)/.exec(buffer)?.[1]);
    if (start < 4 || buffer.length < end) return;
    const { id, method, params, result } = JSON.parse(
        buffer.subarray(start, end),
    );
    buffer = buffer.subarray(end);
    if (!method) pending.get(id)?.(result);
    if (method == 'intellij/workspaceImportState' && params.phase == 'FINISHED')
        imported.resolve(params.folders);
    parse();
};

server.on('data', (chunk) => {
    buffer = Buffer.concat([buffer, chunk]);
    parse();
});

await request('initialize', {
    rootUri: pathToFileURL('.').href,
    capabilities: {},
});
send({ method: 'initialized', params: {} });

const files = execSync('git ls-files -co --exclude-standard "*.kt"', {
    encoding: 'utf8',
})
    .split('\n')
    .filter(existsSync);

let checked = 0;

const progress = () => {
    if (!process.stdout.isTTY) return;
    const filled = Math.round((checked / files.length) * 30);
    const bar = '█'.repeat(filled).padEnd(30, '░');
    process.stdout.cursorTo(0);
    process.stdout.write(`${bar} ${checked}/${files.length}`);
};

const textDocument = (file) => ({ uri: pathToFileURL(file).href });

const open = (file) =>
    send({
        method: 'textDocument/didOpen',
        params: {
            textDocument: {
                ...textDocument(file),
                languageId: 'kotlin',
                version: 1,
                text: readFileSync(file, 'utf8'),
            },
        },
    });

const close = (file) =>
    send({
        method: 'textDocument/didClose',
        params: { textDocument: textDocument(file) },
    });

const check = async (file) => {
    const { items } = await request('textDocument/diagnostic', {
        textDocument: textDocument(file),
    });
    checked++;
    progress();
    return items.map(
        ({ range, message }) => `${file}:${range.start.line + 1} ${message}`,
    );
};

progress();
const folders = await imported.promise;
if (folders.some(({ status }) => status != 'SUCCESS'))
    throw new Error('Gradle import failed');

files.map(open);
const problems = (await Promise.all(files.map(check))).flat();
files.map(close);

if (process.stdout.isTTY) {
    process.stdout.cursorTo(0);
    process.stdout.clearLine(0);
}
process.stdout.write(
    [...problems, `${files.length} files, ${problems.length} problems\n`].join(
        '\n',
    ),
);
process.exitCode = Math.min(problems.length, 1);
server.end();
