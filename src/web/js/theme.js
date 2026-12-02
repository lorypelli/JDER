const storageKey = (key) =>
    `jder-${key.replace(/[A-Z]/g, (letter) => `-${letter.toLowerCase()}`)}`;

const themeKey = storageKey('darkTheme');
const paletteKey = storageKey('palette');
const [defaultPaletteId] = shared.defaultPalette;

const root = document.documentElement;

const store = (key, val) => {
    try {
        return val == null
            ? localStorage.getItem(key)
            : localStorage.setItem(key, val);
    } catch {
        return null;
    }
};

const palettes = shared.palettes.map((row) => {
    const fields = row.split('|');
    const [id, name] = fields;
    const [light, dark] = fields.slice(-2).map((colors) => colors.split(' '));
    return { id, name, light, dark };
});

const modes = ['light', 'dark'];
const roles = ['primary', 'secondary', 'tertiary'].flatMap((name) => [
    name,
    `on-${name}`,
    `${name}-container`,
    `on-${name}-container`,
]);
const containerElevations = {
    'surface-container-low': 1,
    'surface-container': 3,
    'surface-container-high': 6,
    'surface-container-highest': 12,
};

const toRgb = (hex) =>
    [0, 2, 4].map((start) => Number.parseInt(hex.slice(start, start + 2), 16));

const surfaceOf = (mode) =>
    getComputedStyle(root)
        .getPropertyValue(`--mdui-color-surface-${mode}`)
        .split(',')
        .map(Number);

const tint = (surface, primary, elevation) => {
    const alpha =
        Math.round(((4.5 * Math.log(elevation + 1) + 2) / 100) * 255) / 255;
    return surface.map((channel, i) =>
        Math.round(channel + (primary[i] - channel) * alpha),
    );
};

const applyPalette = (palette) => {
    modes.map((mode) => {
        const base = Object.fromEntries(
            roles.map((role, i) => [role, toRgb(palette[mode][i])]),
        );
        const containers = Object.fromEntries(
            Object.entries(containerElevations).map(([role, elevation]) => [
                role,
                tint(surfaceOf(mode), base.primary, elevation),
            ]),
        );
        const colors = {
            ...base,
            ...containers,
            'inverse-primary': toRgb(
                palette[mode == 'light' ? 'dark' : 'light'][0],
            ),
            'surface-tint-color': base.primary,
        };
        return Object.entries(colors).map(([role, rgb]) =>
            root.style.setProperty(
                `--mdui-color-${role}-${mode}`,
                rgb.join(', '),
            ),
        );
    });
    root.style.setProperty('--palette-swatch', `#${palette.light[0]}`);
};

const applyTheme = (isDark) => {
    root.classList.toggle('mdui-theme-dark', isDark);
    root.classList.toggle('mdui-theme-light', !isDark);
};

const [cursorSize, cursorPadding, cursorStroke] =
    shared.cursorMetrics.map(Number);

const cursorImage = (path, hotspot, color, outline) => {
    const canvas = document.createElement('canvas');
    canvas.width = cursorSize;
    canvas.height = cursorSize;
    const ctx = canvas.getContext('2d');
    const shape = new Path2D(path);
    ctx.translate(cursorPadding, cursorPadding);
    ctx.lineJoin = 'round';
    ctx.lineWidth = cursorStroke;
    ctx.strokeStyle = `#${outline}`;
    ctx.stroke(shape);
    ctx.fillStyle = `#${color}`;
    ctx.fill(shape);
    return `url("${canvas.toDataURL()}") ${hotspot}, default`;
};

let cursorImages = {};
const cursorRoles = new Map();

const showCursor = (el, role) => {
    el.style.cursor = cursorImages[role] ?? cursorImages.default;
};

const textInputs = 'textarea, input:not([type="checkbox"], [type="radio"])';

const replaceCursor = (el) => {
    const isNewInput = el.matches(textInputs) && !cursorRoles.has(el);
    const role = isNewInput ? 'text' : getComputedStyle(el).cursor;
    if (!role.startsWith('url')) {
        cursorRoles.set(el, role);
        showCursor(el, role);
    }
};

const cursorObserver = new MutationObserver((records) =>
    records.map(({ target }) => replaceCursor(target)),
);

addEventListener('pointerover', (e) => {
    const [el] = e.composedPath();
    cursorObserver.observe(el, { attributeFilter: ['style'] });
    replaceCursor(el);
});

const applyCursor = ({ isDark, selected }) => {
    const [color, outline] = selected[isDark ? 'dark' : 'light'];
    cursorImages = Object.fromEntries(
        shared.cursors.map((row) => {
            const [role, path, x, y] = row.split('|');
            return [role, cursorImage(path, `${x} ${y}`, color, outline)];
        }),
    );
    showCursor(root, 'default');
    [...cursorRoles].map(([el, role]) => showCursor(el, role));
};

const readSaved = () => ({
    isDark: store(themeKey) == 'true',
    selected:
        palettes.find(({ id }) => id == store(paletteKey)) ||
        palettes.find(({ id }) => id == defaultPaletteId),
});

const saved = readSaved();

applyTheme(saved.isDark);
applyPalette(saved.selected);
applyCursor(saved);
