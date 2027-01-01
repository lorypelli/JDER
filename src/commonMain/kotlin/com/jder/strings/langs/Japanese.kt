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

object Japanese : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "記号フォントを読み込めません"
            override val READ_ONLY_FILE = "ファイルは読み取り専用です"
            override val IMAGE_ENCODING_FAILED = "画像をエンコードできません"
            override val UPDATE_AVAILABLE = "アップデートがあります"
            override val UPDATE_AVAILABLE_MESSAGE =
                "JDER の新しいバージョンがあります。アップデートすると JDER " + "はいったん終了して再起動します。"
            override val UPDATE = "アップデート"
            override val UPDATE_FAILED = "アップデートに失敗しました"
            override val CORRUPTED_DOWNLOAD = "ダウンロードしたファイルが壊れています"
            override val LATER = "後で"
            override val ABOUT_TEXT =
                "ER 図、リレーショナルスキーマ、クラス図、ユースケース図、シーケンス図、論理回路図、" +
                    "ミーリ型とムーア型の有限状態機械のエディタです。\n\nAlessandro Ballini " +
                    "が作成し、その後 Gianvito Pio が保守したオリジナルソフトウェアを、Kotlin と " +
                    "Compose で全面的に書き直したものです。\n\nMIT ライセンス"

            override fun gitHubStatus(code: Int) = "GitHub がコード $code を返しました"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "クラス"
            override val INTERFACE = "インターフェース"
            override val ENUM = "Enum"
            override val ENUMERATION = "列挙型"
            override val ABSTRACT_CLASS = "抽象クラス"
            override val NEW_CLASS = "新規クラス"
            override val NEW_INTERFACE = "新規インターフェース"
            override val NEW_ENUM = "新規Enum"
            override val CREATE_CLASS = "クラスを作成"
            override val CREATE_INTERFACE = "インターフェースを作成"
            override val CREATE_ENUM = "Enum を作成"
            override val CREATE_CLASS_RELATION = "関係を作成(始点のクラス、次に終点をクリック)"
            override val CLASS_ACTIONS = "クラスの操作"
            override val CLASS_PROPERTIES = "クラスのプロパティ"
            override val CLASS_UPDATED = "クラスを変更しました"
            override val CLASS_DELETED = "クラスを削除しました"
            override val CLASS_ABSTRACT = "抽象"
            override val METHOD_ABSTRACT = "抽象"
            override val STATIC = "静的"
            override val VISIBILITY = "可視性"
            override val PUBLIC = "公開"
            override val PRIVATE = "非公開"
            override val PROTECTED = "保護"
            override val METHODS = "メソッド"
            override val EDIT_METHOD = "メソッドを編集"
            override val METHOD_ADDED = "メソッドを追加しました"
            override val EDIT_MEMBER = "メンバーを編集"
            override val DELETE_MEMBER = "メンバーを削除"
            override val MEMBER_UPDATED = "メンバーを変更しました"
            override val MEMBER_DELETED = "メンバーを削除しました"
            override val SOURCE_MULTIPLICITY = "始点の多重度"
            override val TARGET_MULTIPLICITY = "終点の多重度"
            override val SOURCE_MULTIPLICITY_SHORT = "始点の多重度"
            override val TARGET_MULTIPLICITY_SHORT = "終点の多重度"
            override val AGGREGATION = "集約"
            override val COMPOSITION = "コンポジション"
            override val INHERITANCE = "継承"
            override val REALIZATION = "実現"
            override val DEPENDENCY = "依存"
            override val CLASS_EMPTY_HINT =
                "ツールバーからクラス、インターフェース、Enum、ノートのいずれかを選び、" + "キャンバスをクリックしてください"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                使い方: java -jar JDER.jar [--json <ファイル.json>] [--png <ファイル.png>]

                オプション:
                  --json <ファイル>  JSON ファイルに保存した図を、その種類のタブで開きます
                                     (ファイルがないか種類を判別できない場合は起動時に種類を選びます。
                                     新しいファイルは最初の変更時に保存されます)
                  --png <ファイル>   図を PNG 画像として保存し、変更のたびに自動で更新します
                  -h, --help         このメッセージを表示して終了します

                拡張子 .json または .png がない場合は、ファイル名に追加されます。

                例:
                  java -jar JDER.jar --json diagram.json --png diagram.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "JSON ファイルを開けません"

            override fun unexpectedArgument(argument: String) = "予期しない引数です: $argument"

            override fun unknownOption(option: String) = "不明なオプションです: $option"

            override fun missingFileAfter(option: String) = "$option の後にファイルがありません"

            override fun repeatedOption(option: String) = "オプション $option が重複しています。最初のファイルを使います"

            override fun isFolder(path: String) = "$path はフォルダです"

            override fun missingFolder(path: String) = "フォルダ $path は存在しません"

            override fun optionIgnored(option: String, reason: String) =
                "オプション $option を無視しました: $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "追加"
            override val CANCEL = "キャンセル"
            override val CLOSE = "閉じる"
            override val CONFIRM = "確認"
            override val COPY = "コピー"
            override val COPY_FAILED = "クリップボードにコピーできません"
            override val DELETE = "削除"
            override val EDIT_PROPERTIES = "プロパティを編集"
            override val EDIT_TEXT = "テキストを編集"
            override val NAME = "名前"
            override val NOTE = "ノート"
            override val OK = "OK"
            override val SAVE = "保存"
            override val YES = "はい"
            override val NO = "いいえ"
            override val ADD_ATTRIBUTE = "属性を追加"
            override val ADD_COLUMN = "列を追加"
            override val ADD_METHOD = "メソッドを追加"
            override val CREATE_NOTE = "ノートを作成"
            override val RELATION = "関係"
            override val TYPE = "種類"
            override val FROM = "始点"
            override val TO = "終点"
            override val LABEL = "ラベル"
            override val DOCUMENTATION = "ドキュメント"
            override val WIDTH = "幅"
            override val HEIGHT = "高さ"
            override val SIZE = "サイズ"
            override val PROPERTIES = "プロパティ"
            override val CLOSE_PROPERTIES_PANEL = "プロパティパネルを閉じる"
            override val REVERSE_DIRECTION = "向きを反転"
            override val NEW_NOTE = "新しいノート"
            override val NOTE_ACTIONS = "ノートの操作"
            override val NOTE_PROPERTIES = "ノートのプロパティ"
            override val NOTE_TEXT = "テキスト"
            override val NOTE_UPDATED = "ノートを変更しました"
            override val NOTE_DELETED = "ノートを削除しました"
            override val RELATION_ACTIONS = "関係の操作"
            override val RELATION_TYPE = "関係の種類"
            override val EDIT_RELATION = "関係を編集"
            override val RELATION_CREATED = "関係を作成しました"
            override val RELATION_UPDATED = "関係を変更しました"
            override val RELATION_DELETED = "関係を削除しました"
            override val ASSOCIATION = "関連"
            override val PRIMARY_KEY = "主キー"
            override val ATTRIBUTES = "属性"
            override val EDIT_ATTRIBUTE = "属性を編集"
            override val DELETE_ATTRIBUTE = "属性を削除"
            override val ATTRIBUTE_ADDED = "属性を追加しました"
            override val ATTRIBUTE_UPDATED = "属性を変更しました"
            override val ATTRIBUTE_DELETED = "属性を削除しました"

            override fun yesNo(value: Boolean) = if (value) "はい" else "いいえ"

            override fun example(value: String) = "例: $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "ER 図"
            override val RELATIONAL_SCHEMA = "リレーショナルスキーマ"
            override val CLASS_DIAGRAM = "クラス図"
            override val USE_CASE_DIAGRAM = "ユースケース"
            override val SEQUENCE_DIAGRAM = "シーケンス図"
            override val LOGIC_DIAGRAM = "論理回路図"
            override val MEALY_MACHINE = "ミーリ型機械"
            override val MOORE_MACHINE = "ムーア型機械"
            override val AN_ER_DIAGRAM = "ER 図"
            override val A_RELATIONAL_SCHEMA = "リレーショナルスキーマ"
            override val A_CLASS_DIAGRAM = "クラス図"
            override val A_USE_CASE_DIAGRAM = "ユースケース図"
            override val A_SEQUENCE_DIAGRAM = "シーケンス図"
            override val A_LOGIC_DIAGRAM = "論理回路図"
            override val A_MEALY_MACHINE = "ミーリ型機械"
            override val A_MOORE_MACHINE = "ムーア型機械"
            override val NEW_ER_DIAGRAM = "新しい ER 図"
            override val NEW_ER_DIAGRAM_NAME = "新しい ER 図"
            override val NEW_RELATIONAL_SCHEMA = "新しいリレーショナルスキーマ"
            override val NEW_CLASS_DIAGRAM = "新しいクラス図"
            override val NEW_USE_CASE_DIAGRAM = "新しいユースケース図"
            override val NEW_SEQUENCE_DIAGRAM = "新しいシーケンス図"
            override val NEW_LOGIC_DIAGRAM = "新しい論理回路図"
            override val NEW_MEALY_MACHINE = "新しいミーリ型機械"
            override val NEW_MOORE_MACHINE = "新しいムーア型機械"
            override val CHOOSE_DIAGRAM_TYPE = "図の種類を選択"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "このファイルの内容は${found}です。" + "「$expectedTab」ではなく「$foundTab」タブから開いてください"
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "エンティティ"
            override val NEW_ENTITY = "新しいエンティティ"
            override val NEW_RELATIONSHIP = "新しいリレーションシップ"
            override val CREATE_ENTITY = "エンティティを作成"
            override val CREATE_RELATIONSHIP = "リレーションシップを作成"
            override val ENTITY_ACTIONS = "エンティティの操作"
            override val ENTITY_PROPERTIES = "エンティティのプロパティ"
            override val RELATIONSHIP_PROPERTIES = "リレーションシップのプロパティ"
            override val ENTITY_UPDATED = "エンティティを変更しました"
            override val ENTITY_DELETED = "エンティティを削除しました"
            override val UNKNOWN_ENTITY = "不明なエンティティ"
            override val WEAK_ENTITY = "弱エンティティ"
            override val WEAK = "弱"
            override val STRONG = "強"
            override val CONNECTIONS = "接続"
            override val CARDINALITY = "カーディナリティ"
            override val ROLE = "ロール"
            override val OPTIONAL_ROLE = "ロール(任意)"
            override val ADD_CONNECTION = "接続を追加"
            override val CREATE_CONNECTION = "接続を作成"
            override val EDIT_CONNECTION = "接続を編集"
            override val DELETE_CONNECTION = "接続を削除"
            override val CONNECTION_CREATED = "接続を作成しました"
            override val CONNECTION_UPDATED = "接続を変更しました"
            override val CONNECTION_DELETED = "接続を削除しました"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "連関エンティティに変換"
            override val RELATIONSHIP_CONVERTED = "リレーションシップを連関エンティティに変換しました"
            override val NO_ENTITIES_YET = "図にはまだエンティティがありません。接続を追加する前に作成してください。"
            override val ALL_ENTITIES_CONNECTED = "すべてのエンティティはこのリレーションシップに 2 回接続されています。"
            override val NO_ENTITY_AVAILABLE = "利用できるエンティティがありません。"
            override val KEY_ATTRIBUTES_HINT = "キー型の属性は常に主キーです"
            override val MULTIPLICITY_EXAMPLE = "多重度(例: 1..N、0..N)"
            override val COMPONENTS = "構成要素"
            override val ADD_COMPONENT = "構成要素を追加"
            override val REMOVE_COMPONENT = "構成要素を削除"
            override val COMPONENT_NAME = "構成要素名"
            override val NO_COMPONENTS = "構成要素がありません。複合属性に構成要素を追加してください。"
            override val NORMAL = "通常"
            override val KEY = "キー"
            override val MULTIVALUED = "多値"
            override val DERIVED = "導出"
            override val COMPOSITE = "複合"
            override val ER_EMPTY_HINT =
                "ツールバーからエンティティ、リレーションシップ、ノートのいずれかを選び、" +
                    "キャンバスをクリックしてください。\nリレーションシップをエンティティにつなぐには、" +
                    "選択してプロパティパネルかコンテキストメニューの「接続を追加」を使います。"
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "図を開く"
            override val SAVE_DIAGRAM = "図を保存"
            override val EXPORT_PNG = "PNG として書き出す"
            override val NEW_DIAGRAM_CREATED = "新しい図を作成しました"
            override val NOTHING_TO_EXPORT = "図が空のため、書き出すものがありません"
            override val ACTION_UNDONE = "操作を元に戻しました"
            override val ACTION_REDONE = "操作をやり直しました"
            override val SAVE_FAILED = "保存中にエラーが発生しました"
            override val AUTO_SAVE_FAILED = "自動保存中にエラーが発生しました"
            override val EXPORT_FAILED = "書き出し中にエラーが発生しました"
            override val AUTO_EXPORT_FAILED = "自動書き出し中にエラーが発生しました"
            override val LOAD_FAILED = "読み込み中にエラーが発生しました"
            override val AUTO_SAVE_DISABLED = "自動保存を無効にしました"
            override val AUTO_EXPORT_DISABLED = "自動書き出しを無効にしました"

            override fun diagramSaved(fileName: String) = "図を保存しました: $fileName"

            override fun diagramLoaded(fileName: String) = "図を読み込みました: $fileName"

            override fun imageSaved(fileName: String) = "画像を保存しました: $fileName"

            override fun autoSaveEnabled(fileName: String) = "自動保存を有効にしました: $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "ブラウザへの自動保存を有効にしました: $fileName"

            override fun diagramRestored(fileName: String) = "ブラウザから図を復元しました: $fileName"

            override fun autoExportEnabled(fileName: String) = "自動書き出しを有効にしました: $fileName"

            override val CONFIRM_EXIT_TITLE = "終了の確認"
            override val CONFIRM_EXIT_MESSAGE = "保存していない変更があります。このまま終了しますか?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "新規作成の確認"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE = "保存していない変更があります。このまま新しい図を作成しますか?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "図を開く確認"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE = "保存していない変更があります。このまま別の図を開きますか?"
            override val OPEN = "開く"
            override val OVERWRITE = "上書き"
            override val PATH = "パス"
            override val FILE_NAME = "ファイル名"
            override val PARENT_FOLDER = "上のフォルダ"
            override val RELOAD = "再読み込み"
            override val SHOW_ONLY_JSON = "JSON ファイルのみ表示"
            override val EMPTY_FOLDER = "空のフォルダ"
            override val UNREADABLE_FOLDER = "フォルダを読み取れません"
            override val INVALID_PATH = "無効なパス"
            override val PATH_NOT_FOUND = "指定されたパスは存在しません。"
            override val PATH_NOT_FOLDER = "指定されたパスはフォルダではありません。"
            override val FOLDER_ACCESS_DENIED = "このフォルダにアクセスする権限がありません。"
            override val FILE_NAME_REQUIRED = "ファイル名を入力してください"
            override val FILE_NAME_INVALID = "ファイル名に使用できない文字が含まれています"
            override val CONFIRM_OVERWRITE = "上書きの確認"

            override fun fileExists(fileName: String) = "ファイル「$fileName」はすでに存在します。上書きしますか?"

            override fun cannotOpen(target: String) = "$target を開けません"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "入力"
            override val OUTPUT = "出力"
            override val INPUTS = "入力"
            override val INPUT_KIND = "入力"
            override val OUTPUT_KIND = "出力"
            override val LOGIC_GATES = "論理ゲート"
            override val WIRE = "配線"
            override val COMPONENT = "部品"
            override val INPUT_TOOL = "入力(値をクリックすると切り替わります)"
            override val WIRE_TOOL = "配線(始点、次に終点をクリックするか、ピンからドラッグ)"
            override val INPUT_ACTIONS = "入力の操作"
            override val OUTPUT_ACTIONS = "出力の操作"
            override val GATE_ACTIONS = "論理ゲートの操作"
            override val WIRE_ACTIONS = "配線の操作"
            override val INPUT_PROPERTIES = "入力のプロパティ"
            override val OUTPUT_PROPERTIES = "出力のプロパティ"
            override val GATE_PROPERTIES = "論理ゲートのプロパティ"
            override val TOGGLE_VALUE = "値を切り替え"
            override val ADD_INPUT = "入力を追加"
            override val REMOVE_INPUT = "入力を削除"
            override val DELETE_WIRE = "配線を削除"
            override val TRUTH_TABLE = "真理値表"
            override val TRUTH_TABLE_ELLIPSIS = "真理値表..."
            override val SHOW_SIMULATION = "シミュレーションの値を表示"
            override val HIDE_SIMULATION = "シミュレーションの値を隠す"
            override val SHOW_SIMULATION_MENU = "シミュレーションの値を表示"
            override val CIRCUIT_OSCILLATES = "回路が発振しています。一部の値は確定できません"
            override val COMPONENT_UPDATED = "部品を変更しました"
            override val INPUT_DELETED = "入力を削除しました"
            override val OUTPUT_DELETED = "出力を削除しました"
            override val GATE_DELETED = "ゲートを削除しました"
            override val WIRE_CREATED = "配線を作成しました"
            override val WIRE_DELETED = "配線を削除しました"
            override val INVALID_WIRE = "無効な配線です"
            override val VALUE = "値"
            override val CURRENT_VALUE = "現在の値"
            override val HIGH_VALUE = "1(High)"
            override val LOW_VALUE = "0(Low)"
            override val UNDEFINED_VALUE = "未定義"
            override val INPUT_COUNT = "入力の数"
            override val GATE_TYPE = "ゲートの種類"
            override val GATE_LABEL_EXAMPLE = "任意、例: U1"
            override val BOOLEAN_EXPRESSION = "論理式"
            override val EXPRESSIONS = "式"
            override val TRUTH_TABLE_NEEDS_OUTPUT = "真理値表を計算するには、回路に出力を 1 つ以上追加してください。"
            override val LOGIC_EMPTY_HINT =
                "ツールバーから入力、出力、論理ゲートのいずれかを選び、キャンバスをクリックしてください。\n2 " + "つの要素をつなぐには、ピンから別のピンへドラッグします。"

            override fun gate(gate: String) = "$gate ゲート"

            override fun logicGateKind(gate: String) = "$gate 論理ゲート"

            override fun inputNumber(number: Int) = "入力 $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "回路の入力は $count 個ですが、真理値表が対応するのは最大 $max 個です。"
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "言語"
            override val LANGUAGE_SAVE_FAILED = "選択した言語を保存できません"
            override val THEME_SAVE_FAILED = "選択したテーマを保存できません"
            override val FILE = "ファイル"
            override val EDIT = "編集"
            override val VIEW = "表示"
            override val TOOLS = "ツール"
            override val ELEMENT = "要素"
            override val HELP = "ヘルプ"
            override val EXPORT = "書き出し"
            override val NEW_DIAGRAM = "新しい図"
            override val OPEN_DIAGRAM_ELLIPSIS = "図を開く..."
            override val SAVE_AS_ELLIPSIS = "名前を付けて保存..."
            override val EXPORT_PNG_ELLIPSIS = "PNG として書き出す..."
            override val AUTO_SAVE = "自動保存"
            override val AUTO_EXPORT = "自動書き出し"
            override val EXIT = "終了"
            override val UNDO = "元に戻す"
            override val REDO = "やり直す"
            override val DELETE_SELECTED = "選択した要素を削除"
            override val DELETE_KEY = "Del"
            override val ZOOM_IN = "拡大"
            override val ZOOM_OUT = "縮小"
            override val RESET_ZOOM = "ズームをリセット"
            override val DARK_THEME = "ダークテーマ"
            override val COLOR_PALETTE = "カラーパレット"
            override val FULL_SCREEN = "全画面表示"
            override val SELECT_AND_MOVE = "選択と移動"
            override val NO_ELEMENT_SELECTED = "要素が選択されていません"
            override val USER_GUIDE = "ユーザーガイド"
            override val WEBSITE = "JDER のウェブサイト"
            override val REPORT_ISSUE = "問題を報告"
            override val CONTACT_SUPPORT = "サポートに問い合わせる"
            override val SOURCE_CODE = "ソースコード"
            override val ABOUT = "JDER について"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "テーブル"
            override val NEW_TABLE = "新規テーブル"
            override val CREATE_TABLE = "テーブルを作成"
            override val TABLE_ACTIONS = "テーブルの操作"
            override val TABLE_PROPERTIES = "テーブルのプロパティ"
            override val TABLE_UPDATED = "テーブルを変更しました"
            override val TABLE_DELETED = "テーブルを削除しました"
            override val COLUMNS = "列"
            override val EDIT_COLUMN = "列を編集"
            override val DELETE_COLUMN = "列を削除"
            override val COLUMN_ADDED = "列を追加しました"
            override val COLUMN_UPDATED = "列を変更しました"
            override val COLUMN_DELETED = "列を削除しました"
            override val FOREIGN_KEY = "外部キー"
            override val FOREIGN_KEYS = "外部キー"
            override val NEW_FOREIGN_KEY = "新しい外部キー"
            override val CREATE_FOREIGN_KEY = "外部キーを作成"
            override val ADD_FOREIGN_KEY = "外部キーを追加"
            override val DELETE_FOREIGN_KEY = "外部キーを削除"
            override val FOREIGN_KEY_ACTIONS = "外部キーの操作"
            override val FOREIGN_KEY_CREATED = "外部キーを作成しました"
            override val FOREIGN_KEY_DELETED = "外部キーを削除しました"
            override val FOREIGN_KEY_TARGET = "外部キーの参照先"
            override val FOREIGN_KEY_REQUIREMENT = "外部キーを作成するには、いずれかのテーブルに主キー列か一意な値の列が必要です"
            override val PRIMARY_KEY_DETAIL = "主キー"
            override val PRIMARY_KEY_TAG = "主キー"
            override val NO_PRIMARY_KEY = "なし"
            override val NO_REFERENCE = "なし"
            override val UNIQUE_TAG = "一意"
            override val OPTIONAL_TAG = "任意"
            override val OPTIONAL = "任意"
            override val NULLABLE = "任意(NULL を許可)"
            override val UNIQUE_VALUE = "一意な値"
            override val REFERENCED_TABLE = "参照先テーブル"
            override val PART_OF_PRIMARY_KEY = "主キーの一部"
            override val RELATIONAL_EMPTY_HINT =
                "ツールバーからテーブルかノートを選び、キャンバスをクリックしてください。\n2 " +
                    "つのテーブルをつなぐには、外部キーを選び、参照元のテーブル、次に参照先のテーブルをクリックします。"

            override fun references(column: String) = "$column を参照"

            override fun columnFor(column: String) = "$column の列"

            override fun tableWithoutPrimaryKey(table: String) =
                "テーブル「$table」には主キーがありません。外部キーを作成する前に追加してください"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "列 $column は存在しないテーブルを参照しています: $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "列 $column は存在しない列を参照しています: $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "オブジェクト"
            override val LIFELINE = "ライフライン"
            override val MESSAGE = "メッセージ"
            override val FRAGMENT = "フラグメント"
            override val STEREOTYPES = "ステレオタイプ"
            override val CREATE_OBJECT = "オブジェクトを作成"
            override val CREATE_BOUNDARY = "バウンダリを作成"
            override val CREATE_CONTROL = "コントロールを作成"
            override val CREATE_ENTITY_LIFELINE = "エンティティを作成"
            override val CREATE_MESSAGE = "メッセージを作成"
            override val CREATE_FRAGMENT = "複合フラグメントを作成(alt、opt、loop...)"
            override val LIFELINE_ACTIONS = "ライフラインの操作"
            override val MESSAGE_ACTIONS = "メッセージの操作"
            override val FRAGMENT_ACTIONS = "フラグメントの操作"
            override val LIFELINE_PROPERTIES = "ライフラインのプロパティ"
            override val FRAGMENT_PROPERTIES = "フラグメントのプロパティ"
            override val NEW_MESSAGE = "新しいメッセージ"
            override val EDIT_MESSAGE = "メッセージを編集"
            override val LIFELINE_UPDATED = "ライフラインを変更しました"
            override val MESSAGE_CREATED = "メッセージを作成しました"
            override val MESSAGE_UPDATED = "メッセージを変更しました"
            override val FRAGMENT_UPDATED = "フラグメントを変更しました"
            override val LIFELINE_DELETED = "ライフラインを削除しました"
            override val MESSAGE_DELETED = "メッセージを削除しました"
            override val FRAGMENT_DELETED = "フラグメントを削除しました"
            override val MESSAGES_SENT = "送信メッセージ"
            override val MESSAGES_RECEIVED = "受信メッセージ"
            override val CONDITION = "条件"
            override val DEFAULT_CONDITION = "条件"
            override val INTERACTION = "相互作用"
            override val REFERENCED_INTERACTION = "参照する相互作用"
            override val OPERANDS = "オペランド"
            override val ADDITIONAL_OPERANDS = "追加のオペランド"
            override val ADD_OPERAND = "オペランドを追加"
            override val REMOVE_OPERAND = "オペランドを削除"
            override val LIFELINE_NAME_EXAMPLE = "例: c : カート"
            override val MESSAGE_LABEL_EXAMPLE = "例: login(ユーザー, パスワード)"
            override val REFERENCE_EXAMPLE = "例: ログインする"
            override val CONDITION_EXAMPLE = "例: 登録済みユーザー"
            override val SYNCHRONOUS = "同期"
            override val ASYNCHRONOUS = "非同期"
            override val REPLY = "応答"
            override val CREATION = "生成"
            override val DESTRUCTION = "破棄"
            override val ALTERNATIVE = "選択分岐"
            override val OPTION = "オプション"
            override val LOOP = "ループ"
            override val PARALLEL = "並列"
            override val BREAK = "中断"
            override val CRITICAL_REGION = "クリティカル領域"
            override val REFERENCE = "参照"
            override val SEQUENCE_EMPTY_HINT =
                "ツールバーからアクター、オブジェクトなどの参加者を選び、キャンバスをクリックしてください。" +
                    "\nメッセージを作成するには「メッセージ」を選び、送信側、次に受信側のライフラインをクリックするか、" +
                    "線から線へドラッグします。"

            override fun messageMissingSource(message: String, source: String) =
                "メッセージ $message の送信元が存在しません: $source"

            override fun messageMissingTarget(message: String, target: String) =
                "メッセージ $message の送信先が存在しません: $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "状態"
            override val TRANSITION = "遷移"
            override val CREATE_STATE = "状態を作成"
            override val CREATE_TRANSITION = "遷移を作成(開始状態、次に到達状態をクリックするか、状態の縁からドラッグ)"
            override val STATE_ACTIONS = "状態の操作"
            override val TRANSITION_ACTIONS = "遷移の操作"
            override val STATE_PROPERTIES = "状態のプロパティ"
            override val TRANSITION_PROPERTIES = "遷移のプロパティ"
            override val NEW_TRANSITION = "新しい遷移"
            override val STATE_UPDATED = "状態を変更しました"
            override val TRANSITION_CREATED = "遷移を作成しました"
            override val TRANSITION_UPDATED = "遷移を変更しました"
            override val STATE_DELETED = "状態を削除しました"
            override val TRANSITION_DELETED = "遷移を削除しました"
            override val EDIT_TRANSITION = "遷移を編集"
            override val DELETE_TRANSITION = "遷移を削除"
            override val SET_INITIAL_STATE = "初期状態に設定"
            override val SET_FINAL_STATE = "受理状態に設定"
            override val REMOVE_FROM_FINAL_STATES = "受理状態から外す"
            override val INITIAL_STATE_SET = "初期状態を設定しました"
            override val FINAL_STATE_SET = "受理状態を設定しました"
            override val STATE_REMOVED_FROM_FINAL = "状態を受理状態から外しました"
            override val RESET_SHAPE = "形をリセット"
            override val INITIAL = "初期"
            override val FINAL = "受理"
            override val INITIAL_STATE = "初期状態"
            override val FINAL_STATE = "受理状態"
            override val NEXT_STATE = "次の状態"
            override val UNKNOWN_STATE = "不明な状態"
            override val OUTGOING_TRANSITIONS = "出ていく遷移"
            override val DUPLICATE_STATE_NAME = "この名前の状態はすでに存在します"
            override val MOORE_STATE_OUTPUT_HINT = "ムーア型機械では、出力は状態だけで決まります。"
            override val MEALY_TRANSITION_OUTPUT_HINT = "ミーリ型機械では、出力は状態と入力で決まります。「入力/出力」の形で書きます。"
            override val FINAL_STATES_HINT = "任意: 古典的な定義では、ミーリ型とムーア型の機械に受理状態はありません。"
            override val MULTIPLE_INPUTS_HINT = "同じ効果を持つ複数の入力はコンマで区切ります。例: 0,1"
            override val TRANSITION_TABLE = "遷移表"
            override val TRANSITION_TABLE_TITLE = "遷移表"
            override val TRANSITION_TABLE_ELLIPSIS = "遷移表..."
            override val NO_STATES_FOR_TABLE = "遷移表を作るには、状態を 1 つ以上追加してください。"
            override val MEALY_TABLE_HINT = "各セルは、行の状態と列の入力に対する次の状態と出力(状態/出力)を示します。"
            override val MOORE_TABLE_HINT = "各セルは、行の状態と列の入力に対する次の状態を示します。出力は状態だけで決まります。"
            override val INITIAL_AND_FINAL_MARKS_HINT = "初期状態は →、受理状態は * で示します。"
            override val INITIAL_MARK_HINT = "初期状態は → で示します。"
            override val TO_CHECK = "要確認"
            override val SIMULATE_SEQUENCE = "入力列をシミュレーション"
            override val SIMULATE_SEQUENCE_TITLE = "入力列のシミュレーション"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "入力列のシミュレーション..."
            override val INPUT_SEQUENCE = "入力列"
            override val OUTPUT_SEQUENCE = "出力列"
            override val REACHED_STATE = "到達した状態"
            override val SEPARATE_SYMBOLS_HINT = "記号はスペースかコンマで区切ってください。"
            override val SEQUENCE_STOPPED = "入力列は拒否されました。機械が最後まで進めずに停止します"
            override val OUTCOME = "結果"
            override val ACCEPTED = "受理"
            override val REJECTED = "拒否"
            override val SET_INITIAL_STATE_FIRST = "先に機械の初期状態を設定してください。"
            override val MEALY_EMPTY_HINT = "ミーリ型機械では、出力は遷移に「入力/出力」の形で書きます。"
            override val MOORE_EMPTY_HINT = "ムーア型機械では、出力は状態の名前の下に書きます。"
            override val STATE_MACHINE_EMPTY_HINT =
                "ツールバーから「状態」を選び、キャンバスをクリックしてください。\n遷移を作成するには、" + "状態の縁から到達状態(同じ状態も可)までドラッグします。"

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "出ていく遷移: $outgoing、入ってくる遷移: $incoming"

            override fun towards(state: String) = "$state へ"

            override fun transitionBetween(source: String, target: String) = "$source から $target へ"

            override fun selfTransition(state: String) = "$state から自分自身へ"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state には入力 $inputs の遷移がすでにあるため、機械は非決定性になります"

            override fun typeSymbolsHint(example: String) =
                "記号を続けて入力してください(例: $example)。スペースとコンマは無視されます。"

            override fun sequenceAccepted(state: String) = "入力列は受理されました。$state は受理状態です"

            override fun sequenceRejected(state: String) = "入力列は拒否されました。$state は受理状態ではありません"

            override fun missingInitialState(action: String) = "初期状態がありません。状態を選んで「$action」を使ってください。"

            override fun stateWithInput(state: String, input: String) = "$state と入力 $input"

            override fun nondeterministicTransitions(cases: String) =
                "同じ入力の遷移が複数あります(機械は非決定性です): $cases"

            override fun undefinedTransitions(cases: String) = "未定義の遷移: $cases"

            override fun transitionsWithoutInput(transitions: String) = "入力のない遷移: $transitions"

            override fun statesWithoutOutput(states: String) = "出力のない状態: $states"

            override fun transitionsWithoutOutput(transitions: String) = "出力のない遷移: $transitions"

            override fun unreachableStates(states: String) = "初期状態から到達できない状態: $states"

            override fun andOthers(listed: String, others: Int) = "$listed ほか $others 件"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step: 状態 $state から出る、入力 $input の遷移はありません。"

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step: 状態 $state から入力 $input " + "の遷移が複数出ています(機械は非決定性です)。"

            override fun transitionToMissingState(step: Int) = "t = $step: 遷移先の状態が存在しません。"

            override fun missingInitialStateId(state: String) = "初期状態が存在しません: $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "遷移 $transition の開始状態が存在しません: $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "遷移 $transition の到達状態が存在しません: $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "アクター"
            override val USE_CASE = "ユースケース"
            override val SYSTEM = "システム"
            override val NEW_ACTOR = "新しいアクター"
            override val NEW_USE_CASE = "新しいユースケース"
            override val CREATE_ACTOR = "アクターを作成"
            override val CREATE_USE_CASE = "ユースケースを作成"
            override val CREATE_SYSTEM = "システムを作成"
            override val CREATE_USE_CASE_RELATION = "関係を作成(始点の要素、次に終点をクリック)"
            override val ACTOR_ACTIONS = "アクターの操作"
            override val USE_CASE_ACTIONS = "ユースケースの操作"
            override val SYSTEM_ACTIONS = "システムの操作"
            override val ACTOR_PROPERTIES = "アクターのプロパティ"
            override val USE_CASE_PROPERTIES = "ユースケースのプロパティ"
            override val SYSTEM_PROPERTIES = "システムのプロパティ"
            override val ACTOR_UPDATED = "アクターを変更しました"
            override val USE_CASE_UPDATED = "ユースケースを変更しました"
            override val SYSTEM_UPDATED = "システムを変更しました"
            override val ACTOR_DELETED = "アクターを削除しました"
            override val USE_CASE_DELETED = "ユースケースを削除しました"
            override val SYSTEM_DELETED = "システムを削除しました"
            override val EDIT_NAME = "名前を編集"
            override val EDIT_TYPE = "種類を編集"
            override val EDIT_RELATION_TYPE = "関係の種類を編集"
            override val GENERALIZATION = "汎化"
            override val UNKNOWN_ELEMENT = "不明な要素"
            override val USE_CASE_EMPTY_HINT =
                "ツールバーからアクター、ユースケース、システム、ノートのいずれかを選び、" + "キャンバスをクリックしてください"
        }
}
