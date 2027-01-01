Object.assign(styles, {
    stars: { display: 'flex', justifyContent: 'center' },
    commentField: column('0.25rem'),
    counter: { ...muted, ...typescale('label-medium'), alignSelf: 'flex-end' },
});

const starScale = [1, 2, 3, 4, 5];
const commentLimit = 5000;

const token = new URLSearchParams(location.search).get('token');

const rating = reactive({
    stars: 0,
    comment: '',
    sending: false,
    result: token ? null : 'invalid',
});

const problems = { 403: 'expired', 404: 'invalid', 409: 'repeated' };
const results = { 204: 'sent', ...problems };

const checkRating = async () => {
    if (token) {
        const query = new URLSearchParams({ token });
        const res = await fetch(`/rating/send?${query}`).catch(() => null);
        rating.result = problems[res?.status] || rating.result;
    }
};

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
        headline: t().ratingTitle,
        text: t().ratingWarning(rating.stars, starScale.length),
        action: t().send,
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
    action: t().backHome,
    actionIcon: icons.back,
    onClick: goHome,
});

const done = (title, text) => closing(icons.check, primary, title, text);

const problem = (title, text) => closing(icons.error, err, title, text);

const ratingOutcomes = () => ({
    sent: done(t().thankYou, t().ratingReceived),
    repeated: done(t().alreadyRated, t().alreadyRatedText),
    expired: problem(t().expiredLink, t().expiredLinkText),
    invalid: problem(t().invalidLink, t().invalidLinkText),
    failed: {
        ...problem(t().sendFailed, t().ratingKept),
        action: t().retry,
        actionIcon: icons.refresh,
        onClick: retryRating,
    },
});

const starButton = (stars) =>
    h(
        'mdui-button-icon',
        {
            class: ['star', stars <= rating.stars && 'chosen'],
            ref: aria('button', 'aria-pressed', stars == rating.stars),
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
                        label: t().comment,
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
                    [slotIcon(icons.send), t().confirm],
                ),
            ],
        ),
        rating.result && outcome(ratingOutcomes()[rating.result]),
    ]);

const ratingPage = () =>
    page({
        links: links(),
        hero: {
            subtitle: t().supportSubtitle,
            title: t().howDidWeDo,
            description: t().ratingHint,
        },
        content: [section(t().rating, ratingForm())],
    });

checkRating().then(() => mount(ratingPage, () => `${t().rating} - JDER`));
