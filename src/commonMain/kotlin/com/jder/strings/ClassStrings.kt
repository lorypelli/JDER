@file:Suppress("PropertyName")

package com.jder.strings

interface ClassTexts {
    val CLASS: String
    val INTERFACE: String
    val ENUM: String
    val ENUMERATION: String
    val ABSTRACT_CLASS: String
    val NEW_CLASS: String
    val NEW_INTERFACE: String
    val NEW_ENUM: String
    val CREATE_CLASS: String
    val CREATE_INTERFACE: String
    val CREATE_ENUM: String
    val CREATE_CLASS_RELATION: String
    val CLASS_ACTIONS: String
    val CLASS_PROPERTIES: String
    val CLASS_UPDATED: String
    val CLASS_DELETED: String
    val CLASS_ABSTRACT: String
    val METHOD_ABSTRACT: String
    val STATIC: String
    val VISIBILITY: String
    val PUBLIC: String
    val PRIVATE: String
    val PROTECTED: String
    val METHODS: String
    val EDIT_METHOD: String
    val METHOD_ADDED: String
    val EDIT_MEMBER: String
    val DELETE_MEMBER: String
    val MEMBER_UPDATED: String
    val MEMBER_DELETED: String
    val SOURCE_MULTIPLICITY: String
    val TARGET_MULTIPLICITY: String
    val SOURCE_MULTIPLICITY_SHORT: String
    val TARGET_MULTIPLICITY_SHORT: String
    val AGGREGATION: String
    val COMPOSITION: String
    val INHERITANCE: String
    val REALIZATION: String
    val DEPENDENCY: String
    val CLASS_EMPTY_HINT: String
}

val ClassStrings: ClassTexts
    get() = Localization.language.translation.classes
