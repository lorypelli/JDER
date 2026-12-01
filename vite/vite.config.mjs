process.loadEnvFile('.env.local');
process.env.VITE_SRC = process.env.ENTRY_PATH;

const target = 'http://localhost:3000';

export default async ({ command }) => {
    if (command == 'serve' && !process.env.DEV_KEY) {
        process.env.DEV_KEY = crypto.randomUUID();
        const { unstable_readConfig, unstable_startWorker } = await import(
            'wrangler'
        );
        const config = unstable_readConfig({
            config: `${process.env.PWD}/wrangler.json`,
        });
        Object.assign(config.assets, {
            binding: 'ASSETS',
            run_worker_first: true,
        });
        Object.assign(config.build, { cwd: process.env.PWD });
        await unstable_startWorker({
            config,
            bindings: {
                DEV_KEY: { type: 'secret_text', value: process.env.DEV_KEY },
            },
        });
    }
    const headers = { 'X-Dev-Key': process.env.DEV_KEY };
    return {
        appType: 'mpa',
        base: '/app/',
        publicDir: command == 'serve' && `${process.env.PWD}/src/web`,
        server: { proxy: { '^(?!/app)': { target, headers } } },
    };
};
