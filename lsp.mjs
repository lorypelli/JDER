import { execSync } from 'node:child_process';
import { existsSync, readFileSync } from 'node:fs';
import { connect } from 'node:net';
import { setTimeout as sleep } from 'node:timers/promises';
import { pathToFileURL } from 'node:url';

const socket = /--unix-socket (\S+)/.exec(execSync('ps -axo command'))?.[1];
if (!socket) throw new Error('Open the project in VS Code first');

const server = connect(socket);
const pending = new Map();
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
    const { id, method, result } = JSON.parse(buffer.subarray(start, end));
    buffer = buffer.subarray(end);
    if (!method) pending.get(id)?.(result);
    parse();
};

server.on('data', (chunk) => {
    buffer = Buffer.concat([buffer, chunk]);
    parse();
});

const diagnose = async (file, text) => {
    const textDocument = { uri: pathToFileURL(file).href };
    send({
        method: 'textDocument/didOpen',
        params: {
            textDocument: {
                ...textDocument,
                languageId: 'kotlin',
                version: 1,
                text,
            },
        },
    });
    const { items } = await request('textDocument/diagnostic', {
        textDocument,
    });
    send({ method: 'textDocument/didClose', params: { textDocument } });
    return items;
};

const waitUntilReady = async (file) => {
    const probe = `${readFileSync(file, 'utf8')}\nfun lspProbe(): Int = ""\n`;
    const items = await diagnose(file, probe);
    if (items.some(({ code }) => code == 'RETURN_TYPE_MISMATCH')) return;
    await sleep(1000);
    await waitUntilReady(file);
};

const check = async (file) => {
    const items = await diagnose(file, readFileSync(file, 'utf8'));
    return items.map(
        ({ range, message }) => `${file}:${range.start.line + 1} ${message}`,
    );
};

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

await waitUntilReady(files[0]);
const problems = (await Promise.all(files.map(check))).flat();

process.stdout.write(
    [...problems, `${files.length} files, ${problems.length} problems\n`].join(
        '\n',
    ),
);
process.exitCode = Math.min(problems.length, 1);
server.end();
