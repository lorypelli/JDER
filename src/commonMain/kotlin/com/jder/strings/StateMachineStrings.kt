@file:Suppress("PropertyName")

package com.jder.strings

interface StateMachineTexts {
    val STATE: String
    val TRANSITION: String
    val CREATE_STATE: String
    val CREATE_TRANSITION: String
    val STATE_ACTIONS: String
    val TRANSITION_ACTIONS: String
    val STATE_PROPERTIES: String
    val TRANSITION_PROPERTIES: String
    val NEW_TRANSITION: String
    val STATE_UPDATED: String
    val TRANSITION_CREATED: String
    val TRANSITION_UPDATED: String
    val STATE_DELETED: String
    val TRANSITION_DELETED: String
    val EDIT_TRANSITION: String
    val DELETE_TRANSITION: String
    val SET_INITIAL_STATE: String
    val SET_FINAL_STATE: String
    val REMOVE_FROM_FINAL_STATES: String
    val INITIAL_STATE_SET: String
    val FINAL_STATE_SET: String
    val STATE_REMOVED_FROM_FINAL: String
    val RESET_SHAPE: String
    val INITIAL: String
    val FINAL: String
    val INITIAL_STATE: String
    val FINAL_STATE: String
    val NEXT_STATE: String
    val UNKNOWN_STATE: String
    val OUTGOING_TRANSITIONS: String
    val DUPLICATE_STATE_NAME: String
    val MOORE_STATE_OUTPUT_HINT: String
    val MEALY_TRANSITION_OUTPUT_HINT: String
    val FINAL_STATES_HINT: String
    val MULTIPLE_INPUTS_HINT: String
    val TRANSITION_TABLE: String
    val TRANSITION_TABLE_TITLE: String
    val TRANSITION_TABLE_ELLIPSIS: String
    val NO_STATES_FOR_TABLE: String
    val MEALY_TABLE_HINT: String
    val MOORE_TABLE_HINT: String
    val INITIAL_AND_FINAL_MARKS_HINT: String
    val INITIAL_MARK_HINT: String
    val TO_CHECK: String
    val SIMULATE_SEQUENCE: String
    val SIMULATE_SEQUENCE_TITLE: String
    val SIMULATE_SEQUENCE_ELLIPSIS: String
    val INPUT_SEQUENCE: String
    val OUTPUT_SEQUENCE: String
    val REACHED_STATE: String
    val SEPARATE_SYMBOLS_HINT: String
    val SEQUENCE_STOPPED: String
    val OUTCOME: String
    val ACCEPTED: String
    val REJECTED: String
    val SET_INITIAL_STATE_FIRST: String
    val MEALY_EMPTY_HINT: String
    val MOORE_EMPTY_HINT: String
    val STATE_MACHINE_EMPTY_HINT: String

    fun transitionCounts(outgoing: Int, incoming: Int): String

    fun towards(state: String): String

    fun transitionBetween(source: String, target: String): String

    fun selfTransition(state: String): String

    fun repeatedInputs(state: String, inputs: String): String

    fun typeSymbolsHint(example: String): String

    fun sequenceAccepted(state: String): String

    fun sequenceRejected(state: String): String

    fun missingInitialState(action: String): String

    fun stateWithInput(state: String, input: String): String

    fun nondeterministicTransitions(cases: String): String

    fun undefinedTransitions(cases: String): String

    fun transitionsWithoutInput(transitions: String): String

    fun statesWithoutOutput(states: String): String

    fun transitionsWithoutOutput(transitions: String): String

    fun unreachableStates(states: String): String

    fun andOthers(listed: String, others: Int): String

    fun noTransitionForInput(step: Int, state: String, input: String): String

    fun severalTransitionsForInput(step: Int, state: String, input: String): String

    fun transitionToMissingState(step: Int): String

    fun missingInitialStateId(state: String): String

    fun transitionMissingSource(transition: String, state: String): String

    fun transitionMissingTarget(transition: String, state: String): String
}

val StateMachineStrings: StateMachineTexts
    get() = Localization.language.translation.stateMachine
