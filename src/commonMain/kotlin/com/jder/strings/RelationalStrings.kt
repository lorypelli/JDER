@file:Suppress("PropertyName")

package com.jder.strings

interface RelationalTexts {
    val TABLE: String
    val NEW_TABLE: String
    val CREATE_TABLE: String
    val TABLE_ACTIONS: String
    val TABLE_PROPERTIES: String
    val TABLE_UPDATED: String
    val TABLE_DELETED: String
    val COLUMNS: String
    val EDIT_COLUMN: String
    val DELETE_COLUMN: String
    val COLUMN_ADDED: String
    val COLUMN_UPDATED: String
    val COLUMN_DELETED: String
    val FOREIGN_KEY: String
    val FOREIGN_KEYS: String
    val NEW_FOREIGN_KEY: String
    val CREATE_FOREIGN_KEY: String
    val ADD_FOREIGN_KEY: String
    val DELETE_FOREIGN_KEY: String
    val FOREIGN_KEY_ACTIONS: String
    val FOREIGN_KEY_CREATED: String
    val FOREIGN_KEY_DELETED: String
    val FOREIGN_KEY_TARGET: String
    val FOREIGN_KEY_REQUIREMENT: String
    val PRIMARY_KEY_DETAIL: String
    val PRIMARY_KEY_TAG: String
    val NO_PRIMARY_KEY: String
    val NO_REFERENCE: String
    val UNIQUE_TAG: String
    val OPTIONAL_TAG: String
    val OPTIONAL: String
    val NULLABLE: String
    val UNIQUE_VALUE: String
    val REFERENCED_TABLE: String
    val PART_OF_PRIMARY_KEY: String
    val RELATIONAL_EMPTY_HINT: String

    fun references(column: String): String

    fun columnFor(column: String): String

    fun tableWithoutPrimaryKey(table: String): String

    fun columnReferencesMissingTable(column: String, table: String): String

    fun columnReferencesMissingColumn(column: String, target: String): String
}

val RelationalStrings: RelationalTexts
    get() = Localization.language.translation.relational
