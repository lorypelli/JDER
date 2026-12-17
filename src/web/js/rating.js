Object.assign(styles, {
    stars: { display: 'flex', justifyContent: 'center' },
    commentField: column('0.25rem'),
    counter: { ...muted, ...typescale('label-medium'), alignSelf: 'flex-end' },
});

const starScale = [1, 2, 3, 4, 5];
const commentLimit = 5000;

const query = new URLSearchParams(location.search);
const token = query.get('token');

const rating = reactive({
    stars: starScale.find((stars) => String(stars) == query.get('stars')) || 0,
    comment: '',
    sending: false,
    result: token ? null : 'expired',
});

const results = { 204: 'sent', 403: 'expired', 409: 'repeated' };

const sendRating = async () => {
    const { stars, comment } = rating;
    rating.sending = true;
    try {
        const res = await fetch('/rating/send', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ token, stars, comment }),
        });
        rating.result = results[res.status] || 'failed';
    } catch {
        rating.result = 'failed';
    } finally {
        rating.sending = false;
    }
};

const askRating = () =>
    ask({
        headline: t('Inviare la valutazione?', 'Send the rating?'),
        text: t(
            `Stai per inviare un voto di ${rating.stars}/${starScale.length}: dopo l'invio non potrai cambiarlo.`,
            `You are about to send a ${rating.stars}/${starScale.length} rating: you cannot change it afterwards.`,
        ),
        action: t('Invia', 'Send'),
        icon: icons.send,
        onConfirm: sendRating,
    });

const submitRating = submitter(rating, askRating);

const goHome = () => location.assign('/');

const retryRating = () => {
    rating.result = null;
};

const closing = (paths, color, title, text) => ({
    icon: paths,
    color,
    title,
    text,
    action: t('Torna alla home', 'Back to home'),
    actionIcon: icons.back,
    onClick: goHome,
});

const done = (title, text) => closing(icons.check, primary, title, text);

const problem = (title, text) => closing(icons.error, err, title, text);

const ratingOutcomes = () => ({
    sent: done(
        t('Grazie!', 'Thank you!'),
        t(
            'La tua valutazione è arrivata al supporto.',
            'Your rating has reached the support team.',
        ),
    ),
    repeated: done(
        t('Già valutato', 'Already rated'),
        t(
            'Abbiamo già ricevuto la tua valutazione per questa richiesta.',
            'We have already received your rating for this request.',
        ),
    ),
    expired: problem(
        t('Link non valido', 'Invalid link'),
        t(
            "Il link è scaduto o incompleto: apri di nuovo quello che hai ricevuto via email oppure rispondi all'email.",
            'The link has expired or is incomplete: open the one you received by email again, or reply to that email.',
        ),
    ),
    failed: {
        ...problem(
            t('Invio non riuscito', 'Sending failed'),
            t(
                'Qualcosa è andato storto, ma la tua valutazione è ancora qui: riprova tra poco.',
                'Something went wrong, but your rating is still here: try again shortly.',
            ),
        ),
        action: t('Riprova', 'Try again'),
        actionIcon: icons.refresh,
        onClick: retryRating,
    },
});

const starButton = (stars) =>
    h(
        'mdui-button-icon',
        {
            class: ['star', stars <= rating.stars && 'chosen'],
            'aria-pressed': String(stars == rating.stars),
            onClick: () => {
                rating.stars = stars;
            },
        },
        ['★', hidden(`${stars}/${starScale.length}`)],
    );

const ratingForm = () =>
    h('mdui-card', { variant: 'outlined', style: styles.form }, [
        h(
            'form',
            {
                style: [styles.formFields, rating.result && styles.invisible],
                inert: !!rating.result,
                onSubmit: submitRating,
            },
            [
                h(
                    'div',
                    { dir: 'rtl', style: styles.stars },
                    starScale.toReversed().map(starButton),
                ),
                h('div', { style: styles.commentField }, [
                    field(rating, 'comment', {
                        label: t(
                            'Commento (facoltativo)',
                            'Comment (optional)',
                        ),
                        rows: 4,
                        maxlength: commentLimit,
                        required: false,
                    }),
                    h(
                        'span',
                        { style: styles.counter },
                        commentLimit - rating.comment.length,
                    ),
                ]),
                h(
                    'mdui-button',
                    {
                        type: 'submit',
                        variant: 'filled',
                        loading: rating.sending,
                        disabled: !rating.stars,
                        fullWidth: true,
                    },
                    [slotIcon(icons.send), t('Conferma', 'Confirm')],
                ),
            ],
        ),
        rating.result && outcome(ratingOutcomes()[rating.result]),
    ]);

const ratingPage = () =>
    page({
        links: links(),
        hero: {
            subtitle: t('Assistenza JDER', 'JDER support'),
            title: t("Com'è andata?", 'How did we do?'),
            description: t(
                'Scegli da 1 a 5 stelle e, se vuoi, lascia un commento.',
                'Choose from 1 to 5 stars and, if you like, leave a comment.',
            ),
        },
        content: [section(t('Valutazione', 'Rating'), ratingForm())],
    });

mount(ratingPage, () => `${t('Valutazione', 'Rating')} - JDER`);
