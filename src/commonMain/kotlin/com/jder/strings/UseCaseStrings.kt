@file:Suppress("PropertyName")

package com.jder.strings

interface UseCaseTexts {
    val ACTOR: String
    val USE_CASE: String
    val SYSTEM: String
    val NEW_ACTOR: String
    val NEW_USE_CASE: String
    val CREATE_ACTOR: String
    val CREATE_USE_CASE: String
    val CREATE_SYSTEM: String
    val CREATE_USE_CASE_RELATION: String
    val ACTOR_ACTIONS: String
    val USE_CASE_ACTIONS: String
    val SYSTEM_ACTIONS: String
    val ACTOR_PROPERTIES: String
    val USE_CASE_PROPERTIES: String
    val SYSTEM_PROPERTIES: String
    val ACTOR_UPDATED: String
    val USE_CASE_UPDATED: String
    val SYSTEM_UPDATED: String
    val ACTOR_DELETED: String
    val USE_CASE_DELETED: String
    val SYSTEM_DELETED: String
    val EDIT_NAME: String
    val EDIT_TYPE: String
    val EDIT_RELATION_TYPE: String
    val GENERALIZATION: String
    val UNKNOWN_ELEMENT: String
    val USE_CASE_EMPTY_HINT: String
}

val UseCaseStrings: UseCaseTexts
    get() = Localization.language.translation.useCase
