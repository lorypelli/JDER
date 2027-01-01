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

object Portuguese : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "Não foi possível carregar a fonte de símbolos"
            override val READ_ONLY_FILE = "o arquivo é somente leitura"
            override val IMAGE_ENCODING_FAILED = "Não foi possível codificar a imagem"
            override val UPDATE_AVAILABLE = "Atualização disponível"
            override val UPDATE_AVAILABLE_MESSAGE =
                "Há uma nova versão do JDER. Ao atualizar, o JDER é fechado e reaberto."
            override val UPDATE = "Atualizar"
            override val UPDATE_FAILED = "Falha na atualização"
            override val CORRUPTED_DOWNLOAD = "o arquivo baixado está corrompido"
            override val LATER = "Mais tarde"
            override val ABOUT_TEXT =
                "Editor de diagramas Entidade-Relacionamento, esquemas relacionais, diagramas de " +
                    "classes, de casos de uso, de sequência, lógicos e máquinas de estados finitos " +
                    "de Mealy e de Moore.\n\nReescrita completa em Kotlin e Compose do software " +
                    "original criado por Alessandro Ballini e depois mantido por Gianvito " +
                    "Pio.\n\nLicença MIT"

            override fun gitHubStatus(code: Int) = "O GitHub respondeu com o código $code"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "Classe"
            override val INTERFACE = "Interface"
            override val ENUM = "Enum"
            override val ENUMERATION = "Enumeração"
            override val ABSTRACT_CLASS = "Classe abstrata"
            override val NEW_CLASS = "NovaClasse"
            override val NEW_INTERFACE = "NovaInterface"
            override val NEW_ENUM = "NovoEnum"
            override val CREATE_CLASS = "Criar classe"
            override val CREATE_INTERFACE = "Criar interface"
            override val CREATE_ENUM = "Criar enum"
            override val CREATE_CLASS_RELATION =
                "Criar relação (clique na classe de origem e depois no destino)"
            override val CLASS_ACTIONS = "Ações da classe"
            override val CLASS_PROPERTIES = "Propriedades da classe"
            override val CLASS_UPDATED = "Classe modificada"
            override val CLASS_DELETED = "Classe excluída"
            override val CLASS_ABSTRACT = "Abstrata"
            override val METHOD_ABSTRACT = "Abstrato"
            override val STATIC = "Estático"
            override val VISIBILITY = "Visibilidade"
            override val PUBLIC = "Público"
            override val PRIVATE = "Privado"
            override val PROTECTED = "Protegido"
            override val METHODS = "Métodos"
            override val EDIT_METHOD = "Editar método"
            override val METHOD_ADDED = "Método adicionado"
            override val EDIT_MEMBER = "Editar membro"
            override val DELETE_MEMBER = "Excluir membro"
            override val MEMBER_UPDATED = "Membro modificado"
            override val MEMBER_DELETED = "Membro excluído"
            override val SOURCE_MULTIPLICITY = "Multiplicidade de origem"
            override val TARGET_MULTIPLICITY = "Multiplicidade de destino"
            override val SOURCE_MULTIPLICITY_SHORT = "Mult. origem"
            override val TARGET_MULTIPLICITY_SHORT = "Mult. destino"
            override val AGGREGATION = "Agregação"
            override val COMPOSITION = "Composição"
            override val INHERITANCE = "Herança"
            override val REALIZATION = "Realização"
            override val DEPENDENCY = "Dependência"
            override val CLASS_EMPTY_HINT =
                "Escolha Classe, Interface, Enum ou Nota na barra de ferramentas e clique na tela"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                Uso: java -jar JDER.jar [--json <arquivo.json>] [--png <arquivo.png>]

                Opções:
                  --json <arquivo>  abre o diagrama salvo no arquivo JSON, na aba do seu tipo
                                    (se o arquivo não existir ou o tipo não for reconhecido, o tipo é
                                    escolhido na inicialização; um arquivo novo é salvo na primeira
                                    alteração)
                  --png <arquivo>   salva o diagrama como imagem PNG e a atualiza automaticamente a cada
                                    alteração
                  -h, --help        mostra esta mensagem e sai

                Se faltar, a extensão .json ou .png é adicionada ao nome do arquivo.

                Exemplo:
                  java -jar JDER.jar --json diagrama.json --png diagrama.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "não é possível abrir o arquivo JSON"

            override fun unexpectedArgument(argument: String) = "Argumento inesperado: $argument"

            override fun unknownOption(option: String) = "Opção desconhecida: $option"

            override fun missingFileAfter(option: String) = "Falta o arquivo depois de $option"

            override fun repeatedOption(option: String) =
                "Opção $option repetida: o primeiro arquivo é usado"

            override fun isFolder(path: String) = "$path é uma pasta"

            override fun missingFolder(path: String) = "a pasta $path não existe"

            override fun optionIgnored(option: String, reason: String) =
                "Opção $option ignorada: $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "Adicionar"
            override val CANCEL = "Cancelar"
            override val CLOSE = "Fechar"
            override val CONFIRM = "Confirmar"
            override val COPY = "Copiar"
            override val COPY_FAILED = "Não foi possível copiar para a área de transferência"
            override val DELETE = "Excluir"
            override val EDIT_PROPERTIES = "Editar propriedades"
            override val EDIT_TEXT = "Editar texto"
            override val NAME = "Nome"
            override val NOTE = "Nota"
            override val OK = "OK"
            override val SAVE = "Salvar"
            override val YES = "Sim"
            override val NO = "Não"
            override val ADD_ATTRIBUTE = "Adicionar atributo"
            override val ADD_COLUMN = "Adicionar coluna"
            override val ADD_METHOD = "Adicionar método"
            override val CREATE_NOTE = "Criar nota"
            override val RELATION = "Relação"
            override val TYPE = "Tipo"
            override val FROM = "De"
            override val TO = "Para"
            override val LABEL = "Rótulo"
            override val DOCUMENTATION = "Documentação"
            override val WIDTH = "Largura"
            override val HEIGHT = "Altura"
            override val SIZE = "Tamanho"
            override val PROPERTIES = "Propriedades"
            override val CLOSE_PROPERTIES_PANEL = "Fechar o painel de propriedades"
            override val REVERSE_DIRECTION = "Inverter direção"
            override val NEW_NOTE = "Nova nota"
            override val NOTE_ACTIONS = "Ações da nota"
            override val NOTE_PROPERTIES = "Propriedades da nota"
            override val NOTE_TEXT = "Texto"
            override val NOTE_UPDATED = "Nota modificada"
            override val NOTE_DELETED = "Nota excluída"
            override val RELATION_ACTIONS = "Ações da relação"
            override val RELATION_TYPE = "Tipo de relação"
            override val EDIT_RELATION = "Editar relação"
            override val RELATION_CREATED = "Relação criada"
            override val RELATION_UPDATED = "Relação modificada"
            override val RELATION_DELETED = "Relação excluída"
            override val ASSOCIATION = "Associação"
            override val PRIMARY_KEY = "Chave primária"
            override val ATTRIBUTES = "Atributos"
            override val EDIT_ATTRIBUTE = "Editar atributo"
            override val DELETE_ATTRIBUTE = "Excluir atributo"
            override val ATTRIBUTE_ADDED = "Atributo adicionado"
            override val ATTRIBUTE_UPDATED = "Atributo modificado"
            override val ATTRIBUTE_DELETED = "Atributo excluído"

            override fun yesNo(value: Boolean) = if (value) "sim" else "não"

            override fun example(value: String) = "ex.: $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "Diagrama E/R"
            override val RELATIONAL_SCHEMA = "Esquema relacional"
            override val CLASS_DIAGRAM = "Diagrama de classes"
            override val USE_CASE_DIAGRAM = "Casos de uso"
            override val SEQUENCE_DIAGRAM = "Diagrama de sequência"
            override val LOGIC_DIAGRAM = "Diagrama lógico"
            override val MEALY_MACHINE = "Máquina de Mealy"
            override val MOORE_MACHINE = "Máquina de Moore"
            override val AN_ER_DIAGRAM = "um diagrama E/R"
            override val A_RELATIONAL_SCHEMA = "um esquema relacional"
            override val A_CLASS_DIAGRAM = "um diagrama de classes"
            override val A_USE_CASE_DIAGRAM = "um diagrama de casos de uso"
            override val A_SEQUENCE_DIAGRAM = "um diagrama de sequência"
            override val A_LOGIC_DIAGRAM = "um diagrama lógico"
            override val A_MEALY_MACHINE = "uma máquina de Mealy"
            override val A_MOORE_MACHINE = "uma máquina de Moore"
            override val NEW_ER_DIAGRAM = "Novo diagrama E/R"
            override val NEW_ER_DIAGRAM_NAME = "Novo diagrama E-R"
            override val NEW_RELATIONAL_SCHEMA = "Novo esquema relacional"
            override val NEW_CLASS_DIAGRAM = "Novo diagrama de classes"
            override val NEW_USE_CASE_DIAGRAM = "Novo diagrama de casos de uso"
            override val NEW_SEQUENCE_DIAGRAM = "Novo diagrama de sequência"
            override val NEW_LOGIC_DIAGRAM = "Novo diagrama lógico"
            override val NEW_MEALY_MACHINE = "Nova máquina de Mealy"
            override val NEW_MOORE_MACHINE = "Nova máquina de Moore"
            override val CHOOSE_DIAGRAM_TYPE = "Escolha o tipo de diagrama"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "o arquivo contém $found: abra-o pela aba “$foundTab” em vez de “$expectedTab”"
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "Entidade"
            override val NEW_ENTITY = "Nova entidade"
            override val NEW_RELATIONSHIP = "Novo relacionamento"
            override val CREATE_ENTITY = "Criar entidade"
            override val CREATE_RELATIONSHIP = "Criar relacionamento"
            override val ENTITY_ACTIONS = "Ações da entidade"
            override val ENTITY_PROPERTIES = "Propriedades da entidade"
            override val RELATIONSHIP_PROPERTIES = "Propriedades do relacionamento"
            override val ENTITY_UPDATED = "Entidade modificada"
            override val ENTITY_DELETED = "Entidade excluída"
            override val UNKNOWN_ENTITY = "Entidade desconhecida"
            override val WEAK_ENTITY = "Entidade fraca"
            override val WEAK = "Fraca"
            override val STRONG = "Forte"
            override val CONNECTIONS = "Conexões"
            override val CARDINALITY = "Cardinalidade"
            override val ROLE = "Papel"
            override val OPTIONAL_ROLE = "Papel (opcional)"
            override val ADD_CONNECTION = "Adicionar conexão"
            override val CREATE_CONNECTION = "Criar conexão"
            override val EDIT_CONNECTION = "Editar conexão"
            override val DELETE_CONNECTION = "Excluir conexão"
            override val CONNECTION_CREATED = "Conexão criada"
            override val CONNECTION_UPDATED = "Conexão modificada"
            override val CONNECTION_DELETED = "Conexão excluída"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "Converter em entidade associativa"
            override val RELATIONSHIP_CONVERTED =
                "Relacionamento convertido em entidade associativa"
            override val NO_ENTITIES_YET =
                "O diagrama ainda não tem entidades: crie uma antes de adicionar conexões."
            override val ALL_ENTITIES_CONNECTED =
                "Todas as entidades já estão conectadas duas vezes a este relacionamento."
            override val NO_ENTITY_AVAILABLE = "Nenhuma entidade disponível."
            override val KEY_ATTRIBUTES_HINT = "Atributos do tipo Chave são sempre chaves primárias"
            override val MULTIPLICITY_EXAMPLE = "Multiplicidade (ex.: 1..N, 0..N)"
            override val COMPONENTS = "Componentes"
            override val ADD_COMPONENT = "Adicionar componente"
            override val REMOVE_COMPONENT = "Remover componente"
            override val COMPONENT_NAME = "Nome do componente"
            override val NO_COMPONENTS =
                "Nenhum componente. Adicione componentes ao atributo composto."
            override val NORMAL = "Normal"
            override val KEY = "Chave"
            override val MULTIVALUED = "Multivalorado"
            override val DERIVED = "Derivado"
            override val COMPOSITE = "Composto"
            override val ER_EMPTY_HINT =
                "Escolha Entidade, Relacionamento ou Nota na barra de ferramentas e clique na " +
                    "tela.\nPara ligar um relacionamento às entidades, selecione-o e use Adicionar " +
                    "conexão no painel de propriedades ou no menu de contexto."
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "Abrir diagrama"
            override val SAVE_DIAGRAM = "Salvar diagrama"
            override val EXPORT_PNG = "Exportar como PNG"
            override val NEW_DIAGRAM_CREATED = "Novo diagrama criado"
            override val NOTHING_TO_EXPORT = "O diagrama está vazio: não há nada para exportar"
            override val ACTION_UNDONE = "Ação desfeita"
            override val ACTION_REDONE = "Ação refeita"
            override val SAVE_FAILED = "Erro ao salvar"
            override val AUTO_SAVE_FAILED = "Erro no salvamento automático"
            override val EXPORT_FAILED = "Erro ao exportar"
            override val AUTO_EXPORT_FAILED = "Erro na exportação automática"
            override val LOAD_FAILED = "Erro ao carregar"
            override val AUTO_SAVE_DISABLED = "Salvamento automático desativado"
            override val AUTO_EXPORT_DISABLED = "Exportação automática desativada"

            override fun diagramSaved(fileName: String) = "Diagrama salvo: $fileName"

            override fun diagramLoaded(fileName: String) = "Diagrama carregado: $fileName"

            override fun imageSaved(fileName: String) = "Imagem salva: $fileName"

            override fun autoSaveEnabled(fileName: String) =
                "Salvamento automático ativado: $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "Salvamento automático no navegador ativado: $fileName"

            override fun diagramRestored(fileName: String) =
                "Diagrama restaurado do navegador: $fileName"

            override fun autoExportEnabled(fileName: String) =
                "Exportação automática ativada: $fileName"

            override val CONFIRM_EXIT_TITLE = "Confirmar saída"
            override val CONFIRM_EXIT_MESSAGE = "Há alterações não salvas. Deseja sair mesmo assim?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "Confirmar novo diagrama"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE =
                "Há alterações não salvas. Deseja criar um novo diagrama mesmo assim?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "Confirmar abertura"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE =
                "Há alterações não salvas. Deseja abrir outro diagrama mesmo assim?"
            override val OPEN = "Abrir"
            override val OVERWRITE = "Substituir"
            override val PATH = "Caminho"
            override val FILE_NAME = "Nome do arquivo"
            override val PARENT_FOLDER = "Pasta acima"
            override val RELOAD = "Recarregar"
            override val SHOW_ONLY_JSON = "Mostrar apenas arquivos JSON"
            override val EMPTY_FOLDER = "Pasta vazia"
            override val UNREADABLE_FOLDER = "Não foi possível ler a pasta"
            override val INVALID_PATH = "Caminho inválido"
            override val PATH_NOT_FOUND = "O caminho informado não existe."
            override val PATH_NOT_FOLDER = "O caminho informado não é uma pasta."
            override val FOLDER_ACCESS_DENIED = "Você não tem permissão para acessar esta pasta."
            override val FILE_NAME_REQUIRED = "Digite um nome para o arquivo"
            override val FILE_NAME_INVALID = "O nome do arquivo contém caracteres inválidos"
            override val CONFIRM_OVERWRITE = "Confirmar substituição"

            override fun fileExists(fileName: String) =
                "O arquivo “$fileName” já existe. Deseja substituí-lo?"

            override fun cannotOpen(target: String) = "Não foi possível abrir $target"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "Entrada"
            override val OUTPUT = "Saída"
            override val INPUTS = "Entradas"
            override val INPUT_KIND = "entrada"
            override val OUTPUT_KIND = "saída"
            override val LOGIC_GATES = "Portas lógicas"
            override val WIRE = "Ligação"
            override val COMPONENT = "Componente"
            override val INPUT_TOOL = "Entrada (clique no valor para alterná-lo)"
            override val WIRE_TOOL =
                "Ligação (clique na origem e depois no destino, ou arraste a partir de um pino)"
            override val INPUT_ACTIONS = "Ações da entrada"
            override val OUTPUT_ACTIONS = "Ações da saída"
            override val GATE_ACTIONS = "Ações da porta lógica"
            override val WIRE_ACTIONS = "Ações da ligação"
            override val INPUT_PROPERTIES = "Propriedades da entrada"
            override val OUTPUT_PROPERTIES = "Propriedades da saída"
            override val GATE_PROPERTIES = "Propriedades da porta lógica"
            override val TOGGLE_VALUE = "Alternar valor"
            override val ADD_INPUT = "Adicionar entrada"
            override val REMOVE_INPUT = "Remover entrada"
            override val DELETE_WIRE = "Excluir ligação"
            override val TRUTH_TABLE = "Tabela verdade"
            override val TRUTH_TABLE_ELLIPSIS = "Tabela verdade..."
            override val SHOW_SIMULATION = "Mostrar os valores da simulação"
            override val HIDE_SIMULATION = "Ocultar os valores da simulação"
            override val SHOW_SIMULATION_MENU = "Mostrar valores da simulação"
            override val CIRCUIT_OSCILLATES =
                "O circuito oscila: alguns valores não podem ser determinados"
            override val COMPONENT_UPDATED = "Componente modificado"
            override val INPUT_DELETED = "Entrada excluída"
            override val OUTPUT_DELETED = "Saída excluída"
            override val GATE_DELETED = "Porta excluída"
            override val WIRE_CREATED = "Ligação criada"
            override val WIRE_DELETED = "Ligação excluída"
            override val INVALID_WIRE = "Ligação inválida"
            override val VALUE = "Valor"
            override val CURRENT_VALUE = "Valor atual"
            override val HIGH_VALUE = "1 (alto)"
            override val LOW_VALUE = "0 (baixo)"
            override val UNDEFINED_VALUE = "indefinido"
            override val INPUT_COUNT = "Número de entradas"
            override val GATE_TYPE = "Tipo de porta"
            override val GATE_LABEL_EXAMPLE = "Opcional, ex.: U1"
            override val BOOLEAN_EXPRESSION = "Expressão booleana"
            override val EXPRESSIONS = "Expressões"
            override val TRUTH_TABLE_NEEDS_OUTPUT =
                "Adicione pelo menos uma saída ao circuito para calcular a tabela verdade."
            override val LOGIC_EMPTY_HINT =
                "Escolha uma entrada, uma saída ou uma porta lógica na barra de ferramentas e " +
                    "clique na tela.\nPara ligar dois elementos, arraste de um pino até o outro."

            override fun gate(gate: String) = "Porta $gate"

            override fun logicGateKind(gate: String) = "porta lógica $gate"

            override fun inputNumber(number: Int) = "entrada $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "O circuito tem $count entradas: a tabela verdade aceita no máximo $max."
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "Idioma"
            override val LANGUAGE_SAVE_FAILED = "Não foi possível salvar o idioma escolhido"
            override val THEME_SAVE_FAILED = "Não foi possível salvar o tema escolhido"
            override val FILE = "Arquivo"
            override val EDIT = "Editar"
            override val VIEW = "Exibir"
            override val TOOLS = "Ferramentas"
            override val ELEMENT = "Elemento"
            override val HELP = "Ajuda"
            override val EXPORT = "Exportar"
            override val NEW_DIAGRAM = "Novo diagrama"
            override val OPEN_DIAGRAM_ELLIPSIS = "Abrir diagrama..."
            override val SAVE_AS_ELLIPSIS = "Salvar como..."
            override val EXPORT_PNG_ELLIPSIS = "Exportar como PNG..."
            override val AUTO_SAVE = "Salvamento automático"
            override val AUTO_EXPORT = "Exportação automática"
            override val EXIT = "Sair"
            override val UNDO = "Desfazer"
            override val REDO = "Refazer"
            override val DELETE_SELECTED = "Excluir elemento selecionado"
            override val DELETE_KEY = "Del"
            override val ZOOM_IN = "Ampliar"
            override val ZOOM_OUT = "Reduzir"
            override val RESET_ZOOM = "Redefinir zoom"
            override val DARK_THEME = "Tema escuro"
            override val COLOR_PALETTE = "Paleta de cores"
            override val FULL_SCREEN = "Tela cheia"
            override val SELECT_AND_MOVE = "Selecionar e mover"
            override val NO_ELEMENT_SELECTED = "Nenhum elemento selecionado"
            override val USER_GUIDE = "Guia do usuário"
            override val WEBSITE = "Site do JDER"
            override val REPORT_ISSUE = "Relatar um problema"
            override val CONTACT_SUPPORT = "Falar com o suporte"
            override val SOURCE_CODE = "Código-fonte"
            override val ABOUT = "Sobre o JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "Tabela"
            override val NEW_TABLE = "NovaTabela"
            override val CREATE_TABLE = "Criar tabela"
            override val TABLE_ACTIONS = "Ações da tabela"
            override val TABLE_PROPERTIES = "Propriedades da tabela"
            override val TABLE_UPDATED = "Tabela modificada"
            override val TABLE_DELETED = "Tabela excluída"
            override val COLUMNS = "Colunas"
            override val EDIT_COLUMN = "Editar coluna"
            override val DELETE_COLUMN = "Excluir coluna"
            override val COLUMN_ADDED = "Coluna adicionada"
            override val COLUMN_UPDATED = "Coluna modificada"
            override val COLUMN_DELETED = "Coluna excluída"
            override val FOREIGN_KEY = "Chave estrangeira"
            override val FOREIGN_KEYS = "Chaves estrangeiras"
            override val NEW_FOREIGN_KEY = "Nova chave estrangeira"
            override val CREATE_FOREIGN_KEY = "Criar chave estrangeira"
            override val ADD_FOREIGN_KEY = "Adicionar chave estrangeira"
            override val DELETE_FOREIGN_KEY = "Excluir chave estrangeira"
            override val FOREIGN_KEY_ACTIONS = "Ações da chave estrangeira"
            override val FOREIGN_KEY_CREATED = "Chave estrangeira criada"
            override val FOREIGN_KEY_DELETED = "Chave estrangeira excluída"
            override val FOREIGN_KEY_TARGET = "Chave estrangeira para"
            override val FOREIGN_KEY_REQUIREMENT =
                "Para criar uma chave estrangeira é preciso ter em alguma tabela uma coluna de " +
                    "chave primária ou com valor único"
            override val PRIMARY_KEY_DETAIL = "Chave primária"
            override val PRIMARY_KEY_TAG = "chave primária"
            override val NO_PRIMARY_KEY = "nenhuma"
            override val NO_REFERENCE = "Nenhuma"
            override val UNIQUE_TAG = "única"
            override val OPTIONAL_TAG = "opcional"
            override val OPTIONAL = "Opcional"
            override val NULLABLE = "Opcional (aceita NULL)"
            override val UNIQUE_VALUE = "Valor único"
            override val REFERENCED_TABLE = "Tabela referenciada"
            override val PART_OF_PRIMARY_KEY = "Parte da chave primária"
            override val RELATIONAL_EMPTY_HINT =
                "Escolha Tabela ou Nota na barra de ferramentas e clique na tela.\nPara ligar " +
                    "duas tabelas, escolha Chave estrangeira e clique primeiro na tabela que " +
                    "referencia e depois na referenciada."

            override fun references(column: String) = "referencia $column"

            override fun columnFor(column: String) = "Coluna para $column"

            override fun tableWithoutPrimaryKey(table: String) =
                "A tabela “$table” não tem chave primária: adicione uma antes de criar a chave " +
                    "estrangeira"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "A coluna $column referencia uma tabela inexistente: $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "A coluna $column referencia uma coluna inexistente: $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "Objeto"
            override val LIFELINE = "Linha de vida"
            override val MESSAGE = "Mensagem"
            override val FRAGMENT = "Fragmento"
            override val STEREOTYPES = "Estereótipos"
            override val CREATE_OBJECT = "Criar objeto"
            override val CREATE_BOUNDARY = "Criar boundary"
            override val CREATE_CONTROL = "Criar control"
            override val CREATE_ENTITY_LIFELINE = "Criar entity"
            override val CREATE_MESSAGE = "Criar mensagem"
            override val CREATE_FRAGMENT = "Criar fragmento combinado (alt, opt, loop...)"
            override val LIFELINE_ACTIONS = "Ações da linha de vida"
            override val MESSAGE_ACTIONS = "Ações da mensagem"
            override val FRAGMENT_ACTIONS = "Ações do fragmento"
            override val LIFELINE_PROPERTIES = "Propriedades da linha de vida"
            override val FRAGMENT_PROPERTIES = "Propriedades do fragmento"
            override val NEW_MESSAGE = "Nova mensagem"
            override val EDIT_MESSAGE = "Editar mensagem"
            override val LIFELINE_UPDATED = "Linha de vida modificada"
            override val MESSAGE_CREATED = "Mensagem criada"
            override val MESSAGE_UPDATED = "Mensagem modificada"
            override val FRAGMENT_UPDATED = "Fragmento modificado"
            override val LIFELINE_DELETED = "Linha de vida excluída"
            override val MESSAGE_DELETED = "Mensagem excluída"
            override val FRAGMENT_DELETED = "Fragmento excluído"
            override val MESSAGES_SENT = "Mensagens enviadas"
            override val MESSAGES_RECEIVED = "Mensagens recebidas"
            override val CONDITION = "Condição"
            override val DEFAULT_CONDITION = "condição"
            override val INTERACTION = "Interação"
            override val REFERENCED_INTERACTION = "Interação referenciada"
            override val OPERANDS = "Operandos"
            override val ADDITIONAL_OPERANDS = "Operandos adicionais"
            override val ADD_OPERAND = "Adicionar operando"
            override val REMOVE_OPERAND = "Remover operando"
            override val LIFELINE_NAME_EXAMPLE = "ex.: c : Carrinho"
            override val MESSAGE_LABEL_EXAMPLE = "ex.: login(usuario, senha)"
            override val REFERENCE_EXAMPLE = "ex.: Fazer login"
            override val CONDITION_EXAMPLE = "ex.: usuário registrado"
            override val SYNCHRONOUS = "Síncrona"
            override val ASYNCHRONOUS = "Assíncrona"
            override val REPLY = "Resposta"
            override val CREATION = "Criação"
            override val DESTRUCTION = "Destruição"
            override val ALTERNATIVE = "Alternativa"
            override val OPTION = "Opção"
            override val LOOP = "Laço"
            override val PARALLEL = "Paralelo"
            override val BREAK = "Interrupção"
            override val CRITICAL_REGION = "Região crítica"
            override val REFERENCE = "Referência"
            override val SEQUENCE_EMPTY_HINT =
                "Escolha Ator, Objeto ou outro participante na barra de ferramentas e clique na " +
                    "tela.\nPara criar uma mensagem, escolha Mensagem e clique primeiro na linha de " +
                    "vida remetente e depois na destinatária, ou arraste de uma linha à outra."

            override fun messageMissingSource(message: String, source: String) =
                "A mensagem $message tem uma origem inexistente: $source"

            override fun messageMissingTarget(message: String, target: String) =
                "A mensagem $message tem um destino inexistente: $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "Estado"
            override val TRANSITION = "Transição"
            override val CREATE_STATE = "Criar estado"
            override val CREATE_TRANSITION =
                "Criar transição (clique no estado de partida e depois no de chegada, ou arraste " +
                    "a partir da borda de um estado)"
            override val STATE_ACTIONS = "Ações do estado"
            override val TRANSITION_ACTIONS = "Ações da transição"
            override val STATE_PROPERTIES = "Propriedades do estado"
            override val TRANSITION_PROPERTIES = "Propriedades da transição"
            override val NEW_TRANSITION = "Nova transição"
            override val STATE_UPDATED = "Estado modificado"
            override val TRANSITION_CREATED = "Transição criada"
            override val TRANSITION_UPDATED = "Transição modificada"
            override val STATE_DELETED = "Estado excluído"
            override val TRANSITION_DELETED = "Transição excluída"
            override val EDIT_TRANSITION = "Editar transição"
            override val DELETE_TRANSITION = "Excluir transição"
            override val SET_INITIAL_STATE = "Definir como estado inicial"
            override val SET_FINAL_STATE = "Definir como estado final"
            override val REMOVE_FROM_FINAL_STATES = "Remover dos estados finais"
            override val INITIAL_STATE_SET = "Estado inicial definido"
            override val FINAL_STATE_SET = "Estado final definido"
            override val STATE_REMOVED_FROM_FINAL = "Estado removido dos estados finais"
            override val RESET_SHAPE = "Restaurar forma"
            override val INITIAL = "Inicial"
            override val FINAL = "Final"
            override val INITIAL_STATE = "Estado inicial"
            override val FINAL_STATE = "Estado final"
            override val NEXT_STATE = "Próximo estado"
            override val UNKNOWN_STATE = "Estado desconhecido"
            override val OUTGOING_TRANSITIONS = "Transições de saída"
            override val DUPLICATE_STATE_NAME = "Já existe um estado com este nome"
            override val MOORE_STATE_OUTPUT_HINT =
                "Em uma máquina de Moore, a saída depende apenas do estado."
            override val MEALY_TRANSITION_OUTPUT_HINT =
                "Em uma máquina de Mealy, a saída depende do estado e da entrada: escreve-se " +
                    "como entrada/saída."
            override val FINAL_STATES_HINT =
                "Opcional: na definição clássica, as máquinas de Mealy e de Moore não têm " +
                    "estados finais."
            override val MULTIPLE_INPUTS_HINT =
                "Separe com vírgula várias entradas com o mesmo efeito, ex.: 0,1"
            override val TRANSITION_TABLE = "Tabela de transição"
            override val TRANSITION_TABLE_TITLE = "Tabela de transição"
            override val TRANSITION_TABLE_ELLIPSIS = "Tabela de transição..."
            override val NO_STATES_FOR_TABLE =
                "Adicione pelo menos um estado para construir a tabela de transição."
            override val MEALY_TABLE_HINT =
                "Cada célula indica o próximo estado e a saída (estado/saída) para o estado da " +
                    "linha e a entrada da coluna."
            override val MOORE_TABLE_HINT =
                "Cada célula indica o próximo estado para o estado da linha e a entrada da " +
                    "coluna; a saída depende apenas do estado."
            override val INITIAL_AND_FINAL_MARKS_HINT =
                "O estado inicial é marcado com →, os finais com *."
            override val INITIAL_MARK_HINT = "O estado inicial é marcado com →."
            override val TO_CHECK = "A verificar"
            override val SIMULATE_SEQUENCE = "Simular uma sequência de entradas"
            override val SIMULATE_SEQUENCE_TITLE = "Simular uma sequência"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "Simular uma sequência..."
            override val INPUT_SEQUENCE = "Sequência de entrada"
            override val OUTPUT_SEQUENCE = "Sequência de saída"
            override val REACHED_STATE = "Estado alcançado"
            override val SEPARATE_SYMBOLS_HINT = "Separe os símbolos com espaços ou vírgulas."
            override val SEQUENCE_STOPPED = "Sequência rejeitada: a máquina para antes do fim"
            override val OUTCOME = "Resultado"
            override val ACCEPTED = "aceita"
            override val REJECTED = "rejeitada"
            override val SET_INITIAL_STATE_FIRST = "Defina primeiro o estado inicial da máquina."
            override val MEALY_EMPTY_HINT =
                "Em uma máquina de Mealy, a saída é escrita nas transições, como entrada/saída."
            override val MOORE_EMPTY_HINT =
                "Em uma máquina de Moore, a saída é escrita nos estados, abaixo do nome."
            override val STATE_MACHINE_EMPTY_HINT =
                "Escolha Estado na barra de ferramentas e clique na tela.\nPara criar uma " +
                    "transição, arraste da borda de um estado até o estado de chegada (inclusive o " +
                    "mesmo)."

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "Transições de saída: $outgoing, de entrada: $incoming"

            override fun towards(state: String) = "para $state"

            override fun transitionBetween(source: String, target: String) =
                "De $source para $target"

            override fun selfTransition(state: String) = "De $state para si mesmo"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state já tem uma transição com a entrada $inputs: a máquina não será " +
                    "determinística"

            override fun typeSymbolsHint(example: String) =
                "Escreva os símbolos um após o outro (ex.: $example); espaços e vírgulas são " +
                    "ignorados."

            override fun sequenceAccepted(state: String) =
                "Sequência aceita: $state é um estado final"

            override fun sequenceRejected(state: String) =
                "Sequência rejeitada: $state não é um estado final"

            override fun missingInitialState(action: String) =
                "Falta o estado inicial: selecione um e use “$action”."

            override fun stateWithInput(state: String, input: String) =
                "$state com a entrada $input"

            override fun nondeterministicTransitions(cases: String) =
                "Várias transições com a mesma entrada (a máquina não é determinística): $cases"

            override fun undefinedTransitions(cases: String) = "Transições não definidas: $cases"

            override fun transitionsWithoutInput(transitions: String) =
                "Transições sem entrada: $transitions"

            override fun statesWithoutOutput(states: String) = "Estados sem saída: $states"

            override fun transitionsWithoutOutput(transitions: String) =
                "Transições sem saída: $transitions"

            override fun unreachableStates(states: String) =
                "Estados inalcançáveis a partir do estado inicial: $states"

            override fun andOthers(listed: String, others: Int) = "$listed e mais $others"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step: nenhuma transição com a entrada $input sai do estado $state."

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step: várias transições com a entrada $input saem do estado $state (a " +
                    "máquina não é determinística)."

            override fun transitionToMissingState(step: Int) =
                "t = $step: a transição leva a um estado inexistente."

            override fun missingInitialStateId(state: String) =
                "O estado inicial não existe: $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "A transição $transition parte de um estado inexistente: $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "A transição $transition chega a um estado inexistente: $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "Ator"
            override val USE_CASE = "Caso de uso"
            override val SYSTEM = "Sistema"
            override val NEW_ACTOR = "Novo ator"
            override val NEW_USE_CASE = "Novo caso de uso"
            override val CREATE_ACTOR = "Criar ator"
            override val CREATE_USE_CASE = "Criar caso de uso"
            override val CREATE_SYSTEM = "Criar sistema"
            override val CREATE_USE_CASE_RELATION =
                "Criar relação (clique no elemento de origem e depois no destino)"
            override val ACTOR_ACTIONS = "Ações do ator"
            override val USE_CASE_ACTIONS = "Ações do caso de uso"
            override val SYSTEM_ACTIONS = "Ações do sistema"
            override val ACTOR_PROPERTIES = "Propriedades do ator"
            override val USE_CASE_PROPERTIES = "Propriedades do caso de uso"
            override val SYSTEM_PROPERTIES = "Propriedades do sistema"
            override val ACTOR_UPDATED = "Ator modificado"
            override val USE_CASE_UPDATED = "Caso de uso modificado"
            override val SYSTEM_UPDATED = "Sistema modificado"
            override val ACTOR_DELETED = "Ator excluído"
            override val USE_CASE_DELETED = "Caso de uso excluído"
            override val SYSTEM_DELETED = "Sistema excluído"
            override val EDIT_NAME = "Editar nome"
            override val EDIT_TYPE = "Editar tipo"
            override val EDIT_RELATION_TYPE = "Editar tipo de relação"
            override val GENERALIZATION = "Generalização"
            override val UNKNOWN_ELEMENT = "Elemento desconhecido"
            override val USE_CASE_EMPTY_HINT =
                "Escolha Ator, Caso de uso, Sistema ou Nota na barra de ferramentas e clique na " +
                    "tela"
        }
}
