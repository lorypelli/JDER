<div align="center">

<img src="src/web/icon.png" alt="" width="96">

# JDER

**Java Diagrammi E/R** — editor gratuito e open source per diagrammi Entità-Relazione, schemi logici, diagrammi delle classi, dei casi d'uso, di sequenza e logici, e macchine a stati finiti di Mealy e di Moore.

[![Website](https://img.shields.io/badge/Website-jder.it-blue?style=for-the-badge)](https://jder.it/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](LICENSE.md)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.5-purple?style=for-the-badge&logo=kotlin)](https://kotlinlang.org/)
[![Compose Multiplatform](https://img.shields.io/badge/Compose-Multiplatform-orange?style=for-the-badge&logo=jetpackcompose)](https://kotlinlang.org/compose-multiplatform/)

[**Apri nel browser**](https://jder.it/app) · [**Scarica**](https://jder.it/download) · [**Guida utente (PDF)**](https://jder.it/guida.pdf) · [**Sito web**](https://jder.it/) · [**Segnala un problema**](https://github.com/LoryPelli/JDER/issues)

</div>

<table>
    <tr>
        <td width="50%" align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/er-dark.png"
                >
                <img
                    src="src/web/screenshots/er-light.png"
                    alt="Diagramma E/R: studenti, corsi e docenti di un'università"
                >
            </picture>
            <br><b>Diagramma E/R</b> ·
            <a href="src/web/examples/universita.json">esempio</a>
        </td>
        <td width="50%" align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/relational-dark.png"
                >
                <img
                    src="src/web/screenshots/relational-light.png"
                    alt="Schema logico: tabelle, chiavi primarie e chiavi esterne di un'università"
                >
            </picture>
            <br><b>Schema Logico</b> ·
            <a href="src/web/examples/universita-logico.json">esempio</a>
        </td>
    </tr>
    <tr>
        <td align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/class-dark.png"
                >
                <img
                    src="src/web/screenshots/class-light.png"
                    alt="Diagramma delle classi: e-commerce con ereditarietà, interfacce ed enumerazioni"
                >
            </picture>
            <br><b>Diagramma delle Classi</b> ·
            <a href="src/web/examples/ecommerce.json">esempio</a>
        </td>
        <td align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/usecase-dark.png"
                >
                <img
                    src="src/web/screenshots/usecase-light.png"
                    alt="Diagramma dei casi d'uso: gestione di una biblioteca"
                >
            </picture>
            <br><b>Casi d'Uso</b> ·
            <a href="src/web/examples/biblioteca.json">esempio</a>
        </td>
    </tr>
    <tr>
        <td align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/sequence-dark.png"
                >
                <img
                    src="src/web/screenshots/sequence-light.png"
                    alt="Diagramma di sequenza: prenotazione di un libro"
                >
            </picture>
            <br><b>Diagramma di Sequenza</b> ·
            <a href="src/web/examples/biblioteca-prenotazione.json">esempio</a>
        </td>
        <td align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/logic-dark.png"
                >
                <img
                    src="src/web/screenshots/logic-light.png"
                    alt="Diagramma logico: sommatore completo con i valori simulati"
                >
            </picture>
            <br><b>Diagramma Logico</b> ·
            <a href="src/web/examples/sommatore-completo.json">esempio</a>
        </td>
    </tr>
    <tr>
        <td align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/mealy-dark.png"
                >
                <img
                    src="src/web/screenshots/mealy-light.png"
                    alt="Macchina di Mealy: riconoscitore della sequenza 101"
                >
            </picture>
            <br><b>Macchina di Mealy</b> ·
            <a href="src/web/examples/riconoscitore-mealy.json">esempio</a>
        </td>
        <td align="center">
            <picture>
                <source
                    media="(prefers-color-scheme: dark)"
                    srcset="src/web/screenshots/moore-dark.png"
                >
                <img
                    src="src/web/screenshots/moore-light.png"
                    alt="Macchina di Moore: riconoscitore della sequenza 101"
                >
            </picture>
            <br><b>Macchina di Moore</b> ·
            <a href="src/web/examples/riconoscitore-moore.json">esempio</a>
        </td>
    </tr>
</table>

## Indice

- [Panoramica](#panoramica)
- [Per iniziare](#per-iniziare)
- [Tipi di diagramma](#tipi-di-diagramma)
- [Interfaccia](#interfaccia)
- [Lavagna e scorciatoie](#lavagna-e-scorciatoie)
- [Salvataggio ed esportazione](#salvataggio-ed-esportazione)
- [Versione web](#versione-web)
- [Sviluppo](#sviluppo)
- [Storia, crediti e licenza](#storia-crediti-e-licenza)

## Panoramica

JDER è una riscrittura completa in **Kotlin** e **Compose Multiplatform** del software creato da [Alessandro Ballini](https://ballini.it/Software/ProgER/) e successivamente mantenuto da [Gianvito Pio](https://gianvitopio.wordpress.com/jder/), con un'interfaccia Material 3, nuovi tipi di diagramma e diversi errori corretti.

- **Otto tipi di diagramma**, ognuno nella sua scheda
- **Desktop e browser**: un solo `JDER.jar` per Windows, macOS e Linux, oppure [jder.it/app](https://jder.it/app) senza installare nulla
- **File JSON** identici sulle due versioni ed **esportazione PNG**
- **Salvataggio automatico**, annulla e ripeti, simulazione di circuiti e macchine a stati
- **9 lingue**, tema chiaro e scuro, 20 palette di colori

## Per iniziare

### Nel browser

Apri [jder.it/app](https://jder.it/app): non servono né Java né installazioni. Serve un browser recente (Chrome o Edge 119+, Firefox 120+, Safari 18.2+).

### App desktop

1. Installa **Java 21** o una versione successiva. Sono supportati Windows (x64), macOS (Intel e Apple Silicon) e Linux (x64 e ARM).
2. Scarica `JDER.jar` dalla [pagina di download](https://jder.it/download) o dall'[ultima release](https://github.com/LoryPelli/JDER/releases/tag/JDER).
3. Aprilo con un doppio clic, oppure da terminale:

```bash
java -jar JDER.jar
```

All'avvio JDER controlla l'ultima release su GitHub e, se il `JDER.jar` pubblicato è diverso da quello in uso, propone di aggiornarlo: scarica il nuovo file, lo sostituisce a quello in uso e riavvia l'app.

### Riga di comando

| Opzione         | Descrizione                                                                   |
| --------------- | ----------------------------------------------------------------------------- |
| `--json <file>` | Apre il diagramma del file JSON, direttamente nella scheda del suo tipo       |
| `--png <file>`  | Esporta il diagramma nell'immagine PNG indicata e la aggiorna a ogni modifica |
| `-h`, `--help`  | Mostra l'elenco delle opzioni ed esce                                         |

```bash
java -jar JDER.jar --json diagramma.json --png diagramma.png
```

- Se manca, al nome del file viene aggiunta l'estensione: `--json diagramma` apre `diagramma.json`.
- Un file JSON esistente non viene salvato da solo: si salva come al solito oppure attivando **File → Salvataggio Automatico**. Con `--png` l'esportazione automatica parte invece già attiva.
- Se il file JSON non esiste ancora, o non se ne riconosce il tipo, JDER mostra la scelta del tipo di diagramma. Un file che non esiste viene creato alla prima modifica, con il salvataggio automatico già attivo.
- Un'opzione non valida viene ignorata e segnalata all'apertura. Se il file JSON esiste ma non si può aprire, JDER non usa né il file né l'immagine, così da non sovrascriverli.

### Diagrammi di esempio

La cartella [`src/web/examples/`](src/web/examples/) contiene un diagramma per ogni tipo, scaricabile anche dalla [pagina principale del sito](https://jder.it/). Le macchine di Mealy e di Moore riconoscono la stessa sequenza `101`, per confrontarle. Le anteprime dell'app e del sito sono generate da questi file.

## Tipi di diagramma

In tutti i tipi di diagramma si possono aggiungere **note di testo** sulla lavagna, modificare gli elementi dal **pannello Proprietà** e usare il **menu contestuale**.

### Entità-Relazione (E/R)

- **Entità**, anche deboli, e **relazioni** con cardinalità `1`, `(0,1)`, `(1,1)`, `N`, `(0,N)`, `(1,N)`
- **Relazioni ricorsive**: la stessa entità può partecipare due volte, con un ruolo per ciascuna
- **Attributi** normali, chiave, multivalore, derivati e composti, trascinabili attorno al loro elemento
- Conversione di una relazione N-a-N in **entità associativa**

### Schema Logico

- **Tabelle** e **colonne** con tipo facoltativo (es. `INT`, `VARCHAR(50)`)
- Chiave primaria anche composta (`PK`), colonne opzionali (`*`) e a valore unico (`UQ`)
- **Chiavi esterne** (`FK`) create con lo strumento dedicato o dalla colonna, disegnate con frecce che evitano le altre tabelle
- Le nuove colonne riprendono la chiave primaria della tabella riferita e possono far parte della chiave primaria
- Eliminando una tabella o una colonna riferita vengono rimosse anche le chiavi esterne che la usavano

### Diagramma delle Classi

- **Classi**, **interfacce**, **enumerazioni** e **classi astratte**, con stereotipi UML e documentazione
- **Attributi** e **metodi** con tipo, visibilità (`+`, `-`, `#`, `~`) e membri statici o astratti
- Sei **relazioni** UML: associazione, aggregazione, composizione, ereditarietà, realizzazione e dipendenza, con etichetta e molteplicità

### Casi d'Uso

- **Attori**, **casi d'uso** e **confini di sistema**
- Relazioni di associazione, `<<include>>`, `<<extend>>` e generalizzazione

### Diagramma di Sequenza

- **Linee di vita** per attori, oggetti e stereotipi Boundary, Control ed Entity
- **Messaggi** sincroni, asincroni, di risposta, di creazione (`«create»`) e di distruzione (`«destroy»`), anche a sé stessi, creati trascinando da una linea di vita all'altra
- **Barre di attivazione** automatiche: un messaggio sincrono o asincrono attiva il destinatario
- **Frammenti combinati** `alt`, `opt`, `loop`, `par`, `break`, `critical` e `ref`, con condizione e operandi aggiuntivi

### Diagramma Logico

- Porte `AND`, `OR`, `NOT`, `NAND`, `NOR`, `XOR` e `XNOR`, da 2 a 8 ingressi (la `NOT` ne ha uno)
- **Ingressi** 0/1 cliccabili e **uscite** a indicatore
- Fili tracciati da pin a pin e **instradati automaticamente**
- **Simulazione in tempo reale**, anche con retroazione (es. latch SR), con avviso se il circuito oscilla
- **Tabella di verità** (fino a 10 ingressi, copiabile) ed **espressioni booleane**

### Macchine di Mealy e di Moore

- In **Mealy** l'uscita sta sulle transizioni (`ingresso/uscita`), in **Moore** negli stati
- **Stato iniziale** e **stati finali** facoltativi, autoanelli, più ingressi nella stessa transizione (`0,1`)
- Frecce che si curvano da sole e si possono ridisegnare trascinandole; **Ripristina Forma** torna a quella automatica
- **Tabella di transizione** copiabile, con controlli su determinismo, transizioni e uscite mancanti e stati non raggiungibili
- **Simulazione passo per passo** di una sequenza di ingressi, con esito se ci sono stati finali

## Interfaccia

- **Material 3** con tema chiaro e scuro e **20 palette**: Rosso, Rosa, Viola, Viola Scuro, Indaco, Blu, Blu Chiaro, Ciano, Verde Acqua, Verde, Verde Chiaro, Lime, Giallo, Ambra, Arancione, Arancione Scuro, Marrone, Grigio, Grigio Blu, Bianco & Nero
- **9 lingue** (tedesco, inglese, spagnolo, francese, italiano, giapponese, portoghese, russo e cinese): al primo avvio si usa l'inglese e si cambia al volo
- **Scelta del tipo di diagramma** all'avvio con le anteprime, e **schede** per passare da uno all'altro (`•` indica modifiche non salvate)
- **Barra dei menu** File, Modifica, Vista, Strumenti, Elemento e Aiuto: su macOS è quella di sistema, altrove sta in cima alla finestra
- **Icone** su schede, menu, pulsanti e finestre, suggerimenti sugli strumenti e **cursori nel colore della palette**
- **Pannello Proprietà** laterale, o sotto la lavagna sugli schermi stretti
- **Messaggi** colorati per conferme, avvisi ed errori, che scompaiono da soli dopo 4, 8 e 12 secondi
- **Menu del Dock** (macOS) per creare un diagramma di qualsiasi tipo
- **Testo supportato**: qualsiasi carattere, compresi emoji e altri alfabeti; nel browser i font mancanti vengono scaricati da Google Fonts

## Lavagna e scorciatoie

| Azione sulla lavagna   | Mouse                                               | Touch                     |
| ---------------------- | --------------------------------------------------- | ------------------------- |
| Selezionare o creare   | Clic                                                | Tocco                     |
| Modificare             | Doppio clic                                         | Doppio tocco              |
| Menu contestuale       | Clic destro (`Ctrl` + clic su macOS)                | Tocco prolungato          |
| Spostare un elemento   | Trascinamento                                       | Trascinamento con un dito |
| Scorrere la vista      | Trascinamento su area vuota o con il tasto centrale | Due dita                  |
| Zoom (dal 25% al 300%) | Rotella, centrata sul cursore                       | Allontanare o avvicinare  |

Su macOS si usa `Cmd` al posto di `Ctrl`.

| Scorciatoia                     | Azione                                                                           |
| ------------------------------- | -------------------------------------------------------------------------------- |
| `Ctrl + N`                      | Nuovo diagramma (solo desktop)                                                   |
| `Ctrl + O`                      | Apri                                                                             |
| `Ctrl + S` / `Ctrl + Shift + S` | Salva / Salva con nome                                                           |
| `Ctrl + E`                      | Esporta come PNG                                                                 |
| `Ctrl + Z`                      | Annulla                                                                          |
| `Ctrl + Y` / `Ctrl + Shift + Z` | Ripeti                                                                           |
| `Ctrl + +` / `Ctrl + -`         | Zoom avanti / indietro                                                           |
| `Ctrl + 0`                      | Reimposta zoom                                                                   |
| `Ctrl + 1` … `Ctrl + 8`         | Diagramma E/R, Schema Logico, Classi, Casi d'Uso, Sequenza, Logico, Mealy, Moore |
| `Delete` / `Backspace`          | Elimina l'elemento selezionato                                                   |
| `Esc`                           | Deseleziona e torna allo strumento Seleziona                                     |
| `F11`                           | Schermo intero (Windows e Linux)                                                 |
| `Ctrl + Cmd + F`                | Schermo intero (macOS)                                                           |

## Salvataggio ed esportazione

- I diagrammi si salvano in **JSON**; un file aperto nella scheda sbagliata viene riconosciuto e non sovrascritto
- **Salvataggio automatico**: dopo il primo salvataggio si attiva da **File → Salvataggio Automatico**
- **Esportazione PNG** ad alta risoluzione, ritagliata sul contenuto, con i colori chiari della palette su sfondo bianco
- **Esportazione automatica** (desktop): dopo la prima esportazione l'immagine si aggiorna a ogni modifica
- Conferma prima di perdere modifiche non salvate e cronologia annulla/ripeti fino a 50 passi per ogni diagramma

## Versione web

Su [jder.it/app](https://jder.it/app) ci sono gli stessi diagrammi, strumenti e file dell'app desktop. Cambia il rapporto con i file e con il browser:

- **Apri** sceglie un file dal computer; **Salva**, **Salva con nome** ed **Esporta come PNG** lo scaricano
- Il **salvataggio automatico** conserva il diagramma nella memoria del browser, senza aggiornare il file scaricato, e lo ripristina ricaricando la pagina; creando o aprendo un diagramma la copia viene eliminata, con una conferma se contiene modifiche mai scaricate
- Esportazione automatica, controllo degli aggiornamenti e riga di comando sono solo su desktop
- Chiudendo la pagina con modifiche non salvate, il browser chiede conferma
- Tema e palette sono gli stessi del sito; anche la lingua viene ricordata
- Per un nuovo diagramma si usa il menu **File**, perché `Ctrl + N` è riservata dal browser; **Schermo Intero** compare solo se il browser lo permette
- **Telefono e tablet**: sugli schermi stretti il pannello Proprietà va sotto la lavagna, le barre scorrono di lato e i gesti sostituiscono il mouse

## Sviluppo

### Compilare dal sorgente

Servono il JDK 21 o successivo e, per il sito e la web app, [pnpm](https://pnpm.io/). `pnpm lsp` e `pnpm format` richiedono anche [Homebrew](https://brew.sh/): `brew bundle` installa le dipendenze elencate nel [Brewfile](Brewfile).

```bash
git clone https://github.com/LoryPelli/JDER
cd JDER
pnpm install
```

| Comando                  | Cosa fa                                         |
| ------------------------ | ----------------------------------------------- |
| `./gradlew run`          | Avvia l'app desktop                             |
| `./gradlew jvmJar`       | Crea `build/libs/JDER.jar`                      |
| `./gradlew minifiedJar`  | Crea `build/minified/JDER.jar` con ProGuard     |
| `./gradlew webApp`       | Compila web app e backend del sito in `build/`  |
| `pnpm dev`               | Avvia l'app desktop e il sito con la web app    |
| `pnpm exec wrangler dev` | Prova sito e web app su `http://localhost:3000` |
| `pnpm format`            | Formatta con Biome, clang-format e Spotless     |
| `pnpm lsp`               | Controlla i file Kotlin (con VS Code aperto)    |

Ogni push su `main` aggiorna la release con il nuovo `JDER.jar` e pubblica il sito.

### Struttura del progetto

```
src/
├── commonMain/kotlin/com/jder/      # Codice condiviso da desktop e web
│   ├── data/                        # JSON dei diagrammi, preferenze, codifica PNG
│   ├── domain/model/                # Modelli, stati dell'editor, annulla/ripeti, simulatori
│   ├── strings/                     # Testi dell'app, un file per lingua in langs/
│   └── ui/
│       ├── components/              # Lavagne, disegno, gesti, barre, pannelli
│       ├── dialogs/                 # Finestre di proprietà e creazione
│       ├── icons/                   # Icone Material non incluse in material-icons-core
│       ├── screens/                 # AppShell, editor comune e una schermata per diagramma
│       ├── theme/                   # Tema e palette
│       └── utils/                   # Immagini e utilità di piattaforma
├── jvmMain/kotlin/com/jder/         # Desktop
│   ├── Main.kt, CommandLine.kt      # Finestra e opzioni da riga di comando
│   ├── data/                        # File, preferenze Java, controllo aggiornamenti
│   └── ui/                          # File manager, menu di sistema, cursori, salvataggio
├── jsMain/kotlin/com/jder/          # Browser
│   ├── Main.kt                      # Avvio
│   ├── web/                         # Collegamento alle API del browser
│   └── ui/                          # Apertura, download e salvataggio automatico
└── web/                             # Sito jder.it
    ├── index.html, download.html    # Pagine pubbliche (index.md è la versione Markdown)
    ├── js/, css/                    # Script e stili
    ├── shared.json                  # Palette e cursori, usati da sito e app
    ├── app.html                     # Pagina della web app
    ├── examples/, screenshots/      # Diagrammi di esempio e anteprime
    ├── fonts/                       # Roboto con i simboli di Noto
    └── GuidaJDER.tex, guida.pdf     # Guida utente
worker/                              # Backend in Kotlin/JS: download del JAR, area riservata /admin e valutazioni
```

### Tecnologie

| Tecnologia                                                                                        | Utilizzo                         |
| ------------------------------------------------------------------------------------------------- | -------------------------------- |
| [Kotlin](https://kotlinlang.org/) e Java 21                                                       | Linguaggio e piattaforma desktop |
| [Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/)                            | Interfaccia                      |
| [Material 3](https://m3.material.io/)                                                             | Sistema di design                |
| [Kotlin/JS](https://kotlinlang.org/docs/js-overview.html) e [esbuild](https://esbuild.github.io/) | Versione web                     |
| [Skia](https://skia.org/)                                                                         | Disegno ed esportazione PNG      |
| [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization)                          | File JSON                        |
| [Gradle](https://gradle.org/)                                                                     | Build                            |
| [Cloudflare Workers](https://www.cloudflare.com/products/workers/) e [Ktor](https://ktor.io/)     | Hosting e backend del sito       |
| [mdui](https://www.mdui.org/it/) e [Vue](https://vuejs.org/)                                      | Pagine del sito                  |
| [Roboto](https://github.com/googlefonts/roboto-3-classic) e [Noto](https://notofonts.github.io/)  | Font di app e sito               |

## Storia, crediti e licenza

- **2003**: Alessandro Ballini crea Java Diagrammi E/R durante un tirocinio all'Università Roma Tre
- **2005**: esce la versione 1.3, l'ultima di Ballini
- **2009-2010**: Gianvito Pio lo estende fino alla versione 1.41, con l'esportazione PNG, più attributi e i costrutti spaziali
- **2025**: LoryPelli lo riscrive da zero in Kotlin e Compose, con nuovi tipi di diagramma e la versione web

Grazie ad **Alessandro Ballini** ([JDER originale](https://ballini.it/Software/ProgER/)) e **Gianvito Pio** ([versione successiva](https://gianvitopio.wordpress.com/jder/)).

Domande e suggerimenti: il modulo **Contatti** su [jder.it](https://jder.it/), [support@jder.it](mailto:support@jder.it) o le [issue](https://github.com/LoryPelli/JDER/issues).

Distribuito sotto licenza **MIT**: vedi [LICENSE.md](LICENSE.md). Le icone in `ui/icons/` sono tracciati di [Material Icons](https://github.com/google/material-design-icons) di Google (Apache 2.0); i font sono Roboto (Apache 2.0) e Noto (OFL).

<div align="center">

Fatto con ❤️ da [LoryPelli](https://github.com/LoryPelli) · [jder.it](https://jder.it/)

</div>
