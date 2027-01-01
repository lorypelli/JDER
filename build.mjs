import { cp, rm } from 'node:fs/promises';
import { basename, resolve } from 'node:path';
import { minify } from '@swc/html-wasm';
import { build } from 'esbuild';
import { replaceInFile } from 'replace-in-file';

const input = 'src/web';
const output = 'build/site';
const options = { recursive: true, force: true };

await rm(output, options);
await cp(input, output, options);
await cp('build/js/app', `${output}/app`, options);

const assets = {
    absWorkingDir: resolve(output),
    outdir: 'assets',
    entryNames: '[name]-[hash]',
    minify: true,
    metafile: true,
};

const [
    {
        metafile: { outputs: files },
    },
    {
        metafile: { outputs: scripts },
    },
    {
        metafile: { outputs: translations },
    },
] = await Promise.all([
    build({
        ...assets,
        entryPoints: ['css/*.css', 'fonts/*.woff2', 'app/skiko.wasm'],
        assetNames: '[name]-[hash]',
        bundle: true,
        loader: { '.woff2': 'copy', '.wasm': 'copy' },
    }),
    build({ ...assets, entryPoints: ['js/*.js'] }),
    build({ ...assets, entryPoints: ['i18n/index.js'], bundle: true }),
]);

const wasm = Object.keys(files).find((file) => file.endsWith('.wasm'));

await replaceInFile({
    files: `${output}/app/skiko.mjs`,
    from: /"skiko.wasm"/g,
    to: `"${basename(wasm)}"`,
});

const {
    metafile: { outputs: app },
} = await build({
    ...assets,
    entryPoints: ['app/app.mjs'],
    bundle: true,
    format: 'esm',
});

const outputs = Object.entries({
    ...files,
    ...scripts,
    ...translations,
    ...app,
});

await replaceInFile({
    files: `${output}/**/*.html`,
    processorAsync: (html) =>
        minify(
            outputs.reduce(
                (text, [file, { entryPoint }]) =>
                    text.replace(entryPoint, file),
                html,
            ),
            {
                collapseWhitespaces: 'smart',
                normalizeAttributes: false,
                tagOmission: false,
                quotes: true,
            },
        ).then(({ code }) => code),
});

await Promise.all(
    ['css', 'fonts', 'i18n', 'js', 'app', 'GuidaJDER.tex'].map((path) =>
        rm(resolve(output, path), options),
    ),
);
