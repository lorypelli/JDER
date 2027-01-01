@file:Suppress("PropertyName")

package com.jder.strings

interface CommonTexts {
    val ADD: String
    val CANCEL: String
    val CLOSE: String
    val CONFIRM: String
    val COPY: String
    val COPY_FAILED: String
    val DELETE: String
    val EDIT_PROPERTIES: String
    val EDIT_TEXT: String
    val NAME: String
    val NOTE: String
    val OK: String
    val SAVE: String
    val YES: String
    val NO: String
    val ADD_ATTRIBUTE: String
    val ADD_COLUMN: String
    val ADD_METHOD: String
    val CREATE_NOTE: String
    val RELATION: String
    val TYPE: String
    val FROM: String
    val TO: String
    val LABEL: String
    val DOCUMENTATION: String
    val WIDTH: String
    val HEIGHT: String
    val SIZE: String
    val PROPERTIES: String
    val CLOSE_PROPERTIES_PANEL: String
    val REVERSE_DIRECTION: String
    val NEW_NOTE: String
    val NOTE_ACTIONS: String
    val NOTE_PROPERTIES: String
    val NOTE_TEXT: String
    val NOTE_UPDATED: String
    val NOTE_DELETED: String
    val RELATION_ACTIONS: String
    val RELATION_TYPE: String
    val EDIT_RELATION: String
    val RELATION_CREATED: String
    val RELATION_UPDATED: String
    val RELATION_DELETED: String
    val ASSOCIATION: String
    val PRIMARY_KEY: String
    val ATTRIBUTES: String
    val EDIT_ATTRIBUTE: String
    val DELETE_ATTRIBUTE: String
    val ATTRIBUTE_ADDED: String
    val ATTRIBUTE_UPDATED: String
    val ATTRIBUTE_DELETED: String

    fun yesNo(value: Boolean): String

    fun example(value: String): String
}

val CommonStrings: CommonTexts
    get() = Localization.language.translation.common
