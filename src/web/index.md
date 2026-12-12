---

title: JDER - Editor di Diagrammi ER, Schemi Logici, Use Case, Class, Sequenza, Logici e Macchine a Stati
description: Editor gratuito e open source per diagrammi Entity-Relationship, schemi logici relazionali, Use Case, Class Diagram, diagrammi di sequenza, diagrammi logici e macchine a stati finiti di Mealy e di Moore. Scritto in Kotlin e Compose Multiplatform con interfaccia Material 3, gira su Windows, macOS e Linux.
keywords: JDER, editor diagrammi ER, Entity-Relationship, schema logico, schema relazionale, chiavi esterne, Use Case diagram, Class diagram, diagramma delle classi, Sequence diagram, diagramma di sequenza, diagramma logico, porte logiche, tabella di verità, macchina a stati finiti, macchina di Mealy, macchina di Moore, tabella di transizione, modellazione database, UML, Kotlin, Compose Multiplatform, open source, gratuito, Windows, macOS, Linux, versione web, browser, WebAssembly
url: https://jder.it/
---

# JDER — Editor di Diagrammi ER, Schemi Logici, Use Case, Class, Sequenza, Logici e Macchine a Stati

**JDER** è un editor gratuito e open source per diagrammi **Entity-Relationship**, **schemi logici relazionali**, **Use Case**, **Class Diagram**, **diagrammi di sequenza**, **diagrammi logici** e **macchine a stati finiti di Mealy e di Moore**, scritto in Kotlin e Compose Multiplatform. Gira su Windows, macOS e Linux con un singolo file JAR, oppure direttamente nel browser all'indirizzo [jder.it/app/](https://jder.it/app/).

## Il Tuo Editor di Diagrammi Moderno

Nuova versione del software di [Alessandro Ballini](https://ballini.it/Software/ProgER/), poi successivamente ripresa da [Gianvito Pio](https://gianvitopio.wordpress.com/jder/), con una veste grafica più moderna e correzione di vari errori, riscritta completamente in Kotlin e Compose.

Gratuito e open source (licenza MIT) · Windows, macOS, Linux e browser. L'app desktop richiede Java 21 o superiore.

[Scarica JDER](/download) | [Apri nel Browser](/app/) | [Guida Utente PDF](/guida.pdf)

## Tipi di Diagramma

### Diagramma Entity-Relationship

Crea entità, anche deboli, relazioni, anche ricorsive, con cardinalità completa e attributi (normali, chiave, multivalore, derivati, composti); le relazioni N a N si convertono in entità associative.

### Schema Logico

Il passo successivo all'E/R nella progettazione di una base di dati: crea tabelle e colonne con chiavi primarie (anche composte), colonne opzionali e a valore unico, e chiavi esterne collegate da frecce che evitano le altre tabelle.

### Diagramma delle Classi

Crea classi, interfacce, enumerazioni e classi astratte con attributi, metodi, visibilità e relazioni UML (associazione, aggregazione, composizione, ereditarietà, realizzazione, dipendenza).

### Diagramma Use Case

Crea attori, casi d'uso, confini di sistema e relazioni (associazione, include, extend, generalizzazione).

### Diagramma di Sequenza

Crea linee di vita (attori, oggetti, boundary, control, entity) e messaggi sincroni, asincroni, di risposta, di creazione e di distruzione, con barre di attivazione automatiche e frammenti combinati (`alt`, `opt`, `loop`, `par`, `break`, `critical`, `ref`).

### Diagramma Logico

Crea circuiti con porte logiche (AND, OR, NOT, NAND, NOR, XOR, XNOR), ingressi e uscite collegati da fili instradati automaticamente, con simulazione in tempo reale, tabella di verità fino a 10 ingressi ed espressioni booleane.

### Macchina di Mealy

Crea macchine a stati finiti in cui l'uscita dipende dallo stato e dall'ingresso: stati, stato iniziale e transizioni etichettate `ingresso/uscita` (anche autoanelli), con tabella di transizione e simulazione di una sequenza di ingressi.

### Macchina di Moore

Crea macchine a stati finiti in cui l'uscita dipende solo dallo stato: ogni stato mostra nome e uscita, con controlli su determinismo e transizioni mancanti, tabella di transizione e simulazione passo per passo della sequenza di uscita.

## Caratteristiche Principali

### Interfaccia Material 3

Tema chiaro e scuro, 20 palette di colori selezionabili al volo, cursori nel colore della palette e interfaccia in italiano o in inglese.

### Salva ed Esporta

Diagrammi in formato JSON, uguali su desktop e browser, ed esportazione in PNG ad alta risoluzione ritagliata sul contenuto.

### Salvataggio Automatico

Ogni modifica si salva da sola, nel file o nel browser; sul desktop anche l'immagine PNG può restare sempre aggiornata.

### Scorciatoie e Controlli

Annulla e ripeti, zoom verso il cursore, vista trascinabile, menu contestuale e scorciatoie da tastiera: `Ctrl+Z`/`Ctrl+Y`, `Ctrl+S`, `Ctrl+O`, `Ctrl+E`, `Ctrl+±` (`Cmd` su macOS).

### Note e Annotazioni

Aggiungi note e commenti testuali liberamente sulla lavagna in tutti i tipi di diagramma.

### Telefono e Tablet

Nel browser l'interfaccia si adatta allo schermo: tocco prolungato per il menu, due dita per scorrere e ingrandire.

### Riga di Comando

Sul desktop `--json` apre un diagramma all'avvio e `--png` ne tiene aggiornata l'immagine.

### Multipiattaforma

Scritto in Kotlin con Compose Multiplatform: gira su Windows, macOS e Linux con un solo JAR, oppure direttamente nel browser senza installare nulla.

## Screenshot

![Diagramma E/R in JDER (tema chiaro): studenti, corsi e docenti di un'università](/screenshots/er-light.png)

![Diagramma E/R in JDER (tema scuro): studenti, corsi e docenti di un'università](/screenshots/er-dark.png)

[Scarica esempio](/examples/universita.json)

![Schema Logico in JDER (tema chiaro): tabelle, chiavi primarie e chiavi esterne di un'università](/screenshots/relational-light.png)

![Schema Logico in JDER (tema scuro): tabelle, chiavi primarie e chiavi esterne di un'università](/screenshots/relational-dark.png)

[Scarica esempio](/examples/universita-logico.json)

![Diagramma delle Classi in JDER (tema chiaro): e-commerce con ereditarietà, interfacce ed enumerazioni](/screenshots/class-light.png)

![Diagramma delle Classi in JDER (tema scuro): e-commerce con ereditarietà, interfacce ed enumerazioni](/screenshots/class-dark.png)

[Scarica esempio](/examples/ecommerce.json)

![Diagramma Use Case in JDER (tema chiaro): sistema di gestione di una biblioteca](/screenshots/usecase-light.png)

![Diagramma Use Case in JDER (tema scuro): sistema di gestione di una biblioteca](/screenshots/usecase-dark.png)

[Scarica esempio](/examples/biblioteca.json)

![Diagramma di Sequenza in JDER (tema chiaro): prenotazione di un libro in una biblioteca](/screenshots/sequence-light.png)

![Diagramma di Sequenza in JDER (tema scuro): prenotazione di un libro in una biblioteca](/screenshots/sequence-dark.png)

[Scarica esempio](/examples/biblioteca-prenotazione.json)

![Diagramma Logico in JDER (tema chiaro): sommatore completo con porte XOR, AND e OR e valori simulati](/screenshots/logic-light.png)

![Diagramma Logico in JDER (tema scuro): sommatore completo con porte XOR, AND e OR e valori simulati](/screenshots/logic-dark.png)

[Scarica esempio](/examples/sommatore-completo.json)

![Macchina di Mealy in JDER (tema chiaro): riconoscitore della sequenza 101 con le uscite sulle transizioni](/screenshots/mealy-light.png)

![Macchina di Mealy in JDER (tema scuro): riconoscitore della sequenza 101 con le uscite sulle transizioni](/screenshots/mealy-dark.png)

[Scarica esempio](/examples/riconoscitore-mealy.json)

![Macchina di Moore in JDER (tema chiaro): riconoscitore della sequenza 101 con le uscite negli stati](/screenshots/moore-light.png)

![Macchina di Moore in JDER (tema scuro): riconoscitore della sequenza 101 con le uscite negli stati](/screenshots/moore-dark.png)

[Scarica esempio](/examples/riconoscitore-moore.json)

## Storia

- **2003** · Alessandro Ballini crea Java Diagrammi E/R durante un tirocinio all'Università Roma Tre
- **2005** · Esce la versione 1.3, l'ultima di Ballini
- **2009-2010** · Gianvito Pio lo estende fino alla versione 1.41, con l'esportazione PNG, più attributi e i costrutti spaziali
- **2025** · LoryPelli lo riscrive da zero in Kotlin e Compose, con nuovi tipi di diagramma e la versione web

## Tecnologie

- Kotlin
- Compose Multiplatform
- Material 3
- Java
- WebAssembly

---

## Contatti

Domande, suggerimenti o errori: il modulo nella [pagina principale](https://jder.it/) oppure [support@jder.it](mailto:support@jder.it).

---

© 2025-2026 LoryPelli — [GitHub Repository](https://github.com/LoryPelli/JDER)
