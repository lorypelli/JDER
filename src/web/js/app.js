const isMacPlatform = () => navigator.platform.startsWith('Mac');

const browserLanguage = () => navigator.language;

const localStorageItem = (key) => localStorage.getItem(key);

const setLocalStorageItem = (key, value) => localStorage.setItem(key, value);

const removeLocalStorageItem = (key) => localStorage.removeItem(key);

const focusApp = () => {
    document
        .querySelector('#app > div > div')
        ?.shadowRoot?.querySelector('canvas')
        ?.focus();
};

const loading = document.querySelector('.loading');
const loadingListeners = new AbortController();

const showLoadingError = () =>
    loading.replaceChildren(
        'Impossibile avviare JDER: ricarica la pagina o usa un browser aggiornato.',
    );

['error', 'unhandledrejection'].map((type) =>
    addEventListener(type, showLoadingError, {
        capture: true,
        signal: loadingListeners.signal,
    }),
);

const hideLoading = () => {
    loadingListeners.abort();
    loading.remove();
};

const syncCursor = () => applyCursor(readSaved());

const writeClipboard = async (text, onFailed) => {
    try {
        await navigator.clipboard.writeText(text);
    } catch {
        onFailed();
    }
};

const warnBeforeUnload = (hasUnsavedChanges) => {
    addEventListener(
        'beforeunload',
        (e) => hasUnsavedChanges() && e.preventDefault(),
    );
};

const onPageHidden = (cb) => {
    document.addEventListener(
        'visibilitychange',
        () => document.hidden && cb(),
    );
};

const isFullscreenSupported = () => document.fullscreenEnabled == true;

const isDocumentFullscreen = () => document.fullscreenElement != null;

const toggleDocumentFullscreen = () => {
    const req = isDocumentFullscreen()
        ? document.exitFullscreen()
        : document.documentElement.requestFullscreen();
    req.catch(() => null);
};

const onFullscreenChange = (cb) => {
    document.addEventListener('fullscreenchange', cb);
};

const pickTextFile = (accept, onPicked, onFailed) => {
    const input = document.createElement('input');
    input.type = 'file';
    input.accept = accept;
    input.addEventListener('change', () => {
        const [file] = input.files;
        file?.text().then(
            (text) => onPicked(file.name, text),
            (err) => onFailed(String(err)),
        );
    });
    input.click();
};

const downloadBlob = (name, type, bytes) => {
    const url = URL.createObjectURL(new Blob([bytes], { type }));
    const link = document.createElement('a');
    link.href = url;
    link.download = name;
    link.click();
    setTimeout(() => URL.revokeObjectURL(url), 60_000);
};
