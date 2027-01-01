export const en = {
    languageName: 'English',
    locale: 'en-GB',
    language: 'Language',
    colorPalette: 'Color Palette',
    lightTheme: 'Light Theme',
    darkTheme: 'Dark Theme',
    download: 'Download',
    webVersion: 'Web Version',
    guide: 'Guide',
    logo: 'JDER logo',
    cancel: 'Cancel',
    backHome: 'Back to home',
    sendMessageTitle: 'Send the message?',
    sendMessageText: (email) =>
        `The reply will be sent to ${email}: check that the address is correct.`,
    send: 'Send',
    messageSent: 'Message sent',
    thanks: 'Thanks for writing to me!',
    newMessage: 'New message',
    sendFailed: 'Sending failed',
    messageKept:
        'Something went wrong, but your message is still here: try again shortly.',
    retry: 'Try again',
    formProvider: 'Form provided by Polpo Mail',
    contactPrompt:
        'Do you have a question or a suggestion, or did you find a bug? Write to me.',
    name: 'Name',
    message: 'Message',
    ipNotice:
        'By sending the message, the site owner will also receive your IP address.',
    erTitle: 'E/R Diagram',
    erText: 'Entities, including weak ones, relationships (recursive ones too) with full cardinality, attributes (key, multivalued, derived, composite) and associative entities',
    relationalTitle: 'Relational Schema',
    relationalText:
        'The step after E/R: tables and columns with primary and foreign keys, linked by arrows that route around the other tables',
    classTitle: 'Class Diagram',
    classText:
        'Classes, interfaces, enums and abstract classes with attributes, methods, visibility and 6 types of UML relationship',
    useCaseTitle: 'Use Case Diagram',
    useCaseText:
        'Actors, use cases, system boundaries and include/extend/generalization relationships with proper UML arrows',
    sequenceTitle: 'Sequence Diagram',
    sequenceText:
        'Lifelines, synchronous, asynchronous, reply, create and destroy messages, automatic activation bars and combined fragments such as alt, opt and loop',
    logicTitle: 'Logic Diagram',
    logicText:
        'AND, OR, NOT, NAND, NOR, XOR and XNOR gates with self-routing wires, live simulation, truth table and Boolean expressions',
    mealyTitle: 'Mealy Machine',
    mealyText:
        'States and input/output transitions, initial state and self-loops, with a transition table and the simulation of an input sequence',
    mooreTitle: 'Moore Machine',
    mooreText:
        'States with a name and an output, checks on determinism and missing transitions, and step-by-step simulation of the output sequence',
    materialTitle: 'Material 3 Interface',
    materialText:
        'Light and dark theme, 20 color palettes you can switch on the fly, cursors in the palette color and an interface in 9 languages',
    saveTitle: 'Save and Export',
    saveText:
        'Diagrams in JSON format, identical on desktop and browser, and high-resolution PNG export cropped to the content',
    shortcutsTitle: 'Shortcuts and Controls',
    shortcutsText:
        'Undo and redo, zoom towards the cursor, draggable view, context menu and keyboard shortcuts',
    notesTitle: 'Notes and Annotations',
    notesText:
        'Add notes and text comments anywhere on the canvas, in every diagram type',
    autoSaveTitle: 'Auto-Save',
    autoSaveText:
        'Every change saves itself, to the file or in the browser; on desktop the PNG image can also stay up to date',
    mobileTitle: 'Phone and Tablet',
    mobileText:
        'In the browser the interface adapts to the screen: long press for the menu, two fingers to pan and zoom',
    cliTitle: 'Command Line',
    cliText:
        'On desktop, --json opens a diagram at startup and --png keeps its image up to date',
    platformTitle: 'Cross-Platform',
    platformText:
        'Written in Kotlin with Compose Multiplatform: it runs on Windows, macOS and Linux from a single JAR, or right in the browser with nothing to install',
    erAlt: 'students, courses and teachers of a university',
    relationalAlt: 'tables, primary keys and foreign keys of a university',
    classAlt: 'e-commerce with inheritance, interfaces and enums',
    useCaseAlt: 'a library management system',
    sequenceAlt: 'reserving a book in a library',
    logicAlt: 'a full adder with XOR, AND and OR gates and simulated values',
    mealyAlt: 'a 101 sequence detector with outputs on the transitions',
    mooreAlt: 'a 101 sequence detector with outputs in the states',
    history2003:
        'Alessandro Ballini creates Java Diagrammi E/R during an internship at Roma Tre University',
    history2005: "Version 1.3 is released, Ballini's last one",
    history2009:
        'Gianvito Pio extends it up to version 1.41, adding PNG export, more attributes and spatial constructs',
    history2025:
        'LoryPelli rewrites it from scratch in Kotlin and Compose, with new diagram types and the web version',
    freeNotice:
        'Free and open source (MIT license) · Windows, macOS, Linux and browser. The desktop app requires Java 21 or later.',
    downloadJder: 'Download JDER',
    openInBrowser: 'Open in Browser',
    userGuide: 'User Guide',
    lightThemeAlt: 'light theme',
    darkThemeAlt: 'dark theme',
    downloadExample: 'Download example',
    headline:
        'Editor for ER Diagrams, Relational Schemas, Use Case, Class, Sequence, Logic and State Machine Diagrams',
    heroTitle: 'Your Modern Diagram Editor',
    byBefore: 'A new version of the software by ',
    byMiddle: ', later picked up by ',
    byAfter:
        ', with a more modern look and several bugs fixed, completely rewritten in Kotlin and Compose',
    features: 'Main Features',
    history: 'History',
    technologies: 'Technologies',
    contact: 'Contact',
    downloadSubtitle: 'Download JDER, the guide and the resources',
    downloadTitle: 'Download Everything You Need',
    downloadDescription:
        "Here you'll find the links to download the application, the user guide and the official JDER resources.",
    resources: 'Available Resources',
    application: 'JDER Application',
    applicationText:
        'Download the JDER Java executable for Windows, macOS and Linux: it tells you when a new version is out. It requires Java 21 or later and starts with a double click or with ',
    webText:
        'Use JDER in the browser, even on a phone or tablet, without installing Java: diagrams open and download as files, with auto-save in the browser.',
    openWeb: 'Open in browser',
    guideText:
        'The complete PDF guide (in Italian): every diagram type, shortcuts, saving and troubleshooting.',
    openGuide: 'Open the guide',
    sourceCode: 'Source Code',
    sourceText:
        'Visit the GitHub repository to get the source code, contribute or build JDER yourself.',
    openRepository: 'Go to the repository',
    ratingTitle: 'Send the rating?',
    ratingWarning: (stars, total) =>
        `You are about to send a ${stars}/${total} rating: you cannot change it afterwards.`,
    thankYou: 'Thank you!',
    ratingReceived: 'Your rating has reached the support team.',
    alreadyRated: 'Already rated',
    alreadyRatedText: 'We have already received your rating for this request.',
    expiredLink: 'Expired link',
    expiredLinkText:
        'Rating links last 3 days: if you still need help, reply to the email you received.',
    invalidLink: 'Invalid link',
    invalidLinkText:
        'This link is wrong or incomplete: open the one you received by email again, or reply to that email.',
    ratingKept:
        'Something went wrong, but your rating is still here: try again shortly.',
    comment: 'Comment (optional)',
    confirm: 'Confirm',
    supportSubtitle: 'JDER support',
    howDidWeDo: 'How did we do?',
    ratingHint: 'Choose from 1 to 5 stars and, if you like, leave a comment.',
    rating: 'Rating',
    logOut: 'Log out',
    resolveFailed: 'The message could not be marked as resolved.',
    replyTitle: 'Send the reply?',
    replyWarning: (to, name) =>
        `The reply will be sent to ${to} with the name ${name}.`,
    resolveTitle: 'Mark as resolved?',
    resolveText:
        'The user will receive an email saying that the request is resolved and asking them to rate the support.',
    markResolved: 'Mark as resolved',
    replySent: 'Reply sent',
    replySentText: (email) =>
        `The reply was sent from ${email} with the chosen name.`,
    newReply: 'New reply',
    replyKept:
        'Something went wrong, but your reply is still here: try again shortly.',
    signInText: (email) =>
        `Sign in with a jder.it Polpo Mail account to read and answer the messages sent to ${email}.`,
    signInFailed: 'Sign-in failed: try again with a jder.it account.',
    signIn: 'Sign in with Polpo Mail',
    loadFailed: 'Loading failed',
    loadFailedText:
        'Something went wrong and the messages could not be loaded: try again shortly.',
    resolved: 'Resolved',
    unresolved: 'Open',
    noSubject: 'No subject',
    unread: 'Unread',
    unreadCount: 'unread',
    noMessages: 'No messages',
    noMessagesText:
        'When someone writes through the contact form, the message will show up here.',
    refresh: 'Refresh',
    all: 'All',
    resolvedFilter: 'Resolved',
    noMatches: 'No messages match this filter.',
    loadMore: 'Load more',
    to: 'To',
    replyName: 'Name to reply with',
    asciiOnly: 'ASCII characters only, no accented letters.',
    reply: 'Reply',
    replyFrom: (email) =>
        `The reply will be sent from ${email} with the chosen name.`,
    automatic: 'Automatic',
    newTag: 'New',
    support: 'Support',
    user: 'User',
    noText: 'No text.',
    contactForm: 'Contact form',
    page: 'Page',
    noContent: 'This message has no content to show.',
    backToMessages: 'Back to messages',
    lastUpdate: 'last update',
    noAddress: 'No address to reply to was found.',
    restrictedSubtitle: 'Restricted area',
    supportMessages: 'Support Messages',
    adminDescription: (email) =>
        `Read the messages sent to ${email} through the contact form and reply right from here.`,
    inbox: 'Inbox',
    restrictedTitle: 'Restricted Area',
    messageLabel: (count) => (count == 1 ? 'message' : 'messages'),
    screenshotAlt: (title, theme, alt) => `${title} in JDER (${theme}): ${alt}`,
};
