@file:Suppress("PropertyName")

package com.jder.strings

interface MenuTexts {
    val LANGUAGE: String
    val LANGUAGE_SAVE_FAILED: String
    val THEME_SAVE_FAILED: String
    val FILE: String
    val EDIT: String
    val VIEW: String
    val TOOLS: String
    val ELEMENT: String
    val HELP: String
    val EXPORT: String
    val NEW_DIAGRAM: String
    val OPEN_DIAGRAM_ELLIPSIS: String
    val SAVE_AS_ELLIPSIS: String
    val EXPORT_PNG_ELLIPSIS: String
    val AUTO_SAVE: String
    val AUTO_EXPORT: String
    val EXIT: String
    val UNDO: String
    val REDO: String
    val DELETE_SELECTED: String
    val DELETE_KEY: String
    val ZOOM_IN: String
    val ZOOM_OUT: String
    val RESET_ZOOM: String
    val DARK_THEME: String
    val COLOR_PALETTE: String
    val FULL_SCREEN: String
    val SELECT_AND_MOVE: String
    val NO_ELEMENT_SELECTED: String
    val USER_GUIDE: String
    val WEBSITE: String
    val REPORT_ISSUE: String
    val CONTACT_SUPPORT: String
    val SOURCE_CODE: String
    val ABOUT: String
}

val MenuStrings: MenuTexts
    get() = Localization.language.translation.menu
