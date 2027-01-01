@file:Suppress("PropertyName")

package com.jder.strings

interface LogicTexts {
    val INPUT: String
    val OUTPUT: String
    val INPUTS: String
    val INPUT_KIND: String
    val OUTPUT_KIND: String
    val LOGIC_GATES: String
    val WIRE: String
    val COMPONENT: String
    val INPUT_TOOL: String
    val WIRE_TOOL: String
    val INPUT_ACTIONS: String
    val OUTPUT_ACTIONS: String
    val GATE_ACTIONS: String
    val WIRE_ACTIONS: String
    val INPUT_PROPERTIES: String
    val OUTPUT_PROPERTIES: String
    val GATE_PROPERTIES: String
    val TOGGLE_VALUE: String
    val ADD_INPUT: String
    val REMOVE_INPUT: String
    val DELETE_WIRE: String
    val TRUTH_TABLE: String
    val TRUTH_TABLE_ELLIPSIS: String
    val SHOW_SIMULATION: String
    val HIDE_SIMULATION: String
    val SHOW_SIMULATION_MENU: String
    val CIRCUIT_OSCILLATES: String
    val COMPONENT_UPDATED: String
    val INPUT_DELETED: String
    val OUTPUT_DELETED: String
    val GATE_DELETED: String
    val WIRE_CREATED: String
    val WIRE_DELETED: String
    val INVALID_WIRE: String
    val VALUE: String
    val CURRENT_VALUE: String
    val HIGH_VALUE: String
    val LOW_VALUE: String
    val UNDEFINED_VALUE: String
    val INPUT_COUNT: String
    val GATE_TYPE: String
    val GATE_LABEL_EXAMPLE: String
    val BOOLEAN_EXPRESSION: String
    val EXPRESSIONS: String
    val TRUTH_TABLE_NEEDS_OUTPUT: String
    val LOGIC_EMPTY_HINT: String

    fun gate(gate: String): String

    fun logicGateKind(gate: String): String

    fun inputNumber(number: Int): String

    fun tooManyTruthTableInputs(count: Int, max: Int): String
}

val LogicStrings: LogicTexts
    get() = Localization.language.translation.logic
