const { createApp, h, reactive, watchEffect } = Vue;

const typescale = (name) => ({
    fontSize: `var(--mdui-typescale-${name}-size)`,
    lineHeight: `var(--mdui-typescale-${name}-line-height)`,
});

const muted = { color: 'rgb(var(--mdui-color-on-surface-variant))' };

const primary = { color: 'rgb(var(--mdui-color-primary))' };

const err = { color: 'rgb(var(--mdui-color-error))' };

const rule = '0.0625rem solid rgb(var(--mdui-color-outline-variant))';

const contentWidth = 'min(68.75rem, 100% - 2 * var(--page-padding))';

const column = (gap) => ({ display: 'flex', flexDirection: 'column', gap });

const wrap = (gap) => ({ display: 'flex', flexWrap: 'wrap', gap });

const card = (basis) => ({ flex: `1 1 ${basis}`, minWidth: 0 });

const styles = {
    none: { display: 'none' },
    brand: { color: 'inherit', textDecoration: 'none' },
    link: { color: 'rgb(var(--palette-text))' },
    glyph: { fill: 'currentColor', width: '1.125rem', height: '1.125rem' },
    icon: { fill: 'currentColor', width: '1.5rem', height: '1.5rem' },
    rays: { fill: 'none', stroke: 'currentColor', strokeWidth: 2 },
    hidden: {
        position: 'absolute',
        width: '0.0625rem',
        height: '0.0625rem',
        overflow: 'hidden',
        clipPath: 'inset(50%)',
        whiteSpace: 'nowrap',
    },
    appBar: { position: 'sticky' },
    swatch: {
        display: 'block',
        width: '1.5rem',
        height: '1.5rem',
        border: '0.0625rem solid rgb(var(--mdui-color-outline))',
        borderRadius: '50%',
    },
    menu: { maxHeight: '60vh', overflowY: 'auto' },
    main: {
        ...column('3rem'),
        flex: 1,
        alignSelf: 'center',
        width: contentWidth,
    },
    section: column('1rem'),
    heading: typescale('headline-small'),
    hero: {
        ...column('1rem'),
        alignItems: 'center',
        textAlign: 'center',
    },
    heroIcon: { width: '4.5rem', height: '4.5rem' },
    heroTitle: typescale('display-medium'),
    heroSubtitle: { ...muted, ...typescale('title-large'), maxWidth: '45rem' },
    heroDescription: { ...muted, maxWidth: '47.5rem' },
    form: {
        ...column('1rem'),
        position: 'relative',
        padding: '1.5rem',
    },
    grid: wrap('1rem'),
    cardTitle: typescale('title-medium'),
    cardText: { ...muted, ...typescale('body-medium') },
    formText: muted,
    formFields: column('1rem'),
    invisible: { visibility: 'hidden' },
    outcome: {
        ...column('1rem'),
        position: 'absolute',
        inset: '1.5rem',
        alignItems: 'center',
        justifyContent: 'center',
        textAlign: 'center',
    },
    outcomeIcon: { width: '4rem', height: '4rem' },
    outcomeTitle: typescale('headline-small'),
    footer: {
        ...muted,
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        minHeight: '4.5rem',
        borderTop: rule,
        fontSize: 'var(--mdui-typescale-body-medium-size)',
        textAlign: 'center',
    },
    footerText: { width: contentWidth },
};

const icons = {
    download: ['M5 20h14v-2H5v2zM19 9h-4V3H9v6H5l7 7 7-7z'],
    error: [
        'M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 15h-2v-2h2v2zm0-4h-2V7h2v6z',
    ],
    close: [
        'M19 6.41 17.59 5 12 10.59 6.41 5 5 6.41 10.59 12 5 17.59 6.41 19 12 13.41 17.59 19 19 17.59 13.41 12z',
    ],
    check: [
        'M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z',
    ],
    book: [
        'M21 5c-1.11-.35-2.33-.5-3.5-.5-1.95 0-4.05.4-5.5 1.5-1.45-1.1-3.55-1.5-5.5-1.5S2.45 4.9 1 6v14.65c0 .25.25.5.5.5.1 0 .15-.05.25-.05C3.1 20.45 5.05 20 6.5 20c1.95 0 4.05.4 5.5 1.5 1.35-.85 3.8-1.5 5.5-1.5 1.65 0 3.35.3 4.75 1.05.1.05.15.05.25.05.25 0 .5-.25.5-.5V6c-.6-.45-1.25-.75-2-1zm0 13.5c-1.1-.35-2.3-.5-3.5-.5-1.7 0-4.15.65-5.5 1.5V8c1.35-.85 3.8-1.5 5.5-1.5 1.2 0 2.4.15 3.5.5v11.5z',
        'M17.5 10.5c.88 0 1.73.09 2.5.26V9.24c-.79-.15-1.64-.24-2.5-.24-1.7 0-3.24.29-4.5.83v1.66c1.13-.64 2.7-.99 4.5-.99zM13 12.49v1.66c1.13-.64 2.7-.99 4.5-.99.88 0 1.73.09 2.5.26V11.9c-.79-.15-1.64-.24-2.5-.24-1.7 0-3.24.3-4.5.83zm4.5 1.84c-1.7 0-3.24.29-4.5.83v1.66c1.13-.64 2.7-.99 4.5-.99.88 0 1.73.09 2.5.26v-1.52c-.79-.16-1.64-.24-2.5-.24z',
    ],
    back: ['M20 11H7.83l5.59-5.59L12 4l-8 8 8 8 1.41-1.41L7.83 13H20v-2z'],
    language: [
        'M11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2zm6.93 6h-2.95a15.65 15.65 0 0 0-1.38-3.56A8.03 8.03 0 0 1 18.92 8zM12 4.04c.83 1.2 1.48 2.53 1.91 3.96h-3.82c.43-1.43 1.08-2.76 1.91-3.96zM4.26 14C4.1 13.36 4 12.69 4 12s.1-1.36.26-2h3.38c-.08.66-.14 1.32-.14 2s.06 1.34.14 2H4.26zm.82 2h2.95c.32 1.25.78 2.45 1.38 3.56A7.99 7.99 0 0 1 5.08 16zm2.95-8H5.08a7.99 7.99 0 0 1 4.33-3.56A15.65 15.65 0 0 0 8.03 8zM12 19.96c-.83-1.2-1.48-2.53-1.91-3.96h3.82c-.43 1.43-1.08 2.76-1.91 3.96zM14.34 14H9.66c-.09-.66-.16-1.32-.16-2s.07-1.35.16-2h4.68c.09.65.16 1.32.16 2s-.07 1.34-.16 2zm.25 5.56c.6-1.11 1.06-2.31 1.38-3.56h2.95a8.03 8.03 0 0 1-4.33 3.56zM16.36 14c.08-.66.14-1.32.14-2s-.06-1.34-.14-2h3.38c.16.64.26 1.31.26 2s-.1 1.36-.26 2h-3.38z',
    ],
    browser: [
        'M19 4H5c-1.11 0-2 .9-2 2v12c0 1.1.89 2 2 2h4v-2H5V8h14v10h-4v2h4c1.1 0 2-.9 2-2V6c0-1.1-.89-2-2-2zm-7 6-4 4h3v6h2v-6h3l-4-4z',
    ],
    refresh: [
        'M17.65 6.35C16.2 4.9 14.21 4 12 4c-4.42 0-7.99 3.58-7.99 8s3.57 8 7.99 8c3.73 0 6.84-2.55 7.73-6h-2.08c-.82 2.33-3.04 4-5.65 4-3.31 0-6-2.69-6-6s2.69-6 6-6c1.66 0 3.14.69 4.22 1.78L13 11h7V4l-2.35 2.35z',
    ],
    send: ['M2.01 21 23 12 2.01 3 2 10l15 2-15 2z'],
    edit: [
        'M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04c.39-.39.39-1.02 0-1.41l-2.34-2.34c-.39-.39-1.02-.39-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z',
    ],
    lock: [
        'M18 8h-1V6c0-2.76-2.24-5-5-5S7 3.24 7 6v2H6c-1.1 0-2 .9-2 2v10c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V10c0-1.1-.9-2-2-2zm-6 9c-1.1 0-2-.9-2-2s.9-2 2-2 2 .9 2 2-.9 2-2 2zm3.1-9H8.9V6c0-1.71 1.39-3.1 3.1-3.1 1.71 0 3.1 1.39 3.1 3.1v2z',
    ],
};

const repo = 'https://github.com/LoryPelli/JDER';

const languages = { it: 'Italiano', en: 'English' };
const languageKey = storageKey('language');

const state = reactive({
    language: store(languageKey) == 'it' ? 'it' : 'en',
});

const t = (italian, english) => (state.language == 'it' ? italian : english);

const svg = (paths, props = {}) =>
    h(
        'svg',
        {
            viewBox: '0 0 24 24',
            'aria-hidden': true,
            ...props,
            style: [styles.glyph, props.style],
        },
        paths.map((d) => h('path', { d })),
    );

const icon = (paths) => svg(paths, { style: styles.icon });

const slotIcon = (paths) => svg(paths, { slot: 'icon' });

const hidden = (text) => h('span', { style: styles.hidden }, text);

const link = (href, text) =>
    h(
        'a',
        {
            href,
            target: '_blank',
            rel: 'noopener noreferrer',
            style: styles.link,
        },
        text,
    );

const section = (title, content) =>
    h('section', { style: styles.section }, [
        h('h2', { style: styles.heading }, title),
        content,
    ]);

const saveTheme = (isDark) => store(themeKey, String(isDark));

const savePalette = (id) => store(paletteKey, id);

const toggleTheme = () => {
    state.isDark = !state.isDark;
    saveTheme(state.isDark);
    applyTheme(state.isDark);
    applyCursor(state);
};

const choose = (id) => {
    state.selected = palettes.find((palette) => palette.id == id);
    savePalette(id);
    applyPalette(state.selected);
    applyCursor(state);
};

const selectLanguage = (language) => {
    state.language = language;
    store(languageKey, language);
};

const languageMenu = () =>
    h('mdui-dropdown', { placement: 'bottom-end' }, [
        h('mdui-button-icon', { slot: 'trigger' }, [
            icon(icons.language),
            hidden(t('Lingua', 'Language')),
        ]),
        h(
            'mdui-menu',
            {
                selects: 'single',
                value: state.language,
                onChange: ({ target }) =>
                    target.updateComplete.then(() => {
                        target.value ||= state.language;
                        selectLanguage(target.value);
                    }),
            },
            Object.entries(languages).map(([code, name]) =>
                h('mdui-menu-item', { value: code }, name),
            ),
        ),
    ]);

const paletteMenu = () =>
    h('mdui-dropdown', { placement: 'bottom-end' }, [
        h('mdui-button-icon', { slot: 'trigger' }, [
            h('span', {
                'aria-hidden': true,
                style: [
                    styles.swatch,
                    { backgroundColor: 'var(--palette-swatch)' },
                ],
            }),
            hidden(t('Palette Colori', 'Color Palette')),
        ]),
        h(
            'mdui-menu',
            {
                selects: 'single',
                value: String(state.selected.id),
                style: styles.menu,
                onChange: ({ target }) =>
                    target.updateComplete.then(() => {
                        target.value ||= String(state.selected.id);
                        choose(target.value);
                    }),
            },
            palettes.map((palette) =>
                h('mdui-menu-item', { value: String(palette.id) }, [
                    h('span', {
                        slot: 'icon',
                        'aria-hidden': true,
                        style: [
                            styles.swatch,
                            { backgroundColor: `#${palette.light[0]}` },
                        ],
                    }),
                    t(palette.italian, palette.english),
                ]),
            ),
        ),
    ]);

const themeButton = () =>
    h('mdui-button-icon', { onClick: toggleTheme }, [
        h(
            'svg',
            { viewBox: '0 0 24 24', 'aria-hidden': true, style: styles.icon },
            [
                h('g', { style: state.isDark && styles.none }, [
                    h('circle', { cx: 12, cy: 12, r: 4.2 }),
                    h('path', {
                        style: styles.rays,
                        d: 'M18 12h4.2M16.24 16.24l2.97 2.97M12 18v4.2M7.76 16.24l-2.97 2.97M6 12H1.8M7.76 7.76 4.79 4.79M12 6V1.8M16.24 7.76l2.97-2.97',
                    }),
                ]),
                h('path', {
                    style: !state.isDark && styles.none,
                    d: 'M12 3c-4.97 0-9 4.03-9 9s4.03 9 9 9 9-4.03 9-9c0-.46-.04-.92-.1-1.36-.98 1.37-2.58 2.26-4.4 2.26-2.98 0-5.4-2.42-5.4-5.4 0-1.81.89-3.42 2.26-4.4-.44-.06-.9-.1-1.36-.1z',
                }),
            ],
        ),
        hidden(
            state.isDark
                ? t('Tema Chiaro', 'Light Theme')
                : t('Tema Scuro', 'Dark Theme'),
        ),
    ]);

const barLabel = (text) => h('span', { class: 'app-bar-label' }, text);

const adminButton = () =>
    h('mdui-button', { variant: 'text', href: '/admin' }, [
        slotIcon(icons.lock),
        barLabel('Admin'),
    ]);

const links = () => [
    h('nav', { class: 'app-bar-links' }, [
        h('mdui-button', { variant: 'text', href: '/download' }, [
            slotIcon(icons.download),
            barLabel(t('Scarica', 'Download')),
        ]),
        h('mdui-button', { variant: 'text', href: '/app' }, [
            slotIcon(icons.browser),
            barLabel(t('Versione Web', 'Web Version')),
        ]),
        h(
            'mdui-button',
            {
                variant: 'text',
                href: '/guida.pdf',
                target: '_blank',
                rel: 'noopener noreferrer',
            },
            [slotIcon(icons.book), barLabel(t('Guida', 'Guide'))],
        ),
    ]),
];

const appBar = ({ links = [], account = adminButton() }) =>
    h(
        'mdui-top-app-bar',
        {
            role: 'banner',
            'scroll-behavior': 'elevate',
            style: styles.appBar,
        },
        [
            location.pathname != '/' && homeButton(),
            h('mdui-top-app-bar-title', [
                h('a', { href: '/', style: styles.brand }, 'JDER'),
            ]),
            ...links,
            account,
            languageMenu(),
            paletteMenu(),
            themeButton(),
        ],
    );

const hero = ({ subtitle, title, description, actions = [] }) =>
    h('section', { style: styles.hero }, [
        h('img', {
            style: styles.heroIcon,
            src: 'icon.png',
            alt: t('Logo di JDER', 'JDER logo'),
            width: 72,
            height: 72,
            loading: 'lazy',
            decoding: 'async',
        }),
        h('h1', { style: styles.heroTitle }, 'JDER'),
        h('p', { style: styles.heroSubtitle }, subtitle),
        h('h2', { style: styles.heading }, title),
        h('p', { style: styles.heroDescription }, description),
        ...actions,
    ]);

const footer = () =>
    h('footer', { style: styles.footer }, [
        h('p', { style: styles.footerText }, [
            '© 2025-2026 LoryPelli - ',
            link(repo, 'GitHub Repository'),
        ]),
    ]);

const confirmation = reactive({ open: false });

const ask = (options) => Object.assign(confirmation, options, { open: true });

const dismiss = () => {
    confirmation.open = false;
};

const accept = () => {
    if (confirmation.open) {
        dismiss();
        confirmation.onConfirm();
    }
};

const confirmDialog = () =>
    h(
        'mdui-dialog',
        {
            open: confirmation.open,
            headline: confirmation.headline,
            description: confirmation.text,
            closeOnEsc: true,
            closeOnOverlayClick: true,
            onClose: dismiss,
        },
        [
            h(
                'mdui-button',
                { slot: 'action', variant: 'text', onClick: dismiss },
                [slotIcon(icons.close), t('Annulla', 'Cancel')],
            ),
            h(
                'mdui-button',
                { slot: 'action', variant: 'tonal', onClick: accept },
                [
                    confirmation.icon && slotIcon(confirmation.icon),
                    confirmation.action,
                ],
            ),
        ],
    );

const page = ({ links, account, hero: heroOptions, content }) => [
    appBar({ links, account }),
    h('main', { style: styles.main }, [hero(heroOptions), ...content]),
    footer(),
    confirmDialog(),
];

const submitter = (model, action) => (e) => {
    e.preventDefault();
    const fields = [...e.target.querySelectorAll('mdui-text-field')];
    const valid = fields.map((field) => field.reportValidity());
    if (!model.sending && valid.every(Boolean)) {
        action();
    }
};

const field = (model, key, props) =>
    h('mdui-text-field', {
        variant: 'outlined',
        required: true,
        name: key,
        value: model[key],
        disabled: model.sending,
        ref: (el) =>
            el?.updateComplete.then(() => {
                el.renderRoot
                    .querySelector('.input')
                    .setAttribute('aria-label', props.label);
            }),
        onInput: (e) => {
            model[key] = e.target.value;
        },
        onKeydownCapture:
            props.rows && ((e) => e.key == 'Enter' && e.stopPropagation()),
        ...props,
    });

const outcome = ({
    icon: paths,
    color,
    title,
    text,
    action,
    actionIcon,
    onClick,
}) =>
    h('div', { role: 'status', style: styles.outcome }, [
        svg(paths, { style: [color, styles.outcomeIcon] }),
        h('h3', { style: styles.outcomeTitle }, title),
        h('p', { style: styles.formText }, text),
        h('mdui-button', { variant: 'outlined', onClick }, [
            slotIcon(actionIcon),
            action,
        ]),
    ]);

const mount = (view, title) =>
    sharedReady.then(() => {
        Object.assign(state, readSaved());
        watchEffect(() => {
            document.documentElement.lang = state.language;
            document.title = title();
        });
        createApp({ render: view }).mount('#app');
    });

const homeButton = () =>
    h('mdui-button-icon', { href: '/' }, [
        icon(icons.back),
        hidden(t('Torna alla home', 'Back to home')),
    ]);
