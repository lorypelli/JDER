const supportEmail = 'support@jder.it';

const smallLabel = { ...typescale('label-small'), lineHeight: '1rem' };

const tag = {
    ...smallLabel,
    padding: '0.0625rem 0.5rem',
    borderRadius: '0.5rem',
};

const success = '46, 125, 50';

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
    itemMeta: { ...column('0.125rem'), alignItems: 'flex-end' },
    itemDate: {
        ...muted,
        ...typescale('label-medium'),
        lineHeight: '1.5rem',
        whiteSpace: 'nowrap',
    },
    status: {
        ...tag,
        display: 'flex',
        alignItems: 'center',
        gap: '0.25rem',
        height: '1.25rem',
        whiteSpace: 'nowrap',
    },
    openTint: {
        backgroundColor: 'rgb(var(--mdui-color-primary-container))',
        color: 'rgb(var(--mdui-color-on-primary-container))',
    },
    statusResolved: { backgroundColor: `rgb(${success})`, color: 'white' },
    statusIcon: { fill: 'currentColor', width: '0.875rem', height: '0.875rem' },
    resolvedIcon: { flex: 'none', width: '1.25rem', height: '1.25rem' },
    resolvedLabel: {
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        gap: '0.5rem',
        height: '2.5rem',
        borderRadius: '1.25rem',
        backgroundColor: `rgb(${success})`,
        color: 'white',
        ...typescale('label-large'),
    },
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
    resolvedAvatar: {
        backgroundColor: `rgb(${success})`,
        color: 'white',
        boxShadow: `0 0 0 0.25rem rgba(${success}, 0.3)`,
    },
    tick: {
        stroke: 'currentColor',
        strokeWidth: 1.5,
        strokeLinejoin: 'round',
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
        backgroundColor: 'rgb(var(--mdui-color-primary))',
        color: 'rgb(var(--mdui-color-on-primary))',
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
    login: [
        'M11 7 9.6 8.4l2.6 2.6H2v2h10.2l-2.6 2.6L11 17l5-5-5-5zm9 12h-8v2h8c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2h-8v2h8v14z',
    ],
    logout: [
        'M17 7l-1.41 1.41L18.17 11H8v2h10.17l-2.58 2.58L17 17l5-5zM4 5h8V3H4c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h8v-2H4V5z',
    ],
    tick: ['M9 16.17 4.83 12l-1.42 1.41L9 19 21 7l-1.41-1.41z'],
    pending: [
        'M11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2zM12 20c-4.42 0-8-3.58-8-8s3.58-8 8-8 8 3.58 8 8-3.58 8-8 8zm.5-13H11v6l5.25 3.15.75-1.23-4.5-2.67z',
    ],
    more: ['M16.59 8.59 12 13.17 7.41 8.59 6 10l6 6 6-6z'],
});

const unsupported = /[^ -~]|["<>\\]/g;

const supportedName = (name) => name.replace(unsupported, '');

const inbox = reactive({
    view: 'loading',
    signedIn: false,
    denied: false,
    messages: [],
    filter: 'all',
    next: 0,
    loading: false,
    message: null,
    resolving: false,
});

const composer = reactive({
    name: '',
    draft: '',
    sending: false,
    result: null,
    round: 0,
});

const logoutButton = () =>
    h('mdui-button', { variant: 'text', onClick: logout }, [
        slotIcon(icons.logout),
        t('Esci', 'Log out'),
    ]);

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
            resolved: msg.resolved,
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

const resolveMessage = async () => {
    const message = inbox.message;
    inbox.resolving = true;
    try {
        const res = await api(`api/messages/${message.item.id}/resolve`, {
            method: 'POST',
        });
        const notice = await res.json();
        message.conversation.push(notice);
        message.resolved = true;
        Object.assign(message.item, { resolved: true, updated: notice.date });
    } catch (reason) {
        if (reason.status == 401) {
            fail(reason);
        } else {
            mdui.snackbar({
                message: t(
                    'Non è stato possibile segnare il messaggio come risolto.',
                    'The message could not be marked as resolved.',
                ),
            });
        }
    } finally {
        inbox.resolving = false;
    }
};

const askReply = () =>
    ask({
        headline: t('Inviare la risposta?', 'Send the reply?'),
        text: t(
            `La risposta arriverà a ${inbox.message.reply.to} con il nome ${composer.name}.`,
            `The reply will be sent to ${inbox.message.reply.to} with the name ${composer.name}.`,
        ),
        action: t('Invia', 'Send'),
        icon: icons.send,
        onConfirm: sendReply,
    });

const askResolve = () =>
    ask({
        headline: t('Segnare come risolto?', 'Mark as resolved?'),
        text: t(
            "All'utente arriverà un'email che avvisa della risoluzione e chiede di valutare il supporto.",
            'The user will receive an email saying that the request is resolved and asking them to rate the support.',
        ),
        action: t('Segna come risolto', 'Mark as resolved'),
        icon: icons.check,
        onConfirm: resolveMessage,
    });

const logout = async () => {
    try {
        await api('logout', { method: 'POST' });
        Object.assign(inbox, { view: 'signedOut', signedIn: false });
    } catch (reason) {
        fail(reason);
    }
};

const submitReply = submitter(composer, askReply);

const latest = (date, conversation) =>
    new Date(
        Math.max(
            Date.parse(date),
            ...conversation.map((reply) => Date.parse(reply.date)),
        ),
    ).toISOString();

const dateFormat = { dateStyle: 'medium', timeStyle: 'short' };

const locale = () => t('it-IT', 'en-GB');

const formatDate = (val) => new Date(val).toLocaleString(locale(), dateFormat);

const replyOutcomes = () => ({
    sent: {
        icon: icons.check,
        color: primary,
        title: t('Risposta inviata', 'Reply sent'),
        text: t(
            `La risposta è partita da ${supportEmail} con il nome scelto.`,
            `The reply was sent from ${supportEmail} with the chosen name.`,
        ),
        action: t('Nuova risposta', 'New reply'),
        actionIcon: icons.edit,
    },
    failed: {
        icon: icons.error,
        color: err,
        title: t('Invio non riuscito', 'Sending failed'),
        text: t(
            'Qualcosa è andato storto, ma la tua risposta è ancora qui: riprova tra poco.',
            'Something went wrong, but your reply is still here: try again shortly.',
        ),
        action: t('Riprova', 'Try again'),
        actionIcon: icons.refresh,
    },
});

const notice = (children) =>
    h('mdui-card', { variant: 'outlined', style: styles.panel }, children);

const signIn = () =>
    notice([
        h(
            'p',
            { style: styles.formText },
            t(
                `Accedi con un account Polpo Mail di jder.it per leggere i messaggi arrivati a ${supportEmail} e rispondere.`,
                `Sign in with a jder.it Polpo Mail account to read and answer the messages sent to ${supportEmail}.`,
            ),
        ),
        inbox.denied &&
            h(
                'p',
                { style: err },
                t(
                    'Accesso non riuscito: riprova con un account di jder.it.',
                    'Sign-in failed: try again with a jder.it account.',
                ),
            ),
        h(
            'mdui-button',
            { variant: 'filled', href: '/admin/login', fullWidth: true },
            [
                slotIcon(icons.login),
                t('Accedi con Polpo Mail', 'Sign in with Polpo Mail'),
            ],
        ),
    ]);

const failure = () =>
    h('mdui-card', { variant: 'outlined', style: styles.failure }, [
        outcome({
            icon: icons.error,
            color: err,
            title: t('Caricamento non riuscito', 'Loading failed'),
            text: t(
                'Qualcosa è andato storto e non è stato possibile caricare i messaggi: riprova tra poco.',
                'Something went wrong and the messages could not be loaded: try again shortly.',
            ),
            action: t('Riprova', 'Try again'),
            actionIcon: icons.refresh,
            onClick: reloadMessages,
        }),
    ]);

const statusTag = (resolved) =>
    h(
        'span',
        {
            style: [
                styles.status,
                resolved ? styles.statusResolved : styles.openTint,
            ],
        },
        [
            svg(resolved ? icons.check : icons.pending, {
                style: styles.statusIcon,
            }),
            resolved ? t('Risolto', 'Resolved') : t('Da risolvere', 'Open'),
        ],
    );

const messageItem = (item) => {
    const { name, address, subject, seen, resolved, date, updated } = item;
    const title = name || subject || t('Senza oggetto', 'No subject');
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
                {
                    style: [
                        styles.avatar,
                        !resolved && styles.openTint,
                        !seen && styles.unreadAvatar,
                        resolved && styles.resolvedAvatar,
                    ],
                },
                resolved
                    ? [svg(icons.tick, { style: [styles.icon, styles.tick] })]
                    : String.fromCodePoint(title.codePointAt(0)).toUpperCase(),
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
                            hidden(t('Da leggere', 'Unread')),
                        ),
                ]),
                h(
                    'span',
                    { style: [styles.cardText, styles.ellipsis] },
                    address || formatDate(date),
                ),
            ]),
            h('div', { style: styles.itemMeta }, [
                h(
                    'span',
                    { style: styles.itemDate },
                    formatDate(updated || date),
                ),
                statusTag(resolved),
            ]),
        ]),
    );
};

const countLabel = (count) =>
    count == 1 ? t('messaggio', 'message') : t('messaggi', 'messages');

const inboxSummary = () => {
    const { messages, next } = inbox;
    const unread = messages.filter(({ seen }) => !seen).length;
    const total = `${messages.length}${next == null ? '' : '+'}`;
    const label = countLabel(messages.length);
    return unread
        ? `${total} ${label} · ${unread} ${t('da leggere', 'unread')}`
        : `${total} ${label}`;
};

const emptyInbox = () =>
    h('mdui-card', { variant: 'outlined' }, [
        h('div', { style: styles.empty }, [
            h('div', { style: styles.emptyBadge }, [
                svg(icons.inbox, { style: styles.emptyIcon }),
            ]),
            h(
                'h3',
                { style: styles.outcomeTitle },
                t('Nessun messaggio', 'No messages'),
            ),
            h(
                'p',
                { style: styles.emptyText },
                t(
                    'Quando qualcuno scrive dal modulo di contatto, il messaggio comparirà qui.',
                    'When someone writes through the contact form, the message will show up here.',
                ),
            ),
            h('mdui-button', { variant: 'tonal', onClick: reloadMessages }, [
                slotIcon(icons.refresh),
                t('Aggiorna', 'Refresh'),
            ]),
        ]),
    ]);

const filters = {
    all: () => true,
    open: ({ resolved }) => !resolved,
    resolved: ({ resolved }) => resolved,
};

const setFilter = ({ target }) => {
    if (target.value) {
        inbox.filter = target.value;
    } else {
        target.value = inbox.filter;
    }
};

const filterButton = (value, paths, label) =>
    h(
        'mdui-segmented-button',
        { value, ref: aria('button', 'aria-pressed', inbox.filter == value) },
        [slotIcon(paths), svg(paths, { slot: 'selected-icon' }), label],
    );

const filterBar = () =>
    h(
        'mdui-segmented-button-group',
        {
            selects: 'single',
            value: inbox.filter,
            fullWidth: true,
            onChange: setFilter,
        },
        [
            filterButton('all', icons.inbox, t('Tutti', 'All')),
            filterButton('open', icons.pending, t('Da risolvere', 'Open')),
            filterButton('resolved', icons.check, t('Risolti', 'Resolved')),
        ],
    );

const filteredItems = () => {
    const shown = inbox.messages.filter(filters[inbox.filter]);
    return shown.length
        ? shown.map(messageItem)
        : h(
              'p',
              { style: styles.toolbarText },
              t(
                  'Nessun messaggio corrisponde al filtro.',
                  'No messages match this filter.',
              ),
          );
};

const messageList = () =>
    h('div', { style: styles.section }, [
        inbox.messages.length
            ? [
                  h('div', { style: styles.toolbar }, [
                      h('p', { style: styles.toolbarText }, inboxSummary()),
                      h('mdui-button-icon', { onClick: reloadMessages }, [
                          icon(icons.refresh),
                          hidden(t('Aggiorna', 'Refresh')),
                      ]),
                  ]),
                  filterBar(),
                  filteredItems(),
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
                [slotIcon(icons.more), t('Carica altri', 'Load more')],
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
                h(
                    'p',
                    { style: styles.formText },
                    `${t('A', 'To')} ${to} · ${subject}`,
                ),
                field(composer, 'name', {
                    label: t('Nome con cui rispondere', 'Name to reply with'),
                    autocomplete: 'name',
                    maxlength: 50,
                    helper: t(
                        'Solo caratteri ASCII, senza lettere accentate.',
                        'ASCII characters only, no accented letters.',
                    ),
                    onInput: ({ target }) => {
                        composer.name = target.value = supportedName(
                            target.value,
                        );
                    },
                }),
                field(composer, 'draft', {
                    label: t('Risposta', 'Reply'),
                    rows: 5,
                }),
                h(
                    'p',
                    { style: styles.formText },
                    t(
                        `La risposta partirà da ${supportEmail} con il nome scelto.`,
                        `The reply will be sent from ${supportEmail} with the chosen name.`,
                    ),
                ),
                h(
                    'mdui-button',
                    {
                        type: 'submit',
                        variant: 'filled',
                        loading: composer.sending,
                        fullWidth: true,
                    },
                    [slotIcon(icons.send), t('Invia', 'Send')],
                ),
            ],
        ),
        composer.result &&
            outcome({
                ...replyOutcomes()[composer.result],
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
                    auto &&
                        h(
                            'span',
                            { style: styles.autoTag },
                            t('Automatica', 'Automatic'),
                        ),
                    unread &&
                        h('span', { style: styles.newTag }, t('Nuovo', 'New')),
                ]),
                content,
                h('span', { style: styles.bubbleDate }, formatDate(date)),
            ],
        ),
    );

const sizeFormat = { style: 'unit', maximumFractionDigits: 1 };

const formatSize = (bytes) =>
    bytes < 1024 ** 2
        ? (bytes / 1024).toLocaleString(locale(), {
              ...sizeFormat,
              unit: 'kilobyte',
          })
        : (bytes / 1024 ** 2).toLocaleString(locale(), {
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

const roleLabel = ({ mine, rating }) => {
    if (rating) {
        return t('Valutazione', 'Rating');
    }
    return mine ? t('Supporto', 'Support') : t('Utente', 'User');
};

const conversationItem = (reply) =>
    bubble(
        {
            ...reply,
            role: roleLabel(reply),
        },
        [
            (reply.text || !reply.attachments.length) &&
                h(
                    'p',
                    { style: styles.messageText },
                    reply.text || t('Nessun testo.', 'No text.'),
                ),
            reply.attachments.length > 0 &&
                h(
                    'div',
                    { style: styles.attachments },
                    reply.attachments.map((file) => attachment(reply.id, file)),
                ),
        ],
    );

const formFields =
    /^name:\s*(?<name>.*)\r?\nemail:\s*(?<email>.*)\r?\nmessage:\s*(?<message>[\s\S]*?)\s*\r?\n-- \r?\n[\s\S]*?Page:\s*(?<page>.*)\r?\n[\s\S]*?Sender IP:\s*(?<ip>.*)/i;

const formField = (label, value) =>
    h('div', { style: styles.formField }, [
        h('span', { style: styles.formLabel }, label),
        h(
            'span',
            { style: styles.messageText },
            value || t('Nessun testo.', 'No text.'),
        ),
    ]);

const formCard = ({ title, item }, { name, email, message, page, ip }) =>
    h('div', { style: styles.formCard }, [
        h('div', { style: styles.formHeader }, [
            svg(icons.form, { style: [styles.icon, primary] }),
            h('div', { style: styles.formHeading }, [
                h('span', { style: styles.formTitle }, title),
                h(
                    'span',
                    { style: styles.formCaption },
                    t('Modulo di contatto', 'Contact form'),
                ),
            ]),
            h('span', { style: styles.formCaption }, formatDate(item.date)),
        ]),
        h('div', { style: styles.formBody }, [
            formField(t('Nome', 'Name'), name),
            formField('Email', email),
            formField(t('Messaggio', 'Message'), message),
        ]),
        h('div', { style: styles.formFooter }, [
            h('span', `${t('Pagina', 'Page')}: ${page}`),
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
        t(
            'Questo messaggio non ha contenuto da mostrare.',
            'This message has no content to show.',
        ),
    );
};

const resolution = () =>
    inbox.message.resolved
        ? h('p', { style: styles.resolvedLabel }, [
              svg(icons.check, { style: styles.resolvedIcon }),
              t('Risolto', 'Resolved'),
          ])
        : h(
              'mdui-button',
              {
                  variant: 'tonal',
                  loading: inbox.resolving,
                  disabled: inbox.resolving || composer.sending,
                  fullWidth: true,
                  onClick: askResolve,
              },
              [
                  slotIcon(icons.check),
                  t('Segna come risolto', 'Mark as resolved'),
              ],
          );

const messageView = () => {
    const { item, reply, conversation, text } = inbox.message;
    const fields = text?.match(formFields)?.groups;
    const count = conversation.length + 1;
    return [
        h(
            'mdui-card',
            {
                variant: 'outlined',
                class: inbox.message.resolved && 'resolved-halo',
                style: [styles.panel, { '--halo': success }],
            },
            [
                h('div', { style: styles.messageHeader }, [
                    h('mdui-button-icon', { onClick: closeMessage }, [
                        icon(icons.back),
                        hidden(t('Torna ai messaggi', 'Back to messages')),
                    ]),
                    h(
                        'h3',
                        { style: styles.messageTitle },
                        item.subject || t('Senza oggetto', 'No subject'),
                    ),
                ]),
                h(
                    'p',
                    { style: styles.cardText },
                    `${count} ${countLabel(count)} · ${t('ultimo aggiornamento', 'last update')} ${formatDate(item.updated || item.date)}`,
                ),
                h('div', { style: styles.thread }, [
                    fields
                        ? formCard(inbox.message, fields)
                        : bubble(
                              {
                                  name: item.name || t('Utente', 'User'),
                                  role: t('Modulo di contatto', 'Contact form'),
                                  date: item.date,
                              },
                              messageBody(inbox.message),
                              true,
                          ),
                    ...conversation.map(conversationItem),
                ]),
                reply.to && resolution(),
                !reply.to &&
                    h(
                        'p',
                        { style: err },
                        t(
                            'Non è stato trovato un indirizzo a cui rispondere.',
                            'No address to reply to was found.',
                        ),
                    ),
            ],
        ),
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
            subtitle: t('Area riservata', 'Restricted area'),
            title: t('Messaggi di Supporto', 'Support Messages'),
            description: t(
                `Leggi i messaggi arrivati a ${supportEmail} dal modulo di contatto e rispondi direttamente da qui.`,
                `Read the messages sent to ${supportEmail} through the contact form and reply right from here.`,
            ),
        },
        content: [section(t('Posta in Arrivo', 'Inbox'), views[inbox.view]())],
    });

mount(admin, () => `${t('Area Riservata', 'Restricted Area')} - JDER`);
loadMessages();
