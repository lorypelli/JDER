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

object Spanish : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "No se pudo cargar la fuente de símbolos"
            override val READ_ONLY_FILE = "el archivo es de solo lectura"
            override val IMAGE_ENCODING_FAILED = "No se pudo codificar la imagen"
            override val UPDATE_AVAILABLE = "Actualización disponible"
            override val UPDATE_AVAILABLE_MESSAGE =
                "Hay una nueva versión de JDER. Al actualizar, JDER se cierra y se vuelve a " +
                    "abrir."
            override val UPDATE = "Actualizar"
            override val UPDATE_FAILED = "La actualización ha fallado"
            override val CORRUPTED_DOWNLOAD = "el archivo descargado está dañado"
            override val LATER = "Más tarde"
            override val ABOUT_TEXT =
                "Editor de diagramas Entidad-Relación, esquemas relacionales, diagramas de " +
                    "clases, de casos de uso, de secuencia, lógicos y máquinas de estados finitos de " +
                    "Mealy y de Moore.\n\nReescritura completa en Kotlin y Compose del software " +
                    "original creado por Alessandro Ballini y mantenido posteriormente por Gianvito " +
                    "Pio.\n\nLicencia MIT"

            override fun gitHubStatus(code: Int) = "GitHub ha respondido con el código $code"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "Clase"
            override val INTERFACE = "Interfaz"
            override val ENUM = "Enum"
            override val ENUMERATION = "Enumeración"
            override val ABSTRACT_CLASS = "Clase abstracta"
            override val NEW_CLASS = "NuevaClase"
            override val NEW_INTERFACE = "NuevaInterfaz"
            override val NEW_ENUM = "NuevoEnum"
            override val CREATE_CLASS = "Crear clase"
            override val CREATE_INTERFACE = "Crear interfaz"
            override val CREATE_ENUM = "Crear enum"
            override val CREATE_CLASS_RELATION =
                "Crear relación (haz clic en la clase de origen y luego en la de destino)"
            override val CLASS_ACTIONS = "Acciones de clase"
            override val CLASS_PROPERTIES = "Propiedades de clase"
            override val CLASS_UPDATED = "Clase modificada"
            override val CLASS_DELETED = "Clase eliminada"
            override val CLASS_ABSTRACT = "Abstracta"
            override val METHOD_ABSTRACT = "Abstracto"
            override val STATIC = "Estático"
            override val VISIBILITY = "Visibilidad"
            override val PUBLIC = "Público"
            override val PRIVATE = "Privado"
            override val PROTECTED = "Protegido"
            override val METHODS = "Métodos"
            override val EDIT_METHOD = "Editar método"
            override val METHOD_ADDED = "Método añadido"
            override val EDIT_MEMBER = "Editar miembro"
            override val DELETE_MEMBER = "Eliminar miembro"
            override val MEMBER_UPDATED = "Miembro modificado"
            override val MEMBER_DELETED = "Miembro eliminado"
            override val SOURCE_MULTIPLICITY = "Multiplicidad de origen"
            override val TARGET_MULTIPLICITY = "Multiplicidad de destino"
            override val SOURCE_MULTIPLICITY_SHORT = "Mult. origen"
            override val TARGET_MULTIPLICITY_SHORT = "Mult. destino"
            override val AGGREGATION = "Agregación"
            override val COMPOSITION = "Composición"
            override val INHERITANCE = "Herencia"
            override val REALIZATION = "Realización"
            override val DEPENDENCY = "Dependencia"
            override val CLASS_EMPTY_HINT =
                "Elige Clase, Interfaz, Enum o Nota en la barra de herramientas y haz clic en el " +
                    "lienzo"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                Uso: java -jar JDER.jar [--json <archivo.json>] [--png <archivo.png>]

                Opciones:
                  --json <archivo>  abre el diagrama guardado en el archivo JSON, en la pestaña de su tipo
                                    (si el archivo no existe o no se reconoce el tipo, este se elige al
                                    iniciar; un archivo nuevo se guarda con el primer cambio)
                  --png <archivo>   guarda el diagrama como imagen PNG y la actualiza automáticamente
                                    con cada cambio
                  -h, --help        muestra este mensaje y sale

                Si falta, se añade la extensión .json o .png al nombre del archivo.

                Ejemplo:
                  java -jar JDER.jar --json diagrama.json --png diagrama.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "no se puede abrir el archivo JSON"

            override fun unexpectedArgument(argument: String) = "Argumento inesperado: $argument"

            override fun unknownOption(option: String) = "Opción desconocida: $option"

            override fun missingFileAfter(option: String) = "Falta el archivo después de $option"

            override fun repeatedOption(option: String) =
                "Opción $option repetida: se usa el primer archivo"

            override fun isFolder(path: String) = "$path es una carpeta"

            override fun missingFolder(path: String) = "la carpeta $path no existe"

            override fun optionIgnored(option: String, reason: String) =
                "Opción $option ignorada: $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "Añadir"
            override val CANCEL = "Cancelar"
            override val CLOSE = "Cerrar"
            override val CONFIRM = "Confirmar"
            override val COPY = "Copiar"
            override val COPY_FAILED = "No se pudo copiar al portapapeles"
            override val DELETE = "Eliminar"
            override val EDIT_PROPERTIES = "Editar propiedades"
            override val EDIT_TEXT = "Editar texto"
            override val NAME = "Nombre"
            override val NOTE = "Nota"
            override val OK = "Aceptar"
            override val SAVE = "Guardar"
            override val YES = "Sí"
            override val NO = "No"
            override val ADD_ATTRIBUTE = "Añadir atributo"
            override val ADD_COLUMN = "Añadir columna"
            override val ADD_METHOD = "Añadir método"
            override val CREATE_NOTE = "Crear nota"
            override val RELATION = "Relación"
            override val TYPE = "Tipo"
            override val FROM = "Desde"
            override val TO = "Hasta"
            override val LABEL = "Etiqueta"
            override val DOCUMENTATION = "Documentación"
            override val WIDTH = "Anchura"
            override val HEIGHT = "Altura"
            override val SIZE = "Tamaño"
            override val PROPERTIES = "Propiedades"
            override val CLOSE_PROPERTIES_PANEL = "Cerrar el panel de propiedades"
            override val REVERSE_DIRECTION = "Invertir dirección"
            override val NEW_NOTE = "Nueva nota"
            override val NOTE_ACTIONS = "Acciones de nota"
            override val NOTE_PROPERTIES = "Propiedades de nota"
            override val NOTE_TEXT = "Texto"
            override val NOTE_UPDATED = "Nota modificada"
            override val NOTE_DELETED = "Nota eliminada"
            override val RELATION_ACTIONS = "Acciones de relación"
            override val RELATION_TYPE = "Tipo de relación"
            override val EDIT_RELATION = "Editar relación"
            override val RELATION_CREATED = "Relación creada"
            override val RELATION_UPDATED = "Relación modificada"
            override val RELATION_DELETED = "Relación eliminada"
            override val ASSOCIATION = "Asociación"
            override val PRIMARY_KEY = "Clave primaria"
            override val ATTRIBUTES = "Atributos"
            override val EDIT_ATTRIBUTE = "Editar atributo"
            override val DELETE_ATTRIBUTE = "Eliminar atributo"
            override val ATTRIBUTE_ADDED = "Atributo añadido"
            override val ATTRIBUTE_UPDATED = "Atributo modificado"
            override val ATTRIBUTE_DELETED = "Atributo eliminado"

            override fun yesNo(value: Boolean) = if (value) "sí" else "no"

            override fun example(value: String) = "p. ej. $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "Diagrama E/R"
            override val RELATIONAL_SCHEMA = "Esquema relacional"
            override val CLASS_DIAGRAM = "Diagrama de clases"
            override val USE_CASE_DIAGRAM = "Casos de uso"
            override val SEQUENCE_DIAGRAM = "Diagrama de secuencia"
            override val LOGIC_DIAGRAM = "Diagrama lógico"
            override val MEALY_MACHINE = "Máquina de Mealy"
            override val MOORE_MACHINE = "Máquina de Moore"
            override val AN_ER_DIAGRAM = "un diagrama E/R"
            override val A_RELATIONAL_SCHEMA = "un esquema relacional"
            override val A_CLASS_DIAGRAM = "un diagrama de clases"
            override val A_USE_CASE_DIAGRAM = "un diagrama de casos de uso"
            override val A_SEQUENCE_DIAGRAM = "un diagrama de secuencia"
            override val A_LOGIC_DIAGRAM = "un diagrama lógico"
            override val A_MEALY_MACHINE = "una máquina de Mealy"
            override val A_MOORE_MACHINE = "una máquina de Moore"
            override val NEW_ER_DIAGRAM = "Nuevo diagrama E/R"
            override val NEW_ER_DIAGRAM_NAME = "Nuevo diagrama E-R"
            override val NEW_RELATIONAL_SCHEMA = "Nuevo esquema relacional"
            override val NEW_CLASS_DIAGRAM = "Nuevo diagrama de clases"
            override val NEW_USE_CASE_DIAGRAM = "Nuevo diagrama de casos de uso"
            override val NEW_SEQUENCE_DIAGRAM = "Nuevo diagrama de secuencia"
            override val NEW_LOGIC_DIAGRAM = "Nuevo diagrama lógico"
            override val NEW_MEALY_MACHINE = "Nueva máquina de Mealy"
            override val NEW_MOORE_MACHINE = "Nueva máquina de Moore"
            override val CHOOSE_DIAGRAM_TYPE = "Elige el tipo de diagrama"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "el archivo contiene $found: ábrelo desde la pestaña «$foundTab» en lugar de " +
                    "«$expectedTab»"
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "Entidad"
            override val NEW_ENTITY = "Nueva entidad"
            override val NEW_RELATIONSHIP = "Nueva relación"
            override val CREATE_ENTITY = "Crear entidad"
            override val CREATE_RELATIONSHIP = "Crear relación"
            override val ENTITY_ACTIONS = "Acciones de entidad"
            override val ENTITY_PROPERTIES = "Propiedades de entidad"
            override val RELATIONSHIP_PROPERTIES = "Propiedades de relación"
            override val ENTITY_UPDATED = "Entidad modificada"
            override val ENTITY_DELETED = "Entidad eliminada"
            override val UNKNOWN_ENTITY = "Entidad desconocida"
            override val WEAK_ENTITY = "Entidad débil"
            override val WEAK = "Débil"
            override val STRONG = "Fuerte"
            override val CONNECTIONS = "Conexiones"
            override val CARDINALITY = "Cardinalidad"
            override val ROLE = "Rol"
            override val OPTIONAL_ROLE = "Rol (opcional)"
            override val ADD_CONNECTION = "Añadir conexión"
            override val CREATE_CONNECTION = "Crear conexión"
            override val EDIT_CONNECTION = "Editar conexión"
            override val DELETE_CONNECTION = "Eliminar conexión"
            override val CONNECTION_CREATED = "Conexión creada"
            override val CONNECTION_UPDATED = "Conexión modificada"
            override val CONNECTION_DELETED = "Conexión eliminada"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "Convertir en entidad asociativa"
            override val RELATIONSHIP_CONVERTED = "Relación convertida en entidad asociativa"
            override val NO_ENTITIES_YET =
                "El diagrama aún no tiene entidades: crea una antes de añadir conexiones."
            override val ALL_ENTITIES_CONNECTED =
                "Todas las entidades ya están conectadas dos veces a esta relación."
            override val NO_ENTITY_AVAILABLE = "No hay ninguna entidad disponible."
            override val KEY_ATTRIBUTES_HINT =
                "Los atributos de tipo Clave son siempre claves primarias"
            override val MULTIPLICITY_EXAMPLE = "Multiplicidad (p. ej. 1..N, 0..N)"
            override val COMPONENTS = "Componentes"
            override val ADD_COMPONENT = "Añadir componente"
            override val REMOVE_COMPONENT = "Quitar componente"
            override val COMPONENT_NAME = "Nombre del componente"
            override val NO_COMPONENTS = "Sin componentes. Añade componentes al atributo compuesto."
            override val NORMAL = "Normal"
            override val KEY = "Clave"
            override val MULTIVALUED = "Multivaluado"
            override val DERIVED = "Derivado"
            override val COMPOSITE = "Compuesto"
            override val ER_EMPTY_HINT =
                "Elige Entidad, Relación o Nota en la barra de herramientas y haz clic en el " +
                    "lienzo.\nPara conectar una relación con las entidades, selecciónala y usa " +
                    "Añadir conexión en el panel de propiedades o en el menú contextual."
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "Abrir diagrama"
            override val SAVE_DIAGRAM = "Guardar diagrama"
            override val EXPORT_PNG = "Exportar como PNG"
            override val NEW_DIAGRAM_CREATED = "Nuevo diagrama creado"
            override val NOTHING_TO_EXPORT = "El diagrama está vacío: no hay nada que exportar"
            override val ACTION_UNDONE = "Acción deshecha"
            override val ACTION_REDONE = "Acción rehecha"
            override val SAVE_FAILED = "Error al guardar"
            override val AUTO_SAVE_FAILED = "Error en el guardado automático"
            override val EXPORT_FAILED = "Error al exportar"
            override val AUTO_EXPORT_FAILED = "Error en la exportación automática"
            override val LOAD_FAILED = "Error al cargar"
            override val AUTO_SAVE_DISABLED = "Guardado automático desactivado"
            override val AUTO_EXPORT_DISABLED = "Exportación automática desactivada"

            override fun diagramSaved(fileName: String) = "Diagrama guardado: $fileName"

            override fun diagramLoaded(fileName: String) = "Diagrama cargado: $fileName"

            override fun imageSaved(fileName: String) = "Imagen guardada: $fileName"

            override fun autoSaveEnabled(fileName: String) =
                "Guardado automático activado: $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "Guardado automático en el navegador activado: $fileName"

            override fun diagramRestored(fileName: String) =
                "Diagrama restaurado desde el navegador: $fileName"

            override fun autoExportEnabled(fileName: String) =
                "Exportación automática activada: $fileName"

            override val CONFIRM_EXIT_TITLE = "Confirmar salida"
            override val CONFIRM_EXIT_MESSAGE =
                "Hay cambios sin guardar. ¿Quieres salir de todos modos?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "Confirmar nuevo diagrama"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE =
                "Hay cambios sin guardar. ¿Quieres crear un nuevo diagrama de todos modos?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "Confirmar apertura"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE =
                "Hay cambios sin guardar. ¿Quieres abrir otro diagrama de todos modos?"
            override val OPEN = "Abrir"
            override val OVERWRITE = "Sobrescribir"
            override val PATH = "Ruta"
            override val FILE_NAME = "Nombre del archivo"
            override val PARENT_FOLDER = "Carpeta superior"
            override val RELOAD = "Recargar"
            override val SHOW_ONLY_JSON = "Mostrar solo archivos JSON"
            override val EMPTY_FOLDER = "Carpeta vacía"
            override val UNREADABLE_FOLDER = "No se puede leer la carpeta"
            override val INVALID_PATH = "Ruta no válida"
            override val PATH_NOT_FOUND = "La ruta indicada no existe."
            override val PATH_NOT_FOLDER = "La ruta indicada no es una carpeta."
            override val FOLDER_ACCESS_DENIED = "No tienes permiso para acceder a esta carpeta."
            override val FILE_NAME_REQUIRED = "Introduce un nombre para el archivo"
            override val FILE_NAME_INVALID = "El nombre del archivo contiene caracteres no válidos"
            override val CONFIRM_OVERWRITE = "Confirmar sobrescritura"

            override fun fileExists(fileName: String) =
                "El archivo «$fileName» ya existe. ¿Quieres sobrescribirlo?"

            override fun cannotOpen(target: String) = "No se puede abrir $target"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "Entrada"
            override val OUTPUT = "Salida"
            override val INPUTS = "Entradas"
            override val INPUT_KIND = "entrada"
            override val OUTPUT_KIND = "salida"
            override val LOGIC_GATES = "Puertas lógicas"
            override val WIRE = "Cable"
            override val COMPONENT = "Componente"
            override val INPUT_TOOL = "Entrada (haz clic en el valor para conmutarlo)"
            override val WIRE_TOOL =
                "Cable (haz clic en el origen y luego en el destino, o arrastra desde un pin)"
            override val INPUT_ACTIONS = "Acciones de entrada"
            override val OUTPUT_ACTIONS = "Acciones de salida"
            override val GATE_ACTIONS = "Acciones de puerta lógica"
            override val WIRE_ACTIONS = "Acciones de cable"
            override val INPUT_PROPERTIES = "Propiedades de entrada"
            override val OUTPUT_PROPERTIES = "Propiedades de salida"
            override val GATE_PROPERTIES = "Propiedades de puerta lógica"
            override val TOGGLE_VALUE = "Conmutar valor"
            override val ADD_INPUT = "Añadir entrada"
            override val REMOVE_INPUT = "Quitar entrada"
            override val DELETE_WIRE = "Eliminar cable"
            override val TRUTH_TABLE = "Tabla de verdad"
            override val TRUTH_TABLE_ELLIPSIS = "Tabla de verdad..."
            override val SHOW_SIMULATION = "Mostrar los valores de la simulación"
            override val HIDE_SIMULATION = "Ocultar los valores de la simulación"
            override val SHOW_SIMULATION_MENU = "Mostrar valores de la simulación"
            override val CIRCUIT_OSCILLATES =
                "El circuito oscila: algunos valores no se pueden determinar"
            override val COMPONENT_UPDATED = "Componente modificado"
            override val INPUT_DELETED = "Entrada eliminada"
            override val OUTPUT_DELETED = "Salida eliminada"
            override val GATE_DELETED = "Puerta eliminada"
            override val WIRE_CREATED = "Cable creado"
            override val WIRE_DELETED = "Cable eliminado"
            override val INVALID_WIRE = "Cable no válido"
            override val VALUE = "Valor"
            override val CURRENT_VALUE = "Valor actual"
            override val HIGH_VALUE = "1 (alto)"
            override val LOW_VALUE = "0 (bajo)"
            override val UNDEFINED_VALUE = "indefinido"
            override val INPUT_COUNT = "Número de entradas"
            override val GATE_TYPE = "Tipo de puerta"
            override val GATE_LABEL_EXAMPLE = "Opcional, p. ej. U1"
            override val BOOLEAN_EXPRESSION = "Expresión booleana"
            override val EXPRESSIONS = "Expresiones"
            override val TRUTH_TABLE_NEEDS_OUTPUT =
                "Añade al menos una salida al circuito para calcular la tabla de verdad."
            override val LOGIC_EMPTY_HINT =
                "Elige una entrada, una salida o una puerta lógica en la barra de herramientas y " +
                    "haz clic en el lienzo.\nPara conectar dos elementos, arrastra de un pin a otro."

            override fun gate(gate: String) = "Puerta $gate"

            override fun logicGateKind(gate: String) = "puerta lógica $gate"

            override fun inputNumber(number: Int) = "entrada $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "El circuito tiene $count entradas: la tabla de verdad admite como máximo $max."
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "Idioma"
            override val LANGUAGE_SAVE_FAILED = "No se pudo guardar el idioma elegido"
            override val THEME_SAVE_FAILED = "No se pudo guardar el tema elegido"
            override val FILE = "Archivo"
            override val EDIT = "Editar"
            override val VIEW = "Ver"
            override val TOOLS = "Herramientas"
            override val ELEMENT = "Elemento"
            override val HELP = "Ayuda"
            override val EXPORT = "Exportar"
            override val NEW_DIAGRAM = "Nuevo diagrama"
            override val OPEN_DIAGRAM_ELLIPSIS = "Abrir diagrama..."
            override val SAVE_AS_ELLIPSIS = "Guardar como..."
            override val EXPORT_PNG_ELLIPSIS = "Exportar como PNG..."
            override val AUTO_SAVE = "Guardado automático"
            override val AUTO_EXPORT = "Exportación automática"
            override val EXIT = "Salir"
            override val UNDO = "Deshacer"
            override val REDO = "Rehacer"
            override val DELETE_SELECTED = "Eliminar el elemento seleccionado"
            override val DELETE_KEY = "Supr"
            override val ZOOM_IN = "Acercar"
            override val ZOOM_OUT = "Alejar"
            override val RESET_ZOOM = "Restablecer zoom"
            override val DARK_THEME = "Tema oscuro"
            override val COLOR_PALETTE = "Paleta de colores"
            override val FULL_SCREEN = "Pantalla completa"
            override val SELECT_AND_MOVE = "Seleccionar y mover"
            override val NO_ELEMENT_SELECTED = "Ningún elemento seleccionado"
            override val USER_GUIDE = "Guía del usuario"
            override val WEBSITE = "Sitio web de JDER"
            override val REPORT_ISSUE = "Informar de un problema"
            override val CONTACT_SUPPORT = "Contactar con soporte"
            override val SOURCE_CODE = "Código fuente"
            override val ABOUT = "Acerca de JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "Tabla"
            override val NEW_TABLE = "NuevaTabla"
            override val CREATE_TABLE = "Crear tabla"
            override val TABLE_ACTIONS = "Acciones de tabla"
            override val TABLE_PROPERTIES = "Propiedades de tabla"
            override val TABLE_UPDATED = "Tabla modificada"
            override val TABLE_DELETED = "Tabla eliminada"
            override val COLUMNS = "Columnas"
            override val EDIT_COLUMN = "Editar columna"
            override val DELETE_COLUMN = "Eliminar columna"
            override val COLUMN_ADDED = "Columna añadida"
            override val COLUMN_UPDATED = "Columna modificada"
            override val COLUMN_DELETED = "Columna eliminada"
            override val FOREIGN_KEY = "Clave foránea"
            override val FOREIGN_KEYS = "Claves foráneas"
            override val NEW_FOREIGN_KEY = "Nueva clave foránea"
            override val CREATE_FOREIGN_KEY = "Crear clave foránea"
            override val ADD_FOREIGN_KEY = "Añadir clave foránea"
            override val DELETE_FOREIGN_KEY = "Eliminar clave foránea"
            override val FOREIGN_KEY_ACTIONS = "Acciones de clave foránea"
            override val FOREIGN_KEY_CREATED = "Clave foránea creada"
            override val FOREIGN_KEY_DELETED = "Clave foránea eliminada"
            override val FOREIGN_KEY_TARGET = "Clave foránea hacia"
            override val FOREIGN_KEY_REQUIREMENT =
                "Para crear una clave foránea se necesita en alguna tabla una columna de clave " +
                    "primaria o con valor único"
            override val PRIMARY_KEY_DETAIL = "Clave primaria"
            override val PRIMARY_KEY_TAG = "clave primaria"
            override val NO_PRIMARY_KEY = "ninguna"
            override val NO_REFERENCE = "Ninguna"
            override val UNIQUE_TAG = "única"
            override val OPTIONAL_TAG = "opcional"
            override val OPTIONAL = "Opcional"
            override val NULLABLE = "Opcional (admite NULL)"
            override val UNIQUE_VALUE = "Valor único"
            override val REFERENCED_TABLE = "Tabla referenciada"
            override val PART_OF_PRIMARY_KEY = "Parte de la clave primaria"
            override val RELATIONAL_EMPTY_HINT =
                "Elige Tabla o Nota en la barra de herramientas y haz clic en el lienzo.\nPara " +
                    "conectar dos tablas, elige Clave foránea y haz clic primero en la tabla que " +
                    "referencia y luego en la referenciada."

            override fun references(column: String) = "referencia a $column"

            override fun columnFor(column: String) = "Columna para $column"

            override fun tableWithoutPrimaryKey(table: String) =
                "La tabla «$table» no tiene clave primaria: añade una antes de crear la clave " +
                    "foránea"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "La columna $column referencia una tabla inexistente: $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "La columna $column referencia una columna inexistente: $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "Objeto"
            override val LIFELINE = "Línea de vida"
            override val MESSAGE = "Mensaje"
            override val FRAGMENT = "Fragmento"
            override val STEREOTYPES = "Estereotipos"
            override val CREATE_OBJECT = "Crear objeto"
            override val CREATE_BOUNDARY = "Crear boundary"
            override val CREATE_CONTROL = "Crear control"
            override val CREATE_ENTITY_LIFELINE = "Crear entity"
            override val CREATE_MESSAGE = "Crear mensaje"
            override val CREATE_FRAGMENT = "Crear fragmento combinado (alt, opt, loop...)"
            override val LIFELINE_ACTIONS = "Acciones de línea de vida"
            override val MESSAGE_ACTIONS = "Acciones de mensaje"
            override val FRAGMENT_ACTIONS = "Acciones de fragmento"
            override val LIFELINE_PROPERTIES = "Propiedades de línea de vida"
            override val FRAGMENT_PROPERTIES = "Propiedades de fragmento"
            override val NEW_MESSAGE = "Nuevo mensaje"
            override val EDIT_MESSAGE = "Editar mensaje"
            override val LIFELINE_UPDATED = "Línea de vida modificada"
            override val MESSAGE_CREATED = "Mensaje creado"
            override val MESSAGE_UPDATED = "Mensaje modificado"
            override val FRAGMENT_UPDATED = "Fragmento modificado"
            override val LIFELINE_DELETED = "Línea de vida eliminada"
            override val MESSAGE_DELETED = "Mensaje eliminado"
            override val FRAGMENT_DELETED = "Fragmento eliminado"
            override val MESSAGES_SENT = "Mensajes enviados"
            override val MESSAGES_RECEIVED = "Mensajes recibidos"
            override val CONDITION = "Condición"
            override val DEFAULT_CONDITION = "condición"
            override val INTERACTION = "Interacción"
            override val REFERENCED_INTERACTION = "Interacción referenciada"
            override val OPERANDS = "Operandos"
            override val ADDITIONAL_OPERANDS = "Operandos adicionales"
            override val ADD_OPERAND = "Añadir operando"
            override val REMOVE_OPERAND = "Quitar operando"
            override val LIFELINE_NAME_EXAMPLE = "p. ej. c : Carrito"
            override val MESSAGE_LABEL_EXAMPLE = "p. ej. login(usuario, contraseña)"
            override val REFERENCE_EXAMPLE = "p. ej. Iniciar sesión"
            override val CONDITION_EXAMPLE = "p. ej. usuario registrado"
            override val SYNCHRONOUS = "Síncrono"
            override val ASYNCHRONOUS = "Asíncrono"
            override val REPLY = "Respuesta"
            override val CREATION = "Creación"
            override val DESTRUCTION = "Destrucción"
            override val ALTERNATIVE = "Alternativa"
            override val OPTION = "Opción"
            override val LOOP = "Bucle"
            override val PARALLEL = "Paralelo"
            override val BREAK = "Interrupción"
            override val CRITICAL_REGION = "Región crítica"
            override val REFERENCE = "Referencia"
            override val SEQUENCE_EMPTY_HINT =
                "Elige Actor, Objeto u otro participante en la barra de herramientas y haz clic " +
                    "en el lienzo.\nPara crear un mensaje, elige Mensaje y haz clic primero en la " +
                    "línea de vida emisora y luego en la receptora, o arrastra de una línea a otra."

            override fun messageMissingSource(message: String, source: String) =
                "El mensaje $message tiene un origen inexistente: $source"

            override fun messageMissingTarget(message: String, target: String) =
                "El mensaje $message tiene un destino inexistente: $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "Estado"
            override val TRANSITION = "Transición"
            override val CREATE_STATE = "Crear estado"
            override val CREATE_TRANSITION =
                "Crear transición (haz clic en el estado de partida y luego en el de llegada, o " +
                    "arrastra desde el borde de un estado)"
            override val STATE_ACTIONS = "Acciones de estado"
            override val TRANSITION_ACTIONS = "Acciones de transición"
            override val STATE_PROPERTIES = "Propiedades de estado"
            override val TRANSITION_PROPERTIES = "Propiedades de transición"
            override val NEW_TRANSITION = "Nueva transición"
            override val STATE_UPDATED = "Estado modificado"
            override val TRANSITION_CREATED = "Transición creada"
            override val TRANSITION_UPDATED = "Transición modificada"
            override val STATE_DELETED = "Estado eliminado"
            override val TRANSITION_DELETED = "Transición eliminada"
            override val EDIT_TRANSITION = "Editar transición"
            override val DELETE_TRANSITION = "Eliminar transición"
            override val SET_INITIAL_STATE = "Establecer como estado inicial"
            override val SET_FINAL_STATE = "Establecer como estado final"
            override val REMOVE_FROM_FINAL_STATES = "Quitar de los estados finales"
            override val INITIAL_STATE_SET = "Estado inicial establecido"
            override val FINAL_STATE_SET = "Estado final establecido"
            override val STATE_REMOVED_FROM_FINAL = "Estado quitado de los estados finales"
            override val RESET_SHAPE = "Restablecer forma"
            override val INITIAL = "Inicial"
            override val FINAL = "Final"
            override val INITIAL_STATE = "Estado inicial"
            override val FINAL_STATE = "Estado final"
            override val NEXT_STATE = "Estado siguiente"
            override val UNKNOWN_STATE = "Estado desconocido"
            override val OUTGOING_TRANSITIONS = "Transiciones salientes"
            override val DUPLICATE_STATE_NAME = "Ya existe un estado con este nombre"
            override val MOORE_STATE_OUTPUT_HINT =
                "En una máquina de Moore la salida depende solo del estado."
            override val MEALY_TRANSITION_OUTPUT_HINT =
                "En una máquina de Mealy la salida depende del estado y de la entrada: se " +
                    "escribe como entrada/salida."
            override val FINAL_STATES_HINT =
                "Opcional: en la definición clásica, las máquinas de Mealy y de Moore no tienen " +
                    "estados finales."
            override val MULTIPLE_INPUTS_HINT =
                "Separa con una coma varias entradas con el mismo efecto, p. ej. 0,1"
            override val TRANSITION_TABLE = "Tabla de transición"
            override val TRANSITION_TABLE_TITLE = "Tabla de transición"
            override val TRANSITION_TABLE_ELLIPSIS = "Tabla de transición..."
            override val NO_STATES_FOR_TABLE =
                "Añade al menos un estado para construir la tabla de transición."
            override val MEALY_TABLE_HINT =
                "Cada celda indica el estado siguiente y la salida (estado/salida) para el " +
                    "estado de la fila y la entrada de la columna."
            override val MOORE_TABLE_HINT =
                "Cada celda indica el estado siguiente para el estado de la fila y la entrada de " +
                    "la columna; la salida depende solo del estado."
            override val INITIAL_AND_FINAL_MARKS_HINT =
                "El estado inicial se marca con →, los finales con *."
            override val INITIAL_MARK_HINT = "El estado inicial se marca con →."
            override val TO_CHECK = "Por revisar"
            override val SIMULATE_SEQUENCE = "Simular una secuencia de entradas"
            override val SIMULATE_SEQUENCE_TITLE = "Simular una secuencia"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "Simular una secuencia..."
            override val INPUT_SEQUENCE = "Secuencia de entrada"
            override val OUTPUT_SEQUENCE = "Secuencia de salida"
            override val REACHED_STATE = "Estado alcanzado"
            override val SEPARATE_SYMBOLS_HINT = "Separa los símbolos con espacios o comas."
            override val SEQUENCE_STOPPED =
                "Secuencia rechazada: la máquina se detiene antes del final"
            override val OUTCOME = "Resultado"
            override val ACCEPTED = "aceptada"
            override val REJECTED = "rechazada"
            override val SET_INITIAL_STATE_FIRST =
                "Establece primero el estado inicial de la máquina."
            override val MEALY_EMPTY_HINT =
                "En una máquina de Mealy la salida se escribe en las transiciones, como " +
                    "entrada/salida."
            override val MOORE_EMPTY_HINT =
                "En una máquina de Moore la salida se escribe en los estados, debajo del nombre."
            override val STATE_MACHINE_EMPTY_HINT =
                "Elige Estado en la barra de herramientas y haz clic en el lienzo.\nPara crear " +
                    "una transición, arrastra desde el borde de un estado hasta el de llegada " +
                    "(incluso el mismo)."

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "Transiciones salientes: $outgoing, entrantes: $incoming"

            override fun towards(state: String) = "hacia $state"

            override fun transitionBetween(source: String, target: String) = "De $source a $target"

            override fun selfTransition(state: String) = "De $state a sí mismo"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state ya tiene una transición con la entrada $inputs: la máquina no será " +
                    "determinista"

            override fun typeSymbolsHint(example: String) =
                "Escribe los símbolos uno tras otro (p. ej. $example); los espacios y las comas " +
                    "se ignoran."

            override fun sequenceAccepted(state: String) =
                "Secuencia aceptada: $state es un estado final"

            override fun sequenceRejected(state: String) =
                "Secuencia rechazada: $state no es un estado final"

            override fun missingInitialState(action: String) =
                "Falta el estado inicial: selecciona uno y usa «$action»."

            override fun stateWithInput(state: String, input: String) =
                "$state con la entrada $input"

            override fun nondeterministicTransitions(cases: String) =
                "Varias transiciones con la misma entrada (la máquina no es determinista): " +
                    "$cases"

            override fun undefinedTransitions(cases: String) = "Transiciones no definidas: $cases"

            override fun transitionsWithoutInput(transitions: String) =
                "Transiciones sin entrada: $transitions"

            override fun statesWithoutOutput(states: String) = "Estados sin salida: $states"

            override fun transitionsWithoutOutput(transitions: String) =
                "Transiciones sin salida: $transitions"

            override fun unreachableStates(states: String) =
                "Estados inalcanzables desde el estado inicial: $states"

            override fun andOthers(listed: String, others: Int) = "$listed y $others más"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step: del estado $state no sale ninguna transición con la entrada " +
                    "$input."

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step: del estado $state salen varias transiciones con la entrada $input " +
                    "(la máquina no es determinista)."

            override fun transitionToMissingState(step: Int) =
                "t = $step: la transición lleva a un estado inexistente."

            override fun missingInitialStateId(state: String) =
                "El estado inicial no existe: $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "La transición $transition parte de un estado inexistente: $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "La transición $transition llega a un estado inexistente: $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "Actor"
            override val USE_CASE = "Caso de uso"
            override val SYSTEM = "Sistema"
            override val NEW_ACTOR = "Nuevo actor"
            override val NEW_USE_CASE = "Nuevo caso de uso"
            override val CREATE_ACTOR = "Crear actor"
            override val CREATE_USE_CASE = "Crear caso de uso"
            override val CREATE_SYSTEM = "Crear sistema"
            override val CREATE_USE_CASE_RELATION =
                "Crear relación (haz clic en el elemento de origen y luego en el de destino)"
            override val ACTOR_ACTIONS = "Acciones de actor"
            override val USE_CASE_ACTIONS = "Acciones de caso de uso"
            override val SYSTEM_ACTIONS = "Acciones de sistema"
            override val ACTOR_PROPERTIES = "Propiedades de actor"
            override val USE_CASE_PROPERTIES = "Propiedades de caso de uso"
            override val SYSTEM_PROPERTIES = "Propiedades de sistema"
            override val ACTOR_UPDATED = "Actor modificado"
            override val USE_CASE_UPDATED = "Caso de uso modificado"
            override val SYSTEM_UPDATED = "Sistema modificado"
            override val ACTOR_DELETED = "Actor eliminado"
            override val USE_CASE_DELETED = "Caso de uso eliminado"
            override val SYSTEM_DELETED = "Sistema eliminado"
            override val EDIT_NAME = "Editar nombre"
            override val EDIT_TYPE = "Editar tipo"
            override val EDIT_RELATION_TYPE = "Editar tipo de relación"
            override val GENERALIZATION = "Generalización"
            override val UNKNOWN_ELEMENT = "Elemento desconocido"
            override val USE_CASE_EMPTY_HINT =
                "Elige Actor, Caso de uso, Sistema o Nota en la barra de herramientas y haz clic " +
                    "en el lienzo"
        }
}
