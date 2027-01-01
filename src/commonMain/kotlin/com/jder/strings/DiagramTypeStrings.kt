@file:Suppress("PropertyName")

package com.jder.strings

interface DiagramTypeTexts {
    val ER_DIAGRAM: String
    val RELATIONAL_SCHEMA: String
    val CLASS_DIAGRAM: String
    val USE_CASE_DIAGRAM: String
    val SEQUENCE_DIAGRAM: String
    val LOGIC_DIAGRAM: String
    val MEALY_MACHINE: String
    val MOORE_MACHINE: String
    val AN_ER_DIAGRAM: String
    val A_RELATIONAL_SCHEMA: String
    val A_CLASS_DIAGRAM: String
    val A_USE_CASE_DIAGRAM: String
    val A_SEQUENCE_DIAGRAM: String
    val A_LOGIC_DIAGRAM: String
    val A_MEALY_MACHINE: String
    val A_MOORE_MACHINE: String
    val NEW_ER_DIAGRAM: String
    val NEW_ER_DIAGRAM_NAME: String
    val NEW_RELATIONAL_SCHEMA: String
    val NEW_CLASS_DIAGRAM: String
    val NEW_USE_CASE_DIAGRAM: String
    val NEW_SEQUENCE_DIAGRAM: String
    val NEW_LOGIC_DIAGRAM: String
    val NEW_MEALY_MACHINE: String
    val NEW_MOORE_MACHINE: String
    val CHOOSE_DIAGRAM_TYPE: String

    fun wrongDiagramType(found: String, foundTab: String, expectedTab: String): String
}

val DiagramTypeStrings: DiagramTypeTexts
    get() = Localization.language.translation.diagramType
