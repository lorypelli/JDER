@file:Suppress("PropertyName")

package com.jder.strings

interface SequenceTexts {
    val OBJECT: String
    val LIFELINE: String
    val MESSAGE: String
    val FRAGMENT: String
    val STEREOTYPES: String
    val CREATE_OBJECT: String
    val CREATE_BOUNDARY: String
    val CREATE_CONTROL: String
    val CREATE_ENTITY_LIFELINE: String
    val CREATE_MESSAGE: String
    val CREATE_FRAGMENT: String
    val LIFELINE_ACTIONS: String
    val MESSAGE_ACTIONS: String
    val FRAGMENT_ACTIONS: String
    val LIFELINE_PROPERTIES: String
    val FRAGMENT_PROPERTIES: String
    val NEW_MESSAGE: String
    val EDIT_MESSAGE: String
    val LIFELINE_UPDATED: String
    val MESSAGE_CREATED: String
    val MESSAGE_UPDATED: String
    val FRAGMENT_UPDATED: String
    val LIFELINE_DELETED: String
    val MESSAGE_DELETED: String
    val FRAGMENT_DELETED: String
    val MESSAGES_SENT: String
    val MESSAGES_RECEIVED: String
    val CONDITION: String
    val DEFAULT_CONDITION: String
    val INTERACTION: String
    val REFERENCED_INTERACTION: String
    val OPERANDS: String
    val ADDITIONAL_OPERANDS: String
    val ADD_OPERAND: String
    val REMOVE_OPERAND: String
    val LIFELINE_NAME_EXAMPLE: String
    val MESSAGE_LABEL_EXAMPLE: String
    val REFERENCE_EXAMPLE: String
    val CONDITION_EXAMPLE: String
    val SYNCHRONOUS: String
    val ASYNCHRONOUS: String
    val REPLY: String
    val CREATION: String
    val DESTRUCTION: String
    val ALTERNATIVE: String
    val OPTION: String
    val LOOP: String
    val PARALLEL: String
    val BREAK: String
    val CRITICAL_REGION: String
    val REFERENCE: String
    val SEQUENCE_EMPTY_HINT: String

    fun messageMissingSource(message: String, source: String): String

    fun messageMissingTarget(message: String, target: String): String
}

val SequenceStrings: SequenceTexts
    get() = Localization.language.translation.sequence
