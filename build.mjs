import { cp, rm } from 'node:fs/promises';
import { resolve } from 'node:path';
import { minify } from '@swc/html-wasm';
import { build } from 'esbuild';
import { replaceInFile } from 'replace-in-file';

const input = 'src/web';
const output = 'build/site';
const options = { recursive: true, force: true };

await rm(output, options);
await cp(input, output, options);

const assets = {
    absWorkingDir: resolve(output),
    outdir: 'assets',
    entryNames: '[name]-[hash]',
    minify: true,
    metafile: true,
};

const [styles, scripts] = await Promise.all([
    build({
        ...assets,
        entryPoints: ['css/*.css', 'fonts/*.woff2'],
        assetNames: '[name]-[hash]',
        bundle: true,
        loader: { '.woff2': 'copy' },
    }),
    build({ ...assets, entryPoints: ['js/*.js'] }),
    build({
        entryPoints: ['build/js/app/app.mjs'],
        outdir: `${output}/app`,
        bundle: true,
        format: 'esm',
        minify: true,
    }),
    cp('build/js/app/skiko.wasm', `${output}/app/skiko.wasm`),
]);

const outputs = Object.entries({
    ...styles.metafile.outputs,
    ...scripts.metafile.outputs,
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
    ['css', 'fonts', 'js', 'GuidaJDER.tex'].map((path) =>
        rm(resolve(output, path), options),
    ),
);
