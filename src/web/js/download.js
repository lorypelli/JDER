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
            subtitle: t(
                'Scarica JDER, la guida e le risorse',
                'Download JDER, the guide and the resources',
            ),
            title: t(
                'Scarica Tutto Ciò che Ti Serve',
                'Download Everything You Need',
            ),
            description: t(
                "Qui trovi i link per scaricare l'applicazione, la guida utente e le risorse ufficiali di JDER.",
                "Here you'll find the links to download the application, the user guide and the official JDER resources.",
            ),
        },
        content: [
            section(
                t('Risorse Disponibili', 'Available Resources'),
                h('div', { style: styles.grid }, [
                    resource({
                        title: t('Applicazione JDER', 'JDER Application'),
                        text: [
                            t(
                                "Scarica l'eseguibile Java di JDER per Windows, macOS e Linux: avvisa quando esce una nuova versione. Richiede Java 21 o superiore e si avvia con un doppio clic oppure con ",
                                'Download the JDER Java executable for Windows, macOS and Linux: it tells you when a new version is out. It requires Java 21 or later and starts with a double click or with ',
                            ),
                            h('code', 'java -jar JDER.jar'),
                            '.',
                        ],
                        paths: icons.download,
                        button: h(
                            'mdui-button',
                            { variant: 'filled', href: '/download/JDER.jar' },
                            [
                                slotIcon(icons.download),
                                t('Scarica JDER', 'Download JDER'),
                            ],
                        ),
                    }),
                    resource({
                        title: t('Versione Web', 'Web Version'),
                        text: t(
                            'Usa JDER nel browser, anche da telefono o tablet, senza installare Java: i diagrammi si aprono e si scaricano come file, con il salvataggio automatico nel browser.',
                            'Use JDER in the browser, even on a phone or tablet, without installing Java: diagrams open and download as files, with auto-save in the browser.',
                        ),
                        paths: icons.browser,
                        button: h(
                            'mdui-button',
                            { variant: 'outlined', href: '/app/' },
                            [
                                slotIcon(icons.browser),
                                t('Apri nel browser', 'Open in browser'),
                            ],
                        ),
                    }),
                    resource({
                        title: t('Guida Utente', 'User Guide'),
                        text: t(
                            'La guida completa in PDF: ogni tipo di diagramma, le scorciatoie, il salvataggio e la risoluzione dei problemi.',
                            'The complete PDF guide (in Italian): every diagram type, shortcuts, saving and troubleshooting.',
                        ),
                        paths: icons.book,
                        button: h(
                            'mdui-button',
                            {
                                variant: 'outlined',
                                href: '/guida.pdf',
                                target: '_blank',
                                rel: 'noopener noreferrer',
                            },
                            [
                                slotIcon(icons.book),
                                t('Apri la guida', 'Open the guide'),
                            ],
                        ),
                    }),
                    resource({
                        title: t('Codice Sorgente', 'Source Code'),
                        text: t(
                            'Accedi al repository GitHub per scaricare il codice sorgente, contribuire o compilare JDER da te.',
                            'Visit the GitHub repository to get the source code, contribute or build JDER yourself.',
                        ),
                        paths: icons.code,
                        button: h(
                            'mdui-button',
                            {
                                variant: 'outlined',
                                href: repo,
                                target: '_blank',
                                rel: 'noopener noreferrer',
                            },
                            [
                                slotIcon(icons.code),
                                t('Vai al repository', 'Go to the repository'),
                            ],
                        ),
                    }),
                ]),
            ),
        ],
    });

mount(download, () => t('Scarica JDER', 'Download JDER'));
