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

object English : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "Unable to load the symbol font"
            override val READ_ONLY_FILE = "the file is read-only"
            override val IMAGE_ENCODING_FAILED = "Unable to encode the image"
            override val UPDATE_AVAILABLE = "Update available"
            override val UPDATE_AVAILABLE_MESSAGE =
                "A new version of JDER is available. Updating closes and reopens JDER."
            override val UPDATE = "Update"
            override val UPDATE_FAILED = "Update failed"
            override val CORRUPTED_DOWNLOAD = "the downloaded file is corrupted"
            override val LATER = "Later"
            override val ABOUT_TEXT =
                "Editor of Entity-Relationship diagrams, relational schemas, Class, Use Case, " +
                    "Sequence and Logic diagrams, and Mealy and Moore finite state machines.\n\n" +
                    "Complete rewrite in Kotlin and Compose of the original software created by " +
                    "Alessandro Ballini and later maintained by Gianvito Pio.\n\n" +
                    "MIT License"

            override fun gitHubStatus(code: Int) = "GitHub responded with code $code"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "Class"
            override val INTERFACE = "Interface"
            override val ENUM = "Enum"
            override val ENUMERATION = "Enumeration"
            override val ABSTRACT_CLASS = "Abstract class"
            override val NEW_CLASS = "NewClass"
            override val NEW_INTERFACE = "NewInterface"
            override val NEW_ENUM = "NewEnum"
            override val CREATE_CLASS = "Create Class"
            override val CREATE_INTERFACE = "Create Interface"
            override val CREATE_ENUM = "Create Enum"
            override val CREATE_CLASS_RELATION =
                "Create Relationship (click the source class and then the target)"
            override val CLASS_ACTIONS = "Class Actions"
            override val CLASS_PROPERTIES = "Class Properties"
            override val CLASS_UPDATED = "Class updated"
            override val CLASS_DELETED = "Class deleted"
            override val CLASS_ABSTRACT = "Abstract"
            override val METHOD_ABSTRACT = "Abstract"
            override val STATIC = "Static"
            override val VISIBILITY = "Visibility"
            override val PUBLIC = "Public"
            override val PRIVATE = "Private"
            override val PROTECTED = "Protected"
            override val METHODS = "Methods"
            override val EDIT_METHOD = "Edit Method"
            override val METHOD_ADDED = "Method added"
            override val EDIT_MEMBER = "Edit member"
            override val DELETE_MEMBER = "Delete member"
            override val MEMBER_UPDATED = "Member updated"
            override val MEMBER_DELETED = "Member deleted"
            override val SOURCE_MULTIPLICITY = "Source multiplicity"
            override val TARGET_MULTIPLICITY = "Target multiplicity"
            override val SOURCE_MULTIPLICITY_SHORT = "Source mult."
            override val TARGET_MULTIPLICITY_SHORT = "Target mult."
            override val AGGREGATION = "Aggregation"
            override val COMPOSITION = "Composition"
            override val INHERITANCE = "Inheritance"
            override val REALIZATION = "Realization"
            override val DEPENDENCY = "Dependency"
            override val CLASS_EMPTY_HINT =
                "Choose Class, Interface, Enum or Note from the toolbar and click on the canvas"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                Usage: java -jar JDER.jar [--json <file.json>] [--png <file.png>]

                Options:
                  --json <file>  opens the diagram saved in the JSON file, in the tab of its type
                                 (if the file does not exist or its type is not recognized, the type
                                 is chosen at startup; a new file is saved at the first change)
                  --png <file>   saves the diagram as a PNG image and updates it automatically at
                                 every change
                  -h, --help     shows this message and exits

                If missing, the .json or .png extension is added to the file name.

                Example:
                  java -jar JDER.jar --json diagram.json --png diagram.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "the JSON file cannot be opened"

            override fun unexpectedArgument(argument: String) = "Unexpected argument: $argument"

            override fun unknownOption(option: String) = "Unknown option: $option"

            override fun missingFileAfter(option: String) = "Missing file after $option"

            override fun repeatedOption(option: String) =
                "Option $option repeated: the first file is used"

            override fun isFolder(path: String) = "$path is a folder"

            override fun missingFolder(path: String) = "the folder $path does not exist"

            override fun optionIgnored(option: String, reason: String) =
                "Option $option ignored: $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "Add"
            override val CANCEL = "Cancel"
            override val CLOSE = "Close"
            override val CONFIRM = "Confirm"
            override val COPY = "Copy"
            override val COPY_FAILED = "Unable to copy to the clipboard"
            override val DELETE = "Delete"
            override val EDIT_PROPERTIES = "Edit Properties"
            override val EDIT_TEXT = "Edit Text"
            override val NAME = "Name"
            override val NOTE = "Note"
            override val OK = "OK"
            override val SAVE = "Save"
            override val YES = "Yes"
            override val NO = "No"
            override val ADD_ATTRIBUTE = "Add Attribute"
            override val ADD_COLUMN = "Add Column"
            override val ADD_METHOD = "Add Method"
            override val CREATE_NOTE = "Create Note"
            override val RELATION = "Relationship"
            override val TYPE = "Type"
            override val FROM = "From"
            override val TO = "To"
            override val LABEL = "Label"
            override val DOCUMENTATION = "Documentation"
            override val WIDTH = "Width"
            override val HEIGHT = "Height"
            override val SIZE = "Size"
            override val PROPERTIES = "Properties"
            override val CLOSE_PROPERTIES_PANEL = "Close properties panel"
            override val REVERSE_DIRECTION = "Reverse Direction"
            override val NEW_NOTE = "New Note"
            override val NOTE_ACTIONS = "Note Actions"
            override val NOTE_PROPERTIES = "Note Properties"
            override val NOTE_TEXT = "Text"
            override val NOTE_UPDATED = "Note updated"
            override val NOTE_DELETED = "Note deleted"
            override val RELATION_ACTIONS = "Relationship Actions"
            override val RELATION_TYPE = "Relationship Type"
            override val EDIT_RELATION = "Edit Relationship"
            override val RELATION_CREATED = "Relationship created"
            override val RELATION_UPDATED = "Relationship updated"
            override val RELATION_DELETED = "Relationship deleted"
            override val ASSOCIATION = "Association"
            override val PRIMARY_KEY = "Primary Key"
            override val ATTRIBUTES = "Attributes"
            override val EDIT_ATTRIBUTE = "Edit Attribute"
            override val DELETE_ATTRIBUTE = "Delete attribute"
            override val ATTRIBUTE_ADDED = "Attribute added"
            override val ATTRIBUTE_UPDATED = "Attribute updated"
            override val ATTRIBUTE_DELETED = "Attribute deleted"

            override fun yesNo(value: Boolean) = if (value) "yes" else "no"

            override fun example(value: String) = "e.g. $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "E/R Diagram"
            override val RELATIONAL_SCHEMA = "Relational Schema"
            override val CLASS_DIAGRAM = "Class Diagram"
            override val USE_CASE_DIAGRAM = "Use Cases"
            override val SEQUENCE_DIAGRAM = "Sequence Diagram"
            override val LOGIC_DIAGRAM = "Logic Diagram"
            override val MEALY_MACHINE = "Mealy Machine"
            override val MOORE_MACHINE = "Moore Machine"
            override val AN_ER_DIAGRAM = "an E/R diagram"
            override val A_RELATIONAL_SCHEMA = "a relational schema"
            override val A_CLASS_DIAGRAM = "a class diagram"
            override val A_USE_CASE_DIAGRAM = "a use case diagram"
            override val A_SEQUENCE_DIAGRAM = "a sequence diagram"
            override val A_LOGIC_DIAGRAM = "a logic diagram"
            override val A_MEALY_MACHINE = "a Mealy machine"
            override val A_MOORE_MACHINE = "a Moore machine"
            override val NEW_ER_DIAGRAM = "New E/R Diagram"
            override val NEW_ER_DIAGRAM_NAME = "New E-R Diagram"
            override val NEW_RELATIONAL_SCHEMA = "New Relational Schema"
            override val NEW_CLASS_DIAGRAM = "New Class Diagram"
            override val NEW_USE_CASE_DIAGRAM = "New Use Case Diagram"
            override val NEW_SEQUENCE_DIAGRAM = "New Sequence Diagram"
            override val NEW_LOGIC_DIAGRAM = "New Logic Diagram"
            override val NEW_MEALY_MACHINE = "New Mealy Machine"
            override val NEW_MOORE_MACHINE = "New Moore Machine"
            override val CHOOSE_DIAGRAM_TYPE = "Choose the diagram type"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "the file contains $found: open it from the \"$foundTab\" tab " +
                    "instead of \"$expectedTab\""
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "Entity"
            override val NEW_ENTITY = "New Entity"
            override val NEW_RELATIONSHIP = "New Relationship"
            override val CREATE_ENTITY = "Create Entity"
            override val CREATE_RELATIONSHIP = "Create Relationship"
            override val ENTITY_ACTIONS = "Entity Actions"
            override val ENTITY_PROPERTIES = "Entity Properties"
            override val RELATIONSHIP_PROPERTIES = "Relationship Properties"
            override val ENTITY_UPDATED = "Entity updated"
            override val ENTITY_DELETED = "Entity deleted"
            override val UNKNOWN_ENTITY = "Unknown entity"
            override val WEAK_ENTITY = "Weak Entity"
            override val WEAK = "Weak"
            override val STRONG = "Strong"
            override val CONNECTIONS = "Connections"
            override val CARDINALITY = "Cardinality"
            override val ROLE = "Role"
            override val OPTIONAL_ROLE = "Role (optional)"
            override val ADD_CONNECTION = "Add Connection"
            override val CREATE_CONNECTION = "Create Connection"
            override val EDIT_CONNECTION = "Edit Connection"
            override val DELETE_CONNECTION = "Delete connection"
            override val CONNECTION_CREATED = "Connection created"
            override val CONNECTION_UPDATED = "Connection updated"
            override val CONNECTION_DELETED = "Connection deleted"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "Convert to Associative Entity"
            override val RELATIONSHIP_CONVERTED =
                "Relationship converted into an associative entity"
            override val NO_ENTITIES_YET =
                "The diagram has no entities yet: create one before adding connections."
            override val ALL_ENTITIES_CONNECTED =
                "All the entities are already connected twice to this relationship."
            override val NO_ENTITY_AVAILABLE = "No entity available."
            override val KEY_ATTRIBUTES_HINT = "Key attributes are always primary keys"
            override val MULTIPLICITY_EXAMPLE = "Multiplicity (e.g. 1..N, 0..N)"
            override val COMPONENTS = "Components"
            override val ADD_COMPONENT = "Add Component"
            override val REMOVE_COMPONENT = "Remove component"
            override val COMPONENT_NAME = "Component name"
            override val NO_COMPONENTS = "No components. Add components to the composite attribute."
            override val NORMAL = "Normal"
            override val KEY = "Key"
            override val MULTIVALUED = "Multivalued"
            override val DERIVED = "Derived"
            override val COMPOSITE = "Composite"
            override val ER_EMPTY_HINT =
                "Choose Entity, Relationship or Note from the toolbar and click on the " +
                    "canvas.\nTo connect a relationship to the entities, select it and use " +
                    "Add Connection in the Properties panel or in the context menu."
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "Open Diagram"
            override val SAVE_DIAGRAM = "Save Diagram"
            override val EXPORT_PNG = "Export as PNG"
            override val NEW_DIAGRAM_CREATED = "New diagram created"
            override val NOTHING_TO_EXPORT = "The diagram is empty: there is nothing to export"
            override val ACTION_UNDONE = "Action undone"
            override val ACTION_REDONE = "Action redone"
            override val SAVE_FAILED = "Error while saving"
            override val AUTO_SAVE_FAILED = "Error during auto-save"
            override val EXPORT_FAILED = "Error while exporting"
            override val AUTO_EXPORT_FAILED = "Error during auto-export"
            override val LOAD_FAILED = "Error while loading"
            override val AUTO_SAVE_DISABLED = "Auto-save disabled"
            override val AUTO_EXPORT_DISABLED = "Auto-export disabled"

            override fun diagramSaved(fileName: String) = "Diagram saved: $fileName"

            override fun diagramLoaded(fileName: String) = "Diagram loaded: $fileName"

            override fun imageSaved(fileName: String) = "Image saved: $fileName"

            override fun autoSaveEnabled(fileName: String) = "Auto-save enabled: $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "Auto-save in the browser enabled: $fileName"

            override fun diagramRestored(fileName: String) =
                "Diagram restored from the browser: $fileName"

            override fun autoExportEnabled(fileName: String) = "Auto-export enabled: $fileName"

            override val CONFIRM_EXIT_TITLE = "Confirm exit"
            override val CONFIRM_EXIT_MESSAGE =
                "There are unsaved changes. Do you want to exit anyway?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "Confirm new diagram"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE =
                "There are unsaved changes. Do you want to create a new diagram anyway?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "Confirm opening diagram"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE =
                "There are unsaved changes. Do you want to open another diagram anyway?"
            override val OPEN = "Open"
            override val OVERWRITE = "Overwrite"
            override val PATH = "Path"
            override val FILE_NAME = "File name"
            override val PARENT_FOLDER = "Parent folder"
            override val RELOAD = "Reload"
            override val SHOW_ONLY_JSON = "Show only JSON files"
            override val EMPTY_FOLDER = "Empty folder"
            override val UNREADABLE_FOLDER = "Unable to read the folder"
            override val INVALID_PATH = "Invalid path"
            override val PATH_NOT_FOUND = "The specified path does not exist."
            override val PATH_NOT_FOLDER = "The specified path is not a folder."
            override val FOLDER_ACCESS_DENIED = "You do not have permission to access this folder."
            override val FILE_NAME_REQUIRED = "Enter a name for the file"
            override val FILE_NAME_INVALID = "The file name contains invalid characters"
            override val CONFIRM_OVERWRITE = "Confirm overwrite"

            override fun fileExists(fileName: String) =
                "The file \"$fileName\" already exists. Do you want to overwrite it?"

            override fun cannotOpen(target: String) = "Unable to open $target"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "Input"
            override val OUTPUT = "Output"
            override val INPUTS = "Inputs"
            override val INPUT_KIND = "input"
            override val OUTPUT_KIND = "output"
            override val LOGIC_GATES = "Logic Gates"
            override val WIRE = "Wire"
            override val COMPONENT = "Component"
            override val INPUT_TOOL = "Input (click the value to toggle it)"
            override val WIRE_TOOL =
                "Wire (click the source and then the target, or drag from a pin)"
            override val INPUT_ACTIONS = "Input Actions"
            override val OUTPUT_ACTIONS = "Output Actions"
            override val GATE_ACTIONS = "Logic Gate Actions"
            override val WIRE_ACTIONS = "Wire Actions"
            override val INPUT_PROPERTIES = "Input Properties"
            override val OUTPUT_PROPERTIES = "Output Properties"
            override val GATE_PROPERTIES = "Logic Gate Properties"
            override val TOGGLE_VALUE = "Toggle Value"
            override val ADD_INPUT = "Add Input"
            override val REMOVE_INPUT = "Remove Input"
            override val DELETE_WIRE = "Delete Wire"
            override val TRUTH_TABLE = "Truth table"
            override val TRUTH_TABLE_ELLIPSIS = "Truth Table..."
            override val SHOW_SIMULATION = "Show the simulation values"
            override val HIDE_SIMULATION = "Hide the simulation values"
            override val SHOW_SIMULATION_MENU = "Show Simulation Values"
            override val CIRCUIT_OSCILLATES =
                "The circuit oscillates: some values cannot be determined"
            override val COMPONENT_UPDATED = "Component updated"
            override val INPUT_DELETED = "Input deleted"
            override val OUTPUT_DELETED = "Output deleted"
            override val GATE_DELETED = "Gate deleted"
            override val WIRE_CREATED = "Wire created"
            override val WIRE_DELETED = "Wire deleted"
            override val INVALID_WIRE = "Invalid wire"
            override val VALUE = "Value"
            override val CURRENT_VALUE = "Current value"
            override val HIGH_VALUE = "1 (high)"
            override val LOW_VALUE = "0 (low)"
            override val UNDEFINED_VALUE = "undefined"
            override val INPUT_COUNT = "Number of inputs"
            override val GATE_TYPE = "Gate type"
            override val GATE_LABEL_EXAMPLE = "Optional, e.g. U1"
            override val BOOLEAN_EXPRESSION = "Boolean expression"
            override val EXPRESSIONS = "Expressions"
            override val TRUTH_TABLE_NEEDS_OUTPUT =
                "Add at least one output to the circuit to compute the truth table."
            override val LOGIC_EMPTY_HINT =
                "Choose an input, an output or a logic gate from the toolbar and click on the " +
                    "canvas.\nTo connect two elements, drag from one pin to the other."

            override fun gate(gate: String) = "$gate Gate"

            override fun logicGateKind(gate: String) = "$gate logic gate"

            override fun inputNumber(number: Int) = "input $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "The circuit has $count inputs: the truth table supports at most $max."
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "Language"
            override val LANGUAGE_SAVE_FAILED = "Unable to save the chosen language"
            override val THEME_SAVE_FAILED = "Unable to save the chosen theme"
            override val FILE = "File"
            override val EDIT = "Edit"
            override val VIEW = "View"
            override val TOOLS = "Tools"
            override val ELEMENT = "Element"
            override val HELP = "Support"
            override val EXPORT = "Export"
            override val NEW_DIAGRAM = "New Diagram"
            override val OPEN_DIAGRAM_ELLIPSIS = "Open Diagram..."
            override val SAVE_AS_ELLIPSIS = "Save As..."
            override val EXPORT_PNG_ELLIPSIS = "Export as PNG..."
            override val AUTO_SAVE = "Auto-Save"
            override val AUTO_EXPORT = "Auto-Export"
            override val EXIT = "Exit"
            override val UNDO = "Undo"
            override val REDO = "Redo"
            override val DELETE_SELECTED = "Delete Selected Element"
            override val DELETE_KEY = "Del"
            override val ZOOM_IN = "Zoom In"
            override val ZOOM_OUT = "Zoom Out"
            override val RESET_ZOOM = "Reset Zoom"
            override val DARK_THEME = "Dark Theme"
            override val COLOR_PALETTE = "Color Palette"
            override val FULL_SCREEN = "Full Screen"
            override val SELECT_AND_MOVE = "Select and Move"
            override val NO_ELEMENT_SELECTED = "No element selected"
            override val USER_GUIDE = "User Guide"
            override val WEBSITE = "JDER Website"
            override val REPORT_ISSUE = "Report an Issue"
            override val CONTACT_SUPPORT = "Contact Support"
            override val SOURCE_CODE = "Source Code"
            override val ABOUT = "About JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "Table"
            override val NEW_TABLE = "NewTable"
            override val CREATE_TABLE = "Create Table"
            override val TABLE_ACTIONS = "Table Actions"
            override val TABLE_PROPERTIES = "Table Properties"
            override val TABLE_UPDATED = "Table updated"
            override val TABLE_DELETED = "Table deleted"
            override val COLUMNS = "Columns"
            override val EDIT_COLUMN = "Edit Column"
            override val DELETE_COLUMN = "Delete column"
            override val COLUMN_ADDED = "Column added"
            override val COLUMN_UPDATED = "Column updated"
            override val COLUMN_DELETED = "Column deleted"
            override val FOREIGN_KEY = "Foreign Key"
            override val FOREIGN_KEYS = "Foreign keys"
            override val NEW_FOREIGN_KEY = "New Foreign Key"
            override val CREATE_FOREIGN_KEY = "Create Foreign Key"
            override val ADD_FOREIGN_KEY = "Add Foreign Key"
            override val DELETE_FOREIGN_KEY = "Delete Foreign Key"
            override val FOREIGN_KEY_ACTIONS = "Foreign Key Actions"
            override val FOREIGN_KEY_CREATED = "Foreign key created"
            override val FOREIGN_KEY_DELETED = "Foreign key deleted"
            override val FOREIGN_KEY_TARGET = "Foreign key to"
            override val FOREIGN_KEY_REQUIREMENT =
                "To create a foreign key you need a primary key column or a column with " +
                    "unique values in a table"
            override val PRIMARY_KEY_DETAIL = "Primary key"
            override val PRIMARY_KEY_TAG = "primary key"
            override val NO_PRIMARY_KEY = "none"
            override val NO_REFERENCE = "None"
            override val UNIQUE_TAG = "unique"
            override val OPTIONAL_TAG = "optional"
            override val OPTIONAL = "Optional"
            override val NULLABLE = "Optional (allows NULL)"
            override val UNIQUE_VALUE = "Unique Value"
            override val REFERENCED_TABLE = "Referenced table"
            override val PART_OF_PRIMARY_KEY = "Part of the primary key"
            override val RELATIONAL_EMPTY_HINT =
                "Choose Table or Note from the toolbar and click on the canvas.\n" +
                    "To connect two tables, choose Foreign Key and click first on the " +
                    "referencing table and then on the referenced one."

            override fun references(column: String) = "references $column"

            override fun columnFor(column: String) = "Column for $column"

            override fun tableWithoutPrimaryKey(table: String) =
                "The table \"$table\" has no primary key: add one before creating the foreign key"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "The column $column references a nonexistent table: $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "The column $column references a nonexistent column: $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "Object"
            override val LIFELINE = "Lifeline"
            override val MESSAGE = "Message"
            override val FRAGMENT = "Fragment"
            override val STEREOTYPES = "Stereotypes"
            override val CREATE_OBJECT = "Create Object"
            override val CREATE_BOUNDARY = "Create Boundary"
            override val CREATE_CONTROL = "Create Control"
            override val CREATE_ENTITY_LIFELINE = "Create Entity"
            override val CREATE_MESSAGE = "Create Message"
            override val CREATE_FRAGMENT = "Create Combined Fragment (alt, opt, loop...)"
            override val LIFELINE_ACTIONS = "Lifeline Actions"
            override val MESSAGE_ACTIONS = "Message Actions"
            override val FRAGMENT_ACTIONS = "Fragment Actions"
            override val LIFELINE_PROPERTIES = "Lifeline Properties"
            override val FRAGMENT_PROPERTIES = "Fragment Properties"
            override val NEW_MESSAGE = "New Message"
            override val EDIT_MESSAGE = "Edit Message"
            override val LIFELINE_UPDATED = "Lifeline updated"
            override val MESSAGE_CREATED = "Message created"
            override val MESSAGE_UPDATED = "Message updated"
            override val FRAGMENT_UPDATED = "Fragment updated"
            override val LIFELINE_DELETED = "Lifeline deleted"
            override val MESSAGE_DELETED = "Message deleted"
            override val FRAGMENT_DELETED = "Fragment deleted"
            override val MESSAGES_SENT = "Messages sent"
            override val MESSAGES_RECEIVED = "Messages received"
            override val CONDITION = "Condition"
            override val DEFAULT_CONDITION = "condition"
            override val INTERACTION = "Interaction"
            override val REFERENCED_INTERACTION = "Referenced interaction"
            override val OPERANDS = "Operands"
            override val ADDITIONAL_OPERANDS = "Additional operands"
            override val ADD_OPERAND = "Add operand"
            override val REMOVE_OPERAND = "Remove operand"
            override val LIFELINE_NAME_EXAMPLE = "e.g. c : Cart"
            override val MESSAGE_LABEL_EXAMPLE = "e.g. login(user, password)"
            override val REFERENCE_EXAMPLE = "e.g. Log In"
            override val CONDITION_EXAMPLE = "e.g. registered user"
            override val SYNCHRONOUS = "Synchronous"
            override val ASYNCHRONOUS = "Asynchronous"
            override val REPLY = "Reply"
            override val CREATION = "Creation"
            override val DESTRUCTION = "Destruction"
            override val ALTERNATIVE = "Alternative"
            override val OPTION = "Option"
            override val LOOP = "Loop"
            override val PARALLEL = "Parallel"
            override val BREAK = "Break"
            override val CRITICAL_REGION = "Critical region"
            override val REFERENCE = "Reference"
            override val SEQUENCE_EMPTY_HINT =
                "Choose Actor, Object or another participant from the toolbar and click on the " +
                    "canvas.\nTo create a message, choose Message and click first on the sender " +
                    "lifeline and then on the receiver, or drag from one lifeline to the other."

            override fun messageMissingSource(message: String, source: String) =
                "The message $message has a nonexistent source: $source"

            override fun messageMissingTarget(message: String, target: String) =
                "The message $message has a nonexistent target: $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "State"
            override val TRANSITION = "Transition"
            override val CREATE_STATE = "Create State"
            override val CREATE_TRANSITION =
                "Create Transition (click the start state and then the end state, " +
                    "or drag from the edge of a state)"
            override val STATE_ACTIONS = "State Actions"
            override val TRANSITION_ACTIONS = "Transition Actions"
            override val STATE_PROPERTIES = "State Properties"
            override val TRANSITION_PROPERTIES = "Transition Properties"
            override val NEW_TRANSITION = "New Transition"
            override val STATE_UPDATED = "State updated"
            override val TRANSITION_CREATED = "Transition created"
            override val TRANSITION_UPDATED = "Transition updated"
            override val STATE_DELETED = "State deleted"
            override val TRANSITION_DELETED = "Transition deleted"
            override val EDIT_TRANSITION = "Edit transition"
            override val DELETE_TRANSITION = "Delete transition"
            override val SET_INITIAL_STATE = "Set as Initial State"
            override val SET_FINAL_STATE = "Set as Final State"
            override val REMOVE_FROM_FINAL_STATES = "Remove from Final States"
            override val INITIAL_STATE_SET = "Initial state set"
            override val FINAL_STATE_SET = "Final state set"
            override val STATE_REMOVED_FROM_FINAL = "State removed from the final states"
            override val RESET_SHAPE = "Reset Shape"
            override val INITIAL = "Initial"
            override val FINAL = "Final"
            override val INITIAL_STATE = "Initial state"
            override val FINAL_STATE = "Final state"
            override val NEXT_STATE = "Next state"
            override val UNKNOWN_STATE = "Unknown state"
            override val OUTGOING_TRANSITIONS = "Outgoing transitions"
            override val DUPLICATE_STATE_NAME = "A state with this name already exists"
            override val MOORE_STATE_OUTPUT_HINT =
                "In a Moore machine the output depends only on the state."
            override val MEALY_TRANSITION_OUTPUT_HINT =
                "In a Mealy machine the output depends on the state and on the input: " +
                    "it is written as input/output."
            override val FINAL_STATES_HINT =
                "Optional: in the classic definition, Mealy and Moore machines " +
                    "have no final states."
            override val MULTIPLE_INPUTS_HINT =
                "Separate multiple inputs with the same effect with a comma, e.g. 0,1"
            override val TRANSITION_TABLE = "Transition table"
            override val TRANSITION_TABLE_TITLE = "Transition Table"
            override val TRANSITION_TABLE_ELLIPSIS = "Transition Table..."
            override val NO_STATES_FOR_TABLE =
                "Add at least one state to build the transition table."
            override val MEALY_TABLE_HINT =
                "Each cell shows the next state and the output (state/output) for the " +
                    "state of the row and the input of the column."
            override val MOORE_TABLE_HINT =
                "Each cell shows the next state for the state of the row and the input " +
                    "of the column; the output depends only on the state."
            override val INITIAL_AND_FINAL_MARKS_HINT =
                "The initial state is marked with →, the final ones with *."
            override val INITIAL_MARK_HINT = "The initial state is marked with →."
            override val TO_CHECK = "To check"
            override val SIMULATE_SEQUENCE = "Simulate an input sequence"
            override val SIMULATE_SEQUENCE_TITLE = "Simulate a Sequence"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "Simulate a Sequence..."
            override val INPUT_SEQUENCE = "Input sequence"
            override val OUTPUT_SEQUENCE = "Output sequence"
            override val REACHED_STATE = "Reached state"
            override val SEPARATE_SYMBOLS_HINT = "Separate the symbols with spaces or commas."
            override val SEQUENCE_STOPPED = "Sequence rejected: the machine stops before the end"
            override val OUTCOME = "Outcome"
            override val ACCEPTED = "accepted"
            override val REJECTED = "rejected"
            override val SET_INITIAL_STATE_FIRST = "Set the initial state of the machine first."
            override val MEALY_EMPTY_HINT =
                "In a Mealy machine the output is written on the transitions, as input/output."
            override val MOORE_EMPTY_HINT =
                "In a Moore machine the output is written in the states, below the name."
            override val STATE_MACHINE_EMPTY_HINT =
                "Choose State from the toolbar and click on the canvas.\n" +
                    "To create a transition, drag from the edge of a state to the end state " +
                    "(even the same one)."

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "Outgoing transitions: $outgoing, incoming: $incoming"

            override fun towards(state: String) = "to $state"

            override fun transitionBetween(source: String, target: String) =
                "From $source to $target"

            override fun selfTransition(state: String) = "From $state to itself"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state already has a transition with input $inputs: " +
                    "the machine will not be deterministic"

            override fun typeSymbolsHint(example: String) =
                "Write the symbols one after the other (e.g. $example); spaces and commas are " +
                    "ignored."

            override fun sequenceAccepted(state: String) =
                "Sequence accepted: $state is a final state"

            override fun sequenceRejected(state: String) =
                "Sequence rejected: $state is not a final state"

            override fun missingInitialState(action: String) =
                "The initial state is missing: select one and use “$action”."

            override fun stateWithInput(state: String, input: String) = "$state with input $input"

            override fun nondeterministicTransitions(cases: String) =
                "Several transitions with the same input (the machine is not deterministic): $cases"

            override fun undefinedTransitions(cases: String) = "Undefined transitions: $cases"

            override fun transitionsWithoutInput(transitions: String) =
                "Transitions without input: $transitions"

            override fun statesWithoutOutput(states: String) = "States without output: $states"

            override fun transitionsWithoutOutput(transitions: String) =
                "Transitions without output: $transitions"

            override fun unreachableStates(states: String) =
                "States not reachable from the initial state: $states"

            override fun andOthers(listed: String, others: Int) = "$listed and $others more"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step: no transition with input $input leaves the state $state."

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step: several transitions with input $input leave the state $state " +
                    "(the machine is not deterministic)."

            override fun transitionToMissingState(step: Int) =
                "t = $step: the transition leads to a nonexistent state."

            override fun missingInitialStateId(state: String) =
                "The initial state does not exist: $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "The transition $transition starts from a nonexistent state: $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "The transition $transition ends in a nonexistent state: $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "Actor"
            override val USE_CASE = "Use Case"
            override val SYSTEM = "System"
            override val NEW_ACTOR = "New Actor"
            override val NEW_USE_CASE = "New Use Case"
            override val CREATE_ACTOR = "Create Actor"
            override val CREATE_USE_CASE = "Create Use Case"
            override val CREATE_SYSTEM = "Create System"
            override val CREATE_USE_CASE_RELATION =
                "Create Relationship (click the source element and then the target)"
            override val ACTOR_ACTIONS = "Actor Actions"
            override val USE_CASE_ACTIONS = "Use Case Actions"
            override val SYSTEM_ACTIONS = "System Actions"
            override val ACTOR_PROPERTIES = "Actor Properties"
            override val USE_CASE_PROPERTIES = "Use Case Properties"
            override val SYSTEM_PROPERTIES = "System Properties"
            override val ACTOR_UPDATED = "Actor updated"
            override val USE_CASE_UPDATED = "Use case updated"
            override val SYSTEM_UPDATED = "System updated"
            override val ACTOR_DELETED = "Actor deleted"
            override val USE_CASE_DELETED = "Use case deleted"
            override val SYSTEM_DELETED = "System deleted"
            override val EDIT_NAME = "Edit Name"
            override val EDIT_TYPE = "Edit Type"
            override val EDIT_RELATION_TYPE = "Edit Relationship Type"
            override val GENERALIZATION = "Generalization"
            override val UNKNOWN_ELEMENT = "Unknown element"
            override val USE_CASE_EMPTY_HINT =
                "Choose Actor, Use Case, System or Note from the toolbar and click on the canvas"
        }
}
