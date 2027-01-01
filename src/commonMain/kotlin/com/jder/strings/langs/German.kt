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

object German : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "Die Symbolschrift konnte nicht geladen werden"
            override val READ_ONLY_FILE = "die Datei ist schreibgeschützt"
            override val IMAGE_ENCODING_FAILED = "Das Bild konnte nicht kodiert werden"
            override val UPDATE_AVAILABLE = "Update verfügbar"
            override val UPDATE_AVAILABLE_MESSAGE =
                "Eine neue Version von JDER ist verfügbar. Beim Aktualisieren wird JDER " +
                    "geschlossen und neu gestartet."
            override val UPDATE = "Aktualisieren"
            override val UPDATE_FAILED = "Update fehlgeschlagen"
            override val CORRUPTED_DOWNLOAD = "die heruntergeladene Datei ist beschädigt"
            override val LATER = "Später"
            override val ABOUT_TEXT =
                "Editor für Entity-Relationship-Diagramme, relationale Schemata, Klassen-, " +
                    "Anwendungsfall-, Sequenz- und Logikdiagramme sowie endliche Automaten nach " +
                    "Mealy und Moore.\n\nVollständige Neuentwicklung in Kotlin und Compose der " +
                    "ursprünglichen Software von Alessandro Ballini, später von Gianvito Pio " +
                    "gepflegt.\n\nMIT-Lizenz"

            override fun gitHubStatus(code: Int) = "GitHub hat mit dem Code $code geantwortet"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "Klasse"
            override val INTERFACE = "Schnittstelle"
            override val ENUM = "Enum"
            override val ENUMERATION = "Aufzählung"
            override val ABSTRACT_CLASS = "Abstrakte Klasse"
            override val NEW_CLASS = "NeueKlasse"
            override val NEW_INTERFACE = "NeueSchnittstelle"
            override val NEW_ENUM = "NeuesEnum"
            override val CREATE_CLASS = "Klasse erstellen"
            override val CREATE_INTERFACE = "Schnittstelle erstellen"
            override val CREATE_ENUM = "Enum erstellen"
            override val CREATE_CLASS_RELATION =
                "Beziehung erstellen (erst die Quellklasse, dann das Ziel anklicken)"
            override val CLASS_ACTIONS = "Klassenaktionen"
            override val CLASS_PROPERTIES = "Klasseneigenschaften"
            override val CLASS_UPDATED = "Klasse geändert"
            override val CLASS_DELETED = "Klasse gelöscht"
            override val CLASS_ABSTRACT = "Abstrakt"
            override val METHOD_ABSTRACT = "Abstrakt"
            override val STATIC = "Statisch"
            override val VISIBILITY = "Sichtbarkeit"
            override val PUBLIC = "Öffentlich"
            override val PRIVATE = "Privat"
            override val PROTECTED = "Geschützt"
            override val METHODS = "Methoden"
            override val EDIT_METHOD = "Methode bearbeiten"
            override val METHOD_ADDED = "Methode hinzugefügt"
            override val EDIT_MEMBER = "Element bearbeiten"
            override val DELETE_MEMBER = "Element löschen"
            override val MEMBER_UPDATED = "Element geändert"
            override val MEMBER_DELETED = "Element gelöscht"
            override val SOURCE_MULTIPLICITY = "Multiplizität der Quelle"
            override val TARGET_MULTIPLICITY = "Multiplizität des Ziels"
            override val SOURCE_MULTIPLICITY_SHORT = "Mult. Quelle"
            override val TARGET_MULTIPLICITY_SHORT = "Mult. Ziel"
            override val AGGREGATION = "Aggregation"
            override val COMPOSITION = "Komposition"
            override val INHERITANCE = "Vererbung"
            override val REALIZATION = "Realisierung"
            override val DEPENDENCY = "Abhängigkeit"
            override val CLASS_EMPTY_HINT =
                "Klasse, Schnittstelle, Enum oder Notiz in der Symbolleiste wählen und auf die " +
                    "Zeichenfläche klicken"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                Aufruf: java -jar JDER.jar [--json <Datei.json>] [--png <Datei.png>]

                Optionen:
                  --json <Datei>  öffnet das in der JSON-Datei gespeicherte Diagramm im Tab seines Typs
                                  (existiert die Datei nicht oder wird der Typ nicht erkannt, wird der
                                  Typ beim Start gewählt; eine neue Datei wird bei der ersten Änderung
                                  gespeichert)
                  --png <Datei>   speichert das Diagramm als PNG-Bild und aktualisiert es bei jeder
                                  Änderung automatisch
                  -h, --help      zeigt diese Hilfe an und beendet das Programm

                Fehlt die Endung .json oder .png, wird sie an den Dateinamen angehängt.

                Beispiel:
                  java -jar JDER.jar --json diagramm.json --png diagramm.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "die JSON-Datei kann nicht geöffnet werden"

            override fun unexpectedArgument(argument: String) = "Unerwartetes Argument: $argument"

            override fun unknownOption(option: String) = "Unbekannte Option: $option"

            override fun missingFileAfter(option: String) = "Fehlende Datei nach $option"

            override fun repeatedOption(option: String) =
                "Option $option mehrfach angegeben: die erste Datei wird verwendet"

            override fun isFolder(path: String) = "$path ist ein Ordner"

            override fun missingFolder(path: String) = "der Ordner $path existiert nicht"

            override fun optionIgnored(option: String, reason: String) =
                "Option $option ignoriert: $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "Hinzufügen"
            override val CANCEL = "Abbrechen"
            override val CLOSE = "Schließen"
            override val CONFIRM = "Bestätigen"
            override val COPY = "Kopieren"
            override val COPY_FAILED = "Kopieren in die Zwischenablage nicht möglich"
            override val DELETE = "Löschen"
            override val EDIT_PROPERTIES = "Eigenschaften bearbeiten"
            override val EDIT_TEXT = "Text bearbeiten"
            override val NAME = "Name"
            override val NOTE = "Notiz"
            override val OK = "OK"
            override val SAVE = "Speichern"
            override val YES = "Ja"
            override val NO = "Nein"
            override val ADD_ATTRIBUTE = "Attribut hinzufügen"
            override val ADD_COLUMN = "Spalte hinzufügen"
            override val ADD_METHOD = "Methode hinzufügen"
            override val CREATE_NOTE = "Notiz erstellen"
            override val RELATION = "Beziehung"
            override val TYPE = "Typ"
            override val FROM = "Von"
            override val TO = "Nach"
            override val LABEL = "Beschriftung"
            override val DOCUMENTATION = "Dokumentation"
            override val WIDTH = "Breite"
            override val HEIGHT = "Höhe"
            override val SIZE = "Größe"
            override val PROPERTIES = "Eigenschaften"
            override val CLOSE_PROPERTIES_PANEL = "Eigenschaftenbereich schließen"
            override val REVERSE_DIRECTION = "Richtung umkehren"
            override val NEW_NOTE = "Neue Notiz"
            override val NOTE_ACTIONS = "Notizaktionen"
            override val NOTE_PROPERTIES = "Notizeigenschaften"
            override val NOTE_TEXT = "Text"
            override val NOTE_UPDATED = "Notiz geändert"
            override val NOTE_DELETED = "Notiz gelöscht"
            override val RELATION_ACTIONS = "Beziehungsaktionen"
            override val RELATION_TYPE = "Beziehungstyp"
            override val EDIT_RELATION = "Beziehung bearbeiten"
            override val RELATION_CREATED = "Beziehung erstellt"
            override val RELATION_UPDATED = "Beziehung geändert"
            override val RELATION_DELETED = "Beziehung gelöscht"
            override val ASSOCIATION = "Assoziation"
            override val PRIMARY_KEY = "Primärschlüssel"
            override val ATTRIBUTES = "Attribute"
            override val EDIT_ATTRIBUTE = "Attribut bearbeiten"
            override val DELETE_ATTRIBUTE = "Attribut löschen"
            override val ATTRIBUTE_ADDED = "Attribut hinzugefügt"
            override val ATTRIBUTE_UPDATED = "Attribut geändert"
            override val ATTRIBUTE_DELETED = "Attribut gelöscht"

            override fun yesNo(value: Boolean) = if (value) "ja" else "nein"

            override fun example(value: String) = "z. B. $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "E/R-Diagramm"
            override val RELATIONAL_SCHEMA = "Relationales Schema"
            override val CLASS_DIAGRAM = "Klassendiagramm"
            override val USE_CASE_DIAGRAM = "Anwendungsfälle"
            override val SEQUENCE_DIAGRAM = "Sequenzdiagramm"
            override val LOGIC_DIAGRAM = "Logikdiagramm"
            override val MEALY_MACHINE = "Mealy-Automat"
            override val MOORE_MACHINE = "Moore-Automat"
            override val AN_ER_DIAGRAM = "ein E/R-Diagramm"
            override val A_RELATIONAL_SCHEMA = "ein relationales Schema"
            override val A_CLASS_DIAGRAM = "ein Klassendiagramm"
            override val A_USE_CASE_DIAGRAM = "ein Anwendungsfalldiagramm"
            override val A_SEQUENCE_DIAGRAM = "ein Sequenzdiagramm"
            override val A_LOGIC_DIAGRAM = "ein Logikdiagramm"
            override val A_MEALY_MACHINE = "einen Mealy-Automaten"
            override val A_MOORE_MACHINE = "einen Moore-Automaten"
            override val NEW_ER_DIAGRAM = "Neues E/R-Diagramm"
            override val NEW_ER_DIAGRAM_NAME = "Neues E-R-Diagramm"
            override val NEW_RELATIONAL_SCHEMA = "Neues relationales Schema"
            override val NEW_CLASS_DIAGRAM = "Neues Klassendiagramm"
            override val NEW_USE_CASE_DIAGRAM = "Neues Anwendungsfalldiagramm"
            override val NEW_SEQUENCE_DIAGRAM = "Neues Sequenzdiagramm"
            override val NEW_LOGIC_DIAGRAM = "Neues Logikdiagramm"
            override val NEW_MEALY_MACHINE = "Neuer Mealy-Automat"
            override val NEW_MOORE_MACHINE = "Neuer Moore-Automat"
            override val CHOOSE_DIAGRAM_TYPE = "Diagrammtyp wählen"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "die Datei enthält $found: öffne sie im Tab „$foundTab“ statt in " +
                    "„$expectedTab“"
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "Entität"
            override val NEW_ENTITY = "Neue Entität"
            override val NEW_RELATIONSHIP = "Neue Beziehung"
            override val CREATE_ENTITY = "Entität erstellen"
            override val CREATE_RELATIONSHIP = "Beziehung erstellen"
            override val ENTITY_ACTIONS = "Entitätsaktionen"
            override val ENTITY_PROPERTIES = "Entitätseigenschaften"
            override val RELATIONSHIP_PROPERTIES = "Beziehungseigenschaften"
            override val ENTITY_UPDATED = "Entität geändert"
            override val ENTITY_DELETED = "Entität gelöscht"
            override val UNKNOWN_ENTITY = "Unbekannte Entität"
            override val WEAK_ENTITY = "Schwache Entität"
            override val WEAK = "Schwach"
            override val STRONG = "Stark"
            override val CONNECTIONS = "Verbindungen"
            override val CARDINALITY = "Kardinalität"
            override val ROLE = "Rolle"
            override val OPTIONAL_ROLE = "Rolle (optional)"
            override val ADD_CONNECTION = "Verbindung hinzufügen"
            override val CREATE_CONNECTION = "Verbindung erstellen"
            override val EDIT_CONNECTION = "Verbindung bearbeiten"
            override val DELETE_CONNECTION = "Verbindung löschen"
            override val CONNECTION_CREATED = "Verbindung erstellt"
            override val CONNECTION_UPDATED = "Verbindung geändert"
            override val CONNECTION_DELETED = "Verbindung gelöscht"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "In assoziative Entität umwandeln"
            override val RELATIONSHIP_CONVERTED =
                "Beziehung in eine assoziative Entität umgewandelt"
            override val NO_ENTITIES_YET =
                "Das Diagramm hat noch keine Entitäten: erstelle eine, bevor du Verbindungen " +
                    "hinzufügst."
            override val ALL_ENTITIES_CONNECTED =
                "Alle Entitäten sind bereits zweimal mit dieser Beziehung verbunden."
            override val NO_ENTITY_AVAILABLE = "Keine Entität verfügbar."
            override val KEY_ATTRIBUTES_HINT =
                "Attribute vom Typ Schlüssel sind immer Primärschlüssel"
            override val MULTIPLICITY_EXAMPLE = "Multiplizität (z. B. 1..N, 0..N)"
            override val COMPONENTS = "Komponenten"
            override val ADD_COMPONENT = "Komponente hinzufügen"
            override val REMOVE_COMPONENT = "Komponente entfernen"
            override val COMPONENT_NAME = "Name der Komponente"
            override val NO_COMPONENTS =
                "Keine Komponenten. Füge dem zusammengesetzten Attribut Komponenten hinzu."
            override val NORMAL = "Normal"
            override val KEY = "Schlüssel"
            override val MULTIVALUED = "Mehrwertig"
            override val DERIVED = "Abgeleitet"
            override val COMPOSITE = "Zusammengesetzt"
            override val ER_EMPTY_HINT =
                "Entität, Beziehung oder Notiz in der Symbolleiste wählen und auf die " +
                    "Zeichenfläche klicken.\nUm eine Beziehung mit Entitäten zu verbinden, wähle sie " +
                    "aus und nutze „Verbindung hinzufügen“ im Eigenschaftenbereich oder im " +
                    "Kontextmenü."
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "Diagramm öffnen"
            override val SAVE_DIAGRAM = "Diagramm speichern"
            override val EXPORT_PNG = "Als PNG exportieren"
            override val NEW_DIAGRAM_CREATED = "Neues Diagramm erstellt"
            override val NOTHING_TO_EXPORT = "Das Diagramm ist leer: es gibt nichts zu exportieren"
            override val ACTION_UNDONE = "Aktion rückgängig gemacht"
            override val ACTION_REDONE = "Aktion wiederholt"
            override val SAVE_FAILED = "Fehler beim Speichern"
            override val AUTO_SAVE_FAILED = "Fehler beim automatischen Speichern"
            override val EXPORT_FAILED = "Fehler beim Exportieren"
            override val AUTO_EXPORT_FAILED = "Fehler beim automatischen Exportieren"
            override val LOAD_FAILED = "Fehler beim Laden"
            override val AUTO_SAVE_DISABLED = "Automatisches Speichern deaktiviert"
            override val AUTO_EXPORT_DISABLED = "Automatischer Export deaktiviert"

            override fun diagramSaved(fileName: String) = "Diagramm gespeichert: $fileName"

            override fun diagramLoaded(fileName: String) = "Diagramm geladen: $fileName"

            override fun imageSaved(fileName: String) = "Bild gespeichert: $fileName"

            override fun autoSaveEnabled(fileName: String) =
                "Automatisches Speichern aktiviert: $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "Automatisches Speichern im Browser aktiviert: $fileName"

            override fun diagramRestored(fileName: String) =
                "Diagramm aus dem Browser wiederhergestellt: $fileName"

            override fun autoExportEnabled(fileName: String) =
                "Automatischer Export aktiviert: $fileName"

            override val CONFIRM_EXIT_TITLE = "Beenden bestätigen"
            override val CONFIRM_EXIT_MESSAGE =
                "Es gibt nicht gespeicherte Änderungen. Trotzdem beenden?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "Neues Diagramm bestätigen"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE =
                "Es gibt nicht gespeicherte Änderungen. Trotzdem ein neues Diagramm erstellen?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "Öffnen bestätigen"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE =
                "Es gibt nicht gespeicherte Änderungen. Trotzdem ein anderes Diagramm öffnen?"
            override val OPEN = "Öffnen"
            override val OVERWRITE = "Überschreiben"
            override val PATH = "Pfad"
            override val FILE_NAME = "Dateiname"
            override val PARENT_FOLDER = "Übergeordneter Ordner"
            override val RELOAD = "Neu laden"
            override val SHOW_ONLY_JSON = "Nur JSON-Dateien anzeigen"
            override val EMPTY_FOLDER = "Leerer Ordner"
            override val UNREADABLE_FOLDER = "Der Ordner kann nicht gelesen werden"
            override val INVALID_PATH = "Ungültiger Pfad"
            override val PATH_NOT_FOUND = "Der angegebene Pfad existiert nicht."
            override val PATH_NOT_FOLDER = "Der angegebene Pfad ist kein Ordner."
            override val FOLDER_ACCESS_DENIED =
                "Du hast keine Berechtigung, auf diesen Ordner zuzugreifen."
            override val FILE_NAME_REQUIRED = "Gib einen Dateinamen ein"
            override val FILE_NAME_INVALID = "Der Dateiname enthält ungültige Zeichen"
            override val CONFIRM_OVERWRITE = "Überschreiben bestätigen"

            override fun fileExists(fileName: String) =
                "Die Datei „$fileName“ existiert bereits. Überschreiben?"

            override fun cannotOpen(target: String) = "$target kann nicht geöffnet werden"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "Eingang"
            override val OUTPUT = "Ausgang"
            override val INPUTS = "Eingänge"
            override val INPUT_KIND = "Eingang"
            override val OUTPUT_KIND = "Ausgang"
            override val LOGIC_GATES = "Logikgatter"
            override val WIRE = "Leitung"
            override val COMPONENT = "Komponente"
            override val INPUT_TOOL = "Eingang (auf den Wert klicken, um ihn umzuschalten)"
            override val WIRE_TOOL =
                "Leitung (erst die Quelle, dann das Ziel anklicken oder von einem Pin ziehen)"
            override val INPUT_ACTIONS = "Eingangsaktionen"
            override val OUTPUT_ACTIONS = "Ausgangsaktionen"
            override val GATE_ACTIONS = "Gatteraktionen"
            override val WIRE_ACTIONS = "Leitungsaktionen"
            override val INPUT_PROPERTIES = "Eingangseigenschaften"
            override val OUTPUT_PROPERTIES = "Ausgangseigenschaften"
            override val GATE_PROPERTIES = "Gattereigenschaften"
            override val TOGGLE_VALUE = "Wert umschalten"
            override val ADD_INPUT = "Eingang hinzufügen"
            override val REMOVE_INPUT = "Eingang entfernen"
            override val DELETE_WIRE = "Leitung löschen"
            override val TRUTH_TABLE = "Wahrheitstabelle"
            override val TRUTH_TABLE_ELLIPSIS = "Wahrheitstabelle..."
            override val SHOW_SIMULATION = "Simulationswerte anzeigen"
            override val HIDE_SIMULATION = "Simulationswerte ausblenden"
            override val SHOW_SIMULATION_MENU = "Simulationswerte anzeigen"
            override val CIRCUIT_OSCILLATES =
                "Die Schaltung schwingt: einige Werte lassen sich nicht bestimmen"
            override val COMPONENT_UPDATED = "Komponente geändert"
            override val INPUT_DELETED = "Eingang gelöscht"
            override val OUTPUT_DELETED = "Ausgang gelöscht"
            override val GATE_DELETED = "Gatter gelöscht"
            override val WIRE_CREATED = "Leitung erstellt"
            override val WIRE_DELETED = "Leitung gelöscht"
            override val INVALID_WIRE = "Ungültige Leitung"
            override val VALUE = "Wert"
            override val CURRENT_VALUE = "Aktueller Wert"
            override val HIGH_VALUE = "1 (hoch)"
            override val LOW_VALUE = "0 (niedrig)"
            override val UNDEFINED_VALUE = "undefiniert"
            override val INPUT_COUNT = "Anzahl der Eingänge"
            override val GATE_TYPE = "Gattertyp"
            override val GATE_LABEL_EXAMPLE = "Optional, z. B. U1"
            override val BOOLEAN_EXPRESSION = "Boolescher Ausdruck"
            override val EXPRESSIONS = "Ausdrücke"
            override val TRUTH_TABLE_NEEDS_OUTPUT =
                "Füge der Schaltung mindestens einen Ausgang hinzu, um die Wahrheitstabelle zu " +
                    "berechnen."
            override val LOGIC_EMPTY_HINT =
                "Einen Eingang, Ausgang oder ein Logikgatter in der Symbolleiste wählen und auf " +
                    "die Zeichenfläche klicken.\nUm zwei Elemente zu verbinden, von einem Pin zum " +
                    "anderen ziehen."

            override fun gate(gate: String) = "$gate-Gatter"

            override fun logicGateKind(gate: String) = "$gate-Logikgatter"

            override fun inputNumber(number: Int) = "Eingang $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "Die Schaltung hat $count Eingänge: die Wahrheitstabelle unterstützt höchstens " +
                    "$max."
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "Sprache"
            override val LANGUAGE_SAVE_FAILED =
                "Die gewählte Sprache konnte nicht gespeichert werden"
            override val THEME_SAVE_FAILED = "Das gewählte Design konnte nicht gespeichert werden"
            override val FILE = "Datei"
            override val EDIT = "Bearbeiten"
            override val VIEW = "Ansicht"
            override val TOOLS = "Werkzeuge"
            override val ELEMENT = "Element"
            override val HELP = "Hilfe"
            override val EXPORT = "Exportieren"
            override val NEW_DIAGRAM = "Neues Diagramm"
            override val OPEN_DIAGRAM_ELLIPSIS = "Diagramm öffnen..."
            override val SAVE_AS_ELLIPSIS = "Speichern unter..."
            override val EXPORT_PNG_ELLIPSIS = "Als PNG exportieren..."
            override val AUTO_SAVE = "Automatisch speichern"
            override val AUTO_EXPORT = "Automatisch exportieren"
            override val EXIT = "Beenden"
            override val UNDO = "Rückgängig"
            override val REDO = "Wiederholen"
            override val DELETE_SELECTED = "Ausgewähltes Element löschen"
            override val DELETE_KEY = "Entf"
            override val ZOOM_IN = "Vergrößern"
            override val ZOOM_OUT = "Verkleinern"
            override val RESET_ZOOM = "Zoom zurücksetzen"
            override val DARK_THEME = "Dunkles Design"
            override val COLOR_PALETTE = "Farbpalette"
            override val FULL_SCREEN = "Vollbild"
            override val SELECT_AND_MOVE = "Auswählen und verschieben"
            override val NO_ELEMENT_SELECTED = "Kein Element ausgewählt"
            override val USER_GUIDE = "Benutzerhandbuch"
            override val WEBSITE = "JDER-Website"
            override val REPORT_ISSUE = "Problem melden"
            override val CONTACT_SUPPORT = "Support kontaktieren"
            override val SOURCE_CODE = "Quellcode"
            override val ABOUT = "Über JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "Tabelle"
            override val NEW_TABLE = "NeueTabelle"
            override val CREATE_TABLE = "Tabelle erstellen"
            override val TABLE_ACTIONS = "Tabellenaktionen"
            override val TABLE_PROPERTIES = "Tabelleneigenschaften"
            override val TABLE_UPDATED = "Tabelle geändert"
            override val TABLE_DELETED = "Tabelle gelöscht"
            override val COLUMNS = "Spalten"
            override val EDIT_COLUMN = "Spalte bearbeiten"
            override val DELETE_COLUMN = "Spalte löschen"
            override val COLUMN_ADDED = "Spalte hinzugefügt"
            override val COLUMN_UPDATED = "Spalte geändert"
            override val COLUMN_DELETED = "Spalte gelöscht"
            override val FOREIGN_KEY = "Fremdschlüssel"
            override val FOREIGN_KEYS = "Fremdschlüssel"
            override val NEW_FOREIGN_KEY = "Neuer Fremdschlüssel"
            override val CREATE_FOREIGN_KEY = "Fremdschlüssel erstellen"
            override val ADD_FOREIGN_KEY = "Fremdschlüssel hinzufügen"
            override val DELETE_FOREIGN_KEY = "Fremdschlüssel löschen"
            override val FOREIGN_KEY_ACTIONS = "Fremdschlüsselaktionen"
            override val FOREIGN_KEY_CREATED = "Fremdschlüssel erstellt"
            override val FOREIGN_KEY_DELETED = "Fremdschlüssel gelöscht"
            override val FOREIGN_KEY_TARGET = "Fremdschlüssel auf"
            override val FOREIGN_KEY_REQUIREMENT =
                "Für einen Fremdschlüssel braucht eine Tabelle eine Primärschlüsselspalte oder " +
                    "eine Spalte mit eindeutigen Werten"
            override val PRIMARY_KEY_DETAIL = "Primärschlüssel"
            override val PRIMARY_KEY_TAG = "Primärschlüssel"
            override val NO_PRIMARY_KEY = "keiner"
            override val NO_REFERENCE = "Keine"
            override val UNIQUE_TAG = "eindeutig"
            override val OPTIONAL_TAG = "optional"
            override val OPTIONAL = "Optional"
            override val NULLABLE = "Optional (erlaubt NULL)"
            override val UNIQUE_VALUE = "Eindeutiger Wert"
            override val REFERENCED_TABLE = "Referenzierte Tabelle"
            override val PART_OF_PRIMARY_KEY = "Teil des Primärschlüssels"
            override val RELATIONAL_EMPTY_HINT =
                "Tabelle oder Notiz in der Symbolleiste wählen und auf die Zeichenfläche " +
                    "klicken.\nUm zwei Tabellen zu verbinden, Fremdschlüssel wählen und zuerst die " +
                    "referenzierende, dann die referenzierte Tabelle anklicken."

            override fun references(column: String) = "referenziert $column"

            override fun columnFor(column: String) = "Spalte für $column"

            override fun tableWithoutPrimaryKey(table: String) =
                "Die Tabelle „$table“ hat keinen Primärschlüssel: füge einen hinzu, bevor du " +
                    "den Fremdschlüssel erstellst"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "Die Spalte $column referenziert eine nicht vorhandene Tabelle: $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "Die Spalte $column referenziert eine nicht vorhandene Spalte: $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "Objekt"
            override val LIFELINE = "Lebenslinie"
            override val MESSAGE = "Nachricht"
            override val FRAGMENT = "Fragment"
            override val STEREOTYPES = "Stereotype"
            override val CREATE_OBJECT = "Objekt erstellen"
            override val CREATE_BOUNDARY = "Boundary erstellen"
            override val CREATE_CONTROL = "Control erstellen"
            override val CREATE_ENTITY_LIFELINE = "Entity erstellen"
            override val CREATE_MESSAGE = "Nachricht erstellen"
            override val CREATE_FRAGMENT = "Kombiniertes Fragment erstellen (alt, opt, loop...)"
            override val LIFELINE_ACTIONS = "Lebenslinienaktionen"
            override val MESSAGE_ACTIONS = "Nachrichtenaktionen"
            override val FRAGMENT_ACTIONS = "Fragmentaktionen"
            override val LIFELINE_PROPERTIES = "Lebenslinieneigenschaften"
            override val FRAGMENT_PROPERTIES = "Fragmenteigenschaften"
            override val NEW_MESSAGE = "Neue Nachricht"
            override val EDIT_MESSAGE = "Nachricht bearbeiten"
            override val LIFELINE_UPDATED = "Lebenslinie geändert"
            override val MESSAGE_CREATED = "Nachricht erstellt"
            override val MESSAGE_UPDATED = "Nachricht geändert"
            override val FRAGMENT_UPDATED = "Fragment geändert"
            override val LIFELINE_DELETED = "Lebenslinie gelöscht"
            override val MESSAGE_DELETED = "Nachricht gelöscht"
            override val FRAGMENT_DELETED = "Fragment gelöscht"
            override val MESSAGES_SENT = "Gesendete Nachrichten"
            override val MESSAGES_RECEIVED = "Empfangene Nachrichten"
            override val CONDITION = "Bedingung"
            override val DEFAULT_CONDITION = "Bedingung"
            override val INTERACTION = "Interaktion"
            override val REFERENCED_INTERACTION = "Referenzierte Interaktion"
            override val OPERANDS = "Operanden"
            override val ADDITIONAL_OPERANDS = "Zusätzliche Operanden"
            override val ADD_OPERAND = "Operand hinzufügen"
            override val REMOVE_OPERAND = "Operand entfernen"
            override val LIFELINE_NAME_EXAMPLE = "z. B. w : Warenkorb"
            override val MESSAGE_LABEL_EXAMPLE = "z. B. login(benutzer, passwort)"
            override val REFERENCE_EXAMPLE = "z. B. Anmelden"
            override val CONDITION_EXAMPLE = "z. B. registrierter Benutzer"
            override val SYNCHRONOUS = "Synchron"
            override val ASYNCHRONOUS = "Asynchron"
            override val REPLY = "Antwort"
            override val CREATION = "Erzeugung"
            override val DESTRUCTION = "Zerstörung"
            override val ALTERNATIVE = "Alternative"
            override val OPTION = "Option"
            override val LOOP = "Schleife"
            override val PARALLEL = "Parallel"
            override val BREAK = "Abbruch"
            override val CRITICAL_REGION = "Kritischer Bereich"
            override val REFERENCE = "Referenz"
            override val SEQUENCE_EMPTY_HINT =
                "Akteur, Objekt oder einen anderen Teilnehmer in der Symbolleiste wählen und auf " +
                    "die Zeichenfläche klicken.\nFür eine Nachricht „Nachricht“ wählen und erst die " +
                    "Lebenslinie des Senders, dann die des Empfängers anklicken oder von einer Linie " +
                    "zur anderen ziehen."

            override fun messageMissingSource(message: String, source: String) =
                "Die Nachricht $message hat eine nicht vorhandene Quelle: $source"

            override fun messageMissingTarget(message: String, target: String) =
                "Die Nachricht $message hat ein nicht vorhandenes Ziel: $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "Zustand"
            override val TRANSITION = "Übergang"
            override val CREATE_STATE = "Zustand erstellen"
            override val CREATE_TRANSITION =
                "Übergang erstellen (erst den Start-, dann den Zielzustand anklicken oder vom " +
                    "Rand eines Zustands ziehen)"
            override val STATE_ACTIONS = "Zustandsaktionen"
            override val TRANSITION_ACTIONS = "Übergangsaktionen"
            override val STATE_PROPERTIES = "Zustandseigenschaften"
            override val TRANSITION_PROPERTIES = "Übergangseigenschaften"
            override val NEW_TRANSITION = "Neuer Übergang"
            override val STATE_UPDATED = "Zustand geändert"
            override val TRANSITION_CREATED = "Übergang erstellt"
            override val TRANSITION_UPDATED = "Übergang geändert"
            override val STATE_DELETED = "Zustand gelöscht"
            override val TRANSITION_DELETED = "Übergang gelöscht"
            override val EDIT_TRANSITION = "Übergang bearbeiten"
            override val DELETE_TRANSITION = "Übergang löschen"
            override val SET_INITIAL_STATE = "Als Startzustand festlegen"
            override val SET_FINAL_STATE = "Als Endzustand festlegen"
            override val REMOVE_FROM_FINAL_STATES = "Aus den Endzuständen entfernen"
            override val INITIAL_STATE_SET = "Startzustand festgelegt"
            override val FINAL_STATE_SET = "Endzustand festgelegt"
            override val STATE_REMOVED_FROM_FINAL = "Zustand aus den Endzuständen entfernt"
            override val RESET_SHAPE = "Form zurücksetzen"
            override val INITIAL = "Start"
            override val FINAL = "Ende"
            override val INITIAL_STATE = "Startzustand"
            override val FINAL_STATE = "Endzustand"
            override val NEXT_STATE = "Folgezustand"
            override val UNKNOWN_STATE = "Unbekannter Zustand"
            override val OUTGOING_TRANSITIONS = "Ausgehende Übergänge"
            override val DUPLICATE_STATE_NAME = "Ein Zustand mit diesem Namen existiert bereits"
            override val MOORE_STATE_OUTPUT_HINT =
                "Beim Moore-Automaten hängt die Ausgabe nur vom Zustand ab."
            override val MEALY_TRANSITION_OUTPUT_HINT =
                "Beim Mealy-Automaten hängt die Ausgabe vom Zustand und von der Eingabe ab: man " +
                    "schreibt sie als Eingabe/Ausgabe."
            override val FINAL_STATES_HINT =
                "Optional: nach der klassischen Definition haben Mealy- und Moore-Automaten " +
                    "keine Endzustände."
            override val MULTIPLE_INPUTS_HINT =
                "Mehrere Eingaben mit derselben Wirkung werden durch Komma getrennt, z. B. 0,1"
            override val TRANSITION_TABLE = "Übergangstabelle"
            override val TRANSITION_TABLE_TITLE = "Übergangstabelle"
            override val TRANSITION_TABLE_ELLIPSIS = "Übergangstabelle..."
            override val NO_STATES_FOR_TABLE =
                "Füge mindestens einen Zustand hinzu, um die Übergangstabelle zu erstellen."
            override val MEALY_TABLE_HINT =
                "Jede Zelle zeigt den Folgezustand und die Ausgabe (Zustand/Ausgabe) für den " +
                    "Zustand der Zeile und die Eingabe der Spalte."
            override val MOORE_TABLE_HINT =
                "Jede Zelle zeigt den Folgezustand für den Zustand der Zeile und die Eingabe der " +
                    "Spalte; die Ausgabe hängt nur vom Zustand ab."
            override val INITIAL_AND_FINAL_MARKS_HINT =
                "Der Startzustand ist mit → markiert, die Endzustände mit *."
            override val INITIAL_MARK_HINT = "Der Startzustand ist mit → markiert."
            override val TO_CHECK = "Zu prüfen"
            override val SIMULATE_SEQUENCE = "Eine Eingabefolge simulieren"
            override val SIMULATE_SEQUENCE_TITLE = "Folge simulieren"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "Folge simulieren..."
            override val INPUT_SEQUENCE = "Eingabefolge"
            override val OUTPUT_SEQUENCE = "Ausgabefolge"
            override val REACHED_STATE = "Erreichter Zustand"
            override val SEPARATE_SYMBOLS_HINT = "Trenne die Symbole durch Leerzeichen oder Kommas."
            override val SEQUENCE_STOPPED = "Folge abgelehnt: der Automat hält vor dem Ende an"
            override val OUTCOME = "Ergebnis"
            override val ACCEPTED = "akzeptiert"
            override val REJECTED = "abgelehnt"
            override val SET_INITIAL_STATE_FIRST =
                "Lege zuerst den Startzustand des Automaten fest."
            override val MEALY_EMPTY_HINT =
                "Beim Mealy-Automaten steht die Ausgabe an den Übergängen, als Eingabe/Ausgabe."
            override val MOORE_EMPTY_HINT =
                "Beim Moore-Automaten steht die Ausgabe in den Zuständen, unter dem Namen."
            override val STATE_MACHINE_EMPTY_HINT =
                "Zustand in der Symbolleiste wählen und auf die Zeichenfläche klicken.\nFür " +
                    "einen Übergang vom Rand eines Zustands zum Zielzustand ziehen (auch zu sich " +
                    "selbst)."

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "Ausgehende Übergänge: $outgoing, eingehende: $incoming"

            override fun towards(state: String) = "nach $state"

            override fun transitionBetween(source: String, target: String) =
                "Von $source nach $target"

            override fun selfTransition(state: String) = "Von $state zu sich selbst"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state hat bereits einen Übergang mit der Eingabe $inputs: der Automat wird " +
                    "nicht deterministisch sein"

            override fun typeSymbolsHint(example: String) =
                "Schreibe die Symbole nacheinander (z. B. $example); Leerzeichen und Kommas " +
                    "werden ignoriert."

            override fun sequenceAccepted(state: String) =
                "Folge akzeptiert: $state ist ein Endzustand"

            override fun sequenceRejected(state: String) =
                "Folge abgelehnt: $state ist kein Endzustand"

            override fun missingInitialState(action: String) =
                "Der Startzustand fehlt: wähle einen Zustand aus und nutze „$action“."

            override fun stateWithInput(state: String, input: String) = "$state mit Eingabe $input"

            override fun nondeterministicTransitions(cases: String) =
                "Mehrere Übergänge mit derselben Eingabe (der Automat ist nicht " +
                    "deterministisch): $cases"

            override fun undefinedTransitions(cases: String) = "Nicht definierte Übergänge: $cases"

            override fun transitionsWithoutInput(transitions: String) =
                "Übergänge ohne Eingabe: $transitions"

            override fun statesWithoutOutput(states: String) = "Zustände ohne Ausgabe: $states"

            override fun transitionsWithoutOutput(transitions: String) =
                "Übergänge ohne Ausgabe: $transitions"

            override fun unreachableStates(states: String) =
                "Vom Startzustand nicht erreichbare Zustände: $states"

            override fun andOthers(listed: String, others: Int) = "$listed und $others weitere"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step: vom Zustand $state geht kein Übergang mit der Eingabe $input aus."

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step: vom Zustand $state gehen mehrere Übergänge mit der Eingabe $input " +
                    "aus (der Automat ist nicht deterministisch)."

            override fun transitionToMissingState(step: Int) =
                "t = $step: der Übergang führt zu einem nicht vorhandenen Zustand."

            override fun missingInitialStateId(state: String) =
                "Der Startzustand existiert nicht: $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "Der Übergang $transition beginnt in einem nicht vorhandenen Zustand: $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "Der Übergang $transition endet in einem nicht vorhandenen Zustand: $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "Akteur"
            override val USE_CASE = "Anwendungsfall"
            override val SYSTEM = "System"
            override val NEW_ACTOR = "Neuer Akteur"
            override val NEW_USE_CASE = "Neuer Anwendungsfall"
            override val CREATE_ACTOR = "Akteur erstellen"
            override val CREATE_USE_CASE = "Anwendungsfall erstellen"
            override val CREATE_SYSTEM = "System erstellen"
            override val CREATE_USE_CASE_RELATION =
                "Beziehung erstellen (erst das Quellelement, dann das Ziel anklicken)"
            override val ACTOR_ACTIONS = "Akteuraktionen"
            override val USE_CASE_ACTIONS = "Anwendungsfallaktionen"
            override val SYSTEM_ACTIONS = "Systemaktionen"
            override val ACTOR_PROPERTIES = "Akteureigenschaften"
            override val USE_CASE_PROPERTIES = "Anwendungsfalleigenschaften"
            override val SYSTEM_PROPERTIES = "Systemeigenschaften"
            override val ACTOR_UPDATED = "Akteur geändert"
            override val USE_CASE_UPDATED = "Anwendungsfall geändert"
            override val SYSTEM_UPDATED = "System geändert"
            override val ACTOR_DELETED = "Akteur gelöscht"
            override val USE_CASE_DELETED = "Anwendungsfall gelöscht"
            override val SYSTEM_DELETED = "System gelöscht"
            override val EDIT_NAME = "Name bearbeiten"
            override val EDIT_TYPE = "Typ bearbeiten"
            override val EDIT_RELATION_TYPE = "Beziehungstyp bearbeiten"
            override val GENERALIZATION = "Generalisierung"
            override val UNKNOWN_ELEMENT = "Unbekanntes Element"
            override val USE_CASE_EMPTY_HINT =
                "Akteur, Anwendungsfall, System oder Notiz in der Symbolleiste wählen und auf " +
                    "die Zeichenfläche klicken"
        }
}
