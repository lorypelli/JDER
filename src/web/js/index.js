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
        headline: t('Inviare il messaggio?', 'Send the message?'),
        text: t(
            `La risposta arriverà a ${contact.email}: controlla che l'indirizzo sia corretto.`,
            `The reply will be sent to ${contact.email}: check that the address is correct.`,
        ),
        action: t('Invia', 'Send'),
        icon: icons.send,
        onConfirm: send,
    });

const submit = submitter(contact, askSend);

const outcomes = () => ({
    sent: {
        icon: icons.check,
        color: primary,
        title: t('Messaggio inviato', 'Message sent'),
        text: t('Grazie per avermi scritto!', 'Thanks for writing to me!'),
        action: t('Nuovo messaggio', 'New message'),
        actionIcon: icons.edit,
        onClick: retry,
    },
    failed: {
        icon: icons.error,
        color: err,
        title: t('Invio non riuscito', 'Sending failed'),
        text: t(
            'Qualcosa è andato storto, ma il tuo messaggio è ancora qui: riprova tra poco.',
            'Something went wrong, but your message is still here: try again shortly.',
        ),
        action: t('Riprova', 'Try again'),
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
        t('Modulo fornito da Polpo Mail', 'Form provided by Polpo Mail'),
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
                h(
                    'p',
                    { style: styles.formText },
                    t(
                        'Hai una domanda, un suggerimento o hai trovato un errore? Scrivimi.',
                        'Do you have a question or a suggestion, or did you find a bug? Write to me.',
                    ),
                ),
                field(contact, 'name', {
                    label: t('Nome', 'Name'),
                    autocomplete: 'name',
                }),
                field(contact, 'email', {
                    label: 'Email',
                    type: 'email',
                    autocomplete: 'email',
                }),
                field(contact, 'message', {
                    label: t('Messaggio', 'Message'),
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
                h(
                    'p',
                    { style: styles.formText },
                    t(
                        'Inviando il messaggio, il titolare del sito riceverà anche il tuo indirizzo IP.',
                        'By sending the message, the site owner will also receive your IP address.',
                    ),
                ),
                h(
                    'mdui-button',
                    {
                        type: 'submit',
                        variant: 'filled',
                        loading: contact.sending,
                        fullWidth: true,
                    },
                    [slotIcon(icons.send), t('Invia', 'Send')],
                ),
            ],
        ),
        contact.result && outcome(outcomes()[contact.result]),
    ]);

const contactForm = () =>
    h('div', { style: styles.formWrap }, [formTab(), contactCard()]);

const features = () => [
    {
        title: t('Diagramma E/R', 'E/R Diagram'),
        text: t(
            'Entità anche deboli, relazioni anche ricorsive con cardinalità completa, attributi (chiave, multivalore, derivati, composti) ed entità associative',
            'Entities, including weak ones, relationships (recursive ones too) with full cardinality, attributes (key, multivalued, derived, composite) and associative entities',
        ),
        icon: 'M14 9v2h-3V9H8.5V7H11V1H4v6h2.5v2H4v6h2.5v2H4v6h7v-6H8.5v-2H11v-2h3v2h7V9h-7z',
    },
    {
        title: t('Schema Logico', 'Relational Schema'),
        text: t(
            "Il passo dopo l'E/R: tabelle e colonne con chiavi primarie ed esterne, collegate da frecce che evitano le altre tabelle",
            'The step after E/R: tables and columns with primary and foreign keys, linked by arrows that route around the other tables',
        ),
        icon: 'M21 10h-8.35A5.99 5.99 0 0 0 7 6c-3.31 0-6 2.69-6 6s2.69 6 6 6a5.99 5.99 0 0 0 5.65-4H13l2 2 2-2 2 2 4-4.04L21 10zM7 15c-1.65 0-3-1.35-3-3s1.35-3 3-3 3 1.35 3 3-1.35 3-3 3z',
    },
    {
        title: t('Diagramma delle Classi', 'Class Diagram'),
        text: t(
            'Classi, interfacce, enumerazioni e classi astratte con attributi, metodi, visibilità e 6 tipi di relazione UML',
            'Classes, interfaces, enums and abstract classes with attributes, methods, visibility and 6 types of UML relationship',
        ),
        icon: 'M4 7v2c0 .55-.45 1-1 1H2v4h1c.55 0 1 .45 1 1v2c0 1.65 1.35 3 3 3h3v-2H7c-.55 0-1-.45-1-1v-2c0-1.3-.84-2.42-2-2.83v-.34C5.16 11.42 6 10.3 6 9V7c0-.55.45-1 1-1h3V4H7C5.35 4 4 5.35 4 7zm17 3c-.55 0-1-.45-1-1V7c0-1.65-1.35-3-3-3h-3v2h3c.55 0 1 .45 1 1v2c0 1.3.84 2.42 2 2.83v.34c-1.16.41-2 1.52-2 2.83v2c0 .55-.45 1-1 1h-3v2h3c1.65 0 3-1.35 3-3v-2c0-.55.45-1 1-1h1v-4h-1z',
    },
    {
        title: t('Diagramma Use Case', 'Use Case Diagram'),
        text: t(
            "Attori, casi d'uso, confini di sistema e relazioni include/extend/generalizzazione con frecce UML corrette",
            'Actors, use cases, system boundaries and include/extend/generalization relationships with proper UML arrows',
        ),
        icon: 'M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z',
    },
    {
        title: t('Diagramma di Sequenza', 'Sequence Diagram'),
        text: t(
            'Linee di vita, messaggi sincroni, asincroni, di risposta, di creazione e distruzione, barre di attivazione automatiche e frammenti combinati come alt, opt e loop',
            'Lifelines, synchronous, asynchronous, reply, create and destroy messages, automatic activation bars and combined fragments such as alt, opt and loop',
        ),
        icon: 'm18 12 4-4-4-4v3H3v2h15zM6 12l-4 4 4 4v-3h15v-2H6z',
    },
    {
        title: t('Diagramma Logico', 'Logic Diagram'),
        text: t(
            'Porte AND, OR, NOT, NAND, NOR, XOR e XNOR con fili instradati da soli, simulazione in tempo reale, tabella di verità ed espressioni booleane',
            'AND, OR, NOT, NAND, NOR, XOR and XNOR gates with self-routing wires, live simulation, truth table and Boolean expressions',
        ),
        icon: 'M15 9H9v6h6V9zm-2 4h-2v-2h2v2zm8-2V9h-2V7c0-1.1-.9-2-2-2h-2V3h-2v2h-2V3H9v2H7c-1.1 0-2 .9-2 2v2H3v2h2v2H3v2h2v2c0 1.1.9 2 2 2h2v2h2v-2h2v2h2v-2h2c1.1 0 2-.9 2-2v-2h2v-2h-2v-2h2zm-4 6H7V7h10v10z',
    },
    {
        title: t('Macchina di Mealy', 'Mealy Machine'),
        text: t(
            'Stati e transizioni con ingresso/uscita, stato iniziale e autoanelli, con tabella di transizione e simulazione di una sequenza di ingressi',
            'States and input/output transitions, initial state and self-loops, with a transition table and the simulation of an input sequence',
        ),
        icon: 'M12 4V1L8 5l4 4V6c3.31 0 6 2.69 6 6 0 1.01-.25 1.97-.7 2.8l1.46 1.46A7.93 7.93 0 0 0 20 12c0-4.42-3.58-8-8-8zm0 14c-3.31 0-6-2.69-6-6 0-1.01.25-1.97.7-2.8L5.24 7.74A7.93 7.93 0 0 0 4 12c0 4.42 3.58 8 8 8v3l4-4-4-4v3z',
    },
    {
        title: t('Macchina di Moore', 'Moore Machine'),
        text: t(
            'Stati con nome e uscita, controlli su determinismo e transizioni mancanti e simulazione passo per passo della sequenza di uscita',
            'States with a name and an output, checks on determinism and missing transitions, and step-by-step simulation of the output sequence',
        ),
        icon: 'M20 10h-3V8.86c1.72-.45 3-2 3-3.86h-3V4c0-.55-.45-1-1-1H8c-.55 0-1 .45-1 1v1H4c0 1.86 1.28 3.41 3 3.86V10H4c0 1.86 1.28 3.41 3 3.86V15H4c0 1.86 1.28 3.41 3 3.86V20c0 .55.45 1 1 1h8c.55 0 1-.45 1-1v-1.14c1.72-.45 3-2 3-3.86h-3v-1.14c1.72-.45 3-2 3-3.86zm-8 9a2 2 0 1 1-.001-3.999A2 2 0 0 1 12 19zm0-5a2 2 0 1 1-.001-3.999A2 2 0 0 1 12 14zm0-5a2 2 0 0 1-2-2c0-1.11.89-2 2-2a2 2 0 1 1 0 4z',
    },
    {
        title: t('Interfaccia Material 3', 'Material 3 Interface'),
        text: t(
            'Tema chiaro e scuro, 20 palette di colori selezionabili al volo, cursori nel colore della palette e interfaccia in italiano o in inglese',
            'Light and dark theme, 20 color palettes you can switch on the fly, cursors in the palette color and an interface in Italian or English',
        ),
        icon: 'M12 2C6.49 2 2 6.49 2 12s4.49 10 10 10a2.5 2.5 0 0 0 2.5-2.5c0-.61-.23-1.2-.64-1.67a.528.528 0 0 1-.13-.33c0-.28.22-.5.5-.5H16c3.31 0 6-2.69 6-6 0-4.96-4.49-9-10-9zm5.5 11c-.83 0-1.5-.67-1.5-1.5s.67-1.5 1.5-1.5 1.5.67 1.5 1.5-.67 1.5-1.5 1.5zm-3-4c-.83 0-1.5-.67-1.5-1.5S13.67 6 14.5 6s1.5.67 1.5 1.5S15.33 9 14.5 9zM5 11.5c0-.83.67-1.5 1.5-1.5s1.5.67 1.5 1.5S7.33 13 6.5 13 5 12.33 5 11.5zm6-4c0 .83-.67 1.5-1.5 1.5S8 8.33 8 7.5 8.67 6 9.5 6s1.5.67 1.5 1.5z',
    },
    {
        title: t('Salva ed Esporta', 'Save and Export'),
        text: t(
            'Diagrammi in formato JSON, uguali su desktop e browser, ed esportazione in PNG ad alta risoluzione ritagliata sul contenuto',
            'Diagrams in JSON format, identical on desktop and browser, and high-resolution PNG export cropped to the content',
        ),
        icon: 'M17 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14c1.1 0 2-.9 2-2V7l-4-4zm-5 16c-1.66 0-3-1.34-3-3s1.34-3 3-3 3 1.34 3 3-1.34 3-3 3zm3-10H5V5h10v4z',
    },
    {
        title: t('Scorciatoie e Controlli', 'Shortcuts and Controls'),
        text: t(
            'Annulla e ripeti, zoom verso il cursore, vista trascinabile, menu contestuale e scorciatoie da tastiera',
            'Undo and redo, zoom towards the cursor, draggable view, context menu and keyboard shortcuts',
        ),
        icon: 'M20 5H4c-1.1 0-1.99.9-1.99 2L2 17c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V7c0-1.1-.9-2-2-2zm-9 3h2v2h-2V8zm0 3h2v2h-2v-2zM8 8h2v2H8V8zm0 3h2v2H8v-2zm-1 2H5v-2h2v2zm0-3H5V8h2v2zm9 7H8v-2h8v2zm0-4h-2v-2h2v2zm0-3h-2V8h2v2zm3 3h-2v-2h2v2zm0-3h-2V8h2v2z',
    },
    {
        title: t('Note e Annotazioni', 'Notes and Annotations'),
        text: t(
            'Aggiungi note e commenti testuali liberamente sul canvas in tutti i tipi di diagramma',
            'Add notes and text comments anywhere on the canvas, in every diagram type',
        ),
        icon: 'M19 3H4.99C3.89 3 3 3.9 3 5l.01 14c0 1.1.89 2 1.99 2h10l6-6V5c0-1.1-.9-2-2-2zM7 8h10v2H7V8zm5 6H7v-2h5v2zm2 5.5V14h5.5L14 19.5z',
    },
    {
        title: t('Salvataggio Automatico', 'Auto-Save'),
        text: t(
            "Ogni modifica si salva da sola, nel file o nel browser; sul desktop anche l'immagine PNG può restare sempre aggiornata",
            'Every change saves itself, to the file or in the browser; on desktop the PNG image can also stay up to date',
        ),
        icon: 'M13 3a9 9 0 0 0-9 9H1l3.89 3.89.07.14L9 12H6c0-3.87 3.13-7 7-7s7 3.13 7 7-3.13 7-7 7c-1.93 0-3.68-.79-4.94-2.06l-1.42 1.42A8.954 8.954 0 0 0 13 21a9 9 0 0 0 0-18zm-1 5v5l4.28 2.54.72-1.21-3.5-2.08V8H12z',
    },
    {
        title: t('Telefono e Tablet', 'Phone and Tablet'),
        text: t(
            "Nel browser l'interfaccia si adatta allo schermo: tocco prolungato per il menu, due dita per scorrere e ingrandire",
            'In the browser the interface adapts to the screen: long press for the menu, two fingers to pan and zoom',
        ),
        icon: 'M17 1.01 7 1c-1.1 0-2 .9-2 2v18c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2V3c0-1.1-.9-1.99-2-1.99zM17 19H7V5h10v14z',
    },
    {
        title: t('Riga di Comando', 'Command Line'),
        text: t(
            "Sul desktop --json apre un diagramma all'avvio e --png ne tiene aggiornata l'immagine",
            'On desktop, --json opens a diagram at startup and --png keeps its image up to date',
        ),
        icon: 'M20 4H4c-1.11 0-2 .9-2 2v12c0 1.1.89 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.89-2-2-2zm0 14H4V8h16v10zm-2-1h-6v-2h6v2zM7.5 17l-1.41-1.41L8.67 13l-2.59-2.59L7.5 9l4 4-4 4z',
    },
    {
        title: t('Multipiattaforma', 'Cross-Platform'),
        text: t(
            'Scritto in Kotlin con Compose Multiplatform: gira su Windows, macOS e Linux con un solo JAR, oppure direttamente nel browser senza installare nulla',
            'Written in Kotlin with Compose Multiplatform: it runs on Windows, macOS and Linux from a single JAR, or right in the browser with nothing to install',
        ),
        icon: 'M4 6h18V4H4c-1.1 0-2 .9-2 2v11H0v3h14v-3H4V6zm19 2h-6c-.55 0-1 .45-1 1v10c0 .55.45 1 1 1h6c.55 0 1-.45 1-1V9c0-.55-.45-1-1-1zm-1 9h-4v-7h4v7z',
        wide: true,
    },
];

const screenshots = () => [
    {
        key: 'er',
        example: 'universita',
        title: t('Diagramma E/R', 'E/R Diagram'),
        alt: t(
            "studenti, corsi e docenti di un'università",
            'students, courses and teachers of a university',
        ),
    },
    {
        key: 'relational',
        example: 'universita-logico',
        title: t('Schema Logico', 'Relational Schema'),
        alt: t(
            "tabelle, chiavi primarie e chiavi esterne di un'università",
            'tables, primary keys and foreign keys of a university',
        ),
    },
    {
        key: 'class',
        example: 'ecommerce',
        title: t('Diagramma delle Classi', 'Class Diagram'),
        alt: t(
            'e-commerce con ereditarietà, interfacce ed enumerazioni',
            'e-commerce with inheritance, interfaces and enums',
        ),
    },
    {
        key: 'usecase',
        example: 'biblioteca',
        title: t('Diagramma Use Case', 'Use Case Diagram'),
        alt: t(
            'sistema di gestione di una biblioteca',
            'a library management system',
        ),
    },
    {
        key: 'sequence',
        example: 'biblioteca-prenotazione',
        title: t('Diagramma di Sequenza', 'Sequence Diagram'),
        alt: t(
            'prenotazione di un libro in una biblioteca',
            'reserving a book in a library',
        ),
    },
    {
        key: 'logic',
        example: 'sommatore-completo',
        title: t('Diagramma Logico', 'Logic Diagram'),
        alt: t(
            'sommatore completo con porte XOR, AND e OR e valori simulati',
            'a full adder with XOR, AND and OR gates and simulated values',
        ),
    },
    {
        key: 'mealy',
        example: 'riconoscitore-mealy',
        title: t('Macchina di Mealy', 'Mealy Machine'),
        alt: t(
            'riconoscitore della sequenza 101 con le uscite sulle transizioni',
            'a 101 sequence detector with outputs on the transitions',
        ),
    },
    {
        key: 'moore',
        example: 'riconoscitore-moore',
        title: t('Macchina di Moore', 'Moore Machine'),
        alt: t(
            'riconoscitore della sequenza 101 con le uscite negli stati',
            'a 101 sequence detector with outputs in the states',
        ),
    },
];

const milestones = () => [
    {
        years: '2003',
        text: t(
            "Alessandro Ballini crea Java Diagrammi E/R durante un tirocinio all'Università Roma Tre",
            'Alessandro Ballini creates Java Diagrammi E/R during an internship at Roma Tre University',
        ),
    },
    {
        years: '2005',
        text: t(
            "Esce la versione 1.3, l'ultima di Ballini",
            "Version 1.3 is released, Ballini's last one",
        ),
    },
    {
        years: '2009-2010',
        text: t(
            "Gianvito Pio lo estende fino alla versione 1.41, con l'esportazione PNG, più attributi e i costrutti spaziali",
            'Gianvito Pio extends it up to version 1.41, adding PNG export, more attributes and spatial constructs',
        ),
    },
    {
        years: '2025',
        text: t(
            'LoryPelli lo riscrive da zero in Kotlin e Compose, con nuovi tipi di diagramma e la versione web',
            'LoryPelli rewrites it from scratch in Kotlin and Compose, with new diagram types and the web version',
        ),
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
    h(
        'p',
        { style: styles.heroDescription },
        t(
            "Gratuito e open source (licenza MIT) · Windows, macOS, Linux e browser. L'app desktop richiede Java 21 o superiore.",
            'Free and open source (MIT license) · Windows, macOS, Linux and browser. The desktop app requires Java 21 or later.',
        ),
    ),
    h('div', { style: styles.heroActions }, [
        h('mdui-button', { variant: 'filled', href: '/download' }, [
            slotIcon(icons.download),
            t('Scarica JDER', 'Download JDER'),
        ]),
        h('mdui-button', { variant: 'tonal', href: '/app/' }, [
            slotIcon(icons.browser),
            t('Apri nel Browser', 'Open in Browser'),
        ]),
        h(
            'mdui-button',
            {
                variant: 'outlined',
                href: '/guida.pdf',
                target: '_blank',
                rel: 'noopener noreferrer',
            },
            [slotIcon(icons.book), t('Guida Utente', 'User Guide')],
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
            alt: `${title} in JDER (${theme}): ${alt}`,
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
                    img('light', t('tema chiaro', 'light theme')),
                    img('dark', t('tema scuro', 'dark theme')),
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
                [
                    slotIcon(icons.download),
                    t('Scarica esempio', 'Download example'),
                ],
            ),
        ],
    );
};

const milestone = ({ years, text }) =>
    h('p', [h('strong', years), ` · ${text}`]);

const headline = () =>
    t(
        'Editor di Diagrammi ER, Schemi Logici, Use Case, Class, Sequenza, Logici e Macchine a Stati',
        'Editor for ER Diagrams, Relational Schemas, Use Case, Class, Sequence, Logic and State Machine Diagrams',
    );

const home = () =>
    page({
        links: links(),
        hero: {
            subtitle: headline(),
            title: t(
                'Il Tuo Editor di Diagrammi Moderno',
                'Your Modern Diagram Editor',
            ),
            description: [
                t(
                    'Nuova versione del software di ',
                    'A new version of the software by ',
                ),
                link(
                    'https://ballini.it/Software/ProgER/',
                    'Alessandro Ballini',
                ),
                t(', poi successivamente ripresa da ', ', later picked up by '),
                link('https://gianvitopio.wordpress.com/jder/', 'Gianvito Pio'),
                t(
                    ', con una veste grafica più moderna e correzione di vari errori, riscritta completamente in Kotlin e Compose',
                    ', with a more modern look and several bugs fixed, completely rewritten in Kotlin and Compose',
                ),
            ],
            actions: actions(),
        },
        content: [
            section(
                t('Caratteristiche Principali', 'Main Features'),
                h('div', { style: styles.grid }, features().map(feature)),
            ),
            section(
                'Screenshot',
                h('div', { style: styles.grid }, screenshots().map(screenshot)),
            ),
            section(
                t('Storia', 'History'),
                h(
                    'div',
                    { style: styles.timeline },
                    milestones().map(milestone),
                ),
            ),
            section(
                t('Tecnologie', 'Technologies'),
                h(
                    'div',
                    { style: styles.chips },
                    technologies.map((name) => h('mdui-chip', name)),
                ),
            ),
            section(t('Contatti', 'Contact'), contactForm()),
        ],
    });

mount(home, () => `JDER - ${headline()}`);
