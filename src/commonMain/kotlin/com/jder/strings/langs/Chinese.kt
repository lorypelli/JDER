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

object Chinese : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "无法加载符号字体"
            override val READ_ONLY_FILE = "该文件为只读"
            override val IMAGE_ENCODING_FAILED = "无法编码图像"
            override val UPDATE_AVAILABLE = "有可用更新"
            override val UPDATE_AVAILABLE_MESSAGE = "JDER 有新版本可用。更新时 JDER 会关闭并重新打开。"
            override val UPDATE = "更新"
            override val UPDATE_FAILED = "更新失败"
            override val CORRUPTED_DOWNLOAD = "下载的文件已损坏"
            override val LATER = "稍后"
            override val ABOUT_TEXT =
                "实体关系图、关系模式、类图、用例图、时序图、逻辑电路图以及 Mealy 和 Moore " +
                    "有限状态机编辑器。\n\n原软件由 Alessandro Ballini 创建，后由 " +
                    "Gianvito Pio 维护，本版本用 Kotlin 和 Compose 完全重写。" +
                    "\n\nMIT 许可证"

            override fun gitHubStatus(code: Int) = "GitHub 返回了状态码 $code"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "类"
            override val INTERFACE = "接口"
            override val ENUM = "枚举"
            override val ENUMERATION = "枚举"
            override val ABSTRACT_CLASS = "抽象类"
            override val NEW_CLASS = "新类"
            override val NEW_INTERFACE = "新接口"
            override val NEW_ENUM = "新枚举"
            override val CREATE_CLASS = "创建类"
            override val CREATE_INTERFACE = "创建接口"
            override val CREATE_ENUM = "创建枚举"
            override val CREATE_CLASS_RELATION = "创建关系（先单击源类，再单击目标类）"
            override val CLASS_ACTIONS = "类操作"
            override val CLASS_PROPERTIES = "类属性"
            override val CLASS_UPDATED = "类已修改"
            override val CLASS_DELETED = "类已删除"
            override val CLASS_ABSTRACT = "抽象"
            override val METHOD_ABSTRACT = "抽象"
            override val STATIC = "静态"
            override val VISIBILITY = "可见性"
            override val PUBLIC = "公有"
            override val PRIVATE = "私有"
            override val PROTECTED = "受保护"
            override val METHODS = "方法"
            override val EDIT_METHOD = "编辑方法"
            override val METHOD_ADDED = "方法已添加"
            override val EDIT_MEMBER = "编辑成员"
            override val DELETE_MEMBER = "删除成员"
            override val MEMBER_UPDATED = "成员已修改"
            override val MEMBER_DELETED = "成员已删除"
            override val SOURCE_MULTIPLICITY = "源端多重性"
            override val TARGET_MULTIPLICITY = "目标端多重性"
            override val SOURCE_MULTIPLICITY_SHORT = "源端多重性"
            override val TARGET_MULTIPLICITY_SHORT = "目标端多重性"
            override val AGGREGATION = "聚合"
            override val COMPOSITION = "组合"
            override val INHERITANCE = "继承"
            override val REALIZATION = "实现"
            override val DEPENDENCY = "依赖"
            override val CLASS_EMPTY_HINT = "从工具栏选择类、接口、枚举或便签，然后单击画布"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                用法：java -jar JDER.jar [--json <文件.json>] [--png <文件.png>]

                选项：
                  --json <文件>  在对应类型的标签页中打开 JSON 文件里保存的图
                                 （如果文件不存在或无法识别类型，则在启动时选择类型；
                                 新文件在第一次修改时保存）
                  --png <文件>   将图保存为 PNG 图像，并在每次修改时自动更新
                  -h, --help     显示此帮助并退出

                如果缺少扩展名 .json 或 .png，会自动添加到文件名中。

                示例：
                  java -jar JDER.jar --json diagram.json --png diagram.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "无法打开 JSON 文件"

            override fun unexpectedArgument(argument: String) = "意外的参数：$argument"

            override fun unknownOption(option: String) = "未知选项：$option"

            override fun missingFileAfter(option: String) = "$option 后缺少文件"

            override fun repeatedOption(option: String) = "选项 $option 重复：使用第一个文件"

            override fun isFolder(path: String) = "$path 是一个文件夹"

            override fun missingFolder(path: String) = "文件夹 $path 不存在"

            override fun optionIgnored(option: String, reason: String) = "已忽略选项 $option：$reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "添加"
            override val CANCEL = "取消"
            override val CLOSE = "关闭"
            override val CONFIRM = "确认"
            override val COPY = "复制"
            override val COPY_FAILED = "无法复制到剪贴板"
            override val DELETE = "删除"
            override val EDIT_PROPERTIES = "编辑属性"
            override val EDIT_TEXT = "编辑文本"
            override val NAME = "名称"
            override val NOTE = "便签"
            override val OK = "确定"
            override val SAVE = "保存"
            override val YES = "是"
            override val NO = "否"
            override val ADD_ATTRIBUTE = "添加属性"
            override val ADD_COLUMN = "添加列"
            override val ADD_METHOD = "添加方法"
            override val CREATE_NOTE = "创建便签"
            override val RELATION = "关系"
            override val TYPE = "类型"
            override val FROM = "起点"
            override val TO = "终点"
            override val LABEL = "标签"
            override val DOCUMENTATION = "文档"
            override val WIDTH = "宽度"
            override val HEIGHT = "高度"
            override val SIZE = "尺寸"
            override val PROPERTIES = "属性"
            override val CLOSE_PROPERTIES_PANEL = "关闭属性面板"
            override val REVERSE_DIRECTION = "反转方向"
            override val NEW_NOTE = "新便签"
            override val NOTE_ACTIONS = "便签操作"
            override val NOTE_PROPERTIES = "便签属性"
            override val NOTE_TEXT = "文本"
            override val NOTE_UPDATED = "便签已修改"
            override val NOTE_DELETED = "便签已删除"
            override val RELATION_ACTIONS = "关系操作"
            override val RELATION_TYPE = "关系类型"
            override val EDIT_RELATION = "编辑关系"
            override val RELATION_CREATED = "关系已创建"
            override val RELATION_UPDATED = "关系已修改"
            override val RELATION_DELETED = "关系已删除"
            override val ASSOCIATION = "关联"
            override val PRIMARY_KEY = "主键"
            override val ATTRIBUTES = "属性"
            override val EDIT_ATTRIBUTE = "编辑属性"
            override val DELETE_ATTRIBUTE = "删除属性"
            override val ATTRIBUTE_ADDED = "属性已添加"
            override val ATTRIBUTE_UPDATED = "属性已修改"
            override val ATTRIBUTE_DELETED = "属性已删除"

            override fun yesNo(value: Boolean) = if (value) "是" else "否"

            override fun example(value: String) = "例如 $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "E/R 图"
            override val RELATIONAL_SCHEMA = "关系模式"
            override val CLASS_DIAGRAM = "类图"
            override val USE_CASE_DIAGRAM = "用例图"
            override val SEQUENCE_DIAGRAM = "时序图"
            override val LOGIC_DIAGRAM = "逻辑电路图"
            override val MEALY_MACHINE = "Mealy 状态机"
            override val MOORE_MACHINE = "Moore 状态机"
            override val AN_ER_DIAGRAM = "一个 E/R 图"
            override val A_RELATIONAL_SCHEMA = "一个关系模式"
            override val A_CLASS_DIAGRAM = "一个类图"
            override val A_USE_CASE_DIAGRAM = "一个用例图"
            override val A_SEQUENCE_DIAGRAM = "一个时序图"
            override val A_LOGIC_DIAGRAM = "一个逻辑电路图"
            override val A_MEALY_MACHINE = "一个 Mealy 状态机"
            override val A_MOORE_MACHINE = "一个 Moore 状态机"
            override val NEW_ER_DIAGRAM = "新建 E/R 图"
            override val NEW_ER_DIAGRAM_NAME = "新建 E-R 图"
            override val NEW_RELATIONAL_SCHEMA = "新建关系模式"
            override val NEW_CLASS_DIAGRAM = "新建类图"
            override val NEW_USE_CASE_DIAGRAM = "新建用例图"
            override val NEW_SEQUENCE_DIAGRAM = "新建时序图"
            override val NEW_LOGIC_DIAGRAM = "新建逻辑电路图"
            override val NEW_MEALY_MACHINE = "新建 Mealy 状态机"
            override val NEW_MOORE_MACHINE = "新建 Moore 状态机"
            override val CHOOSE_DIAGRAM_TYPE = "选择图的类型"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "该文件包含$found：请从“$foundTab”标签页打开，" + "而不是“$expectedTab”"
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "实体"
            override val NEW_ENTITY = "新实体"
            override val NEW_RELATIONSHIP = "新联系"
            override val CREATE_ENTITY = "创建实体"
            override val CREATE_RELATIONSHIP = "创建联系"
            override val ENTITY_ACTIONS = "实体操作"
            override val ENTITY_PROPERTIES = "实体属性"
            override val RELATIONSHIP_PROPERTIES = "联系属性"
            override val ENTITY_UPDATED = "实体已修改"
            override val ENTITY_DELETED = "实体已删除"
            override val UNKNOWN_ENTITY = "未知实体"
            override val WEAK_ENTITY = "弱实体"
            override val WEAK = "弱"
            override val STRONG = "强"
            override val CONNECTIONS = "连接"
            override val CARDINALITY = "基数"
            override val ROLE = "角色"
            override val OPTIONAL_ROLE = "角色（可选）"
            override val ADD_CONNECTION = "添加连接"
            override val CREATE_CONNECTION = "创建连接"
            override val EDIT_CONNECTION = "编辑连接"
            override val DELETE_CONNECTION = "删除连接"
            override val CONNECTION_CREATED = "连接已创建"
            override val CONNECTION_UPDATED = "连接已修改"
            override val CONNECTION_DELETED = "连接已删除"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "转换为关联实体"
            override val RELATIONSHIP_CONVERTED = "联系已转换为关联实体"
            override val NO_ENTITIES_YET = "图中还没有实体：请先创建实体，再添加连接。"
            override val ALL_ENTITIES_CONNECTED = "所有实体都已与该联系连接两次。"
            override val NO_ENTITY_AVAILABLE = "没有可用的实体。"
            override val KEY_ATTRIBUTES_HINT = "键类型的属性始终是主键"
            override val MULTIPLICITY_EXAMPLE = "多重性（例如 1..N、0..N）"
            override val COMPONENTS = "组成部分"
            override val ADD_COMPONENT = "添加组成部分"
            override val REMOVE_COMPONENT = "移除组成部分"
            override val COMPONENT_NAME = "组成部分名称"
            override val NO_COMPONENTS = "没有组成部分。请为复合属性添加组成部分。"
            override val NORMAL = "普通"
            override val KEY = "键"
            override val MULTIVALUED = "多值"
            override val DERIVED = "派生"
            override val COMPOSITE = "复合"
            override val ER_EMPTY_HINT =
                "从工具栏选择实体、联系或便签，然后单击画布。\n要将联系连接到实体，请选中它，" + "然后在属性面板或右键菜单中使用“添加连接”。"
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "打开图"
            override val SAVE_DIAGRAM = "保存图"
            override val EXPORT_PNG = "导出为 PNG"
            override val NEW_DIAGRAM_CREATED = "已创建新图"
            override val NOTHING_TO_EXPORT = "图是空的：没有可导出的内容"
            override val ACTION_UNDONE = "操作已撤销"
            override val ACTION_REDONE = "操作已重做"
            override val SAVE_FAILED = "保存时出错"
            override val AUTO_SAVE_FAILED = "自动保存时出错"
            override val EXPORT_FAILED = "导出时出错"
            override val AUTO_EXPORT_FAILED = "自动导出时出错"
            override val LOAD_FAILED = "加载时出错"
            override val AUTO_SAVE_DISABLED = "已关闭自动保存"
            override val AUTO_EXPORT_DISABLED = "已关闭自动导出"

            override fun diagramSaved(fileName: String) = "图已保存：$fileName"

            override fun diagramLoaded(fileName: String) = "图已加载：$fileName"

            override fun imageSaved(fileName: String) = "图像已保存：$fileName"

            override fun autoSaveEnabled(fileName: String) = "已开启自动保存：$fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) = "已开启浏览器自动保存：$fileName"

            override fun diagramRestored(fileName: String) = "已从浏览器恢复图：$fileName"

            override fun autoExportEnabled(fileName: String) = "已开启自动导出：$fileName"

            override val CONFIRM_EXIT_TITLE = "确认退出"
            override val CONFIRM_EXIT_MESSAGE = "有未保存的修改。仍要退出吗？"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "确认新建图"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE = "有未保存的修改。仍要新建图吗？"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "确认打开图"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE = "有未保存的修改。仍要打开另一个图吗？"
            override val OPEN = "打开"
            override val OVERWRITE = "覆盖"
            override val PATH = "路径"
            override val FILE_NAME = "文件名"
            override val PARENT_FOLDER = "上级文件夹"
            override val RELOAD = "重新加载"
            override val SHOW_ONLY_JSON = "仅显示 JSON 文件"
            override val EMPTY_FOLDER = "空文件夹"
            override val UNREADABLE_FOLDER = "无法读取该文件夹"
            override val INVALID_PATH = "路径无效"
            override val PATH_NOT_FOUND = "指定的路径不存在。"
            override val PATH_NOT_FOLDER = "指定的路径不是文件夹。"
            override val FOLDER_ACCESS_DENIED = "你没有访问该文件夹的权限。"
            override val FILE_NAME_REQUIRED = "请输入文件名"
            override val FILE_NAME_INVALID = "文件名包含无效字符"
            override val CONFIRM_OVERWRITE = "确认覆盖"

            override fun fileExists(fileName: String) = "文件“$fileName”已存在。要覆盖它吗？"

            override fun cannotOpen(target: String) = "无法打开 $target"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "输入"
            override val OUTPUT = "输出"
            override val INPUTS = "输入"
            override val INPUT_KIND = "输入"
            override val OUTPUT_KIND = "输出"
            override val LOGIC_GATES = "逻辑门"
            override val WIRE = "连线"
            override val COMPONENT = "元件"
            override val INPUT_TOOL = "输入（单击数值可切换）"
            override val WIRE_TOOL = "连线（先单击起点再单击终点，或从引脚拖动）"
            override val INPUT_ACTIONS = "输入操作"
            override val OUTPUT_ACTIONS = "输出操作"
            override val GATE_ACTIONS = "逻辑门操作"
            override val WIRE_ACTIONS = "连线操作"
            override val INPUT_PROPERTIES = "输入属性"
            override val OUTPUT_PROPERTIES = "输出属性"
            override val GATE_PROPERTIES = "逻辑门属性"
            override val TOGGLE_VALUE = "切换数值"
            override val ADD_INPUT = "添加输入"
            override val REMOVE_INPUT = "移除输入"
            override val DELETE_WIRE = "删除连线"
            override val TRUTH_TABLE = "真值表"
            override val TRUTH_TABLE_ELLIPSIS = "真值表..."
            override val SHOW_SIMULATION = "显示仿真值"
            override val HIDE_SIMULATION = "隐藏仿真值"
            override val SHOW_SIMULATION_MENU = "显示仿真值"
            override val CIRCUIT_OSCILLATES = "电路发生振荡：部分数值无法确定"
            override val COMPONENT_UPDATED = "元件已修改"
            override val INPUT_DELETED = "输入已删除"
            override val OUTPUT_DELETED = "输出已删除"
            override val GATE_DELETED = "逻辑门已删除"
            override val WIRE_CREATED = "连线已创建"
            override val WIRE_DELETED = "连线已删除"
            override val INVALID_WIRE = "连线无效"
            override val VALUE = "数值"
            override val CURRENT_VALUE = "当前值"
            override val HIGH_VALUE = "1（高）"
            override val LOW_VALUE = "0（低）"
            override val UNDEFINED_VALUE = "未定义"
            override val INPUT_COUNT = "输入数量"
            override val GATE_TYPE = "逻辑门类型"
            override val GATE_LABEL_EXAMPLE = "可选，例如 U1"
            override val BOOLEAN_EXPRESSION = "布尔表达式"
            override val EXPRESSIONS = "表达式"
            override val TRUTH_TABLE_NEEDS_OUTPUT = "请至少为电路添加一个输出，才能计算真值表。"
            override val LOGIC_EMPTY_HINT = "从工具栏选择输入、输出或逻辑门，然后单击画布。\n要连接两个元件，请从一个引脚拖到另一个引脚。"

            override fun gate(gate: String) = "$gate 门"

            override fun logicGateKind(gate: String) = "$gate 逻辑门"

            override fun inputNumber(number: Int) = "输入 $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "电路有 $count 个输入：真值表最多支持 $max 个。"
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "语言"
            override val LANGUAGE_SAVE_FAILED = "无法保存所选语言"
            override val THEME_SAVE_FAILED = "无法保存所选主题"
            override val FILE = "文件"
            override val EDIT = "编辑"
            override val VIEW = "视图"
            override val TOOLS = "工具"
            override val ELEMENT = "元素"
            override val HELP = "帮助"
            override val EXPORT = "导出"
            override val NEW_DIAGRAM = "新建图"
            override val OPEN_DIAGRAM_ELLIPSIS = "打开图..."
            override val SAVE_AS_ELLIPSIS = "另存为..."
            override val EXPORT_PNG_ELLIPSIS = "导出为 PNG..."
            override val AUTO_SAVE = "自动保存"
            override val AUTO_EXPORT = "自动导出"
            override val EXIT = "退出"
            override val UNDO = "撤销"
            override val REDO = "重做"
            override val DELETE_SELECTED = "删除所选元素"
            override val DELETE_KEY = "Del"
            override val ZOOM_IN = "放大"
            override val ZOOM_OUT = "缩小"
            override val RESET_ZOOM = "重置缩放"
            override val DARK_THEME = "深色主题"
            override val COLOR_PALETTE = "调色板"
            override val FULL_SCREEN = "全屏"
            override val SELECT_AND_MOVE = "选择并移动"
            override val NO_ELEMENT_SELECTED = "未选择任何元素"
            override val USER_GUIDE = "使用指南"
            override val WEBSITE = "JDER 网站"
            override val REPORT_ISSUE = "报告问题"
            override val CONTACT_SUPPORT = "联系支持"
            override val SOURCE_CODE = "源代码"
            override val ABOUT = "关于 JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "表"
            override val NEW_TABLE = "新表"
            override val CREATE_TABLE = "创建表"
            override val TABLE_ACTIONS = "表操作"
            override val TABLE_PROPERTIES = "表属性"
            override val TABLE_UPDATED = "表已修改"
            override val TABLE_DELETED = "表已删除"
            override val COLUMNS = "列"
            override val EDIT_COLUMN = "编辑列"
            override val DELETE_COLUMN = "删除列"
            override val COLUMN_ADDED = "列已添加"
            override val COLUMN_UPDATED = "列已修改"
            override val COLUMN_DELETED = "列已删除"
            override val FOREIGN_KEY = "外键"
            override val FOREIGN_KEYS = "外键"
            override val NEW_FOREIGN_KEY = "新外键"
            override val CREATE_FOREIGN_KEY = "创建外键"
            override val ADD_FOREIGN_KEY = "添加外键"
            override val DELETE_FOREIGN_KEY = "删除外键"
            override val FOREIGN_KEY_ACTIONS = "外键操作"
            override val FOREIGN_KEY_CREATED = "外键已创建"
            override val FOREIGN_KEY_DELETED = "外键已删除"
            override val FOREIGN_KEY_TARGET = "外键指向"
            override val FOREIGN_KEY_REQUIREMENT = "要创建外键，某个表中需要有主键列或唯一值列"
            override val PRIMARY_KEY_DETAIL = "主键"
            override val PRIMARY_KEY_TAG = "主键"
            override val NO_PRIMARY_KEY = "无"
            override val NO_REFERENCE = "无"
            override val UNIQUE_TAG = "唯一"
            override val OPTIONAL_TAG = "可选"
            override val OPTIONAL = "可选"
            override val NULLABLE = "可选（允许 NULL）"
            override val UNIQUE_VALUE = "唯一值"
            override val REFERENCED_TABLE = "被引用的表"
            override val PART_OF_PRIMARY_KEY = "主键的一部分"
            override val RELATIONAL_EMPTY_HINT =
                "从工具栏选择表或便签，然后单击画布。\n要连接两个表，请选择“外键”，先单击引用方的表，" + "再单击被引用的表。"

            override fun references(column: String) = "引用 $column"

            override fun columnFor(column: String) = "用于 $column 的列"

            override fun tableWithoutPrimaryKey(table: String) = "表“$table”没有主键：请先添加主键，再创建外键"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "列 $column 引用了不存在的表：$table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "列 $column 引用了不存在的列：$target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "对象"
            override val LIFELINE = "生命线"
            override val MESSAGE = "消息"
            override val FRAGMENT = "片段"
            override val STEREOTYPES = "构造型"
            override val CREATE_OBJECT = "创建对象"
            override val CREATE_BOUNDARY = "创建边界类"
            override val CREATE_CONTROL = "创建控制类"
            override val CREATE_ENTITY_LIFELINE = "创建实体类"
            override val CREATE_MESSAGE = "创建消息"
            override val CREATE_FRAGMENT = "创建组合片段（alt、opt、loop...）"
            override val LIFELINE_ACTIONS = "生命线操作"
            override val MESSAGE_ACTIONS = "消息操作"
            override val FRAGMENT_ACTIONS = "片段操作"
            override val LIFELINE_PROPERTIES = "生命线属性"
            override val FRAGMENT_PROPERTIES = "片段属性"
            override val NEW_MESSAGE = "新消息"
            override val EDIT_MESSAGE = "编辑消息"
            override val LIFELINE_UPDATED = "生命线已修改"
            override val MESSAGE_CREATED = "消息已创建"
            override val MESSAGE_UPDATED = "消息已修改"
            override val FRAGMENT_UPDATED = "片段已修改"
            override val LIFELINE_DELETED = "生命线已删除"
            override val MESSAGE_DELETED = "消息已删除"
            override val FRAGMENT_DELETED = "片段已删除"
            override val MESSAGES_SENT = "发送的消息"
            override val MESSAGES_RECEIVED = "接收的消息"
            override val CONDITION = "条件"
            override val DEFAULT_CONDITION = "条件"
            override val INTERACTION = "交互"
            override val REFERENCED_INTERACTION = "引用的交互"
            override val OPERANDS = "操作域"
            override val ADDITIONAL_OPERANDS = "其他操作域"
            override val ADD_OPERAND = "添加操作域"
            override val REMOVE_OPERAND = "移除操作域"
            override val LIFELINE_NAME_EXAMPLE = "例如 c : 购物车"
            override val MESSAGE_LABEL_EXAMPLE = "例如 login(用户, 密码)"
            override val REFERENCE_EXAMPLE = "例如 执行登录"
            override val CONDITION_EXAMPLE = "例如 已注册用户"
            override val SYNCHRONOUS = "同步"
            override val ASYNCHRONOUS = "异步"
            override val REPLY = "返回"
            override val CREATION = "创建"
            override val DESTRUCTION = "销毁"
            override val ALTERNATIVE = "分支"
            override val OPTION = "可选"
            override val LOOP = "循环"
            override val PARALLEL = "并行"
            override val BREAK = "中断"
            override val CRITICAL_REGION = "临界区"
            override val REFERENCE = "引用"
            override val SEQUENCE_EMPTY_HINT =
                "从工具栏选择参与者、对象或其他参与对象，然后单击画布。\n要创建消息，请选择“消息”，" + "先单击发送方生命线，再单击接收方，或从一条线拖到另一条线。"

            override fun messageMissingSource(message: String, source: String) =
                "消息 $message 的来源不存在：$source"

            override fun messageMissingTarget(message: String, target: String) =
                "消息 $message 的目标不存在：$target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "状态"
            override val TRANSITION = "转移"
            override val CREATE_STATE = "创建状态"
            override val CREATE_TRANSITION = "创建转移（先单击起始状态再单击到达状态，或从状态边缘拖动）"
            override val STATE_ACTIONS = "状态操作"
            override val TRANSITION_ACTIONS = "转移操作"
            override val STATE_PROPERTIES = "状态属性"
            override val TRANSITION_PROPERTIES = "转移属性"
            override val NEW_TRANSITION = "新转移"
            override val STATE_UPDATED = "状态已修改"
            override val TRANSITION_CREATED = "转移已创建"
            override val TRANSITION_UPDATED = "转移已修改"
            override val STATE_DELETED = "状态已删除"
            override val TRANSITION_DELETED = "转移已删除"
            override val EDIT_TRANSITION = "编辑转移"
            override val DELETE_TRANSITION = "删除转移"
            override val SET_INITIAL_STATE = "设为初始状态"
            override val SET_FINAL_STATE = "设为终止状态"
            override val REMOVE_FROM_FINAL_STATES = "从终止状态中移除"
            override val INITIAL_STATE_SET = "已设置初始状态"
            override val FINAL_STATE_SET = "已设置终止状态"
            override val STATE_REMOVED_FROM_FINAL = "状态已从终止状态中移除"
            override val RESET_SHAPE = "重置形状"
            override val INITIAL = "初始"
            override val FINAL = "终止"
            override val INITIAL_STATE = "初始状态"
            override val FINAL_STATE = "终止状态"
            override val NEXT_STATE = "下一状态"
            override val UNKNOWN_STATE = "未知状态"
            override val OUTGOING_TRANSITIONS = "出转移"
            override val DUPLICATE_STATE_NAME = "已存在同名状态"
            override val MOORE_STATE_OUTPUT_HINT = "在 Moore 状态机中，输出仅取决于状态。"
            override val MEALY_TRANSITION_OUTPUT_HINT = "在 Mealy 状态机中，输出取决于状态和输入：写作“输入/输出”。"
            override val FINAL_STATES_HINT = "可选：按经典定义，Mealy 和 Moore 状态机没有终止状态。"
            override val MULTIPLE_INPUTS_HINT = "效果相同的多个输入用逗号分隔，例如 0,1"
            override val TRANSITION_TABLE = "状态转移表"
            override val TRANSITION_TABLE_TITLE = "状态转移表"
            override val TRANSITION_TABLE_ELLIPSIS = "状态转移表..."
            override val NO_STATES_FOR_TABLE = "请至少添加一个状态，才能生成状态转移表。"
            override val MEALY_TABLE_HINT = "每个单元格表示该行状态在该列输入下的下一状态和输出（状态/输出）。"
            override val MOORE_TABLE_HINT = "每个单元格表示该行状态在该列输入下的下一状态；输出仅取决于状态。"
            override val INITIAL_AND_FINAL_MARKS_HINT = "初始状态用 → 标记，终止状态用 * 标记。"
            override val INITIAL_MARK_HINT = "初始状态用 → 标记。"
            override val TO_CHECK = "待检查"
            override val SIMULATE_SEQUENCE = "仿真输入序列"
            override val SIMULATE_SEQUENCE_TITLE = "仿真序列"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "仿真序列..."
            override val INPUT_SEQUENCE = "输入序列"
            override val OUTPUT_SEQUENCE = "输出序列"
            override val REACHED_STATE = "到达的状态"
            override val SEPARATE_SYMBOLS_HINT = "用空格或逗号分隔各个符号。"
            override val SEQUENCE_STOPPED = "序列被拒绝：状态机在结束前停止"
            override val OUTCOME = "结果"
            override val ACCEPTED = "接受"
            override val REJECTED = "拒绝"
            override val SET_INITIAL_STATE_FIRST = "请先设置状态机的初始状态。"
            override val MEALY_EMPTY_HINT = "在 Mealy 状态机中，输出写在转移上，形式为“输入/输出”。"
            override val MOORE_EMPTY_HINT = "在 Moore 状态机中，输出写在状态里，位于名称下方。"
            override val STATE_MACHINE_EMPTY_HINT =
                "从工具栏选择“状态”，然后单击画布。\n要创建转移，请从状态边缘拖到到达状态（也可以是自身）。"

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "出转移：$outgoing，入转移：$incoming"

            override fun towards(state: String) = "到 $state"

            override fun transitionBetween(source: String, target: String) = "从 $source 到 $target"

            override fun selfTransition(state: String) = "从 $state 到自身"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state 已有输入为 $inputs 的转移：状态机将不是确定性的"

            override fun typeSymbolsHint(example: String) = "连续输入各个符号（例如 $example）；空格和逗号会被忽略。"

            override fun sequenceAccepted(state: String) = "序列被接受：$state 是终止状态"

            override fun sequenceRejected(state: String) = "序列被拒绝：$state 不是终止状态"

            override fun missingInitialState(action: String) = "缺少初始状态：请选中一个状态并使用“$action”。"

            override fun stateWithInput(state: String, input: String) = "$state（输入 $input）"

            override fun nondeterministicTransitions(cases: String) = "同一输入存在多个转移（状态机不是确定性的）：$cases"

            override fun undefinedTransitions(cases: String) = "未定义的转移：$cases"

            override fun transitionsWithoutInput(transitions: String) = "没有输入的转移：$transitions"

            override fun statesWithoutOutput(states: String) = "没有输出的状态：$states"

            override fun transitionsWithoutOutput(transitions: String) = "没有输出的转移：$transitions"

            override fun unreachableStates(states: String) = "从初始状态无法到达的状态：$states"

            override fun andOthers(listed: String, others: Int) = "$listed 等另外 $others 项"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step：状态 $state 没有输入为 $input 的转移。"

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step：状态 $state 有多个输入为 $input " + "的转移（状态机不是确定性的）。"

            override fun transitionToMissingState(step: Int) = "t = $step：该转移指向不存在的状态。"

            override fun missingInitialStateId(state: String) = "初始状态不存在：$state"

            override fun transitionMissingSource(transition: String, state: String) =
                "转移 $transition 的起始状态不存在：$state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "转移 $transition 的到达状态不存在：$state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "参与者"
            override val USE_CASE = "用例"
            override val SYSTEM = "系统"
            override val NEW_ACTOR = "新参与者"
            override val NEW_USE_CASE = "新用例"
            override val CREATE_ACTOR = "创建参与者"
            override val CREATE_USE_CASE = "创建用例"
            override val CREATE_SYSTEM = "创建系统"
            override val CREATE_USE_CASE_RELATION = "创建关系（先单击源元素，再单击目标）"
            override val ACTOR_ACTIONS = "参与者操作"
            override val USE_CASE_ACTIONS = "用例操作"
            override val SYSTEM_ACTIONS = "系统操作"
            override val ACTOR_PROPERTIES = "参与者属性"
            override val USE_CASE_PROPERTIES = "用例属性"
            override val SYSTEM_PROPERTIES = "系统属性"
            override val ACTOR_UPDATED = "参与者已修改"
            override val USE_CASE_UPDATED = "用例已修改"
            override val SYSTEM_UPDATED = "系统已修改"
            override val ACTOR_DELETED = "参与者已删除"
            override val USE_CASE_DELETED = "用例已删除"
            override val SYSTEM_DELETED = "系统已删除"
            override val EDIT_NAME = "编辑名称"
            override val EDIT_TYPE = "编辑类型"
            override val EDIT_RELATION_TYPE = "编辑关系类型"
            override val GENERALIZATION = "泛化"
            override val UNKNOWN_ELEMENT = "未知元素"
            override val USE_CASE_EMPTY_HINT = "从工具栏选择参与者、用例、系统或便签，然后单击画布"
        }
}
