import { Hono } from 'hono';
import admin from './admin.js';

const repository = 'https://github.com/LoryPelli/JDER';

const app = new Hono();

app.use((c, next) =>
    c.env.DEV_KEY && c.req.header('X-Dev-Key') != c.env.DEV_KEY
        ? c.body(null, 403)
        : next(),
);

app.get('/download/JDER.jar', async (c) => {
    const response = await fetch(
        `${repository}/releases/download/JDER/JDER.jar`,
        { method: c.req.method },
    );
    if (!response.ok) {
        return c.redirect(`${repository}/releases/latest`);
    }
    return response;
});

app.route('/admin', admin);

app.get('*', (c, next) =>
    c.env.DEV_KEY ? c.env.ASSETS.fetch(c.req.raw) : next(),
);

export default app;
