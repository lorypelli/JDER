@file:Suppress("PropertyName")

package com.jder.strings

interface ERTexts {
    val ENTITY: String
    val NEW_ENTITY: String
    val NEW_RELATIONSHIP: String
    val CREATE_ENTITY: String
    val CREATE_RELATIONSHIP: String
    val ENTITY_ACTIONS: String
    val ENTITY_PROPERTIES: String
    val RELATIONSHIP_PROPERTIES: String
    val ENTITY_UPDATED: String
    val ENTITY_DELETED: String
    val UNKNOWN_ENTITY: String
    val WEAK_ENTITY: String
    val WEAK: String
    val STRONG: String
    val CONNECTIONS: String
    val CARDINALITY: String
    val ROLE: String
    val OPTIONAL_ROLE: String
    val ADD_CONNECTION: String
    val CREATE_CONNECTION: String
    val EDIT_CONNECTION: String
    val DELETE_CONNECTION: String
    val CONNECTION_CREATED: String
    val CONNECTION_UPDATED: String
    val CONNECTION_DELETED: String
    val CONVERT_TO_ASSOCIATIVE_ENTITY: String
    val RELATIONSHIP_CONVERTED: String
    val NO_ENTITIES_YET: String
    val ALL_ENTITIES_CONNECTED: String
    val NO_ENTITY_AVAILABLE: String
    val KEY_ATTRIBUTES_HINT: String
    val MULTIPLICITY_EXAMPLE: String
    val COMPONENTS: String
    val ADD_COMPONENT: String
    val REMOVE_COMPONENT: String
    val COMPONENT_NAME: String
    val NO_COMPONENTS: String
    val NORMAL: String
    val KEY: String
    val MULTIVALUED: String
    val DERIVED: String
    val COMPOSITE: String
    val ER_EMPTY_HINT: String
}

val ERStrings: ERTexts
    get() = Localization.language.translation.er
