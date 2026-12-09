const supportEmail = 'support@jder.it';

const smallLabel = { ...typescale('label-small'), lineHeight: '1rem' };

const tag = {
    ...smallLabel,
    padding: '0.0625rem 0.5rem',
    borderRadius: '0.5rem',
};

Object.assign(styles, {
    panel: { ...column('1rem'), padding: '1.5rem' },
    start: { alignSelf: 'flex-start' },
    center: { alignSelf: 'center' },
    unread: { fontWeight: 700 },
    toolbar: {
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'space-between',
        gap: '0.5rem',
        minHeight: '3rem',
    },
    toolbarText: { ...muted, ...typescale('title-small') },
    messageCard: {
        display: 'flex',
        alignItems: 'center',
        gap: '1rem',
        width: '100%',
        padding: '1rem 1.25rem',
    },
    unreadCard: { borderColor: 'rgb(var(--mdui-color-primary))' },
    messageInfo: { ...column('0.125rem'), flex: 1, minWidth: 0 },
    messageName: {
        display: 'flex',
        alignItems: 'center',
        gap: '0.5rem',
        ...typescale('title-medium'),
    },
    ellipsis: {
        overflow: 'hidden',
        textOverflow: 'ellipsis',
        whiteSpace: 'nowrap',
    },
    itemDate: { ...muted, ...typescale('label-medium'), whiteSpace: 'nowrap' },
    unreadDot: {
        flex: 'none',
        width: '0.5rem',
        height: '0.5rem',
        borderRadius: '50%',
        backgroundColor: 'rgb(var(--mdui-color-primary))',
    },
    avatar: {
        flex: 'none',
        backgroundColor: 'rgb(var(--mdui-color-surface-variant))',
        color: 'rgb(var(--mdui-color-on-surface-variant))',
        fontWeight: 500,
    },
    unreadAvatar: {
        backgroundColor: 'rgb(var(--mdui-color-primary))',
        color: 'rgb(var(--mdui-color-on-primary))',
    },
    empty: {
        ...column('1rem'),
        alignItems: 'center',
        padding: '3rem 1.5rem',
        textAlign: 'center',
    },
    emptyBadge: {
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        width: '5rem',
        height: '5rem',
        borderRadius: '50%',
        backgroundColor: 'rgb(var(--mdui-color-primary-container))',
        color: 'rgb(var(--mdui-color-on-primary-container))',
    },
    emptyIcon: { width: '2.5rem', height: '2.5rem' },
    emptyText: { ...muted, maxWidth: '24rem' },
    messageHeader: { display: 'flex', alignItems: 'center', gap: '0.5rem' },
    messageTitle: typescale('title-large'),
    messageText: { whiteSpace: 'pre-wrap', overflowWrap: 'anywhere' },
    formCard: {
        ...column('0'),
        width: '100%',
        overflow: 'hidden',
        border: rule,
        borderRadius: '1rem',
    },
    formHeader: {
        display: 'flex',
        alignItems: 'center',
        gap: '0.75rem',
        padding: '0.75rem 1rem',
        backgroundColor: 'rgb(var(--mdui-color-surface-container-high))',
        borderBottom: rule,
    },
    formHeading: { ...column('0'), flexGrow: 1, minWidth: 0 },
    formTitle: {
        ...typescale('title-medium'),
        ...primary,
        fontWeight: 700,
        overflowWrap: 'anywhere',
    },
    formCaption: { ...muted, ...typescale('label-medium') },
    formBody: { ...column('0.75rem'), padding: '1rem' },
    formField: column('0.125rem'),
    formLabel: { ...smallLabel, ...muted, textTransform: 'uppercase' },
    formFooter: {
        display: 'flex',
        flexWrap: 'wrap',
        gap: '0.25rem 1.5rem',
        padding: '0.625rem 1rem',
        borderTop: rule,
        backgroundColor: 'rgb(var(--mdui-color-surface-container-low))',
        ...muted,
        ...smallLabel,
        overflowWrap: 'anywhere',
    },
    failure: { position: 'relative', minHeight: '18rem' },
    thread: column('0.75rem'),
    turn: { ...column('0.25rem'), width: '100%' },
    turnUser: { alignItems: 'flex-start' },
    turnSupport: { alignItems: 'flex-end' },
    bubble: {
        ...column('0.5rem'),
        maxWidth: '85%',
        padding: '0.75rem 1rem',
        minWidth: 0,
    },
    bubbleWide: { width: '100%', maxWidth: '100%' },
    bubbleUser: {
        borderRadius: '0.25rem 1rem 1rem 1rem',
        backgroundColor: 'rgb(var(--mdui-color-surface-variant))',
        color: 'rgb(var(--mdui-color-on-surface-variant))',
    },
    bubbleSupport: {
        borderRadius: '1rem 0.25rem 1rem 1rem',
        backgroundColor: 'rgb(var(--mdui-color-primary-container))',
        color: 'rgb(var(--mdui-color-on-primary-container))',
    },
    bubbleHeader: {
        display: 'flex',
        alignItems: 'center',
        flexWrap: 'wrap',
        gap: '0.5rem',
        ...typescale('label-large'),
    },
    bubbleName: { fontWeight: 700, overflowWrap: 'anywhere' },
    role: tag,
    roleUser: {
        backgroundColor: 'rgb(var(--mdui-color-surface))',
        color: 'rgb(var(--mdui-color-on-surface))',
    },
    roleSupport: {
        backgroundColor: 'rgb(var(--mdui-color-primary))',
        color: 'rgb(var(--mdui-color-on-primary))',
    },
    autoTag: { ...tag, border: '0.0625rem solid currentColor' },
    newTag: {
        ...tag,
        backgroundColor: 'rgb(var(--mdui-color-tertiary))',
        color: 'rgb(var(--mdui-color-on-tertiary))',
    },
    bubbleDate: { ...smallLabel, alignSelf: 'flex-end' },
    attachments: { display: 'flex', flexWrap: 'wrap', gap: '0.5rem' },
    attachmentImage: {
        display: 'block',
        maxWidth: '100%',
        maxHeight: '16rem',
        borderRadius: '0.75rem',
    },
});

Object.assign(icons, {
    inbox: [
        'M19 3H4.99c-1.11 0-1.98.89-1.98 2L3 19c0 1.1.88 2 1.99 2H19c1.1 0 2-.9 2-2V5c0-1.11-.9-2-2-2zm0 12h-4c0 1.66-1.35 3-3 3s-3-1.34-3-3H4.99V5H19v10z',
    ],
    form: [
        'M14 2H6c-1.1 0-1.99.9-1.99 2L4 20c0 1.1.89 2 1.99 2H18c1.1 0 2-.9 2-2V8l-6-6zm2 16H8v-2h8v2zm0-4H8v-2h8v2zm-3-5V3.5L18.5 9H13z',
    ],
    attach: [
        'M16.5 6v11.5c0 2.21-1.79 4-4 4s-4-1.79-4-4V5c0-1.38 1.12-2.5 2.5-2.5s2.5 1.12 2.5 2.5v10.5c0 .55-.45 1-1 1s-1-.45-1-1V6H10v9.5c0 1.38 1.12 2.5 2.5 2.5s2.5-1.12 2.5-2.5V5c0-2.21-1.79-4-4-4S7 2.79 7 5v12.5c0 3.04 2.46 5.5 5.5 5.5s5.5-2.46 5.5-5.5V6h-1.5z',
    ],
    refresh: [
        'M17.65 6.35C16.2 4.9 14.21 4 12 4c-4.42 0-7.99 3.58-7.99 8s3.57 8 7.99 8c3.73 0 6.84-2.55 7.73-6h-2.08c-.82 2.33-3.04 4-5.65 4-3.31 0-6-2.69-6-6s2.69-6 6-6c1.66 0 3.14.69 4.22 1.78L13 11h7V4l-2.35 2.35z',
    ],
});

const unsupported = /[^ -~]|["<>\\]/g;

const supportedName = (name) => name.replace(unsupported, '');

const inbox = reactive({
    view: 'loading',
    signedIn: false,
    denied: false,
    messages: [],
    next: 0,
    loading: false,
    message: null,
});

const composer = reactive({
    name: '',
    draft: '',
    sending: false,
    result: null,
    round: 0,
});

const logoutButton = () =>
    h('mdui-button', { variant: 'text', onClick: logout }, 'Esci');

const api = async (path, opts) => {
    const res = await fetch(`/admin/${path}`, opts);
    if (!res.ok) {
        throw res;
    }
    return res;
};

const fail = ({ status }) => {
    if (status == 401 || status == 403) {
        Object.assign(inbox, {
            view: 'signedOut',
            signedIn: false,
            denied: status == 403,
        });
    } else {
        inbox.view = 'failed';
    }
};

const loadMessages = async () => {
    inbox.loading = true;
    try {
        const res = await api(`api/messages?offset=${inbox.next}`);
        const { messages, next } = await res.json();
        inbox.messages.push(...messages);
        Object.assign(inbox, { view: 'list', signedIn: true, next });
    } catch (reason) {
        fail(reason);
    } finally {
        inbox.loading = false;
    }
};

const reloadMessages = () => {
    Object.assign(inbox, { view: 'loading', messages: [], next: 0 });
    loadMessages();
};

const openMessage = async (item) => {
    inbox.view = 'loading';
    try {
        const res = await api(`api/messages/${item.id}`);
        const msg = await res.json();
        Object.assign(item, {
            seen: true,
            updated: latest(item.date, msg.conversation),
        });
        Object.assign(inbox, {
            view: 'message',
            message: { ...msg, item },
        });
        Object.assign(composer, { draft: '', result: null });
    } catch (reason) {
        fail(reason);
    }
};

const closeMessage = () => {
    inbox.view = 'list';
};

const retryReply = () => {
    composer.result = null;
};

const sendReply = async () => {
    const { item, conversation } = inbox.message;
    composer.sending = true;
    try {
        const res = await api(`api/messages/${item.id}/reply`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ text: composer.draft, name: composer.name }),
        });
        const reply = await res.json();
        conversation.push(reply);
        item.updated = reply.date;
        Object.assign(composer, { name: '', draft: '', result: 'sent' });
        composer.round++;
    } catch (reason) {
        composer.result = 'failed';
        if (reason.status == 401) {
            fail(reason);
        }
    } finally {
        composer.sending = false;
    }
};

const logout = async () => {
    try {
        await api('logout', { method: 'POST' });
        Object.assign(inbox, { view: 'signedOut', signedIn: false });
    } catch (reason) {
        fail(reason);
    }
};

const submitReply = submitter(composer, sendReply);

const latest = (date, conversation) =>
    new Date(
        Math.max(
            Date.parse(date),
            ...conversation.map((reply) => Date.parse(reply.date)),
        ),
    ).toISOString();

const dateFormat = { dateStyle: 'medium', timeStyle: 'short' };

const formatDate = (val) => new Date(val).toLocaleString('it-IT', dateFormat);

const replyOutcomes = {
    sent: {
        icon: icons.check,
        color: primary,
        title: 'Risposta inviata',
        text: `La risposta è partita da ${supportEmail} con il nome scelto.`,
        action: 'Nuova risposta',
    },
    failed: {
        icon: icons.error,
        color: err,
        title: 'Invio non riuscito',
        text: 'Qualcosa è andato storto, ma la tua risposta è ancora qui: riprova tra poco.',
        action: 'Riprova',
    },
};

const notice = (children) =>
    h('mdui-card', { variant: 'outlined', style: styles.panel }, children);

const signIn = () =>
    notice([
        h(
            'p',
            { style: styles.formText },
            `Accedi con un account Polpo Mail di jder.it per leggere i messaggi arrivati a ${supportEmail} e rispondere.`,
        ),
        inbox.denied &&
            h(
                'p',
                { style: err },
                'Accesso non riuscito: riprova con un account di jder.it.',
            ),
        h(
            'mdui-button',
            { variant: 'filled', href: '/admin/login', fullWidth: true },
            'Accedi con Polpo Mail',
        ),
    ]);

const failure = () =>
    h('mdui-card', { variant: 'outlined', style: styles.failure }, [
        outcome({
            icon: icons.error,
            color: err,
            title: 'Caricamento non riuscito',
            text: 'Qualcosa è andato storto e non è stato possibile caricare i messaggi: riprova tra poco.',
            action: 'Riprova',
            onClick: reloadMessages,
        }),
    ]);

const messageItem = (item) => {
    const { name, address, subject, seen, date, updated } = item;
    const title = name || subject || 'Senza oggetto';
    return h(
        'mdui-card',
        {
            variant: 'outlined',
            clickable: true,
            style: !seen && styles.unreadCard,
            onClick: () => openMessage(item),
        },
        h('div', { style: styles.messageCard }, [
            h(
                'mdui-avatar',
                { style: [styles.avatar, !seen && styles.unreadAvatar] },
                String.fromCodePoint(title.codePointAt(0)).toUpperCase(),
            ),
            h('div', { style: styles.messageInfo }, [
                h('div', { style: styles.messageName }, [
                    h(
                        'span',
                        { style: [styles.ellipsis, !seen && styles.unread] },
                        title,
                    ),
                    !seen &&
                        h(
                            'span',
                            { style: styles.unreadDot },
                            hidden('Da leggere'),
                        ),
                ]),
                h(
                    'span',
                    { style: [styles.cardText, styles.ellipsis] },
                    address || formatDate(date),
                ),
            ]),
            h('span', { style: styles.itemDate }, formatDate(updated || date)),
        ]),
    );
};

const inboxSummary = () => {
    const { messages, next } = inbox;
    const unread = messages.filter(({ seen }) => !seen).length;
    const total = `${messages.length}${next == null ? '' : '+'}`;
    const label = messages.length == 1 ? 'messaggio' : 'messaggi';
    return unread
        ? `${total} ${label} · ${unread} da leggere`
        : `${total} ${label}`;
};

const emptyInbox = () =>
    h('mdui-card', { variant: 'outlined' }, [
        h('div', { style: styles.empty }, [
            h('div', { style: styles.emptyBadge }, [
                svg(icons.inbox, { style: styles.emptyIcon }),
            ]),
            h('h3', { style: styles.outcomeTitle }, 'Nessun messaggio'),
            h(
                'p',
                { style: styles.emptyText },
                'Quando qualcuno scrive dal modulo di contatto, il messaggio comparirà qui.',
            ),
            h('mdui-button', { variant: 'tonal', onClick: reloadMessages }, [
                svg(icons.refresh, { slot: 'icon', style: styles.icon }),
                'Aggiorna',
            ]),
        ]),
    ]);

const messageList = () =>
    h('div', { style: styles.section }, [
        inbox.messages.length
            ? [
                  h('div', { style: styles.toolbar }, [
                      h('p', { style: styles.toolbarText }, inboxSummary()),
                      h('mdui-button-icon', { onClick: reloadMessages }, [
                          icon(icons.refresh),
                          hidden('Aggiorna'),
                      ]),
                  ]),
                  ...inbox.messages.map(messageItem),
              ]
            : emptyInbox(),
        inbox.next != null &&
            h(
                'mdui-button',
                {
                    variant: 'outlined',
                    loading: inbox.loading,
                    style: styles.start,
                    onClick: loadMessages,
                },
                'Carica altri',
            ),
    ]);

const replyForm = () => {
    const { to, subject } = inbox.message.reply;
    return h('mdui-card', { variant: 'outlined', style: styles.form }, [
        h(
            'form',
            {
                key: composer.round,
                style: [styles.formFields, composer.result && styles.invisible],
                inert: !!composer.result,
                onSubmit: submitReply,
            },
            [
                h('p', { style: styles.formText }, `A ${to} · ${subject}`),
                field(composer, 'name', {
                    label: 'Nome con cui rispondere',
                    autocomplete: 'name',
                    maxlength: 50,
                    helper: 'Solo caratteri ASCII, senza lettere accentate.',
                    onInput: ({ target }) => {
                        composer.name = target.value = supportedName(
                            target.value,
                        );
                    },
                }),
                field(composer, 'draft', { label: 'Risposta', rows: 5 }),
                h(
                    'p',
                    { style: styles.formText },
                    `La risposta partirà da ${supportEmail} con il nome scelto.`,
                ),
                h(
                    'mdui-button',
                    {
                        type: 'submit',
                        variant: 'filled',
                        loading: composer.sending,
                        fullWidth: true,
                    },
                    'Invia',
                ),
            ],
        ),
        composer.result &&
            outcome({
                ...replyOutcomes[composer.result],
                onClick: retryReply,
            }),
    ]);
};

const bubble = ({ mine, name, role, date, auto, unread }, content, wide) =>
    h(
        'div',
        { style: [styles.turn, mine ? styles.turnSupport : styles.turnUser] },
        h(
            'div',
            {
                style: [
                    styles.bubble,
                    wide && styles.bubbleWide,
                    mine ? styles.bubbleSupport : styles.bubbleUser,
                ],
            },
            [
                h('div', { style: styles.bubbleHeader }, [
                    h('span', { style: styles.bubbleName }, name),
                    h(
                        'span',
                        {
                            style: [
                                styles.role,
                                mine ? styles.roleSupport : styles.roleUser,
                            ],
                        },
                        role,
                    ),
                    auto && h('span', { style: styles.autoTag }, 'Automatica'),
                    unread && h('span', { style: styles.newTag }, 'Nuovo'),
                ]),
                content,
                h('span', { style: styles.bubbleDate }, formatDate(date)),
            ],
        ),
    );

const sizeFormat = { style: 'unit', maximumFractionDigits: 1 };

const formatSize = (bytes) =>
    bytes < 1024 ** 2
        ? (bytes / 1024).toLocaleString('it-IT', {
              ...sizeFormat,
              unit: 'kilobyte',
          })
        : (bytes / 1024 ** 2).toLocaleString('it-IT', {
              ...sizeFormat,
              unit: 'megabyte',
          });

const attachment = (id, { index, filename, content_type: type, size }) => {
    const href = `/admin/api/messages/${id}/attachments/${index}`;
    return type.startsWith('image/')
        ? h(
              'a',
              { href, download: filename },
              h('img', {
                  src: href,
                  alt: filename,
                  style: styles.attachmentImage,
              }),
          )
        : h('mdui-chip', { href, download: filename }, [
              svg(icons.attach, { slot: 'icon', style: styles.icon }),
              `${filename} · ${formatSize(size)}`,
          ]);
};

const conversationItem = (reply) =>
    bubble({ ...reply, role: reply.mine ? 'Supporto' : 'Utente' }, [
        (reply.text || !reply.attachments.length) &&
            h(
                'p',
                { style: styles.messageText },
                reply.text || 'Nessun testo.',
            ),
        reply.attachments.length > 0 &&
            h(
                'div',
                { style: styles.attachments },
                reply.attachments.map((file) => attachment(reply.id, file)),
            ),
    ]);

const formFields =
    /^name:\s*(?<name>.*)\r?\nemail:\s*(?<email>.*)\r?\nmessage:\s*(?<message>[\s\S]*?)\s*\r?\n-- \r?\n[\s\S]*?Page:\s*(?<page>.*)\r?\n[\s\S]*?Sender IP:\s*(?<ip>.*)/i;

const formField = (label, value) =>
    h('div', { style: styles.formField }, [
        h('span', { style: styles.formLabel }, label),
        h('span', { style: styles.messageText }, value || 'Nessun testo.'),
    ]);

const formCard = ({ title, item }, { name, email, message, page, ip }) =>
    h('div', { style: styles.formCard }, [
        h('div', { style: styles.formHeader }, [
            svg(icons.form, { style: [styles.icon, primary] }),
            h('div', { style: styles.formHeading }, [
                h('span', { style: styles.formTitle }, title),
                h('span', { style: styles.formCaption }, 'Modulo di contatto'),
            ]),
            h('span', { style: styles.formCaption }, formatDate(item.date)),
        ]),
        h('div', { style: styles.formBody }, [
            formField('Nome', name),
            formField('Email', email),
            formField('Messaggio', message),
        ]),
        h('div', { style: styles.formFooter }, [
            h('span', `Pagina: ${page}`),
            h('span', `IP: ${ip}`),
        ]),
    ]);

const messageBody = ({ text }) => {
    if (text) {
        return h('p', { style: styles.messageText }, text);
    }
    return h(
        'p',
        { style: styles.cardText },
        'Questo messaggio non ha contenuto da mostrare.',
    );
};

const messageView = () => {
    const { item, reply, conversation, text } = inbox.message;
    const fields = text?.match(formFields)?.groups;
    const count = conversation.length + 1;
    return [
        h('mdui-card', { variant: 'outlined', style: styles.panel }, [
            h('div', { style: styles.messageHeader }, [
                h('mdui-button-icon', { onClick: closeMessage }, [
                    icon(icons.back),
                    hidden('Torna ai messaggi'),
                ]),
                h(
                    'h3',
                    { style: styles.messageTitle },
                    item.subject || 'Senza oggetto',
                ),
            ]),
            h(
                'p',
                { style: styles.cardText },
                `${count} ${count == 1 ? 'messaggio' : 'messaggi'} · ultimo aggiornamento ${formatDate(item.updated || item.date)}`,
            ),
            h('div', { style: styles.thread }, [
                fields
                    ? formCard(inbox.message, fields)
                    : bubble(
                          {
                              name: item.name || 'Utente',
                              role: 'Modulo di contatto',
                              date: item.date,
                          },
                          messageBody(inbox.message),
                          true,
                      ),
                ...conversation.map(conversationItem),
            ]),
            !reply.to &&
                h(
                    'p',
                    { style: err },
                    'Non è stato trovato un indirizzo a cui rispondere.',
                ),
        ]),
        reply.to && replyForm(),
    ];
};

const views = {
    loading: () => h('mdui-circular-progress', { style: styles.center }),
    signedOut: signIn,
    failed: failure,
    list: messageList,
    message: messageView,
};

const admin = () =>
    page({
        account: inbox.signedIn && logoutButton(),
        hero: {
            subtitle: 'Area riservata',
            title: 'Messaggi di Supporto',
            description: `Leggi i messaggi arrivati a ${supportEmail} dal modulo di contatto e rispondi direttamente da qui.`,
        },
        content: [section('Posta in Arrivo', views[inbox.view]())],
    });

mount(admin);
loadMessages();
