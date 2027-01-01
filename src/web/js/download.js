Object.assign(styles, {
    cardIcon: primary,
    downloadCard: {
        ...card('18.75rem'),
        ...column('0.75rem'),
        alignItems: 'flex-start',
        padding: '1.5rem',
    },
    downloadText: { ...muted, ...typescale('body-medium'), flex: 1 },
});

Object.assign(icons, {
    code: [
        'M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z',
    ],
});

const resource = ({ title, text, paths, button }) =>
    h('mdui-card', { variant: 'outlined', style: styles.downloadCard }, [
        h('span', { style: styles.cardIcon }, [icon(paths)]),
        h('h3', { style: styles.cardTitle }, title),
        h('p', { style: styles.downloadText }, text),
        button,
    ]);

const download = () =>
    page({
        links: links(),
        hero: {
            subtitle: t().downloadSubtitle,
            title: t().downloadTitle,
            description: t().downloadDescription,
        },
        content: [
            section(
                t().resources,
                h('div', { style: styles.grid }, [
                    resource({
                        title: t().application,
                        text: [
                            t().applicationText,
                            h('code', 'java -jar JDER.jar'),
                            '.',
                        ],
                        paths: icons.download,
                        button: h(
                            'mdui-button',
                            { variant: 'filled', href: '/download/JDER.jar' },
                            [slotIcon(icons.download), t().downloadJder],
                        ),
                    }),
                    resource({
                        title: t().webVersion,
                        text: t().webText,
                        paths: icons.browser,
                        button: h(
                            'mdui-button',
                            { variant: 'outlined', href: '/app' },
                            [slotIcon(icons.browser), t().openWeb],
                        ),
                    }),
                    resource({
                        title: t().userGuide,
                        text: t().guideText,
                        paths: icons.book,
                        button: h(
                            'mdui-button',
                            {
                                variant: 'outlined',
                                href: '/guida.pdf',
                                target: '_blank',
                                rel: 'noopener noreferrer',
                            },
                            [slotIcon(icons.book), t().openGuide],
                        ),
                    }),
                    resource({
                        title: t().sourceCode,
                        text: t().sourceText,
                        paths: icons.code,
                        button: h(
                            'mdui-button',
                            {
                                variant: 'outlined',
                                href: repo,
                                target: '_blank',
                                rel: 'noopener noreferrer',
                            },
                            [slotIcon(icons.code), t().openRepository],
                        ),
                    }),
                ]),
            ),
        ],
    });

mount(download, () => t().downloadJder);
