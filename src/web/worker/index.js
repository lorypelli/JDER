import { Hono } from 'hono';
import admin from './admin.js';

const repo = 'https://github.com/LoryPelli/JDER';

const app = new Hono();

app.use((ctx, next) =>
    ctx.env.DEV_KEY && ctx.req.header('X-Dev-Key') != ctx.env.DEV_KEY
        ? ctx.body(null, 403)
        : next(),
);

app.get('/download/JDER.jar', async (ctx) => {
    const res = await fetch(`${repo}/releases/download/JDER/JDER.jar`, {
        method: ctx.req.method,
    });
    return res.ok ? res : ctx.redirect(`${repo}/releases/tag/JDER`);
});

app.route('/admin', admin);

app.get('*', (ctx, next) =>
    ctx.env.DEV_KEY ? ctx.env.ASSETS.fetch(ctx.req.raw) : next(),
);

export default app;
