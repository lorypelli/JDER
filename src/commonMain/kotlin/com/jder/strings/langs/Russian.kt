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

object Russian : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "Не удалось загрузить шрифт символов"
            override val READ_ONLY_FILE = "файл доступен только для чтения"
            override val IMAGE_ENCODING_FAILED = "Не удалось закодировать изображение"
            override val UPDATE_AVAILABLE = "Доступно обновление"
            override val UPDATE_AVAILABLE_MESSAGE =
                "Доступна новая версия JDER. При обновлении JDER закроется и откроется снова."
            override val UPDATE = "Обновить"
            override val UPDATE_FAILED = "Не удалось обновить"
            override val CORRUPTED_DOWNLOAD = "загруженный файл повреждён"
            override val LATER = "Позже"
            override val ABOUT_TEXT =
                "Редактор диаграмм «сущность-связь», реляционных схем, диаграмм классов, " +
                    "вариантов использования, последовательности, логических схем и конечных " +
                    "автоматов Мили и Мура.\n\nПолностью переписанная на Kotlin и Compose версия " +
                    "программы, созданной Алессандро Баллини и позднее поддерживавшейся Джанвито " +
                    "Пио.\n\nЛицензия MIT"

            override fun gitHubStatus(code: Int) = "GitHub ответил кодом $code"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "Класс"
            override val INTERFACE = "Интерфейс"
            override val ENUM = "Перечисление"
            override val ENUMERATION = "Перечисление"
            override val ABSTRACT_CLASS = "Абстрактный класс"
            override val NEW_CLASS = "НовыйКласс"
            override val NEW_INTERFACE = "НовыйИнтерфейс"
            override val NEW_ENUM = "НовоеПеречисление"
            override val CREATE_CLASS = "Создать класс"
            override val CREATE_INTERFACE = "Создать интерфейс"
            override val CREATE_ENUM = "Создать перечисление"
            override val CREATE_CLASS_RELATION =
                "Создать связь (щёлкните исходный класс, затем целевой)"
            override val CLASS_ACTIONS = "Действия с классом"
            override val CLASS_PROPERTIES = "Свойства класса"
            override val CLASS_UPDATED = "Класс изменён"
            override val CLASS_DELETED = "Класс удалён"
            override val CLASS_ABSTRACT = "Абстрактный"
            override val METHOD_ABSTRACT = "Абстрактный"
            override val STATIC = "Статический"
            override val VISIBILITY = "Видимость"
            override val PUBLIC = "Открытый"
            override val PRIVATE = "Закрытый"
            override val PROTECTED = "Защищённый"
            override val METHODS = "Методы"
            override val EDIT_METHOD = "Изменить метод"
            override val METHOD_ADDED = "Метод добавлен"
            override val EDIT_MEMBER = "Изменить член класса"
            override val DELETE_MEMBER = "Удалить член класса"
            override val MEMBER_UPDATED = "Член класса изменён"
            override val MEMBER_DELETED = "Член класса удалён"
            override val SOURCE_MULTIPLICITY = "Кратность источника"
            override val TARGET_MULTIPLICITY = "Кратность цели"
            override val SOURCE_MULTIPLICITY_SHORT = "Кратн. источника"
            override val TARGET_MULTIPLICITY_SHORT = "Кратн. цели"
            override val AGGREGATION = "Агрегация"
            override val COMPOSITION = "Композиция"
            override val INHERITANCE = "Наследование"
            override val REALIZATION = "Реализация"
            override val DEPENDENCY = "Зависимость"
            override val CLASS_EMPTY_HINT =
                "Выберите класс, интерфейс, перечисление или заметку на панели инструментов и " +
                    "щёлкните по холсту"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                Использование: java -jar JDER.jar [--json <файл.json>] [--png <файл.png>]

                Параметры:
                  --json <файл>  открывает диаграмму из файла JSON на вкладке её типа
                                 (если файла нет или тип не распознан, тип выбирается при запуске;
                                 новый файл сохраняется при первом изменении)
                  --png <файл>   сохраняет диаграмму как изображение PNG и автоматически обновляет его
                                 при каждом изменении
                  -h, --help     показывает эту справку и завершает работу

                Если расширение .json или .png не указано, оно добавляется к имени файла.

                Пример:
                  java -jar JDER.jar --json diagram.json --png diagram.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "не удаётся открыть файл JSON"

            override fun unexpectedArgument(argument: String) = "Неожиданный аргумент: $argument"

            override fun unknownOption(option: String) = "Неизвестный параметр: $option"

            override fun missingFileAfter(option: String) = "После $option не указан файл"

            override fun repeatedOption(option: String) =
                "Параметр $option повторяется: используется первый файл"

            override fun isFolder(path: String) = "$path — это папка"

            override fun missingFolder(path: String) = "папка $path не существует"

            override fun optionIgnored(option: String, reason: String) =
                "Параметр $option пропущен: $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "Добавить"
            override val CANCEL = "Отмена"
            override val CLOSE = "Закрыть"
            override val CONFIRM = "Подтвердить"
            override val COPY = "Копировать"
            override val COPY_FAILED = "Не удалось скопировать в буфер обмена"
            override val DELETE = "Удалить"
            override val EDIT_PROPERTIES = "Изменить свойства"
            override val EDIT_TEXT = "Изменить текст"
            override val NAME = "Имя"
            override val NOTE = "Заметка"
            override val OK = "ОК"
            override val SAVE = "Сохранить"
            override val YES = "Да"
            override val NO = "Нет"
            override val ADD_ATTRIBUTE = "Добавить атрибут"
            override val ADD_COLUMN = "Добавить столбец"
            override val ADD_METHOD = "Добавить метод"
            override val CREATE_NOTE = "Создать заметку"
            override val RELATION = "Связь"
            override val TYPE = "Тип"
            override val FROM = "Откуда"
            override val TO = "Куда"
            override val LABEL = "Подпись"
            override val DOCUMENTATION = "Документация"
            override val WIDTH = "Ширина"
            override val HEIGHT = "Высота"
            override val SIZE = "Размер"
            override val PROPERTIES = "Свойства"
            override val CLOSE_PROPERTIES_PANEL = "Закрыть панель свойств"
            override val REVERSE_DIRECTION = "Изменить направление"
            override val NEW_NOTE = "Новая заметка"
            override val NOTE_ACTIONS = "Действия с заметкой"
            override val NOTE_PROPERTIES = "Свойства заметки"
            override val NOTE_TEXT = "Текст"
            override val NOTE_UPDATED = "Заметка изменена"
            override val NOTE_DELETED = "Заметка удалена"
            override val RELATION_ACTIONS = "Действия со связью"
            override val RELATION_TYPE = "Тип связи"
            override val EDIT_RELATION = "Изменить связь"
            override val RELATION_CREATED = "Связь создана"
            override val RELATION_UPDATED = "Связь изменена"
            override val RELATION_DELETED = "Связь удалена"
            override val ASSOCIATION = "Ассоциация"
            override val PRIMARY_KEY = "Первичный ключ"
            override val ATTRIBUTES = "Атрибуты"
            override val EDIT_ATTRIBUTE = "Изменить атрибут"
            override val DELETE_ATTRIBUTE = "Удалить атрибут"
            override val ATTRIBUTE_ADDED = "Атрибут добавлен"
            override val ATTRIBUTE_UPDATED = "Атрибут изменён"
            override val ATTRIBUTE_DELETED = "Атрибут удалён"

            override fun yesNo(value: Boolean) = if (value) "да" else "нет"

            override fun example(value: String) = "напр. $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "ER-диаграмма"
            override val RELATIONAL_SCHEMA = "Реляционная схема"
            override val CLASS_DIAGRAM = "Диаграмма классов"
            override val USE_CASE_DIAGRAM = "Прецеденты"
            override val SEQUENCE_DIAGRAM = "Последова\u00ADтельность"
            override val LOGIC_DIAGRAM = "Логическая схема"
            override val MEALY_MACHINE = "Автомат Мили"
            override val MOORE_MACHINE = "Автомат Мура"
            override val AN_ER_DIAGRAM = "ER-диаграмму"
            override val A_RELATIONAL_SCHEMA = "реляционную схему"
            override val A_CLASS_DIAGRAM = "диаграмму классов"
            override val A_USE_CASE_DIAGRAM = "диаграмму вариантов использования"
            override val A_SEQUENCE_DIAGRAM = "диаграмму последовательности"
            override val A_LOGIC_DIAGRAM = "логическую схему"
            override val A_MEALY_MACHINE = "автомат Мили"
            override val A_MOORE_MACHINE = "автомат Мура"
            override val NEW_ER_DIAGRAM = "Новая ER-диаграмма"
            override val NEW_ER_DIAGRAM_NAME = "Новая ER-диаграмма"
            override val NEW_RELATIONAL_SCHEMA = "Новая реляционная схема"
            override val NEW_CLASS_DIAGRAM = "Новая диаграмма классов"
            override val NEW_USE_CASE_DIAGRAM = "Новая диаграмма вариантов использования"
            override val NEW_SEQUENCE_DIAGRAM = "Новая диаграмма последовательности"
            override val NEW_LOGIC_DIAGRAM = "Новая логическая схема"
            override val NEW_MEALY_MACHINE = "Новый автомат Мили"
            override val NEW_MOORE_MACHINE = "Новый автомат Мура"
            override val CHOOSE_DIAGRAM_TYPE = "Выберите тип диаграммы"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "файл содержит $found: откройте его на вкладке «$foundTab», а не " +
                    "«$expectedTab»"
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "Сущность"
            override val NEW_ENTITY = "Новая сущность"
            override val NEW_RELATIONSHIP = "Новое отношение"
            override val CREATE_ENTITY = "Создать сущность"
            override val CREATE_RELATIONSHIP = "Создать отношение"
            override val ENTITY_ACTIONS = "Действия с сущностью"
            override val ENTITY_PROPERTIES = "Свойства сущности"
            override val RELATIONSHIP_PROPERTIES = "Свойства отношения"
            override val ENTITY_UPDATED = "Сущность изменена"
            override val ENTITY_DELETED = "Сущность удалена"
            override val UNKNOWN_ENTITY = "Неизвестная сущность"
            override val WEAK_ENTITY = "Слабая сущность"
            override val WEAK = "Слабая"
            override val STRONG = "Сильная"
            override val CONNECTIONS = "Соединения"
            override val CARDINALITY = "Кардинальность"
            override val ROLE = "Роль"
            override val OPTIONAL_ROLE = "Роль (необязательно)"
            override val ADD_CONNECTION = "Добавить соединение"
            override val CREATE_CONNECTION = "Создать соединение"
            override val EDIT_CONNECTION = "Изменить соединение"
            override val DELETE_CONNECTION = "Удалить соединение"
            override val CONNECTION_CREATED = "Соединение создано"
            override val CONNECTION_UPDATED = "Соединение изменено"
            override val CONNECTION_DELETED = "Соединение удалено"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "Преобразовать в ассоциативную сущность"
            override val RELATIONSHIP_CONVERTED = "Отношение преобразовано в ассоциативную сущность"
            override val NO_ENTITIES_YET =
                "На диаграмме пока нет сущностей: создайте хотя бы одну, прежде чем добавлять " +
                    "соединения."
            override val ALL_ENTITIES_CONNECTED =
                "Все сущности уже дважды соединены с этим отношением."
            override val NO_ENTITY_AVAILABLE = "Нет доступных сущностей."
            override val KEY_ATTRIBUTES_HINT =
                "Атрибуты типа «Ключ» всегда являются первичными ключами"
            override val MULTIPLICITY_EXAMPLE = "Кратность (напр. 1..N, 0..N)"
            override val COMPONENTS = "Компоненты"
            override val ADD_COMPONENT = "Добавить компонент"
            override val REMOVE_COMPONENT = "Убрать компонент"
            override val COMPONENT_NAME = "Имя компонента"
            override val NO_COMPONENTS = "Нет компонентов. Добавьте компоненты в составной атрибут."
            override val NORMAL = "Обычный"
            override val KEY = "Ключ"
            override val MULTIVALUED = "Многозначный"
            override val DERIVED = "Производный"
            override val COMPOSITE = "Составной"
            override val ER_EMPTY_HINT =
                "Выберите сущность, отношение или заметку на панели инструментов и щёлкните по " +
                    "холсту.\nЧтобы связать отношение с сущностями, выделите его и используйте " +
                    "«Добавить соединение» на панели свойств или в контекстном меню."
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "Открыть диаграмму"
            override val SAVE_DIAGRAM = "Сохранить диаграмму"
            override val EXPORT_PNG = "Экспорт в PNG"
            override val NEW_DIAGRAM_CREATED = "Создана новая диаграмма"
            override val NOTHING_TO_EXPORT = "Диаграмма пуста: экспортировать нечего"
            override val ACTION_UNDONE = "Действие отменено"
            override val ACTION_REDONE = "Действие возвращено"
            override val SAVE_FAILED = "Ошибка при сохранении"
            override val AUTO_SAVE_FAILED = "Ошибка автосохранения"
            override val EXPORT_FAILED = "Ошибка при экспорте"
            override val AUTO_EXPORT_FAILED = "Ошибка автоэкспорта"
            override val LOAD_FAILED = "Ошибка при загрузке"
            override val AUTO_SAVE_DISABLED = "Автосохранение отключено"
            override val AUTO_EXPORT_DISABLED = "Автоэкспорт отключён"

            override fun diagramSaved(fileName: String) = "Диаграмма сохранена: $fileName"

            override fun diagramLoaded(fileName: String) = "Диаграмма загружена: $fileName"

            override fun imageSaved(fileName: String) = "Изображение сохранено: $fileName"

            override fun autoSaveEnabled(fileName: String) = "Автосохранение включено: $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "Автосохранение в браузере включено: $fileName"

            override fun diagramRestored(fileName: String) =
                "Диаграмма восстановлена из браузера: $fileName"

            override fun autoExportEnabled(fileName: String) = "Автоэкспорт включён: $fileName"

            override val CONFIRM_EXIT_TITLE = "Подтверждение выхода"
            override val CONFIRM_EXIT_MESSAGE = "Есть несохранённые изменения. Всё равно выйти?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "Подтверждение новой диаграммы"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE =
                "Есть несохранённые изменения. Всё равно создать новую диаграмму?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "Подтверждение открытия"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE =
                "Есть несохранённые изменения. Всё равно открыть другую диаграмму?"
            override val OPEN = "Открыть"
            override val OVERWRITE = "Заменить"
            override val PATH = "Путь"
            override val FILE_NAME = "Имя файла"
            override val PARENT_FOLDER = "Родительская папка"
            override val RELOAD = "Обновить"
            override val SHOW_ONLY_JSON = "Показывать только файлы JSON"
            override val EMPTY_FOLDER = "Пустая папка"
            override val UNREADABLE_FOLDER = "Не удалось прочитать папку"
            override val INVALID_PATH = "Недопустимый путь"
            override val PATH_NOT_FOUND = "Указанный путь не существует."
            override val PATH_NOT_FOLDER = "Указанный путь не является папкой."
            override val FOLDER_ACCESS_DENIED = "У вас нет прав доступа к этой папке."
            override val FILE_NAME_REQUIRED = "Введите имя файла"
            override val FILE_NAME_INVALID = "Имя файла содержит недопустимые символы"
            override val CONFIRM_OVERWRITE = "Подтверждение замены"

            override fun fileExists(fileName: String) =
                "Файл «$fileName» уже существует. Заменить его?"

            override fun cannotOpen(target: String) = "Не удалось открыть $target"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "Вход"
            override val OUTPUT = "Выход"
            override val INPUTS = "Входы"
            override val INPUT_KIND = "вход"
            override val OUTPUT_KIND = "выход"
            override val LOGIC_GATES = "Логические элементы"
            override val WIRE = "Соединение"
            override val COMPONENT = "Компонент"
            override val INPUT_TOOL = "Вход (щёлкните значение, чтобы переключить его)"
            override val WIRE_TOOL =
                "Соединение (щёлкните источник, затем цель, или протяните от вывода)"
            override val INPUT_ACTIONS = "Действия со входом"
            override val OUTPUT_ACTIONS = "Действия с выходом"
            override val GATE_ACTIONS = "Действия с логическим элементом"
            override val WIRE_ACTIONS = "Действия с соединением"
            override val INPUT_PROPERTIES = "Свойства входа"
            override val OUTPUT_PROPERTIES = "Свойства выхода"
            override val GATE_PROPERTIES = "Свойства логического элемента"
            override val TOGGLE_VALUE = "Переключить значение"
            override val ADD_INPUT = "Добавить вход"
            override val REMOVE_INPUT = "Убрать вход"
            override val DELETE_WIRE = "Удалить соединение"
            override val TRUTH_TABLE = "Таблица истинности"
            override val TRUTH_TABLE_ELLIPSIS = "Таблица истинности..."
            override val SHOW_SIMULATION = "Показать значения симуляции"
            override val HIDE_SIMULATION = "Скрыть значения симуляции"
            override val SHOW_SIMULATION_MENU = "Показывать значения симуляции"
            override val CIRCUIT_OSCILLATES =
                "Схема осциллирует: некоторые значения определить невозможно"
            override val COMPONENT_UPDATED = "Компонент изменён"
            override val INPUT_DELETED = "Вход удалён"
            override val OUTPUT_DELETED = "Выход удалён"
            override val GATE_DELETED = "Элемент удалён"
            override val WIRE_CREATED = "Соединение создано"
            override val WIRE_DELETED = "Соединение удалено"
            override val INVALID_WIRE = "Недопустимое соединение"
            override val VALUE = "Значение"
            override val CURRENT_VALUE = "Текущее значение"
            override val HIGH_VALUE = "1 (высокий)"
            override val LOW_VALUE = "0 (низкий)"
            override val UNDEFINED_VALUE = "не определено"
            override val INPUT_COUNT = "Число входов"
            override val GATE_TYPE = "Тип элемента"
            override val GATE_LABEL_EXAMPLE = "Необязательно, напр. U1"
            override val BOOLEAN_EXPRESSION = "Булево выражение"
            override val EXPRESSIONS = "Выражения"
            override val TRUTH_TABLE_NEEDS_OUTPUT =
                "Добавьте в схему хотя бы один выход, чтобы построить таблицу истинности."
            override val LOGIC_EMPTY_HINT =
                "Выберите вход, выход или логический элемент на панели инструментов и щёлкните " +
                    "по холсту.\nЧтобы соединить два элемента, протяните линию от одного вывода к " +
                    "другому."

            override fun gate(gate: String) = "Элемент $gate"

            override fun logicGateKind(gate: String) = "логический элемент $gate"

            override fun inputNumber(number: Int) = "вход $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "Число входов схемы: $count. Таблица истинности поддерживает не более $max."
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "Язык"
            override val LANGUAGE_SAVE_FAILED = "Не удалось сохранить выбранный язык"
            override val THEME_SAVE_FAILED = "Не удалось сохранить выбранную тему"
            override val FILE = "Файл"
            override val EDIT = "Правка"
            override val VIEW = "Вид"
            override val TOOLS = "Инструменты"
            override val ELEMENT = "Элемент"
            override val HELP = "Справка"
            override val EXPORT = "Экспорт"
            override val NEW_DIAGRAM = "Новая диаграмма"
            override val OPEN_DIAGRAM_ELLIPSIS = "Открыть диаграмму..."
            override val SAVE_AS_ELLIPSIS = "Сохранить как..."
            override val EXPORT_PNG_ELLIPSIS = "Экспорт в PNG..."
            override val AUTO_SAVE = "Автосохранение"
            override val AUTO_EXPORT = "Автоэкспорт"
            override val EXIT = "Выход"
            override val UNDO = "Отменить"
            override val REDO = "Вернуть"
            override val DELETE_SELECTED = "Удалить выбранный элемент"
            override val DELETE_KEY = "Del"
            override val ZOOM_IN = "Увеличить"
            override val ZOOM_OUT = "Уменьшить"
            override val RESET_ZOOM = "Сбросить масштаб"
            override val DARK_THEME = "Тёмная тема"
            override val COLOR_PALETTE = "Цветовая палитра"
            override val FULL_SCREEN = "Во весь экран"
            override val SELECT_AND_MOVE = "Выбор и перемещение"
            override val NO_ELEMENT_SELECTED = "Элемент не выбран"
            override val USER_GUIDE = "Руководство пользователя"
            override val WEBSITE = "Сайт JDER"
            override val REPORT_ISSUE = "Сообщить о проблеме"
            override val CONTACT_SUPPORT = "Написать в поддержку"
            override val SOURCE_CODE = "Исходный код"
            override val ABOUT = "О программе JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "Таблица"
            override val NEW_TABLE = "НоваяТаблица"
            override val CREATE_TABLE = "Создать таблицу"
            override val TABLE_ACTIONS = "Действия с таблицей"
            override val TABLE_PROPERTIES = "Свойства таблицы"
            override val TABLE_UPDATED = "Таблица изменена"
            override val TABLE_DELETED = "Таблица удалена"
            override val COLUMNS = "Столбцы"
            override val EDIT_COLUMN = "Изменить столбец"
            override val DELETE_COLUMN = "Удалить столбец"
            override val COLUMN_ADDED = "Столбец добавлен"
            override val COLUMN_UPDATED = "Столбец изменён"
            override val COLUMN_DELETED = "Столбец удалён"
            override val FOREIGN_KEY = "Внешний ключ"
            override val FOREIGN_KEYS = "Внешние ключи"
            override val NEW_FOREIGN_KEY = "Новый внешний ключ"
            override val CREATE_FOREIGN_KEY = "Создать внешний ключ"
            override val ADD_FOREIGN_KEY = "Добавить внешний ключ"
            override val DELETE_FOREIGN_KEY = "Удалить внешний ключ"
            override val FOREIGN_KEY_ACTIONS = "Действия с внешним ключом"
            override val FOREIGN_KEY_CREATED = "Внешний ключ создан"
            override val FOREIGN_KEY_DELETED = "Внешний ключ удалён"
            override val FOREIGN_KEY_TARGET = "Внешний ключ к"
            override val FOREIGN_KEY_REQUIREMENT =
                "Чтобы создать внешний ключ, в какой-либо таблице нужен столбец первичного ключа " +
                    "или с уникальными значениями"
            override val PRIMARY_KEY_DETAIL = "Первичный ключ"
            override val PRIMARY_KEY_TAG = "первичный ключ"
            override val NO_PRIMARY_KEY = "нет"
            override val NO_REFERENCE = "Нет"
            override val UNIQUE_TAG = "уникальный"
            override val OPTIONAL_TAG = "необязательный"
            override val OPTIONAL = "Необязательный"
            override val NULLABLE = "Необязательный (допускает NULL)"
            override val UNIQUE_VALUE = "Уникальное значение"
            override val REFERENCED_TABLE = "Таблица по ссылке"
            override val PART_OF_PRIMARY_KEY = "Часть первичного ключа"
            override val RELATIONAL_EMPTY_HINT =
                "Выберите таблицу или заметку на панели инструментов и щёлкните по " +
                    "холсту.\nЧтобы связать две таблицы, выберите «Внешний ключ» и щёлкните сначала " +
                    "ссылающуюся таблицу, затем ту, на которую ссылаются."

            override fun references(column: String) = "ссылается на $column"

            override fun columnFor(column: String) = "Столбец для $column"

            override fun tableWithoutPrimaryKey(table: String) =
                "У таблицы «$table» нет первичного ключа: добавьте его, прежде чем создавать " +
                    "внешний ключ"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "Столбец $column ссылается на несуществующую таблицу: $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "Столбец $column ссылается на несуществующий столбец: $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "Объект"
            override val LIFELINE = "Линия жизни"
            override val MESSAGE = "Сообщение"
            override val FRAGMENT = "Фрагмент"
            override val STEREOTYPES = "Стереотипы"
            override val CREATE_OBJECT = "Создать объект"
            override val CREATE_BOUNDARY = "Создать Boundary"
            override val CREATE_CONTROL = "Создать Control"
            override val CREATE_ENTITY_LIFELINE = "Создать Entity"
            override val CREATE_MESSAGE = "Создать сообщение"
            override val CREATE_FRAGMENT = "Создать комбинированный фрагмент (alt, opt, loop...)"
            override val LIFELINE_ACTIONS = "Действия с линией жизни"
            override val MESSAGE_ACTIONS = "Действия с сообщением"
            override val FRAGMENT_ACTIONS = "Действия с фрагментом"
            override val LIFELINE_PROPERTIES = "Свойства линии жизни"
            override val FRAGMENT_PROPERTIES = "Свойства фрагмента"
            override val NEW_MESSAGE = "Новое сообщение"
            override val EDIT_MESSAGE = "Изменить сообщение"
            override val LIFELINE_UPDATED = "Линия жизни изменена"
            override val MESSAGE_CREATED = "Сообщение создано"
            override val MESSAGE_UPDATED = "Сообщение изменено"
            override val FRAGMENT_UPDATED = "Фрагмент изменён"
            override val LIFELINE_DELETED = "Линия жизни удалена"
            override val MESSAGE_DELETED = "Сообщение удалено"
            override val FRAGMENT_DELETED = "Фрагмент удалён"
            override val MESSAGES_SENT = "Отправленные сообщения"
            override val MESSAGES_RECEIVED = "Полученные сообщения"
            override val CONDITION = "Условие"
            override val DEFAULT_CONDITION = "условие"
            override val INTERACTION = "Взаимодействие"
            override val REFERENCED_INTERACTION = "Взаимодействие по ссылке"
            override val OPERANDS = "Операнды"
            override val ADDITIONAL_OPERANDS = "Дополнительные операнды"
            override val ADD_OPERAND = "Добавить операнд"
            override val REMOVE_OPERAND = "Убрать операнд"
            override val LIFELINE_NAME_EXAMPLE = "напр. к : Корзина"
            override val MESSAGE_LABEL_EXAMPLE = "напр. login(пользователь, пароль)"
            override val REFERENCE_EXAMPLE = "напр. Выполнить вход"
            override val CONDITION_EXAMPLE = "напр. зарегистрированный пользователь"
            override val SYNCHRONOUS = "Синхронное"
            override val ASYNCHRONOUS = "Асинхронное"
            override val REPLY = "Ответ"
            override val CREATION = "Создание"
            override val DESTRUCTION = "Уничтожение"
            override val ALTERNATIVE = "Альтернатива"
            override val OPTION = "Вариант"
            override val LOOP = "Цикл"
            override val PARALLEL = "Параллельно"
            override val BREAK = "Прерывание"
            override val CRITICAL_REGION = "Критическая область"
            override val REFERENCE = "Ссылка"
            override val SEQUENCE_EMPTY_HINT =
                "Выберите актора, объект или другого участника на панели инструментов и щёлкните " +
                    "по холсту.\nЧтобы создать сообщение, выберите «Сообщение» и щёлкните сначала " +
                    "линию жизни отправителя, затем получателя, или протяните от одной линии к " +
                    "другой."

            override fun messageMissingSource(message: String, source: String) =
                "У сообщения $message несуществующий источник: $source"

            override fun messageMissingTarget(message: String, target: String) =
                "У сообщения $message несуществующая цель: $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "Состояние"
            override val TRANSITION = "Переход"
            override val CREATE_STATE = "Создать состояние"
            override val CREATE_TRANSITION =
                "Создать переход (щёлкните начальное, затем конечное состояние или протяните от " +
                    "края состояния)"
            override val STATE_ACTIONS = "Действия с состоянием"
            override val TRANSITION_ACTIONS = "Действия с переходом"
            override val STATE_PROPERTIES = "Свойства состояния"
            override val TRANSITION_PROPERTIES = "Свойства перехода"
            override val NEW_TRANSITION = "Новый переход"
            override val STATE_UPDATED = "Состояние изменено"
            override val TRANSITION_CREATED = "Переход создан"
            override val TRANSITION_UPDATED = "Переход изменён"
            override val STATE_DELETED = "Состояние удалено"
            override val TRANSITION_DELETED = "Переход удалён"
            override val EDIT_TRANSITION = "Изменить переход"
            override val DELETE_TRANSITION = "Удалить переход"
            override val SET_INITIAL_STATE = "Сделать начальным состоянием"
            override val SET_FINAL_STATE = "Сделать конечным состоянием"
            override val REMOVE_FROM_FINAL_STATES = "Убрать из конечных состояний"
            override val INITIAL_STATE_SET = "Начальное состояние задано"
            override val FINAL_STATE_SET = "Конечное состояние задано"
            override val STATE_REMOVED_FROM_FINAL = "Состояние убрано из конечных"
            override val RESET_SHAPE = "Восстановить форму"
            override val INITIAL = "Начальное"
            override val FINAL = "Конечное"
            override val INITIAL_STATE = "Начальное состояние"
            override val FINAL_STATE = "Конечное состояние"
            override val NEXT_STATE = "Следующее состояние"
            override val UNKNOWN_STATE = "Неизвестное состояние"
            override val OUTGOING_TRANSITIONS = "Исходящие переходы"
            override val DUPLICATE_STATE_NAME = "Состояние с таким именем уже есть"
            override val MOORE_STATE_OUTPUT_HINT =
                "В автомате Мура выход зависит только от состояния."
            override val MEALY_TRANSITION_OUTPUT_HINT =
                "В автомате Мили выход зависит от состояния и входа: он записывается как " +
                    "вход/выход."
            override val FINAL_STATES_HINT =
                "Необязательно: по классическому определению у автоматов Мили и Мура нет " +
                    "конечных состояний."
            override val MULTIPLE_INPUTS_HINT =
                "Несколько входов с одинаковым действием разделяются запятой, напр. 0,1"
            override val TRANSITION_TABLE = "Таблица переходов"
            override val TRANSITION_TABLE_TITLE = "Таблица переходов"
            override val TRANSITION_TABLE_ELLIPSIS = "Таблица переходов..."
            override val NO_STATES_FOR_TABLE =
                "Добавьте хотя бы одно состояние, чтобы построить таблицу переходов."
            override val MEALY_TABLE_HINT =
                "В каждой ячейке — следующее состояние и выход (состояние/выход) для состояния " +
                    "строки и входа столбца."
            override val MOORE_TABLE_HINT =
                "В каждой ячейке — следующее состояние для состояния строки и входа столбца; " +
                    "выход зависит только от состояния."
            override val INITIAL_AND_FINAL_MARKS_HINT =
                "Начальное состояние отмечено знаком →, конечные — знаком *."
            override val INITIAL_MARK_HINT = "Начальное состояние отмечено знаком →."
            override val TO_CHECK = "Проверить"
            override val SIMULATE_SEQUENCE = "Смоделировать последовательность входов"
            override val SIMULATE_SEQUENCE_TITLE = "Моделирование последовательности"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "Смоделировать последовательность..."
            override val INPUT_SEQUENCE = "Входная последовательность"
            override val OUTPUT_SEQUENCE = "Выходная последовательность"
            override val REACHED_STATE = "Достигнутое состояние"
            override val SEPARATE_SYMBOLS_HINT = "Разделяйте символы пробелами или запятыми."
            override val SEQUENCE_STOPPED =
                "Последовательность отклонена: автомат останавливается раньше конца"
            override val OUTCOME = "Результат"
            override val ACCEPTED = "принята"
            override val REJECTED = "отклонена"
            override val SET_INITIAL_STATE_FIRST = "Сначала задайте начальное состояние автомата."
            override val MEALY_EMPTY_HINT =
                "В автомате Мили выход записывается на переходах в виде вход/выход."
            override val MOORE_EMPTY_HINT =
                "В автомате Мура выход записывается в состояниях, под именем."
            override val STATE_MACHINE_EMPTY_HINT =
                "Выберите «Состояние» на панели инструментов и щёлкните по холсту.\nЧтобы " +
                    "создать переход, протяните от края одного состояния к конечному (можно к тому " +
                    "же самому)."

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "Исходящие переходы: $outgoing, входящие: $incoming"

            override fun towards(state: String) = "в $state"

            override fun transitionBetween(source: String, target: String) = "Из $source в $target"

            override fun selfTransition(state: String) = "Из $state в себя"

            override fun repeatedInputs(state: String, inputs: String) =
                "У состояния $state уже есть переход со входом $inputs: автомат не будет " +
                    "детерминированным"

            override fun typeSymbolsHint(example: String) =
                "Пишите символы подряд (напр. $example); пробелы и запятые игнорируются."

            override fun sequenceAccepted(state: String) =
                "Последовательность принята: $state — конечное состояние"

            override fun sequenceRejected(state: String) =
                "Последовательность отклонена: $state не является конечным состоянием"

            override fun missingInitialState(action: String) =
                "Не задано начальное состояние: выберите состояние и используйте «$action»."

            override fun stateWithInput(state: String, input: String) = "$state со входом $input"

            override fun nondeterministicTransitions(cases: String) =
                "Несколько переходов с одним и тем же входом (автомат недетерминирован): $cases"

            override fun undefinedTransitions(cases: String) = "Неопределённые переходы: $cases"

            override fun transitionsWithoutInput(transitions: String) =
                "Переходы без входа: $transitions"

            override fun statesWithoutOutput(states: String) = "Состояния без выхода: $states"

            override fun transitionsWithoutOutput(transitions: String) =
                "Переходы без выхода: $transitions"

            override fun unreachableStates(states: String) =
                "Состояния, недостижимые из начального: $states"

            override fun andOthers(listed: String, others: Int) = "$listed и ещё $others"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step: из состояния $state нет перехода со входом $input."

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step: из состояния $state выходит несколько переходов со входом $input " +
                    "(автомат недетерминирован)."

            override fun transitionToMissingState(step: Int) =
                "t = $step: переход ведёт в несуществующее состояние."

            override fun missingInitialStateId(state: String) =
                "Начальное состояние не существует: $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "Переход $transition начинается в несуществующем состоянии: $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "Переход $transition заканчивается в несуществующем состоянии: $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "Актор"
            override val USE_CASE = "Вариант использования"
            override val SYSTEM = "Система"
            override val NEW_ACTOR = "Новый актор"
            override val NEW_USE_CASE = "Новый вариант использования"
            override val CREATE_ACTOR = "Создать актора"
            override val CREATE_USE_CASE = "Создать вариант использования"
            override val CREATE_SYSTEM = "Создать систему"
            override val CREATE_USE_CASE_RELATION =
                "Создать связь (щёлкните исходный элемент, затем целевой)"
            override val ACTOR_ACTIONS = "Действия с актором"
            override val USE_CASE_ACTIONS = "Действия с вариантом использования"
            override val SYSTEM_ACTIONS = "Действия с системой"
            override val ACTOR_PROPERTIES = "Свойства актора"
            override val USE_CASE_PROPERTIES = "Свойства варианта использования"
            override val SYSTEM_PROPERTIES = "Свойства системы"
            override val ACTOR_UPDATED = "Актор изменён"
            override val USE_CASE_UPDATED = "Вариант использования изменён"
            override val SYSTEM_UPDATED = "Система изменена"
            override val ACTOR_DELETED = "Актор удалён"
            override val USE_CASE_DELETED = "Вариант использования удалён"
            override val SYSTEM_DELETED = "Система удалена"
            override val EDIT_NAME = "Изменить имя"
            override val EDIT_TYPE = "Изменить тип"
            override val EDIT_RELATION_TYPE = "Изменить тип связи"
            override val GENERALIZATION = "Обобщение"
            override val UNKNOWN_ELEMENT = "Неизвестный элемент"
            override val USE_CASE_EMPTY_HINT =
                "Выберите актора, вариант использования, систему или заметку на панели " +
                    "инструментов и щёлкните по холсту"
        }
}
