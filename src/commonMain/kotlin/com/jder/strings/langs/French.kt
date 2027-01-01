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

object French : Translation {
    override val app =
        object : AppTexts {
            override val FONT_LOAD_FAILED = "Impossible de charger la police des symboles"
            override val READ_ONLY_FILE = "le fichier est en lecture seule"
            override val IMAGE_ENCODING_FAILED = "Impossible d'encoder l'image"
            override val UPDATE_AVAILABLE = "Mise à jour disponible"
            override val UPDATE_AVAILABLE_MESSAGE =
                "Une nouvelle version de JDER est disponible. La mise à jour ferme puis rouvre " +
                    "JDER."
            override val UPDATE = "Mettre à jour"
            override val UPDATE_FAILED = "Échec de la mise à jour"
            override val CORRUPTED_DOWNLOAD = "le fichier téléchargé est endommagé"
            override val LATER = "Plus tard"
            override val ABOUT_TEXT =
                "Éditeur de diagrammes Entité-Association, de schémas relationnels, de " +
                    "diagrammes de classes, de cas d'utilisation, de séquence, logiques et " +
                    "d'automates finis de Mealy et de Moore.\n\nRéécriture complète en Kotlin et " +
                    "Compose du logiciel original créé par Alessandro Ballini puis maintenu par " +
                    "Gianvito Pio.\n\nLicence MIT"

            override fun gitHubStatus(code: Int) = "GitHub a répondu avec le code $code"
        }

    override val classes =
        object : ClassTexts {
            override val CLASS = "Classe"
            override val INTERFACE = "Interface"
            override val ENUM = "Enum"
            override val ENUMERATION = "Énumération"
            override val ABSTRACT_CLASS = "Classe abstraite"
            override val NEW_CLASS = "NouvelleClasse"
            override val NEW_INTERFACE = "NouvelleInterface"
            override val NEW_ENUM = "NouvelEnum"
            override val CREATE_CLASS = "Créer une classe"
            override val CREATE_INTERFACE = "Créer une interface"
            override val CREATE_ENUM = "Créer un enum"
            override val CREATE_CLASS_RELATION =
                "Créer une relation (cliquez sur la classe source puis sur la destination)"
            override val CLASS_ACTIONS = "Actions de la classe"
            override val CLASS_PROPERTIES = "Propriétés de la classe"
            override val CLASS_UPDATED = "Classe modifiée"
            override val CLASS_DELETED = "Classe supprimée"
            override val CLASS_ABSTRACT = "Abstraite"
            override val METHOD_ABSTRACT = "Abstraite"
            override val STATIC = "Statique"
            override val VISIBILITY = "Visibilité"
            override val PUBLIC = "Public"
            override val PRIVATE = "Privé"
            override val PROTECTED = "Protégé"
            override val METHODS = "Méthodes"
            override val EDIT_METHOD = "Modifier la méthode"
            override val METHOD_ADDED = "Méthode ajoutée"
            override val EDIT_MEMBER = "Modifier le membre"
            override val DELETE_MEMBER = "Supprimer le membre"
            override val MEMBER_UPDATED = "Membre modifié"
            override val MEMBER_DELETED = "Membre supprimé"
            override val SOURCE_MULTIPLICITY = "Multiplicité source"
            override val TARGET_MULTIPLICITY = "Multiplicité destination"
            override val SOURCE_MULTIPLICITY_SHORT = "Mult. source"
            override val TARGET_MULTIPLICITY_SHORT = "Mult. dest."
            override val AGGREGATION = "Agrégation"
            override val COMPOSITION = "Composition"
            override val INHERITANCE = "Héritage"
            override val REALIZATION = "Réalisation"
            override val DEPENDENCY = "Dépendance"
            override val CLASS_EMPTY_HINT =
                "Choisissez Classe, Interface, Enum ou Note dans la barre d'outils et cliquez " +
                    "sur le canevas"
        }

    override val commandLine =
        object : CommandLineTexts {
            override val COMMAND_LINE_USAGE =
                """
                Utilisation : java -jar JDER.jar [--json <fichier.json>] [--png <fichier.png>]

                Options :
                  --json <fichier>  ouvre le diagramme enregistré dans le fichier JSON, dans l'onglet de son
                                    type (si le fichier n'existe pas ou si le type n'est pas reconnu, le type
                                    est choisi au démarrage ; un nouveau fichier est enregistré à la première
                                    modification)
                  --png <fichier>   enregistre le diagramme en image PNG et la met à jour automatiquement à
                                    chaque modification
                  -h, --help        affiche ce message et quitte

                Si elle manque, l'extension .json ou .png est ajoutée au nom du fichier.

                Exemple :
                  java -jar JDER.jar --json diagramme.json --png diagramme.png
                """
                    .trimIndent()
            override val JSON_CANNOT_BE_OPENED = "le fichier JSON ne peut pas être ouvert"

            override fun unexpectedArgument(argument: String) = "Argument inattendu : $argument"

            override fun unknownOption(option: String) = "Option inconnue : $option"

            override fun missingFileAfter(option: String) = "Fichier manquant après $option"

            override fun repeatedOption(option: String) =
                "Option $option répétée : le premier fichier est utilisé"

            override fun isFolder(path: String) = "$path est un dossier"

            override fun missingFolder(path: String) = "le dossier $path n'existe pas"

            override fun optionIgnored(option: String, reason: String) =
                "Option $option ignorée : $reason"
        }

    override val common =
        object : CommonTexts {
            override val ADD = "Ajouter"
            override val CANCEL = "Annuler"
            override val CLOSE = "Fermer"
            override val CONFIRM = "Confirmer"
            override val COPY = "Copier"
            override val COPY_FAILED = "Impossible de copier dans le presse-papiers"
            override val DELETE = "Supprimer"
            override val EDIT_PROPERTIES = "Modifier les propriétés"
            override val EDIT_TEXT = "Modifier le texte"
            override val NAME = "Nom"
            override val NOTE = "Note"
            override val OK = "OK"
            override val SAVE = "Enregistrer"
            override val YES = "Oui"
            override val NO = "Non"
            override val ADD_ATTRIBUTE = "Ajouter un attribut"
            override val ADD_COLUMN = "Ajouter une colonne"
            override val ADD_METHOD = "Ajouter une méthode"
            override val CREATE_NOTE = "Créer une note"
            override val RELATION = "Relation"
            override val TYPE = "Type"
            override val FROM = "De"
            override val TO = "Vers"
            override val LABEL = "Libellé"
            override val DOCUMENTATION = "Documentation"
            override val WIDTH = "Largeur"
            override val HEIGHT = "Hauteur"
            override val SIZE = "Dimensions"
            override val PROPERTIES = "Propriétés"
            override val CLOSE_PROPERTIES_PANEL = "Fermer le panneau des propriétés"
            override val REVERSE_DIRECTION = "Inverser le sens"
            override val NEW_NOTE = "Nouvelle note"
            override val NOTE_ACTIONS = "Actions de la note"
            override val NOTE_PROPERTIES = "Propriétés de la note"
            override val NOTE_TEXT = "Texte"
            override val NOTE_UPDATED = "Note modifiée"
            override val NOTE_DELETED = "Note supprimée"
            override val RELATION_ACTIONS = "Actions de la relation"
            override val RELATION_TYPE = "Type de relation"
            override val EDIT_RELATION = "Modifier la relation"
            override val RELATION_CREATED = "Relation créée"
            override val RELATION_UPDATED = "Relation modifiée"
            override val RELATION_DELETED = "Relation supprimée"
            override val ASSOCIATION = "Association"
            override val PRIMARY_KEY = "Clé primaire"
            override val ATTRIBUTES = "Attributs"
            override val EDIT_ATTRIBUTE = "Modifier l'attribut"
            override val DELETE_ATTRIBUTE = "Supprimer l'attribut"
            override val ATTRIBUTE_ADDED = "Attribut ajouté"
            override val ATTRIBUTE_UPDATED = "Attribut modifié"
            override val ATTRIBUTE_DELETED = "Attribut supprimé"

            override fun yesNo(value: Boolean) = if (value) "oui" else "non"

            override fun example(value: String) = "ex. $value"
        }

    override val diagramType =
        object : DiagramTypeTexts {
            override val ER_DIAGRAM = "Diagramme E/A"
            override val RELATIONAL_SCHEMA = "Schéma relationnel"
            override val CLASS_DIAGRAM = "Diagramme de classes"
            override val USE_CASE_DIAGRAM = "Cas d'utilisation"
            override val SEQUENCE_DIAGRAM = "Diagramme de séquence"
            override val LOGIC_DIAGRAM = "Diagramme logique"
            override val MEALY_MACHINE = "Machine de Mealy"
            override val MOORE_MACHINE = "Machine de Moore"
            override val AN_ER_DIAGRAM = "un diagramme E/A"
            override val A_RELATIONAL_SCHEMA = "un schéma relationnel"
            override val A_CLASS_DIAGRAM = "un diagramme de classes"
            override val A_USE_CASE_DIAGRAM = "un diagramme de cas d'utilisation"
            override val A_SEQUENCE_DIAGRAM = "un diagramme de séquence"
            override val A_LOGIC_DIAGRAM = "un diagramme logique"
            override val A_MEALY_MACHINE = "une machine de Mealy"
            override val A_MOORE_MACHINE = "une machine de Moore"
            override val NEW_ER_DIAGRAM = "Nouveau diagramme E/A"
            override val NEW_ER_DIAGRAM_NAME = "Nouveau diagramme E-A"
            override val NEW_RELATIONAL_SCHEMA = "Nouveau schéma relationnel"
            override val NEW_CLASS_DIAGRAM = "Nouveau diagramme de classes"
            override val NEW_USE_CASE_DIAGRAM = "Nouveau diagramme de cas d'utilisation"
            override val NEW_SEQUENCE_DIAGRAM = "Nouveau diagramme de séquence"
            override val NEW_LOGIC_DIAGRAM = "Nouveau diagramme logique"
            override val NEW_MEALY_MACHINE = "Nouvelle machine de Mealy"
            override val NEW_MOORE_MACHINE = "Nouvelle machine de Moore"
            override val CHOOSE_DIAGRAM_TYPE = "Choisissez le type de diagramme"

            override fun wrongDiagramType(found: String, foundTab: String, expectedTab: String) =
                "le fichier contient $found : ouvrez-le depuis l'onglet « $foundTab » au lieu " +
                    "de « $expectedTab »"
        }

    override val er =
        object : ERTexts {
            override val ENTITY = "Entité"
            override val NEW_ENTITY = "Nouvelle entité"
            override val NEW_RELATIONSHIP = "Nouvelle association"
            override val CREATE_ENTITY = "Créer une entité"
            override val CREATE_RELATIONSHIP = "Créer une association"
            override val ENTITY_ACTIONS = "Actions de l'entité"
            override val ENTITY_PROPERTIES = "Propriétés de l'entité"
            override val RELATIONSHIP_PROPERTIES = "Propriétés de l'association"
            override val ENTITY_UPDATED = "Entité modifiée"
            override val ENTITY_DELETED = "Entité supprimée"
            override val UNKNOWN_ENTITY = "Entité inconnue"
            override val WEAK_ENTITY = "Entité faible"
            override val WEAK = "Faible"
            override val STRONG = "Forte"
            override val CONNECTIONS = "Connexions"
            override val CARDINALITY = "Cardinalité"
            override val ROLE = "Rôle"
            override val OPTIONAL_ROLE = "Rôle (facultatif)"
            override val ADD_CONNECTION = "Ajouter une connexion"
            override val CREATE_CONNECTION = "Créer une connexion"
            override val EDIT_CONNECTION = "Modifier la connexion"
            override val DELETE_CONNECTION = "Supprimer la connexion"
            override val CONNECTION_CREATED = "Connexion créée"
            override val CONNECTION_UPDATED = "Connexion modifiée"
            override val CONNECTION_DELETED = "Connexion supprimée"
            override val CONVERT_TO_ASSOCIATIVE_ENTITY = "Convertir en entité associative"
            override val RELATIONSHIP_CONVERTED = "Association convertie en entité associative"
            override val NO_ENTITIES_YET =
                "Le diagramme n'a pas encore d'entités : créez-en une avant d'ajouter des " +
                    "connexions."
            override val ALL_ENTITIES_CONNECTED =
                "Toutes les entités sont déjà reliées deux fois à cette association."
            override val NO_ENTITY_AVAILABLE = "Aucune entité disponible."
            override val KEY_ATTRIBUTES_HINT =
                "Les attributs de type Clé sont toujours des clés primaires"
            override val MULTIPLICITY_EXAMPLE = "Multiplicité (ex. 1..N, 0..N)"
            override val COMPONENTS = "Composants"
            override val ADD_COMPONENT = "Ajouter un composant"
            override val REMOVE_COMPONENT = "Retirer le composant"
            override val COMPONENT_NAME = "Nom du composant"
            override val NO_COMPONENTS =
                "Aucun composant. Ajoutez des composants à l'attribut composé."
            override val NORMAL = "Normal"
            override val KEY = "Clé"
            override val MULTIVALUED = "Multivalué"
            override val DERIVED = "Dérivé"
            override val COMPOSITE = "Composé"
            override val ER_EMPTY_HINT =
                "Choisissez Entité, Association ou Note dans la barre d'outils et cliquez sur le " +
                    "canevas.\nPour relier une association aux entités, sélectionnez-la et utilisez " +
                    "Ajouter une connexion dans le panneau des propriétés ou le menu contextuel."
        }

    override val file =
        object : FileTexts {
            override val OPEN_DIAGRAM = "Ouvrir un diagramme"
            override val SAVE_DIAGRAM = "Enregistrer le diagramme"
            override val EXPORT_PNG = "Exporter en PNG"
            override val NEW_DIAGRAM_CREATED = "Nouveau diagramme créé"
            override val NOTHING_TO_EXPORT = "Le diagramme est vide : il n'y a rien à exporter"
            override val ACTION_UNDONE = "Action annulée"
            override val ACTION_REDONE = "Action rétablie"
            override val SAVE_FAILED = "Erreur lors de l'enregistrement"
            override val AUTO_SAVE_FAILED = "Erreur lors de l'enregistrement automatique"
            override val EXPORT_FAILED = "Erreur lors de l'exportation"
            override val AUTO_EXPORT_FAILED = "Erreur lors de l'exportation automatique"
            override val LOAD_FAILED = "Erreur lors du chargement"
            override val AUTO_SAVE_DISABLED = "Enregistrement automatique désactivé"
            override val AUTO_EXPORT_DISABLED = "Exportation automatique désactivée"

            override fun diagramSaved(fileName: String) = "Diagramme enregistré : $fileName"

            override fun diagramLoaded(fileName: String) = "Diagramme chargé : $fileName"

            override fun imageSaved(fileName: String) = "Image enregistrée : $fileName"

            override fun autoSaveEnabled(fileName: String) =
                "Enregistrement automatique activé : $fileName"

            override fun autoSaveEnabledInBrowser(fileName: String) =
                "Enregistrement automatique dans le navigateur activé : $fileName"

            override fun diagramRestored(fileName: String) =
                "Diagramme restauré depuis le navigateur : $fileName"

            override fun autoExportEnabled(fileName: String) =
                "Exportation automatique activée : $fileName"

            override val CONFIRM_EXIT_TITLE = "Confirmer la fermeture"
            override val CONFIRM_EXIT_MESSAGE =
                "Des modifications ne sont pas enregistrées. Voulez-vous quitter quand même ?"
            override val CONFIRM_NEW_DIAGRAM_TITLE = "Confirmer le nouveau diagramme"
            override val CONFIRM_NEW_DIAGRAM_MESSAGE =
                "Des modifications ne sont pas enregistrées. Voulez-vous créer un nouveau " +
                    "diagramme quand même ?"
            override val CONFIRM_OPEN_DIAGRAM_TITLE = "Confirmer l'ouverture"
            override val CONFIRM_OPEN_DIAGRAM_MESSAGE =
                "Des modifications ne sont pas enregistrées. Voulez-vous ouvrir un autre " +
                    "diagramme quand même ?"
            override val OPEN = "Ouvrir"
            override val OVERWRITE = "Remplacer"
            override val PATH = "Chemin"
            override val FILE_NAME = "Nom du fichier"
            override val PARENT_FOLDER = "Dossier parent"
            override val RELOAD = "Recharger"
            override val SHOW_ONLY_JSON = "Afficher seulement les fichiers JSON"
            override val EMPTY_FOLDER = "Dossier vide"
            override val UNREADABLE_FOLDER = "Impossible de lire le dossier"
            override val INVALID_PATH = "Chemin non valide"
            override val PATH_NOT_FOUND = "Le chemin indiqué n'existe pas."
            override val PATH_NOT_FOLDER = "Le chemin indiqué n'est pas un dossier."
            override val FOLDER_ACCESS_DENIED =
                "Vous n'avez pas l'autorisation d'accéder à ce dossier."
            override val FILE_NAME_REQUIRED = "Saisissez un nom de fichier"
            override val FILE_NAME_INVALID = "Le nom du fichier contient des caractères non valides"
            override val CONFIRM_OVERWRITE = "Confirmer le remplacement"

            override fun fileExists(fileName: String) =
                "Le fichier « $fileName » existe déjà. Voulez-vous le remplacer ?"

            override fun cannotOpen(target: String) = "Impossible d'ouvrir $target"
        }

    override val logic =
        object : LogicTexts {
            override val INPUT = "Entrée"
            override val OUTPUT = "Sortie"
            override val INPUTS = "Entrées"
            override val INPUT_KIND = "entrée"
            override val OUTPUT_KIND = "sortie"
            override val LOGIC_GATES = "Portes logiques"
            override val WIRE = "Liaison"
            override val COMPONENT = "Composant"
            override val INPUT_TOOL = "Entrée (cliquez sur la valeur pour la basculer)"
            override val WIRE_TOOL =
                "Liaison (cliquez sur la source puis sur la destination, ou faites glisser " +
                    "depuis une broche)"
            override val INPUT_ACTIONS = "Actions de l'entrée"
            override val OUTPUT_ACTIONS = "Actions de la sortie"
            override val GATE_ACTIONS = "Actions de la porte logique"
            override val WIRE_ACTIONS = "Actions de la liaison"
            override val INPUT_PROPERTIES = "Propriétés de l'entrée"
            override val OUTPUT_PROPERTIES = "Propriétés de la sortie"
            override val GATE_PROPERTIES = "Propriétés de la porte logique"
            override val TOGGLE_VALUE = "Basculer la valeur"
            override val ADD_INPUT = "Ajouter une entrée"
            override val REMOVE_INPUT = "Retirer une entrée"
            override val DELETE_WIRE = "Supprimer la liaison"
            override val TRUTH_TABLE = "Table de vérité"
            override val TRUTH_TABLE_ELLIPSIS = "Table de vérité..."
            override val SHOW_SIMULATION = "Afficher les valeurs de la simulation"
            override val HIDE_SIMULATION = "Masquer les valeurs de la simulation"
            override val SHOW_SIMULATION_MENU = "Afficher les valeurs de la simulation"
            override val CIRCUIT_OSCILLATES =
                "Le circuit oscille : certaines valeurs ne peuvent pas être déterminées"
            override val COMPONENT_UPDATED = "Composant modifié"
            override val INPUT_DELETED = "Entrée supprimée"
            override val OUTPUT_DELETED = "Sortie supprimée"
            override val GATE_DELETED = "Porte supprimée"
            override val WIRE_CREATED = "Liaison créée"
            override val WIRE_DELETED = "Liaison supprimée"
            override val INVALID_WIRE = "Liaison non valide"
            override val VALUE = "Valeur"
            override val CURRENT_VALUE = "Valeur actuelle"
            override val HIGH_VALUE = "1 (haut)"
            override val LOW_VALUE = "0 (bas)"
            override val UNDEFINED_VALUE = "indéfini"
            override val INPUT_COUNT = "Nombre d'entrées"
            override val GATE_TYPE = "Type de porte"
            override val GATE_LABEL_EXAMPLE = "Facultatif, ex. U1"
            override val BOOLEAN_EXPRESSION = "Expression booléenne"
            override val EXPRESSIONS = "Expressions"
            override val TRUTH_TABLE_NEEDS_OUTPUT =
                "Ajoutez au moins une sortie au circuit pour calculer la table de vérité."
            override val LOGIC_EMPTY_HINT =
                "Choisissez une entrée, une sortie ou une porte logique dans la barre d'outils " +
                    "et cliquez sur le canevas.\nPour relier deux éléments, faites glisser d'une " +
                    "broche à l'autre."

            override fun gate(gate: String) = "Porte $gate"

            override fun logicGateKind(gate: String) = "porte logique $gate"

            override fun inputNumber(number: Int) = "entrée $number"

            override fun tooManyTruthTableInputs(count: Int, max: Int) =
                "Le circuit a $count entrées : la table de vérité en accepte au maximum $max."
        }

    override val menu =
        object : MenuTexts {
            override val LANGUAGE = "Langue"
            override val LANGUAGE_SAVE_FAILED = "Impossible d'enregistrer la langue choisie"
            override val THEME_SAVE_FAILED = "Impossible d'enregistrer le thème choisi"
            override val FILE = "Fichier"
            override val EDIT = "Édition"
            override val VIEW = "Affichage"
            override val TOOLS = "Outils"
            override val ELEMENT = "Élément"
            override val HELP = "Aide"
            override val EXPORT = "Exporter"
            override val NEW_DIAGRAM = "Nouveau diagramme"
            override val OPEN_DIAGRAM_ELLIPSIS = "Ouvrir un diagramme..."
            override val SAVE_AS_ELLIPSIS = "Enregistrer sous..."
            override val EXPORT_PNG_ELLIPSIS = "Exporter en PNG..."
            override val AUTO_SAVE = "Enregistrement automatique"
            override val AUTO_EXPORT = "Exportation automatique"
            override val EXIT = "Quitter"
            override val UNDO = "Annuler"
            override val REDO = "Rétablir"
            override val DELETE_SELECTED = "Supprimer l'élément sélectionné"
            override val DELETE_KEY = "Suppr"
            override val ZOOM_IN = "Zoom avant"
            override val ZOOM_OUT = "Zoom arrière"
            override val RESET_ZOOM = "Réinitialiser le zoom"
            override val DARK_THEME = "Thème sombre"
            override val COLOR_PALETTE = "Palette de couleurs"
            override val FULL_SCREEN = "Plein écran"
            override val SELECT_AND_MOVE = "Sélectionner et déplacer"
            override val NO_ELEMENT_SELECTED = "Aucun élément sélectionné"
            override val USER_GUIDE = "Guide d'utilisation"
            override val WEBSITE = "Site web de JDER"
            override val REPORT_ISSUE = "Signaler un problème"
            override val CONTACT_SUPPORT = "Contacter le support"
            override val SOURCE_CODE = "Code source"
            override val ABOUT = "À propos de JDER"
        }

    override val relational =
        object : RelationalTexts {
            override val TABLE = "Table"
            override val NEW_TABLE = "NouvelleTable"
            override val CREATE_TABLE = "Créer une table"
            override val TABLE_ACTIONS = "Actions de la table"
            override val TABLE_PROPERTIES = "Propriétés de la table"
            override val TABLE_UPDATED = "Table modifiée"
            override val TABLE_DELETED = "Table supprimée"
            override val COLUMNS = "Colonnes"
            override val EDIT_COLUMN = "Modifier la colonne"
            override val DELETE_COLUMN = "Supprimer la colonne"
            override val COLUMN_ADDED = "Colonne ajoutée"
            override val COLUMN_UPDATED = "Colonne modifiée"
            override val COLUMN_DELETED = "Colonne supprimée"
            override val FOREIGN_KEY = "Clé étrangère"
            override val FOREIGN_KEYS = "Clés étrangères"
            override val NEW_FOREIGN_KEY = "Nouvelle clé étrangère"
            override val CREATE_FOREIGN_KEY = "Créer une clé étrangère"
            override val ADD_FOREIGN_KEY = "Ajouter une clé étrangère"
            override val DELETE_FOREIGN_KEY = "Supprimer la clé étrangère"
            override val FOREIGN_KEY_ACTIONS = "Actions de la clé étrangère"
            override val FOREIGN_KEY_CREATED = "Clé étrangère créée"
            override val FOREIGN_KEY_DELETED = "Clé étrangère supprimée"
            override val FOREIGN_KEY_TARGET = "Clé étrangère vers"
            override val FOREIGN_KEY_REQUIREMENT =
                "Pour créer une clé étrangère, il faut dans une table une colonne de clé " +
                    "primaire ou à valeur unique"
            override val PRIMARY_KEY_DETAIL = "Clé primaire"
            override val PRIMARY_KEY_TAG = "clé primaire"
            override val NO_PRIMARY_KEY = "aucune"
            override val NO_REFERENCE = "Aucune"
            override val UNIQUE_TAG = "unique"
            override val OPTIONAL_TAG = "facultative"
            override val OPTIONAL = "Facultative"
            override val NULLABLE = "Facultative (accepte NULL)"
            override val UNIQUE_VALUE = "Valeur unique"
            override val REFERENCED_TABLE = "Table référencée"
            override val PART_OF_PRIMARY_KEY = "Fait partie de la clé primaire"
            override val RELATIONAL_EMPTY_HINT =
                "Choisissez Table ou Note dans la barre d'outils et cliquez sur le " +
                    "canevas.\nPour relier deux tables, choisissez Clé étrangère et cliquez d'abord " +
                    "sur la table qui référence, puis sur la table référencée."

            override fun references(column: String) = "référence $column"

            override fun columnFor(column: String) = "Colonne pour $column"

            override fun tableWithoutPrimaryKey(table: String) =
                "La table « $table » n'a pas de clé primaire : ajoutez-en une avant de créer la " +
                    "clé étrangère"

            override fun columnReferencesMissingTable(column: String, table: String) =
                "La colonne $column référence une table inexistante : $table"

            override fun columnReferencesMissingColumn(column: String, target: String) =
                "La colonne $column référence une colonne inexistante : $target"
        }

    override val sequence =
        object : SequenceTexts {
            override val OBJECT = "Objet"
            override val LIFELINE = "Ligne de vie"
            override val MESSAGE = "Message"
            override val FRAGMENT = "Fragment"
            override val STEREOTYPES = "Stéréotypes"
            override val CREATE_OBJECT = "Créer un objet"
            override val CREATE_BOUNDARY = "Créer un boundary"
            override val CREATE_CONTROL = "Créer un control"
            override val CREATE_ENTITY_LIFELINE = "Créer une entity"
            override val CREATE_MESSAGE = "Créer un message"
            override val CREATE_FRAGMENT = "Créer un fragment combiné (alt, opt, loop...)"
            override val LIFELINE_ACTIONS = "Actions de la ligne de vie"
            override val MESSAGE_ACTIONS = "Actions du message"
            override val FRAGMENT_ACTIONS = "Actions du fragment"
            override val LIFELINE_PROPERTIES = "Propriétés de la ligne de vie"
            override val FRAGMENT_PROPERTIES = "Propriétés du fragment"
            override val NEW_MESSAGE = "Nouveau message"
            override val EDIT_MESSAGE = "Modifier le message"
            override val LIFELINE_UPDATED = "Ligne de vie modifiée"
            override val MESSAGE_CREATED = "Message créé"
            override val MESSAGE_UPDATED = "Message modifié"
            override val FRAGMENT_UPDATED = "Fragment modifié"
            override val LIFELINE_DELETED = "Ligne de vie supprimée"
            override val MESSAGE_DELETED = "Message supprimé"
            override val FRAGMENT_DELETED = "Fragment supprimé"
            override val MESSAGES_SENT = "Messages envoyés"
            override val MESSAGES_RECEIVED = "Messages reçus"
            override val CONDITION = "Condition"
            override val DEFAULT_CONDITION = "condition"
            override val INTERACTION = "Interaction"
            override val REFERENCED_INTERACTION = "Interaction référencée"
            override val OPERANDS = "Opérandes"
            override val ADDITIONAL_OPERANDS = "Opérandes supplémentaires"
            override val ADD_OPERAND = "Ajouter un opérande"
            override val REMOVE_OPERAND = "Retirer l'opérande"
            override val LIFELINE_NAME_EXAMPLE = "ex. p : Panier"
            override val MESSAGE_LABEL_EXAMPLE = "ex. login(utilisateur, motDePasse)"
            override val REFERENCE_EXAMPLE = "ex. Se connecter"
            override val CONDITION_EXAMPLE = "ex. utilisateur inscrit"
            override val SYNCHRONOUS = "Synchrone"
            override val ASYNCHRONOUS = "Asynchrone"
            override val REPLY = "Réponse"
            override val CREATION = "Création"
            override val DESTRUCTION = "Destruction"
            override val ALTERNATIVE = "Alternative"
            override val OPTION = "Option"
            override val LOOP = "Boucle"
            override val PARALLEL = "Parallèle"
            override val BREAK = "Interruption"
            override val CRITICAL_REGION = "Région critique"
            override val REFERENCE = "Référence"
            override val SEQUENCE_EMPTY_HINT =
                "Choisissez Acteur, Objet ou un autre participant dans la barre d'outils et " +
                    "cliquez sur le canevas.\nPour créer un message, choisissez Message et cliquez " +
                    "d'abord sur la ligne de vie émettrice puis sur la réceptrice, ou faites glisser " +
                    "d'une ligne à l'autre."

            override fun messageMissingSource(message: String, source: String) =
                "Le message $message a une source inexistante : $source"

            override fun messageMissingTarget(message: String, target: String) =
                "Le message $message a une destination inexistante : $target"
        }

    override val stateMachine =
        object : StateMachineTexts {
            override val STATE = "État"
            override val TRANSITION = "Transition"
            override val CREATE_STATE = "Créer un état"
            override val CREATE_TRANSITION =
                "Créer une transition (cliquez sur l'état de départ puis sur celui d'arrivée, ou " +
                    "faites glisser depuis le bord d'un état)"
            override val STATE_ACTIONS = "Actions de l'état"
            override val TRANSITION_ACTIONS = "Actions de la transition"
            override val STATE_PROPERTIES = "Propriétés de l'état"
            override val TRANSITION_PROPERTIES = "Propriétés de la transition"
            override val NEW_TRANSITION = "Nouvelle transition"
            override val STATE_UPDATED = "État modifié"
            override val TRANSITION_CREATED = "Transition créée"
            override val TRANSITION_UPDATED = "Transition modifiée"
            override val STATE_DELETED = "État supprimé"
            override val TRANSITION_DELETED = "Transition supprimée"
            override val EDIT_TRANSITION = "Modifier la transition"
            override val DELETE_TRANSITION = "Supprimer la transition"
            override val SET_INITIAL_STATE = "Définir comme état initial"
            override val SET_FINAL_STATE = "Définir comme état final"
            override val REMOVE_FROM_FINAL_STATES = "Retirer des états finaux"
            override val INITIAL_STATE_SET = "État initial défini"
            override val FINAL_STATE_SET = "État final défini"
            override val STATE_REMOVED_FROM_FINAL = "État retiré des états finaux"
            override val RESET_SHAPE = "Réinitialiser la forme"
            override val INITIAL = "Initial"
            override val FINAL = "Final"
            override val INITIAL_STATE = "État initial"
            override val FINAL_STATE = "État final"
            override val NEXT_STATE = "État suivant"
            override val UNKNOWN_STATE = "État inconnu"
            override val OUTGOING_TRANSITIONS = "Transitions sortantes"
            override val DUPLICATE_STATE_NAME = "Un état portant ce nom existe déjà"
            override val MOORE_STATE_OUTPUT_HINT =
                "Dans une machine de Moore, la sortie ne dépend que de l'état."
            override val MEALY_TRANSITION_OUTPUT_HINT =
                "Dans une machine de Mealy, la sortie dépend de l'état et de l'entrée : on " +
                    "l'écrit sous la forme entrée/sortie."
            override val FINAL_STATES_HINT =
                "Facultatif : dans la définition classique, les machines de Mealy et de Moore " +
                    "n'ont pas d'états finaux."
            override val MULTIPLE_INPUTS_HINT =
                "Séparez par une virgule plusieurs entrées ayant le même effet, ex. 0,1"
            override val TRANSITION_TABLE = "Table de transition"
            override val TRANSITION_TABLE_TITLE = "Table de transition"
            override val TRANSITION_TABLE_ELLIPSIS = "Table de transition..."
            override val NO_STATES_FOR_TABLE =
                "Ajoutez au moins un état pour construire la table de transition."
            override val MEALY_TABLE_HINT =
                "Chaque cellule indique l'état suivant et la sortie (état/sortie) pour l'état de " +
                    "la ligne et l'entrée de la colonne."
            override val MOORE_TABLE_HINT =
                "Chaque cellule indique l'état suivant pour l'état de la ligne et l'entrée de la " +
                    "colonne ; la sortie ne dépend que de l'état."
            override val INITIAL_AND_FINAL_MARKS_HINT =
                "L'état initial est marqué par →, les états finaux par *."
            override val INITIAL_MARK_HINT = "L'état initial est marqué par →."
            override val TO_CHECK = "À vérifier"
            override val SIMULATE_SEQUENCE = "Simuler une séquence d'entrées"
            override val SIMULATE_SEQUENCE_TITLE = "Simuler une séquence"
            override val SIMULATE_SEQUENCE_ELLIPSIS = "Simuler une séquence..."
            override val INPUT_SEQUENCE = "Séquence d'entrée"
            override val OUTPUT_SEQUENCE = "Séquence de sortie"
            override val REACHED_STATE = "État atteint"
            override val SEPARATE_SYMBOLS_HINT =
                "Séparez les symboles par des espaces ou des virgules."
            override val SEQUENCE_STOPPED = "Séquence rejetée : la machine s'arrête avant la fin"
            override val OUTCOME = "Résultat"
            override val ACCEPTED = "acceptée"
            override val REJECTED = "rejetée"
            override val SET_INITIAL_STATE_FIRST =
                "Définissez d'abord l'état initial de la machine."
            override val MEALY_EMPTY_HINT =
                "Dans une machine de Mealy, la sortie s'écrit sur les transitions, sous la forme " +
                    "entrée/sortie."
            override val MOORE_EMPTY_HINT =
                "Dans une machine de Moore, la sortie s'écrit dans les états, sous le nom."
            override val STATE_MACHINE_EMPTY_HINT =
                "Choisissez État dans la barre d'outils et cliquez sur le canevas.\nPour créer " +
                    "une transition, faites glisser du bord d'un état jusqu'à l'état d'arrivée (même " +
                    "le sien)."

            override fun transitionCounts(outgoing: Int, incoming: Int) =
                "Transitions sortantes : $outgoing, entrantes : $incoming"

            override fun towards(state: String) = "vers $state"

            override fun transitionBetween(source: String, target: String) = "De $source à $target"

            override fun selfTransition(state: String) = "De $state vers lui-même"

            override fun repeatedInputs(state: String, inputs: String) =
                "$state a déjà une transition avec l'entrée $inputs : la machine ne sera pas " +
                    "déterministe"

            override fun typeSymbolsHint(example: String) =
                "Écrivez les symboles à la suite (ex. $example) ; les espaces et les virgules " +
                    "sont ignorés."

            override fun sequenceAccepted(state: String) =
                "Séquence acceptée : $state est un état final"

            override fun sequenceRejected(state: String) =
                "Séquence rejetée : $state n'est pas un état final"

            override fun missingInitialState(action: String) =
                "L'état initial manque : sélectionnez-en un et utilisez « $action »."

            override fun stateWithInput(state: String, input: String) =
                "$state avec l'entrée $input"

            override fun nondeterministicTransitions(cases: String) =
                "Plusieurs transitions avec la même entrée (la machine n'est pas déterministe) : " +
                    "$cases"

            override fun undefinedTransitions(cases: String) = "Transitions non définies : $cases"

            override fun transitionsWithoutInput(transitions: String) =
                "Transitions sans entrée : $transitions"

            override fun statesWithoutOutput(states: String) = "États sans sortie : $states"

            override fun transitionsWithoutOutput(transitions: String) =
                "Transitions sans sortie : $transitions"

            override fun unreachableStates(states: String) =
                "États inaccessibles depuis l'état initial : $states"

            override fun andOthers(listed: String, others: Int) = "$listed et $others autres"

            override fun noTransitionForInput(step: Int, state: String, input: String) =
                "t = $step : aucune transition avec l'entrée $input ne part de l'état $state."

            override fun severalTransitionsForInput(step: Int, state: String, input: String) =
                "t = $step : plusieurs transitions avec l'entrée $input partent de l'état " +
                    "$state (la machine n'est pas déterministe)."

            override fun transitionToMissingState(step: Int) =
                "t = $step : la transition mène à un état inexistant."

            override fun missingInitialStateId(state: String) =
                "L'état initial n'existe pas : $state"

            override fun transitionMissingSource(transition: String, state: String) =
                "La transition $transition part d'un état inexistant : $state"

            override fun transitionMissingTarget(transition: String, state: String) =
                "La transition $transition arrive à un état inexistant : $state"
        }

    override val useCase =
        object : UseCaseTexts {
            override val ACTOR = "Acteur"
            override val USE_CASE = "Cas d'utilisation"
            override val SYSTEM = "Système"
            override val NEW_ACTOR = "Nouvel acteur"
            override val NEW_USE_CASE = "Nouveau cas d'utilisation"
            override val CREATE_ACTOR = "Créer un acteur"
            override val CREATE_USE_CASE = "Créer un cas d'utilisation"
            override val CREATE_SYSTEM = "Créer un système"
            override val CREATE_USE_CASE_RELATION =
                "Créer une relation (cliquez sur l'élément source puis sur la destination)"
            override val ACTOR_ACTIONS = "Actions de l'acteur"
            override val USE_CASE_ACTIONS = "Actions du cas d'utilisation"
            override val SYSTEM_ACTIONS = "Actions du système"
            override val ACTOR_PROPERTIES = "Propriétés de l'acteur"
            override val USE_CASE_PROPERTIES = "Propriétés du cas d'utilisation"
            override val SYSTEM_PROPERTIES = "Propriétés du système"
            override val ACTOR_UPDATED = "Acteur modifié"
            override val USE_CASE_UPDATED = "Cas d'utilisation modifié"
            override val SYSTEM_UPDATED = "Système modifié"
            override val ACTOR_DELETED = "Acteur supprimé"
            override val USE_CASE_DELETED = "Cas d'utilisation supprimé"
            override val SYSTEM_DELETED = "Système supprimé"
            override val EDIT_NAME = "Modifier le nom"
            override val EDIT_TYPE = "Modifier le type"
            override val EDIT_RELATION_TYPE = "Modifier le type de relation"
            override val GENERALIZATION = "Généralisation"
            override val UNKNOWN_ELEMENT = "Élément inconnu"
            override val USE_CASE_EMPTY_HINT =
                "Choisissez Acteur, Cas d'utilisation, Système ou Note dans la barre d'outils et " +
                    "cliquez sur le canevas"
        }
}
