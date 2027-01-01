package com.jder.strings.langs

import com.jder.strings.AppTexts
import com.jder.strings.ClassTexts
import com.jder.strings.CommandLineTexts
import com.jder.strings.CommonTexts
import com.jder.strings.DiagramTypeTexts
import com.jder.strings.ERTexts
import com.jder.strings.FileTexts
import com.jder.strings.LogicTexts
import com.jder.strings.MenuTexts
import com.jder.strings.RelationalTexts
import com.jder.strings.SequenceTexts
import com.jder.strings.StateMachineTexts
import com.jder.strings.Translation
import com.jder.strings.UseCaseTexts

object Italian : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "Impossibile caricare il font dei simboli"
            override val READ_ONLY_FILE = "il file è di sola lettura"
            override val IMAGE_ENCODING_FAILED = "Impossibile codificare l'immagine"
            override val UPDATE_AVAILABLE = "Aggiornamento disponibile"
            override val UPDATE_AVAILABLE_MESSAGE =
                "È disponibile una nuova versione di JDER. Aggiornando, JDER si chiude e si riapre."
            override val UPDATE = "Aggiorna"
            override val UPDATE_FAILED = "Aggiornamento non riuscito"
            override val CORRUPTED_DOWNLOAD = "il file scaricato è danneggiato"
            override val LATER = "Più tardi"
            override val ABOUT_TEXT =
                "Editor di diagrammi Entità-Relazione, schemi logici, diagrammi delle " +
                    "Classi, dei Casi d'Uso, di Sequenza, Logici e macchine a stati finiti " +
                    "di Mealy e di Moore.\n\n" +
                    "Riscrittura completa in Kotlin e Compose del software originale creato da " +
                    "Alessandro Ballini e successivamente mantenuto da Gianvito Pio.\n\n" +
                    "Licenza MIT"

            override fun gitHubStatus(code: Int) = "GitHub ha risposto con il codice $code"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "Classe"
            override val INTERFACE = "Interfaccia"
            override val ENUM = "Enum"
            override val ENUMERATION = "Enumerazione"
            override val ABSTRACT_CLASS = "Classe astratta"
            override val NEW_CLASS = "NuovaClasse"
            override val NEW_INTERFACE = "NuovaInterfaccia"
            override val NEW_ENUM = "NuovoEnum"
            override val CREATE_CLASS = "Crea Classe"
            override val CREATE_INTERFACE = "Crea Interfaccia"
            override val CREATE_ENUM = "Crea Enum"
            override val CREATE_CLASS_RELATION =
                "Crea Relazione (clicca la classe sorgente e poi la destinazione)"
            override val CLASS_ACTIONS = "Azioni Classe"
            override val CLASS_PROPERTIES = "Proprietà Classe"
            override val CLASS_UPDATED = "Classe modificata"
            override val CLASS_DELETED = "Classe eliminata"
            override val CLASS_ABSTRACT = "Astratta"
            override val METHOD_ABSTRACT = "Astratto"
            override val STATIC = "Statico"
            override val VISIBILITY = "Visibilità"
            override val PUBLIC = "Pubblico"
            override val PRIVATE = "Privato"
            override val PROTECTED = "Protetto"
            override val METHODS = "Metodi"
            override val EDIT_METHOD = "Modifica Metodo"
            override val METHOD_ADDED = "Metodo aggiunto"
            override val EDIT_MEMBER = "Modifica membro"
            override val DELETE_MEMBER = "Elimina membro"
            override val MEMBER_UPDATED = "Membro modificato"
            override val MEMBER_DELETED = "Membro eliminato"
            override val SOURCE_MULTIPLICITY = "Molteplicità sorgente"
            override val TARGET_MULTIPLICITY = "Molteplicità destinazione"
            override val SOURCE_MULTIPLICITY_SHORT = "Moltep. sorgente"
            override val TARGET_MULTIPLICITY_SHORT = "Moltep. destinazione"
            override val AGGREGATION = "Aggregazione"
            override val COMPOSITION = "Composizione"
            override val INHERITANCE = "Ereditarietà"
            override val REALIZATION = "Realizzazione"
            override val DEPENDENCY = "Dipendenza"
            override val CLASS_EMPTY_HINT =
                "Scegli Classe, Interfaccia, Enum o Nota dalla barra degli strumenti e clicca " +
                    "sulla lavagna"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                Uso: java -jar JDER.jar [--json <file.json>] [--png <file.png>]

                Opzioni:
                  --json <file>  apre il diagramma salvato nel file JSON, nella scheda del suo tipo
                                 (se il file non esiste o il tipo non si riconosce, il tipo si sceglie
                                 all'avvio; un file nuovo viene salvato alla prima modifica)
                  --png <file>   salva il diagramma come immagine PNG e la aggiorna automaticamente a
                                 ogni modifica
                  -h, --help     mostra questo messaggio ed esce

                Se manca, al nome del file viene aggiunta l'estensione .json o .png.

                Esempio:
                  java -jar JDER.jar --json diagramma.json --png diagramma.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "il file JSON non si può aprire"

            override fun unexpectedArgument(argument: String) = "Argomento non previsto: $argument"

            override fun unknownOption(option: String) = "Opzione sconosciuta: $option"

            override fun missingFileAfter(option: String) = "Manca il file dopo $option"

            override fun repeatedOption(option: String) =
                "Opzione $option ripetuta: viene usato il primo file"

            override fun isFolder(path: String) = "$path è una cartella"

            override fun missingFolder(path: String) = "la cartella $path non esiste"

            override fun optionIgnored(option: String, reason: String) =
                "Opzione $option ignorata: $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "Aggiungi"
            override val CANCEL = "Annulla"
            override val CLOSE = "Chiudi"
            override val CONFIRM = "Conferma"
            override val COPY = "Copia"
            override val COPY_FAILED = "Impossibile copiare negli appunti"
            override val DELETE = "Elimina"
            override val EDIT_PROPERTIES = "Modifica Proprietà"
            override val EDIT_TEXT = "Modifica Testo"
            override val NAME = "Nome"
            override val NOTE = "Nota"
            override val OK = "OK"
            override val SAVE = "Salva"
            override val YES = "Sì"
            override val NO = "No"
            override val ADD_ATTRIBUTE = "Aggiungi Attributo"
            override val ADD_COLUMN = "Aggiungi Colonna"
            override val ADD_METHOD = "Aggiungi Metodo"
            override val CREATE_NOTE = "Crea Nota"
            override val RELATION = "Relazione"
            override val TYPE = "Tipo"
            override val FROM = "Da"
            override val TO = "A"
            override val LABEL = "Etichetta"
            override val DOCUMENTATION = "Documentazione"
            override val WIDTH = "Larghezza"
            override val HEIGHT = "Altezza"
            override val SIZE = "Dimensioni"
            override val PROPERTIES = "Proprietà"
            override val CLOSE_PROPERTIES_PANEL = "Chiudi pannello proprietà"
            override val REVERSE_DIRECTION = "Inverti Direzione"
            override val NEW_NOTE = "Nuova Nota"
            override val NOTE_ACTIONS = "Azioni Nota"
            override val NOTE_PROPERTIES = "Proprietà Nota"
            override val NOTE_TEXT = "Testo"
            override val NOTE_UPDATED = "Nota modificata"
            override val NOTE_DELETED = "Nota eliminata"
            override val RELATION_ACTIONS = "Azioni Relazione"
            override val RELATION_TYPE = "Tipo di Relazione"
            override val EDIT_RELATION = "Modifica Relazione"
            override val RELATION_CREATED = "Relazione creata"
            override val RELATION_UPDATED = "Relazione modificata"
            override val RELATION_DELETED = "Relazione eliminata"
            override val ASSOCIATION = "Associazione"
            override val PRIMARY_KEY = "Chiave Primaria"
            override val ATTRIBUTES = "Attributi"
            override val EDIT_ATTRIBUTE = "Modifica Attributo"
            override val DELETE_ATTRIBUTE = "Elimina attributo"
            override val ATTRIBUTE_ADDED = "Attributo aggiunto"
            override val ATTRIBUTE_UPDATED = "Attributo modificato"
            override val ATTRIBUTE_DELETED = "Attributo eliminato"

            override fun yesNo(value: Boolean) = if (value) "sì" else "no"

            override fun example(value: String) = "es. $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "Diagramma E/R"
            override val RELATIONAL_SCHEMA = "Schema Logico"
            override val CLASS_DIAGRAM = "Diagramma Classi"
            override val USE_CASE_DIAGRAM = "Casi d'Uso"
            override val SEQUENCE_DIAGRAM = "Diagramma Sequenza"
            override val LOGIC_DIAGRAM = "Diagramma Logico"
            override val MEALY_MACHINE = "Macchina di Mealy"
            override val MOORE_MACHINE = "Macchina di Moore"
            override val AN_ER_DIAGRAM = "un diagramma E/R"
            override val A_RELATIONAL_SCHEMA = "uno schema logico"
            override val A_CLASS_DIAGRAM = "un diagramma delle classi"
            override val A_USE_CASE_DIAGRAM = "un diagramma dei casi d'uso"
            override val A_SEQUENCE_DIAGRAM = "un diagramma di sequenza"
            override val A_LOGIC_DIAGRAM = "un diagramma logico"
            override val A_MEALY_MACHINE = "una macchina di Mealy"
            override val A_MOORE_MACHINE = "una macchina di Moore"
            override val NEW_ER_DIAGRAM = "Nuovo Diagramma E/R"
            override val NEW_ER_DIAGRAM_NAME = "Nuovo Diagramma E-R"
            override val NEW_RELATIONAL_SCHEMA = "Nuovo Schema Logico"
            override val NEW_CLASS_DIAGRAM = "Nuovo Diagramma delle Classi"
            override val NEW_USE_CASE_DIAGRAM = "Nuovo Diagramma dei Casi d'Uso"
            override val NEW_SEQUENCE_DIAGRAM = "Nuovo Diagramma di Sequenza"
            override val NEW_LOGIC_DIAGRAM = "Nuovo Diagramma Logico"
            override val NEW_MEALY_MACHINE = "Nuova Macchina di Mealy"
            override val NEW_MOORE_MACHINE = "Nuova Macchina di Moore"
            override val CHOOSE_DIAGRAM_TYPE = "Scegli il tipo di diagramma"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "il file contiene $found: aprilo dalla scheda \"$foundTab\" " +
                    "invece che da \"$expectedTab\""
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "Entità"
            override val NEW_ENTITY = "Nuova Entità"
            override val NEW_RELATIONSHIP = "Nuova Relazione"
            override val CREATE_ENTITY = "Crea Entità"
            override val CREATE_RELATIONSHIP = "Crea Relazione"
            override val ENTITY_ACTIONS = "Azioni Entità"
            override val ENTITY_PROPERTIES = "Proprietà Entità"
            override val RELATIONSHIP_PROPERTIES = "Proprietà Relazione"
            override val ENTITY_UPDATED = "Entità modificata"
            override val ENTITY_DELETED = "Entità eliminata"
            override val UNKNOWN_ENTITY = "Entità sconosciuta"
            override val WEAK_ENTITY = "Entità Debole"
            override val WEAK = "Debole"
            override val STRONG = "Forte"
            override val CONNECTIONS = "Connessioni"
            override val CARDINALITY = "Cardinalità"
            override val ROLE = "Ruolo"
            override val OPTIONAL_ROLE = "Ruolo (facoltativo)"
            override val ADD_CONNECTION = "Aggiungi Connessione"
            override val CREATE_CONNECTION = "Crea Connessione"
            override val EDIT_CONNECTION = "Modifica Connessione"
            override val DELETE_CONNECTION = "Elimina connessione"
            override val CONNECTION_CREATED = "Connessione creata"
            override val CONNECTION_UPDATED = "Connessione modificata"
            override val CONNECTION_DELETED = "Connessione eliminata"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "Converti in Entità Associativa"
            override val RELATIONSHIP_CONVERTED = "Relazione convertita in entità associativa"
            override val NO_ENTITIES_YET =
                "Il diagramma non ha ancora entità: creane una prima di aggiungere connessioni."
            override val ALL_ENTITIES_CONNECTED =
                "Tutte le entità sono già connesse due volte a questa relazione."
            override val NO_ENTITY_AVAILABLE = "Nessuna entità disponibile."
            override val KEY_ATTRIBUTES_HINT =
                "Gli attributi di tipo Chiave sono sempre chiavi primarie"
            override val MULTIPLICITY_EXAMPLE = "Molteplicità (es: 1..N, 0..N)"
            override val COMPONENTS = "Componenti"
            override val ADD_COMPONENT = "Aggiungi Componente"
            override val REMOVE_COMPONENT = "Rimuovi componente"
            override val COMPONENT_NAME = "Nome componente"
            override val NO_COMPONENTS =
                "Nessun componente. Aggiungi componenti per l'attributo composto."
            override val NORMAL = "Normale"
            override val KEY = "Chiave"
            override val MULTIVALUED = "Multivalore"
            override val DERIVED = "Derivato"
            override val COMPOSITE = "Composto"
            override val ER_EMPTY_HINT =
                "Scegli Entità, Relazione o Nota dalla barra degli strumenti e clicca sulla " +
                    "lavagna.\nPer collegare una relazione alle entità, selezionala e usa " +
                    "Aggiungi Connessione nel pannello Proprietà o nel menu contestuale."
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "Apri Diagramma"
            override val SAVE_DIAGRAM = "Salva Diagramma"
            override val EXPORT_PNG = "Esporta come PNG"
            override val NEW_DIAGRAM_CREATED = "Nuovo diagramma creato"
            override val NOTHING_TO_EXPORT = "Il diagramma è vuoto: non c'è nulla da esportare"
            override val ACTION_UNDONE = "Azione annullata"
            override val ACTION_REDONE = "Azione ripristinata"
            override val SAVE_FAILED = "Errore nel salvataggio"
            override val AUTO_SAVE_FAILED = "Errore nel salvataggio automatico"
            override val EXPORT_FAILED = "Errore nell'esportazione"
            override val AUTO_EXPORT_FAILED = "Errore nell'esportazione automatica"
            override val LOAD_FAILED = "Errore nel caricamento"
            override val AUTO_SAVE_DISABLED = "Salvataggio automatico disattivato"
            override val AUTO_EXPORT_DISABLED = "Esportazione automatica disattivata"

            override fun diagramSaved(fileName: String) = "Diagramma salvato: $fileName"

            override fun diagramLoaded(fileName: String) = "Diagramma caricato: $fileName"

            override fun imageSaved(fileName: String) = "Immagine salvata: $fileName"

            override fun autoSaveEnabled(fileName: String) =
                "Salvataggio automatico attivato: $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "Salvataggio automatico nel browser attivato: $fileName"

            override fun diagramRestored(fileName: String) =
                "Diagramma ripristinato dal browser: $fileName"

            override fun autoExportEnabled(fileName: String) =
                "Esportazione automatica attivata: $fileName"

            override val CONFIRM_EXIT_TITLE = "Conferma chiusura"
            override val CONFIRM_EXIT_MESSAGE =
                "Ci sono modifiche non salvate. Vuoi uscire comunque?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "Conferma nuovo diagramma"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE =
                "Ci sono modifiche non salvate. Vuoi creare un nuovo diagramma comunque?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "Conferma apertura diagramma"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE =
                "Ci sono modifiche non salvate. Vuoi aprire un altro diagramma comunque?"
            override val OPEN = "Apri"
            override val OVERWRITE = "Sovrascrivi"
            override val PATH = "Percorso"
            override val FILE_NAME = "Nome file"
            override val PARENT_FOLDER = "Cartella superiore"
            override val RELOAD = "Ricarica"
            override val SHOW_ONLY_JSON = "Mostra solo file JSON"
            override val EMPTY_FOLDER = "Cartella vuota"
            override val UNREADABLE_FOLDER = "Impossibile leggere la cartella"
            override val INVALID_PATH = "Percorso non valido"
            override val PATH_NOT_FOUND = "Il percorso specificato non esiste."
            override val PATH_NOT_FOLDER = "Il percorso specificato non è una cartella."
            override val FOLDER_ACCESS_DENIED = "Non hai i permessi per accedere a questa cartella."
            override val FILE_NAME_REQUIRED = "Inserisci un nome per il file"
            override val FILE_NAME_INVALID = "Il nome del file contiene caratteri non validi"
            override val CONFIRM_OVERWRITE = "Conferma sovrascrittura"

            override fun fileExists(fileName: String) =
                "Il file \"$fileName\" esiste già. Vuoi sovrascriverlo?"

            override fun cannotOpen(target: String) = "Impossibile aprire $target"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "Ingresso"
            override val OUTPUT = "Uscita"
            override val INPUTS = "Ingressi"
            override val INPUT_KIND = "ingresso"
            override val OUTPUT_KIND = "uscita"
            override val LOGIC_GATES = "Porte Logiche"
            override val WIRE = "Collegamento"
            override val COMPONENT = "Componente"
            override val INPUT_TOOL = "Ingresso (clicca sul valore per commutarlo)"
            override val WIRE_TOOL =
                "Collegamento (clicca la sorgente e poi la destinazione, oppure trascina da un pin)"
            override val INPUT_ACTIONS = "Azioni Ingresso"
            override val OUTPUT_ACTIONS = "Azioni Uscita"
            override val GATE_ACTIONS = "Azioni Porta Logica"
            override val WIRE_ACTIONS = "Azioni Collegamento"
            override val INPUT_PROPERTIES = "Proprietà Ingresso"
            override val OUTPUT_PROPERTIES = "Proprietà Uscita"
            override val GATE_PROPERTIES = "Proprietà Porta Logica"
            override val TOGGLE_VALUE = "Commuta Valore"
            override val ADD_INPUT = "Aggiungi Ingresso"
            override val REMOVE_INPUT = "Rimuovi Ingresso"
            override val DELETE_WIRE = "Elimina Collegamento"
            override val TRUTH_TABLE = "Tabella di verità"
            override val TRUTH_TABLE_ELLIPSIS = "Tabella di Verità..."
            override val SHOW_SIMULATION = "Mostra i valori della simulazione"
            override val HIDE_SIMULATION = "Nascondi i valori della simulazione"
            override val SHOW_SIMULATION_MENU = "Mostra Valori della Simulazione"
            override val CIRCUIT_OSCILLATES =
                "Il circuito oscilla: alcuni valori non sono determinabili"
            override val COMPONENT_UPDATED = "Componente modificato"
            override val INPUT_DELETED = "Ingresso eliminato"
            override val OUTPUT_DELETED = "Uscita eliminata"
            override val GATE_DELETED = "Porta eliminata"
            override val WIRE_CREATED = "Collegamento creato"
            override val WIRE_DELETED = "Collegamento eliminato"
            override val INVALID_WIRE = "Collegamento non valido"
            override val VALUE = "Valore"
            override val CURRENT_VALUE = "Valore attuale"
            override val HIGH_VALUE = "1 (alto)"
            override val LOW_VALUE = "0 (basso)"
            override val UNDEFINED_VALUE = "indefinito"
            override val INPUT_COUNT = "Numero di ingressi"
            override val GATE_TYPE = "Tipo di porta"
            override val GATE_LABEL_EXAMPLE = "Opzionale, es. U1"
            override val BOOLEAN_EXPRESSION = "Espressione booleana"
            override val EXPRESSIONS = "Espressioni"
            override val TRUTH_TABLE_NEEDS_OUTPUT =
                "Aggiungi almeno un'uscita al circuito per calcolare la tabella di verità."
            override val LOGIC_EMPTY_HINT =
                "Scegli un ingresso, un'uscita o una porta logica dalla barra degli strumenti e " +
                    "clicca sulla lavagna.\nPer collegare due elementi trascina da un pin all'altro."

            override fun gate(gate: String) = "Porta $gate"

            override fun logicGateKind(gate: String) = "porta logica $gate"

            override fun inputNumber(number: Int) = "ingresso $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "Il circuito ha $count ingressi: la tabella di verità ne supporta al massimo $max."
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "Lingua"
            override val LANGUAGE_SAVE_FAILED = "Impossibile salvare la lingua scelta"
            override val THEME_SAVE_FAILED = "Impossibile salvare il tema scelto"
            override val FILE = "File"
            override val EDIT = "Modifica"
            override val VIEW = "Vista"
            override val TOOLS = "Strumenti"
            override val ELEMENT = "Elemento"
            override val HELP = "Aiuto"
            override val EXPORT = "Esporta"
            override val NEW_DIAGRAM = "Nuovo Diagramma"
            override val OPEN_DIAGRAM_ELLIPSIS = "Apri Diagramma..."
            override val SAVE_AS_ELLIPSIS = "Salva con nome..."
            override val EXPORT_PNG_ELLIPSIS = "Esporta come PNG..."
            override val AUTO_SAVE = "Salvataggio Automatico"
            override val AUTO_EXPORT = "Esportazione Automatica"
            override val EXIT = "Esci"
            override val UNDO = "Annulla"
            override val REDO = "Ripristina"
            override val DELETE_SELECTED = "Elimina Elemento Selezionato"
            override val DELETE_KEY = "Canc"
            override val ZOOM_IN = "Zoom In"
            override val ZOOM_OUT = "Zoom Out"
            override val RESET_ZOOM = "Reimposta Zoom"
            override val DARK_THEME = "Tema Scuro"
            override val COLOR_PALETTE = "Palette Colori"
            override val FULL_SCREEN = "Schermo Intero"
            override val SELECT_AND_MOVE = "Seleziona e Sposta"
            override val NO_ELEMENT_SELECTED = "Nessun elemento selezionato"
            override val USER_GUIDE = "Guida all'Uso"
            override val WEBSITE = "Sito Web di JDER"
            override val REPORT_ISSUE = "Segnala un Problema"
            override val CONTACT_SUPPORT = "Scrivi al Supporto"
            override val SOURCE_CODE = "Codice Sorgente"
            override val ABOUT = "Informazioni su JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "Tabella"
            override val NEW_TABLE = "NuovaTabella"
            override val CREATE_TABLE = "Crea Tabella"
            override val TABLE_ACTIONS = "Azioni Tabella"
            override val TABLE_PROPERTIES = "Proprietà Tabella"
            override val TABLE_UPDATED = "Tabella modificata"
            override val TABLE_DELETED = "Tabella eliminata"
            override val COLUMNS = "Colonne"
            override val EDIT_COLUMN = "Modifica Colonna"
            override val DELETE_COLUMN = "Elimina colonna"
            override val COLUMN_ADDED = "Colonna aggiunta"
            override val COLUMN_UPDATED = "Colonna modificata"
            override val COLUMN_DELETED = "Colonna eliminata"
            override val FOREIGN_KEY = "Chiave Esterna"
            override val FOREIGN_KEYS = "Chiavi esterne"
            override val NEW_FOREIGN_KEY = "Nuova Chiave Esterna"
            override val CREATE_FOREIGN_KEY = "Crea Chiave Esterna"
            override val ADD_FOREIGN_KEY = "Aggiungi Chiave Esterna"
            override val DELETE_FOREIGN_KEY = "Elimina Chiave Esterna"
            override val FOREIGN_KEY_ACTIONS = "Azioni Chiave Esterna"
            override val FOREIGN_KEY_CREATED = "Chiave esterna creata"
            override val FOREIGN_KEY_DELETED = "Chiave esterna eliminata"
            override val FOREIGN_KEY_TARGET = "Chiave esterna verso"
            override val FOREIGN_KEY_REQUIREMENT =
                "Per creare una chiave esterna serve una colonna chiave primaria o con " +
                    "valore unico in una tabella"
            override val PRIMARY_KEY_DETAIL = "Chiave primaria"
            override val PRIMARY_KEY_TAG = "chiave primaria"
            override val NO_PRIMARY_KEY = "nessuna"
            override val NO_REFERENCE = "Nessuna"
            override val UNIQUE_TAG = "unica"
            override val OPTIONAL_TAG = "opzionale"
            override val OPTIONAL = "Opzionale"
            override val NULLABLE = "Opzionale (ammette NULL)"
            override val UNIQUE_VALUE = "Valore Unico"
            override val REFERENCED_TABLE = "Tabella riferita"
            override val PART_OF_PRIMARY_KEY = "Parte della chiave primaria"
            override val RELATIONAL_EMPTY_HINT =
                "Scegli Tabella o Nota dalla barra degli strumenti e clicca sulla lavagna.\n" +
                    "Per collegare due tabelle, scegli Chiave Esterna e clicca prima sulla tabella " +
                    "che riferisce e poi su quella riferita."

            override fun references(column: String) = "riferisce $column"

            override fun columnFor(column: String) = "Colonna per $column"

            override fun tableWithoutPrimaryKey(table: String) =
                "La tabella \"$table\" non ha una chiave primaria: " +
                    "aggiungine una prima di creare la chiave esterna"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "La colonna $column riferisce una tabella inesistente: $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "La colonna $column riferisce una colonna inesistente: $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "Oggetto"
            override val LIFELINE = "Linea di Vita"
            override val MESSAGE = "Messaggio"
            override val FRAGMENT = "Frammento"
            override val STEREOTYPES = "Stereotipi"
            override val CREATE_OBJECT = "Crea Oggetto"
            override val CREATE_BOUNDARY = "Crea Boundary"
            override val CREATE_CONTROL = "Crea Control"
            override val CREATE_ENTITY_LIFELINE = "Crea Entity"
            override val CREATE_MESSAGE = "Crea Messaggio"
            override val CREATE_FRAGMENT = "Crea Frammento Combinato (alt, opt, loop...)"
            override val LIFELINE_ACTIONS = "Azioni Linea di Vita"
            override val MESSAGE_ACTIONS = "Azioni Messaggio"
            override val FRAGMENT_ACTIONS = "Azioni Frammento"
            override val LIFELINE_PROPERTIES = "Proprietà Linea di Vita"
            override val FRAGMENT_PROPERTIES = "Proprietà Frammento"
            override val NEW_MESSAGE = "Nuovo Messaggio"
            override val EDIT_MESSAGE = "Modifica Messaggio"
            override val LIFELINE_UPDATED = "Linea di vita modificata"
            override val MESSAGE_CREATED = "Messaggio creato"
            override val MESSAGE_UPDATED = "Messaggio modificato"
            override val FRAGMENT_UPDATED = "Frammento modificato"
            override val LIFELINE_DELETED = "Linea di vita eliminata"
            override val MESSAGE_DELETED = "Messaggio eliminato"
            override val FRAGMENT_DELETED = "Frammento eliminato"
            override val MESSAGES_SENT = "Messaggi inviati"
            override val MESSAGES_RECEIVED = "Messaggi ricevuti"
            override val CONDITION = "Condizione"
            override val DEFAULT_CONDITION = "condizione"
            override val INTERACTION = "Interazione"
            override val REFERENCED_INTERACTION = "Interazione riferita"
            override val OPERANDS = "Operandi"
            override val ADDITIONAL_OPERANDS = "Operandi aggiuntivi"
            override val ADD_OPERAND = "Aggiungi operando"
            override val REMOVE_OPERAND = "Rimuovi operando"
            override val LIFELINE_NAME_EXAMPLE = "es. c : Carrello"
            override val MESSAGE_LABEL_EXAMPLE = "es. login(utente, password)"
            override val REFERENCE_EXAMPLE = "es. Effettuare Login"
            override val CONDITION_EXAMPLE = "es. utente registrato"
            override val SYNCHRONOUS = "Sincrono"
            override val ASYNCHRONOUS = "Asincrono"
            override val REPLY = "Risposta"
            override val CREATION = "Creazione"
            override val DESTRUCTION = "Distruzione"
            override val ALTERNATIVE = "Alternativa"
            override val OPTION = "Opzionale"
            override val LOOP = "Ciclo"
            override val PARALLEL = "Parallelo"
            override val BREAK = "Interruzione"
            override val CRITICAL_REGION = "Regione critica"
            override val REFERENCE = "Riferimento"
            override val SEQUENCE_EMPTY_HINT =
                "Scegli Attore, Oggetto o un altro partecipante dalla barra degli strumenti e " +
                    "clicca sulla lavagna.\nPer creare un messaggio, scegli Messaggio e clicca " +
                    "prima sulla linea di vita mittente e poi sulla destinataria, oppure trascina " +
                    "da una linea all'altra."

            override fun messageMissingSource(message: String, source: String) =
                "Il messaggio $message ha una sorgente inesistente: $source"

            override fun messageMissingTarget(message: String, target: String) =
                "Il messaggio $message ha una destinazione inesistente: $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "Stato"
            override val TRANSITION = "Transizione"
            override val CREATE_STATE = "Crea Stato"
            override val CREATE_TRANSITION =
                "Crea Transizione (clicca lo stato di partenza e poi quello di arrivo, " +
                    "oppure trascina dal bordo di uno stato)"
            override val STATE_ACTIONS = "Azioni Stato"
            override val TRANSITION_ACTIONS = "Azioni Transizione"
            override val STATE_PROPERTIES = "Proprietà Stato"
            override val TRANSITION_PROPERTIES = "Proprietà Transizione"
            override val NEW_TRANSITION = "Nuova Transizione"
            override val STATE_UPDATED = "Stato modificato"
            override val TRANSITION_CREATED = "Transizione creata"
            override val TRANSITION_UPDATED = "Transizione modificata"
            override val STATE_DELETED = "Stato eliminato"
            override val TRANSITION_DELETED = "Transizione eliminata"
            override val EDIT_TRANSITION = "Modifica transizione"
            override val DELETE_TRANSITION = "Elimina transizione"
            override val SET_INITIAL_STATE = "Imposta come Stato Iniziale"
            override val SET_FINAL_STATE = "Imposta come Stato Finale"
            override val REMOVE_FROM_FINAL_STATES = "Rimuovi dagli Stati Finali"
            override val INITIAL_STATE_SET = "Stato iniziale impostato"
            override val FINAL_STATE_SET = "Stato finale impostato"
            override val STATE_REMOVED_FROM_FINAL = "Stato rimosso dagli stati finali"
            override val RESET_SHAPE = "Ripristina Forma"
            override val INITIAL = "Iniziale"
            override val FINAL = "Finale"
            override val INITIAL_STATE = "Stato iniziale"
            override val FINAL_STATE = "Stato finale"
            override val NEXT_STATE = "Stato successivo"
            override val UNKNOWN_STATE = "Stato sconosciuto"
            override val OUTGOING_TRANSITIONS = "Transizioni uscenti"
            override val DUPLICATE_STATE_NAME = "Esiste già uno stato con questo nome"
            override val MOORE_STATE_OUTPUT_HINT =
                "Nella macchina di Moore l'uscita dipende solo dallo stato."
            override val MEALY_TRANSITION_OUTPUT_HINT =
                "Nella macchina di Mealy l'uscita dipende dallo stato e dall'ingresso: " +
                    "si scrive come ingresso/uscita."
            override val FINAL_STATES_HINT =
                "Facoltativo: nella definizione classica le macchine di Mealy e di Moore " +
                    "non hanno stati finali."
            override val MULTIPLE_INPUTS_HINT =
                "Più ingressi con lo stesso effetto si separano con una virgola, es. 0,1"
            override val TRANSITION_TABLE = "Tabella di transizione"
            override val TRANSITION_TABLE_TITLE = "Tabella di Transizione"
            override val TRANSITION_TABLE_ELLIPSIS = "Tabella di Transizione..."
            override val NO_STATES_FOR_TABLE =
                "Aggiungi almeno uno stato per costruire la tabella di transizione."
            override val MEALY_TABLE_HINT =
                "Ogni cella indica lo stato successivo e l'uscita (stato/uscita) per lo " +
                    "stato della riga e l'ingresso della colonna."
            override val MOORE_TABLE_HINT =
                "Ogni cella indica lo stato successivo per lo stato della riga e " +
                    "l'ingresso della colonna; l'uscita dipende solo dallo stato."
            override val INITIAL_AND_FINAL_MARKS_HINT =
                "Lo stato iniziale è segnato con →, quelli finali con *."
            override val INITIAL_MARK_HINT = "Lo stato iniziale è segnato con →."
            override val TO_CHECK = "Da controllare"
            override val SIMULATE_SEQUENCE = "Simula una sequenza di ingressi"
            override val SIMULATE_SEQUENCE_TITLE = "Simula una Sequenza"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "Simula una Sequenza..."
            override val INPUT_SEQUENCE = "Sequenza di ingressi"
            override val OUTPUT_SEQUENCE = "Sequenza di uscita"
            override val REACHED_STATE = "Stato raggiunto"
            override val SEPARATE_SYMBOLS_HINT = "Separa i simboli con spazi o virgole."
            override val SEQUENCE_STOPPED =
                "Sequenza rifiutata: la macchina si ferma prima della fine"
            override val OUTCOME = "Esito"
            override val ACCEPTED = "accettata"
            override val REJECTED = "rifiutata"
            override val SET_INITIAL_STATE_FIRST = "Imposta prima lo stato iniziale della macchina."
            override val MEALY_EMPTY_HINT =
                "Nella macchina di Mealy l'uscita si scrive sulle transizioni, come " +
                    "ingresso/uscita."
            override val MOORE_EMPTY_HINT =
                "Nella macchina di Moore l'uscita si scrive negli stati, sotto il nome."
            override val STATE_MACHINE_EMPTY_HINT =
                "Scegli Stato dalla barra degli strumenti e clicca sulla lavagna.\n" +
                    "Per creare una transizione trascina dal bordo di uno stato fino allo stato di " +
                    "arrivo (anche lo stesso)."

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "Transizioni uscenti: $outgoing, entranti: $incoming"

            override fun towards(state: String) = "verso $state"

            override fun transitionBetween(source: String, target: String) = "Da $source a $target"

            override fun selfTransition(state: String) = "Da $state a sé stesso"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state ha già una transizione con ingresso $inputs: " +
                    "la macchina non sarà deterministica"

            override fun typeSymbolsHint(example: String) =
                "Scrivi i simboli uno dopo l'altro (es. $example); spazi e virgole vengono ignorati."

            override fun sequenceAccepted(state: String) =
                "Sequenza accettata: $state è uno stato finale"

            override fun sequenceRejected(state: String) =
                "Sequenza rifiutata: $state non è uno stato finale"

            override fun missingInitialState(action: String) =
                "Manca lo stato iniziale: selezionane uno e usa «$action»."

            override fun stateWithInput(state: String, input: String) = "$state con ingresso $input"

            override fun nondeterministicTransitions(cases: String) =
                "Più transizioni con lo stesso ingresso (la macchina non è deterministica): $cases"

            override fun undefinedTransitions(cases: String) = "Transizioni non definite: $cases"

            override fun transitionsWithoutInput(transitions: String) =
                "Transizioni senza ingresso: $transitions"

            override fun statesWithoutOutput(states: String) = "Stati senza uscita: $states"

            override fun transitionsWithoutOutput(transitions: String) =
                "Transizioni senza uscita: $transitions"

            override fun unreachableStates(states: String) =
                "Stati non raggiungibili dallo stato iniziale: $states"

            override fun andOthers(listed: String, others: Int) = "$listed e altri $others"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step: dallo stato $state non esce nessuna transizione con ingresso $input."

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step: dallo stato $state escono più transizioni con ingresso $input " +
                    "(la macchina non è deterministica)."

            override fun transitionToMissingState(step: Int) =
                "t = $step: la transizione porta a uno stato inesistente."

            override fun missingInitialStateId(state: String) =
                "Lo stato iniziale non esiste: $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "La transizione $transition parte da uno stato inesistente: $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "La transizione $transition arriva a uno stato inesistente: $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "Attore"
            override val USE_CASE = "Caso d'Uso"
            override val SYSTEM = "Sistema"
            override val NEW_ACTOR = "Nuovo Attore"
            override val NEW_USE_CASE = "Nuovo Caso d'Uso"
            override val CREATE_ACTOR = "Crea Attore"
            override val CREATE_USE_CASE = "Crea Caso d'Uso"
            override val CREATE_SYSTEM = "Crea Sistema"
            override val CREATE_USE_CASE_RELATION =
                "Crea Relazione (clicca l'elemento sorgente e poi la destinazione)"
            override val ACTOR_ACTIONS = "Azioni Attore"
            override val USE_CASE_ACTIONS = "Azioni Caso d'Uso"
            override val SYSTEM_ACTIONS = "Azioni Sistema"
            override val ACTOR_PROPERTIES = "Proprietà Attore"
            override val USE_CASE_PROPERTIES = "Proprietà Caso d'Uso"
            override val SYSTEM_PROPERTIES = "Proprietà Sistema"
            override val ACTOR_UPDATED = "Attore modificato"
            override val USE_CASE_UPDATED = "Caso d'uso modificato"
            override val SYSTEM_UPDATED = "Sistema modificato"
            override val ACTOR_DELETED = "Attore eliminato"
            override val USE_CASE_DELETED = "Caso d'uso eliminato"
            override val SYSTEM_DELETED = "Sistema eliminato"
            override val EDIT_NAME = "Modifica Nome"
            override val EDIT_TYPE = "Modifica Tipo"
            override val EDIT_RELATION_TYPE = "Modifica Tipo Relazione"
            override val GENERALIZATION = "Generalizzazione"
            override val UNKNOWN_ELEMENT = "Elemento sconosciuto"
            override val USE_CASE_EMPTY_HINT =
                "Scegli Attore, Caso d'Uso, Sistema o Nota dalla barra degli strumenti e clicca " +
                    "sulla lavagna"
        }
}
