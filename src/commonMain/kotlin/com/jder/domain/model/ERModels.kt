package com.jder.domain.model

import com.jder.strings.ERStrings
import kotlinx.serialization.Serializable

@Serializable
data class Entity(
    override val id: String,
    val name: String,
    val x: Float,
    val y: Float,
    val width: Float = 140f,
    val height: Float = 70f,
    val attributes: List<Attribute> = emptyList(),
    val documentation: String = "",
    val isWeak: Boolean = false,
) : Identified

@Serializable
data class Relationship(
    override val id: String,
    val name: String,
    val x: Float,
    val y: Float,
    val width: Float = 120f,
    val height: Float = 120f,
    val attributes: List<Attribute> = emptyList(),
    val connections: List<Connection> = emptyList(),
    val documentation: String = "",
) : Identified

fun Relationship.isManyToMany(): Boolean =
    connections.size == 2 && connections.all { it.cardinality.isMany }

@Serializable
data class Connection(
    val entityId: String,
    val cardinality: Cardinality,
    val role: String = "",
)

@Serializable
enum class Cardinality(val display: String) {
    ONE("1"),
    ZERO_ONE("(0,1)"),
    ONE_ONE("(1,1)"),
    MANY("N"),
    ZERO_MANY("(0,N)"),
    ONE_MANY("(1,N)");

    val isMany: Boolean
        get() = this == MANY || this == ZERO_MANY || this == ONE_MANY
}

@Serializable
data class Attribute(
    override val id: String,
    val name: String,
    val type: AttributeType,
    val x: Float = 0f,
    val y: Float = 0f,
    val isPrimaryKey: Boolean = false,
    val components: List<Attribute> = emptyList(),
    val multiplicity: String = "",
) : Identified

@Serializable
enum class AttributeType {
    NORMAL,
    KEY,
    MULTIVALUED,
    DERIVED,
    COMPOSITE;

    val display: String
        get() =
            when (this) {
                NORMAL -> ERStrings.NORMAL
                KEY -> ERStrings.KEY
                MULTIVALUED -> ERStrings.MULTIVALUED
                DERIVED -> ERStrings.DERIVED
                COMPOSITE -> ERStrings.COMPOSITE
            }
}

@Serializable
data class Note(
    override val id: String,
    val text: String,
    val x: Float,
    val y: Float,
    val width: Float = 240f,
    val height: Float = 180f,
) : Identified

@Serializable
data class ERDiagram(
    val name: String,
    val entities: List<Entity> = emptyList(),
    val relationships: List<Relationship> = emptyList(),
    val notes: List<Note> = emptyList(),
    val documentation: String = "",
)
