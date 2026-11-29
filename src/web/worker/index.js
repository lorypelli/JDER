import { Hono } from 'hono';
import admin from './admin.js';

const repository = 'https://github.com/LoryPelli/JDER';

const app = new Hono();

app.use((ctx, next) =>
    ctx.env.DEV_KEY && ctx.req.header('X-Dev-Key') != ctx.env.DEV_KEY
        ? ctx.body(null, 403)
        : next(),
);

app.get('/download/JDER.jar', async (ctx) => {
    const response = await fetch(
        `${repository}/releases/download/JDER/JDER.jar`,
        { method: ctx.req.method },
    );
    if (!response.ok) {
        return ctx.redirect(`${repository}/releases/latest`);
    }
    return response;
});

app.route('/admin', admin);

app.get('*', (ctx, next) =>
    ctx.env.DEV_KEY ? ctx.env.ASSETS.fetch(ctx.req.raw) : next(),
);

export default app;
