const tabRule = '0.0625rem solid rgb(var(--mdui-color-outline))';

Object.assign(styles, {
    heroActions: { ...wrap('0.75rem'), justifyContent: 'center' },
    chips: wrap('0.5rem'),
    featureCard: {
        ...card('18.75rem'),
        display: 'grid',
        gridTemplateColumns: '1.5rem 1fr',
        alignContent: 'start',
        gap: '0.25rem 1rem',
        padding: '1rem',
    },
    featureIcon: { ...primary, gridRow: 'span 2' },
    wide: { flex: '1 1 100%' },
    formAttached: {
        ...styles.form,
        borderTopLeftRadius: 0,
        borderTopRightRadius: 0,
    },
    formWrap: { ...column('0'), maxWidth: '40rem' },
    tab: {
        ...typescale('label-large'),
        ...muted,
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        height: '2.75rem',
        background: 'rgb(var(--mdui-color-surface-container-high))',
        border: tabRule,
        borderBottom: 'none',
        borderRadius: '0.75rem 0.75rem 0 0',
        textDecoration: 'none',
    },
    screenshotCard: { ...card('15rem'), ...column('0.5rem') },
    screenshot: {
        display: 'block',
        width: '100%',
        height: 'auto',
        aspectRatio: '16 / 9',
        objectFit: 'cover',
    },
    screenshotTitle: { ...typescale('title-medium'), textAlign: 'center' },
    example: { '--shape-corner': '0' },
    timeline: { ...column('0.5rem'), ...muted },
});

const contactUrl =
    'https://polpomail.com/f/fca7ad6c4a2f04c13c3876ab8f4acc573be0';

const contact = reactive({
    name: '',
    email: '',
    message: '',
    gotcha: '',
    sending: false,
    result: null,
    round: 0,
});

const send = async () => {
    const body = new FormData();
    body.append('name', contact.name);
    body.append('email', contact.email);
    body.append('message', contact.message);
    body.append('_gotcha', contact.gotcha);
    contact.sending = true;
    try {
        const res = await fetch(contactUrl, {
            method: 'POST',
            headers: { Accept: 'application/json' },
            body,
        });
        if (!res.ok) {
            throw new Error(res.statusText);
        }
        Object.assign(contact, {
            name: '',
            email: '',
            message: '',
            result: 'sent',
        });
        contact.round++;
    } catch {
        contact.result = 'failed';
    } finally {
        contact.sending = false;
    }
};

const retry = () => {
    contact.result = null;
};

const askSend = () =>
    ask({
        headline: t().sendMessageTitle,
        text: t().sendMessageText(contact.email),
        action: t().send,
        icon: icons.send,
        onConfirm: send,
    });

const submit = submitter(contact, askSend);

const outcomes = () => ({
    sent: {
        icon: icons.check,
        color: primary,
        title: t().messageSent,
        text: t().thanks,
        action: t().newMessage,
        actionIcon: icons.edit,
        onClick: retry,
    },
    failed: {
        icon: icons.error,
        color: err,
        title: t().sendFailed,
        text: t().messageKept,
        action: t().retry,
        actionIcon: icons.refresh,
        onClick: retry,
    },
});

const formTab = () =>
    h(
        'a',
        {
            href: 'https://polpomail.com',
            target: '_blank',
            rel: 'noopener noreferrer',
            style: styles.tab,
        },
        t().formProvider,
    );

const contactCard = () =>
    h('mdui-card', { variant: 'outlined', style: styles.formAttached }, [
        h(
            'form',
            {
                key: contact.round,
                style: [styles.formFields, contact.result && styles.invisible],
                inert: !!contact.result,
                onSubmit: submit,
            },
            [
                h('p', { style: styles.formText }, t().contactPrompt),
                field(contact, 'name', {
                    label: t().name,
                    autocomplete: 'name',
                }),
                field(contact, 'email', {
                    label: 'Email',
                    type: 'email',
                    autocomplete: 'email',
                }),
                field(contact, 'message', {
                    label: t().message,
                    rows: 5,
                }),
                h('input', {
                    type: 'text',
                    name: '_gotcha',
                    value: contact.gotcha,
                    tabindex: -1,
                    autocomplete: 'off',
                    style: styles.none,
                    onInput: (e) => {
                        contact.gotcha = e.target.value;
                    },
                }),
                h('p', { style: styles.formText }, t().ipNotice),
                h(
                    'mdui-button',
                    {
                        type: 'submit',
                        variant: 'filled',
                        loading: contact.sending,
                        fullWidth: true,
                    },
                    [slotIcon(icons.send), t().send],
                ),
            ],
        ),
        contact.result && outcome(outcomes()[contact.result]),
    ]);

const contactForm = () =>
    h('div', { style: styles.formWrap }, [formTab(), contactCard()]);

const features = () => [
    {
        title: t().erTitle,
        text: t().erText,
        icon: 'M14 9v2h-3V9H8.5V7H11V1H4v6h2.5v2H4v6h2.5v2H4v6h7v-6H8.5v-2H11v-2h3v2h7V9h-7z',
    },
    {
        title: t().relationalTitle,
        text: t().relationalText,
        icon: 'M21 10h-8.35A5.99 5.99 0 0 0 7 6c-3.31 0-6 2.69-6 6s2.69 6 6 6a5.99 5.99 0 0 0 5.65-4H13l2 2 2-2 2 2 4-4.04L21 10zM7 15c-1.65 0-3-1.35-3-3s1.35-3 3-3 3 1.35 3 3-1.35 3-3 3z',
    },
    {
        title: t().classTitle,
        text: t().classText,
        icon: 'M4 7v2c0 .55-.45 1-1 1H2v4h1c.55 0 1 .45 1 1v2c0 1.65 1.35 3 3 3h3v-2H7c-.55 0-1-.45-1-1v-2c0-1.3-.84-2.42-2-2.83v-.34C5.16 11.42 6 10.3 6 9V7c0-.55.45-1 1-1h3V4H7C5.35 4 4 5.35 4 7zm17 3c-.55 0-1-.45-1-1V7c0-1.65-1.35-3-3-3h-3v2h3c.55 0 1 .45 1 1v2c0 1.3.84 2.42 2 2.83v.34c-1.16.41-2 1.52-2 2.83v2c0 .55-.45 1-1 1h-3v2h3c1.65 0 3-1.35 3-3v-2c0-.55.45-1 1-1h1v-4h-1z',
    },
    {
        title: t().useCaseTitle,
        text: t().useCaseText,
        icon: 'M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z',
    },
    {
        title: t().sequenceTitle,
        text: t().sequenceText,
        icon: 'm18 12 4-4-4-4v3H3v2h15zM6 12l-4 4 4 4v-3h15v-2H6z',
    },
    {
        title: t().logicTitle,
        text: t().logicText,
        icon: 'M15 9H9v6h6V9zm-2 4h-2v-2h2v2zm8-2V9h-2V7c0-1.1-.9-2-2-2h-2V3h-2v2h-2V3H9v2H7c-1.1 0-2 .9-2 2v2H3v2h2v2H3v2h2v2c0 1.1.9 2 2 2h2v2h2v-2h2v2h2v-2h2c1.1 0 2-.9 2-2v-2h2v-2h-2v-2h2zm-4 6H7V7h10v10z',
    },
    {
        title: t().mealyTitle,
        text: t().mealyText,
        icon: 'M12 4V1L8 5l4 4V6c3.31 0 6 2.69 6 6 0 1.01-.25 1.97-.7 2.8l1.46 1.46A7.93 7.93 0 0 0 20 12c0-4.42-3.58-8-8-8zm0 14c-3.31 0-6-2.69-6-6 0-1.01.25-1.97.7-2.8L5.24 7.74A7.93 7.93 0 0 0 4 12c0 4.42 3.58 8 8 8v3l4-4-4-4v3z',
    },
    {
        title: t().mooreTitle,
        text: t().mooreText,
        icon: 'M20 10h-3V8.86c1.72-.45 3-2 3-3.86h-3V4c0-.55-.45-1-1-1H8c-.55 0-1 .45-1 1v1H4c0 1.86 1.28 3.41 3 3.86V10H4c0 1.86 1.28 3.41 3 3.86V15H4c0 1.86 1.28 3.41 3 3.86V20c0 .55.45 1 1 1h8c.55 0 1-.45 1-1v-1.14c1.72-.45 3-2 3-3.86h-3v-1.14c1.72-.45 3-2 3-3.86zm-8 9a2 2 0 1 1-.001-3.999A2 2 0 0 1 12 19zm0-5a2 2 0 1 1-.001-3.999A2 2 0 0 1 12 14zm0-5a2 2 0 0 1-2-2c0-1.11.89-2 2-2a2 2 0 1 1 0 4z',
    },
    {
        title: t().materialTitle,
        text: t().materialText,
        icon: 'M12 2C6.49 2 2 6.49 2 12s4.49 10 10 10a2.5 2.5 0 0 0 2.5-2.5c0-.61-.23-1.2-.64-1.67a.528.528 0 0 1-.13-.33c0-.28.22-.5.5-.5H16c3.31 0 6-2.69 6-6 0-4.96-4.49-9-10-9zm5.5 11c-.83 0-1.5-.67-1.5-1.5s.67-1.5 1.5-1.5 1.5.67 1.5 1.5-.67 1.5-1.5 1.5zm-3-4c-.83 0-1.5-.67-1.5-1.5S13.67 6 14.5 6s1.5.67 1.5 1.5S15.33 9 14.5 9zM5 11.5c0-.83.67-1.5 1.5-1.5s1.5.67 1.5 1.5S7.33 13 6.5 13 5 12.33 5 11.5zm6-4c0 .83-.67 1.5-1.5 1.5S8 8.33 8 7.5 8.67 6 9.5 6s1.5.67 1.5 1.5z',
    },
    {
        title: t().saveTitle,
        text: t().saveText,
        icon: 'M17 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14c1.1 0 2-.9 2-2V7l-4-4zm-5 16c-1.66 0-3-1.34-3-3s1.34-3 3-3 3 1.34 3 3-1.34 3-3 3zm3-10H5V5h10v4z',
    },
    {
        title: t().shortcutsTitle,
        text: t().shortcutsText,
        icon: 'M20 5H4c-1.1 0-1.99.9-1.99 2L2 17c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V7c0-1.1-.9-2-2-2zm-9 3h2v2h-2V8zm0 3h2v2h-2v-2zM8 8h2v2H8V8zm0 3h2v2H8v-2zm-1 2H5v-2h2v2zm0-3H5V8h2v2zm9 7H8v-2h8v2zm0-4h-2v-2h2v2zm0-3h-2V8h2v2zm3 3h-2v-2h2v2zm0-3h-2V8h2v2z',
    },
    {
        title: t().notesTitle,
        text: t().notesText,
        icon: 'M19 3H4.99C3.89 3 3 3.9 3 5l.01 14c0 1.1.89 2 1.99 2h10l6-6V5c0-1.1-.9-2-2-2zM7 8h10v2H7V8zm5 6H7v-2h5v2zm2 5.5V14h5.5L14 19.5z',
    },
    {
        title: t().autoSaveTitle,
        text: t().autoSaveText,
        icon: 'M13 3a9 9 0 0 0-9 9H1l3.89 3.89.07.14L9 12H6c0-3.87 3.13-7 7-7s7 3.13 7 7-3.13 7-7 7c-1.93 0-3.68-.79-4.94-2.06l-1.42 1.42A8.954 8.954 0 0 0 13 21a9 9 0 0 0 0-18zm-1 5v5l4.28 2.54.72-1.21-3.5-2.08V8H12z',
    },
    {
        title: t().mobileTitle,
        text: t().mobileText,
        icon: 'M17 1.01 7 1c-1.1 0-2 .9-2 2v18c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2V3c0-1.1-.9-1.99-2-1.99zM17 19H7V5h10v14z',
    },
    {
        title: t().cliTitle,
        text: t().cliText,
        icon: 'M20 4H4c-1.11 0-2 .9-2 2v12c0 1.1.89 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.89-2-2-2zm0 14H4V8h16v10zm-2-1h-6v-2h6v2zM7.5 17l-1.41-1.41L8.67 13l-2.59-2.59L7.5 9l4 4-4 4z',
    },
    {
        title: t().platformTitle,
        text: t().platformText,
        icon: 'M4 6h18V4H4c-1.1 0-2 .9-2 2v11H0v3h14v-3H4V6zm19 2h-6c-.55 0-1 .45-1 1v10c0 .55.45 1 1 1h6c.55 0 1-.45 1-1V9c0-.55-.45-1-1-1zm-1 9h-4v-7h4v7z',
        wide: true,
    },
];

const screenshots = () => [
    {
        key: 'er',
        example: 'universita',
        title: t().erTitle,
        alt: t().erAlt,
    },
    {
        key: 'relational',
        example: 'universita-logico',
        title: t().relationalTitle,
        alt: t().relationalAlt,
    },
    {
        key: 'class',
        example: 'ecommerce',
        title: t().classTitle,
        alt: t().classAlt,
    },
    {
        key: 'usecase',
        example: 'biblioteca',
        title: t().useCaseTitle,
        alt: t().useCaseAlt,
    },
    {
        key: 'sequence',
        example: 'biblioteca-prenotazione',
        title: t().sequenceTitle,
        alt: t().sequenceAlt,
    },
    {
        key: 'logic',
        example: 'sommatore-completo',
        title: t().logicTitle,
        alt: t().logicAlt,
    },
    {
        key: 'mealy',
        example: 'riconoscitore-mealy',
        title: t().mealyTitle,
        alt: t().mealyAlt,
    },
    {
        key: 'moore',
        example: 'riconoscitore-moore',
        title: t().mooreTitle,
        alt: t().mooreAlt,
    },
];

const milestones = () => [
    {
        years: '2003',
        text: t().history2003,
    },
    {
        years: '2005',
        text: t().history2005,
    },
    {
        years: '2009-2010',
        text: t().history2009,
    },
    {
        years: '2025',
        text: t().history2025,
    },
];

const technologies = [
    'Kotlin',
    'Compose Multiplatform',
    'Material 3',
    'Java',
    'WebAssembly',
];

const actions = () => [
    h('p', { style: styles.heroDescription }, t().freeNotice),
    h('div', { style: styles.heroActions }, [
        h('mdui-button', { variant: 'filled', href: '/download' }, [
            slotIcon(icons.download),
            t().downloadJder,
        ]),
        h('mdui-button', { variant: 'tonal', href: '/app' }, [
            slotIcon(icons.browser),
            t().openInBrowser,
        ]),
        h(
            'mdui-button',
            {
                variant: 'outlined',
                href: '/guida.pdf',
                target: '_blank',
                rel: 'noopener noreferrer',
            },
            [slotIcon(icons.book), t().userGuide],
        ),
    ]),
];

const feature = ({ title, text, icon: path, wide }) =>
    h(
        'mdui-card',
        {
            variant: 'outlined',
            style: [styles.featureCard, wide && styles.wide],
        },
        [
            h('span', { style: styles.featureIcon }, [icon([path])]),
            h('h3', { style: styles.cardTitle }, title),
            h('p', { style: styles.cardText }, text),
        ],
    );

const screenshot = ({ key, example, title, alt }) => {
    const img = (mode, theme) =>
        h('img', {
            style: [
                styles.screenshot,
                state.isDark != (mode == 'dark') && styles.none,
            ],
            src: `/screenshots/${key}-${mode}.png`,
            alt: t().screenshotAlt(title, theme, alt),
            width: 1600,
            height: 900,
            loading: 'lazy',
            decoding: 'async',
        });
    return h(
        'mdui-card',
        { variant: 'outlined', style: styles.screenshotCard },
        [
            h(
                'a',
                {
                    href: `/screenshots/${key}-${state.isDark ? 'dark' : 'light'}.png`,
                    target: '_blank',
                    rel: 'noopener noreferrer',
                },
                [
                    img('light', t().lightThemeAlt),
                    img('dark', t().darkThemeAlt),
                ],
            ),
            h('span', { style: styles.screenshotTitle }, title),
            h(
                'mdui-button',
                {
                    variant: 'text',
                    href: `/examples/${example}.json`,
                    fullWidth: true,
                    style: styles.example,
                },
                [slotIcon(icons.download), t().downloadExample],
            ),
        ],
    );
};

const milestone = ({ years, text }) =>
    h('p', [h('strong', years), ` · ${text}`]);

const headline = () => t().headline;

const home = () =>
    page({
        links: links(),
        hero: {
            subtitle: headline(),
            title: t().heroTitle,
            description: [
                t().byBefore,
                link(
                    'https://ballini.it/Software/ProgER/',
                    'Alessandro Ballini',
                ),
                t().byMiddle,
                link('https://gianvitopio.wordpress.com/jder/', 'Gianvito Pio'),
                t().byAfter,
            ],
            actions: actions(),
        },
        content: [
            section(
                t().features,
                h('div', { style: styles.grid }, features().map(feature)),
            ),
            section(
                'Screenshot',
                h('div', { style: styles.grid }, screenshots().map(screenshot)),
            ),
            section(
                t().history,
                h(
                    'div',
                    { style: styles.timeline },
                    milestones().map(milestone),
                ),
            ),
            section(
                t().technologies,
                h(
                    'div',
                    { style: styles.chips },
                    technologies.map((name) => h('mdui-chip', name)),
                ),
            ),
            section(t().contact, contactForm()),
        ],
    });

mount(home, () => `JDER - ${headline()}`);
