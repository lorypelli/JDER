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

const {
    metafile: { outputs },
} = await build({
    absWorkingDir: process.cwd(),
    entryPoints: ['css/*.css', 'js/*.js'],
    outdir: 'assets',
    entryNames: '[name]-[hash]',
    minify: true,
    metafile: true,
});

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
    ['css/', 'js/', 'GuidaJDER.tex'].map((path) => rm(path, options)),
);
