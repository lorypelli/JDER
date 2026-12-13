import { cp, rm } from 'node:fs/promises';
import { minify } from '@swc/html-wasm';
import { build } from 'esbuild';
import { replaceInFile } from 'replace-in-file';

const input = 'src/web';
const output = 'build/site';
const options = { recursive: true, force: true };

await rm(output, options);
await cp(input, output, options);

await build({
    entryPoints: ['build/js/app/app.mjs'],
    outdir: `${output}/app`,
    bundle: true,
    format: 'esm',
    minify: true,
});

await cp('build/js/app/skiko.wasm', `${output}/app/skiko.wasm`);

process.chdir(output);

const assets = {
    absWorkingDir: process.cwd(),
    outdir: 'assets',
    entryNames: '[name]-[hash]',
    minify: true,
    metafile: true,
};

const styles = await build({
    ...assets,
    entryPoints: ['css/*.css', 'fonts/*.woff2'],
    assetNames: '[name]-[hash]',
    bundle: true,
    loader: { '.woff2': 'copy' },
});

const scripts = await build({ ...assets, entryPoints: ['js/*.js'] });

const outputs = { ...styles.metafile.outputs, ...scripts.metafile.outputs };

await replaceInFile({
    files: '**/*.html',
    from: Object.values(outputs).map(({ entryPoint }) => entryPoint),
    to: Object.keys(outputs),
});

await replaceInFile({
    files: '**/*.html',
    processorAsync: (html) =>
        minify(html, {
            collapseWhitespaces: 'smart',
            normalizeAttributes: false,
            tagOmission: false,
            quotes: true,
        }).then(({ code }) => code),
});

await Promise.all(
    ['css/', 'fonts/', 'js/', 'GuidaJDER.tex'].map((path) => rm(path, options)),
);
