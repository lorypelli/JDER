let shared;
let palettes;

const sharedJson = () => JSON.stringify(shared);

const storageKey = (key) =>
    `jder-${key.replace(/[A-Z]/g, (letter) => `-${letter.toLowerCase()}`)}`;

const themeKey = storageKey('darkTheme');
const paletteKey = storageKey('palette');
const swatchKey = storageKey('swatch');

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

const families = ['primary', 'secondary', 'tertiary'];

const colorList = (mode) => families.flatMap((name) => mode[name]);

const toPalette = ({ id, italian, english, light, dark }) => ({
    id,
    italian,
    english,
    light: colorList(light),
    dark: colorList(dark),
});

const modes = ['light', 'dark'];
const roles = families.flatMap((name) => [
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

const colorOf = (name, mode) =>
    getComputedStyle(root)
        .getPropertyValue(`--mdui-color-${name}-${mode}`)
        .split(',')
        .map(Number);

const channel = (value) => {
    const unit = value / 255;
    return unit <= 0.03928 ? unit / 12.92 : ((unit + 0.055) / 1.055) ** 2.4;
};

const luminance = ([red, green, blue]) =>
    0.2126 * channel(red) + 0.7152 * channel(green) + 0.0722 * channel(blue);

const contrast = (first, second) => {
    const [lighter, darker] = [luminance(first), luminance(second)].sort(
        (a, b) => b - a,
    );
    return (lighter + 0.05) / (darker + 0.05);
};

const minContrast = 4.5;
const blackAndWhite = [
    [0, 0, 0],
    [255, 255, 255],
];

const readableOn = (color, background) =>
    contrast(color, background) >= minContrast
        ? color
        : blackAndWhite.reduce((best, candidate) =>
              contrast(candidate, background) > contrast(best, background)
                  ? candidate
                  : best,
          );

const darkened = (color, others) =>
    others.every((other) => contrast(color, other) >= minContrast)
        ? color
        : darkened(
              color.map((value) => Math.floor(value * 0.97)),
              others,
          );

const tint = (surface, primary, elevation) => {
    const alpha =
        Math.round(((4.5 * Math.log(elevation + 1) + 2) / 100) * 255) / 255;
    return surface.map((channel, i) =>
        Math.round(channel + (primary[i] - channel) * alpha),
    );
};

const showSwatch = (color) => root.style.setProperty('--palette-swatch', color);

const applyPalette = (palette) => {
    modes.map((mode) => {
        const original = Object.fromEntries(
            roles.map((role, i) => [role, toRgb(palette[mode][i])]),
        );
        const base = {
            ...original,
            ...Object.fromEntries(
                families.flatMap((name) => {
                    const on = original[`on-${name}`];
                    const fill = on.every((value) => value == 255)
                        ? darkened(original[name], [on])
                        : original[name];
                    return [
                        [name, fill],
                        [`on-${name}`, readableOn(on, fill)],
                        [
                            `on-${name}-container`,
                            readableOn(
                                original[`on-${name}-container`],
                                original[`${name}-container`],
                            ),
                        ],
                    ];
                }),
            ),
        };
        const surface = colorOf('surface', mode);
        const containers = Object.fromEntries(
            Object.entries(containerElevations).map(([role, elevation]) => [
                role,
                tint(surface, base.primary, elevation),
            ]),
        );
        const backgrounds = [
            colorOf('background', mode),
            surface,
            ...Object.values(containers),
        ];
        const text = darkened(original.primary, backgrounds);
        root.style.setProperty(`--palette-text-${mode}`, text.join(', '));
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
    showSwatch(`#${palette.light[0]}`);
    store(swatchKey, `#${palette.light[0]}`);
};

const fadeTheme = (update) =>
    document.startViewTransition
        ? document.startViewTransition(update)
        : update();

const applyTheme = (isDark) => {
    root.classList.toggle('mdui-theme-dark', isDark);
    root.classList.toggle('mdui-theme-light', !isDark);
};

const cursorImage = (path, hotspot, color, outline) => {
    const { size, padding, stroke } = shared.cursorMetrics;
    const canvas = document.createElement('canvas');
    canvas.width = size;
    canvas.height = size;
    const ctx = canvas.getContext('2d');
    const shape = new Path2D(path);
    ctx.translate(padding, padding);
    ctx.lineJoin = 'round';
    ctx.lineWidth = stroke;
    ctx.strokeStyle = `#${outline}`;
    ctx.stroke(shape);
    ctx.fillStyle = `#${color}`;
    ctx.fill(shape);
    return `url("${canvas.toDataURL()}") ${hotspot}, default`;
};

let cursorImages = {};
const cursorRoles = new Map();

const showCursor = (el, role) => {
    el.style.cursor = cursorImages[role];
};

const textInputs = 'textarea, input';

const hasText = (el) =>
    el.matches(textInputs) ||
    ([...el.childNodes].some(
        ({ nodeType, textContent }) => nodeType == 3 && textContent.trim(),
    ) &&
        getComputedStyle(el).userSelect != 'none');

const cursorRole = (el) => {
    const { cursor } = getComputedStyle(el);
    const inheritsDefault =
        cursor == cursorImages.default && !cursorRoles.has(el);
    return inheritsDefault && hasText(el) ? 'text' : cursor;
};

const replaceCursor = (el) => {
    const role = cursorRole(el);
    if (cursorImages[role]) {
        cursorRoles.set(el, role);
        showCursor(el, role);
    }
};

const cursorObserver = new MutationObserver((records) =>
    records.map(({ target }) => replaceCursor(target)),
);

let hovered;

addEventListener('pointermove', (e) => {
    const [el] = e.composedPath();
    if (el != hovered) {
        hovered = el;
        cursorObserver.observe(el, { attributeFilter: ['style'] });
        replaceCursor(el);
    }
});

const applyCursor = ({ isDark, selected }) => {
    const [color, outline] = selected[isDark ? 'dark' : 'light'];
    cursorImages = Object.fromEntries(
        Object.entries(shared.cursors).map(([role, { path, x, y }]) => [
            role,
            cursorImage(path, `${x} ${y}`, color, outline),
        ]),
    );
    showCursor(root, 'default');
    [...cursorRoles].map(([el, role]) => showCursor(el, role));
};

const readDark = () => store(themeKey) == 'true';

const readSaved = () => ({
    isDark: readDark(),
    selected:
        palettes.find(({ id }) => id == store(paletteKey)) ||
        palettes.find(({ id }) => id == shared.defaultPalette),
});

applyTheme(readDark());
showSwatch(store(swatchKey));

const sharedReady = fetch('/shared.json')
    .then((res) => res.json())
    .then((data) => {
        shared = data;
        root.style.setProperty(
            '--theme-transition',
            `${data.themeTransitionMs}ms`,
        );
        palettes = data.palettes.map(toPalette);
        const saved = readSaved();
        applyPalette(saved.selected);
        applyCursor(saved);
    });
