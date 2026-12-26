package com.jder.domain.model

import com.jder.strings.CommonStrings
import com.jder.strings.UseCaseStrings
import kotlinx.serialization.Serializable

@Serializable
data class Actor(
    override val id: String,
    val name: String,
    val x: Float,
    val y: Float,
    val width: Float = 50f,
    val height: Float = 90f,
) : Identified

@Serializable
data class UseCase(
    override val id: String,
    val name: String,
    val x: Float,
    val y: Float,
    val width: Float = 160f,
    val height: Float = 60f,
    val documentation: String = "",
) : Identified

@Serializable
enum class UseCaseRelationType {
    ASSOCIATION,
    INCLUDE,
    EXTEND,
    GENERALIZATION;

    val display: String
        get() =
            when (this) {
                ASSOCIATION -> CommonStrings.ASSOCIATION
                INCLUDE -> "<<include>>"
                EXTEND -> "<<extend>>"
                GENERALIZATION -> UseCaseStrings.GENERALIZATION
            }
}

@Serializable
data class UseCaseRelation(
    override val id: String,
    val sourceId: String,
    val targetId: String,
    val type: UseCaseRelationType,
) : Identified

@Serializable
data class SystemBoundary(
    override val id: String,
    val name: String,
    val x: Float,
    val y: Float,
    val width: Float = 400f,
    val height: Float = 300f,
) : Identified

@Serializable
data class UseCaseDiagram(
    val name: String,
    val actors: List<Actor> = emptyList(),
    val useCases: List<UseCase> = emptyList(),
    val relations: List<UseCaseRelation> = emptyList(),
    val notes: List<Note> = emptyList(),
    val systemBoundaries: List<SystemBoundary> = emptyList(),
)
