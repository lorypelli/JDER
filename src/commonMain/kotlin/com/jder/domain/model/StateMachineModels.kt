package com.jder.domain.model

import com.jder.strings.DiagramTypeStrings
import com.jder.strings.StateMachineStrings
import kotlinx.serialization.Serializable

enum class StateMachineKind(val diagramType: DiagramType) {
    MEALY(DiagramType.MEALY),
    MOORE(DiagramType.MOORE);

    val defaultName: String
        get() =
            when (this) {
                MEALY -> DiagramTypeStrings.NEW_MEALY_MACHINE
                MOORE -> DiagramTypeStrings.NEW_MOORE_MACHINE
            }

    val hasStateOutputs: Boolean
        get() = this == MOORE

    val hasTransitionOutputs: Boolean
        get() = this == MEALY
}

@Serializable
data class MachineState(
    override val id: String,
    val name: String,
    val x: Float,
    val y: Float,
    val output: String = "",
    val isFinal: Boolean = false,
) : Identified

@Serializable
data class MachineTransition(
    override val id: String,
    val sourceId: String,
    val targetId: String,
    val input: String,
    val output: String = "",
    val bend: Float? = null,
    val loopAngle: Float? = null,
) : Identified {
    val inputSymbols: List<String>
        get() = parseInputSymbols(input)

    val isLoop: Boolean
        get() = sourceId == targetId

    val hasCustomShape: Boolean
        get() = bend != null || loopAngle != null

    fun sharesArrowWith(other: MachineTransition): Boolean =
        sourceId == other.sourceId &&
            targetId == other.targetId &&
            bend == other.bend &&
            loopAngle == other.loopAngle
}

@Serializable
data class StateMachineDiagram(
    val name: String,
    val initialStateId: String? = null,
    val states: List<MachineState> = emptyList(),
    val transitions: List<MachineTransition> = emptyList(),
    val notes: List<Note> = emptyList(),
) {
    fun arrowOf(transition: MachineTransition): List<MachineTransition> = transitions.filter {
        it.sharesArrowWith(transition)
    }
}

fun parseInputSymbols(input: String): List<String> =
    input.split(',').map { it.trim() }.filter { it.isNotEmpty() }.distinct()

fun MachineTransition.label(kind: StateMachineKind): String {
    val symbols = inputSymbols.joinToString(",").ifEmpty { input.trim() }
    val output = output.trim()
    return if (kind.hasTransitionOutputs && output.isNotEmpty()) "$symbols/$output" else symbols
}

fun StateMachineDiagram.validateReferences() {
    val stateIds = states.mapTo(mutableSetOf()) { it.id }
    val errors = mutableListOf<String>()
    if (initialStateId != null && initialStateId !in stateIds) {
        errors += StateMachineStrings.missingInitialStateId(initialStateId)
    }
    transitions.forEach { (id, sourceId, targetId) ->
        if (sourceId !in stateIds) {
            errors += StateMachineStrings.transitionMissingSource(id, sourceId)
        }
        if (targetId !in stateIds) {
            errors += StateMachineStrings.transitionMissingTarget(id, targetId)
        }
    }
    if (errors.isNotEmpty()) throw DiagramValidationException(errors)
}
