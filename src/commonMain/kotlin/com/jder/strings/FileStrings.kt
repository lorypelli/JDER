@file:Suppress("PropertyName")

package com.jder.strings

interface FileTexts {
    val OPEN_DIAGRAM: String
    val SAVE_DIAGRAM: String
    val EXPORT_PNG: String
    val NEW_DIAGRAM_CREATED: String
    val NOTHING_TO_EXPORT: String
    val ACTION_UNDONE: String
    val ACTION_REDONE: String
    val SAVE_FAILED: String
    val AUTO_SAVE_FAILED: String
    val EXPORT_FAILED: String
    val AUTO_EXPORT_FAILED: String
    val LOAD_FAILED: String
    val AUTO_SAVE_DISABLED: String
    val AUTO_EXPORT_DISABLED: String

    fun diagramSaved(fileName: String): String

    fun diagramLoaded(fileName: String): String

    fun imageSaved(fileName: String): String

    fun autoSaveEnabled(fileName: String): String

    fun autoSaveEnabledInBrowser(fileName: String): String

    fun diagramRestored(fileName: String): String

    fun autoExportEnabled(fileName: String): String

    val CONFIRM_EXIT_TITLE: String
    val CONFIRM_EXIT_MESSAGE: String
    val CONFIRM_NEW_DIAGRAM_TITLE: String
    val CONFIRM_NEW_DIAGRAM_MESSAGE: String
    val CONFIRM_OPEN_DIAGRAM_TITLE: String
    val CONFIRM_OPEN_DIAGRAM_MESSAGE: String
    val OPEN: String
    val OVERWRITE: String
    val PATH: String
    val FILE_NAME: String
    val PARENT_FOLDER: String
    val RELOAD: String
    val SHOW_ONLY_JSON: String
    val EMPTY_FOLDER: String
    val UNREADABLE_FOLDER: String
    val INVALID_PATH: String
    val PATH_NOT_FOUND: String
    val PATH_NOT_FOLDER: String
    val FOLDER_ACCESS_DENIED: String
    val FILE_NAME_REQUIRED: String
    val FILE_NAME_INVALID: String
    val CONFIRM_OVERWRITE: String

    fun fileExists(fileName: String): String

    fun cannotOpen(target: String): String
}

val FileStrings: FileTexts
    get() = Localization.language.translation.file
