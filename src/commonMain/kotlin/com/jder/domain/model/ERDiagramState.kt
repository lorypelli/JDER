package com.jder.domain.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import com.jder.strings.CommonStrings
import com.jder.strings.DiagramTypeStrings
import com.jder.strings.ERStrings

private const val MAX_CONNECTIONS_PER_ENTITY = 2
private const val RECURSIVE_RELATIONSHIP_SPREAD = 120f

internal fun unitNormal(direction: Offset): Offset {
    val length = direction.getDistance()
    return if (length > 0f) Offset(-direction.y, direction.x) / length else Offset(0f, 1f)
}

class ERDiagramState : DiagramEditorState<ERDiagram>({ ERDiagram(name = "") }) {
    var selectedEntityId by mutableStateOf<String?>(null)
        private set

    var selectedRelationshipId by mutableStateOf<String?>(null)
        private set

    var selectedNoteId by mutableStateOf<String?>(null)
        private set

    var toolMode by mutableStateOf(ERToolMode.SELECT)

    override val diagramName: String
        get() = diagram.name.ifEmpty { DiagramTypeStrings.NEW_ER_DIAGRAM_NAME }

    override val isEmpty: Boolean
        get() =
            diagram.entities.isEmpty() && diagram.relationships.isEmpty() && diagram.notes.isEmpty()

    override val hasSelection: Boolean
        get() = selectedEntityId != null || selectedRelationshipId != null || selectedNoteId != null

    override val isSelectTool: Boolean
        get() = toolMode == ERToolMode.SELECT

    override fun withName(diagram: ERDiagram, name: String) = diagram.copy(name = name)

    override fun pruneSelection() {
        if (selectedEntityId != null && diagram.entities.none { it.id == selectedEntityId }) {
            selectedEntityId = null
        }
        if (
            selectedRelationshipId != null &&
                diagram.relationships.none { it.id == selectedRelationshipId }
        ) {
            selectedRelationshipId = null
        }
        if (selectedNoteId != null && diagram.notes.none { it.id == selectedNoteId }) {
            selectedNoteId = null
        }
    }

    override fun resetToolMode() {
        toolMode = ERToolMode.SELECT
    }

    override fun deleteSelection(): String? {
        selectedEntityId?.let {
            deleteEntity(it)
            return ERStrings.ENTITY_DELETED
        }
        selectedRelationshipId?.let {
            deleteRelationship(it)
            return CommonStrings.RELATION_DELETED
        }
        selectedNoteId?.let {
            deleteNote(it)
            return CommonStrings.NOTE_DELETED
        }
        return null
    }

    fun entity(id: String?): Entity? = diagram.entities.find { it.id == id }

    fun relationship(id: String?): Relationship? = diagram.relationships.find { it.id == id }

    fun addEntity(x: Float, y: Float, name: String) {
        val newEntity = Entity(id = newId(), name = name, x = x, y = y)
        edit { it.copy(entities = it.entities + newEntity) }
        selectEntity(newEntity.id)
    }

    fun addRelationship(x: Float, y: Float, name: String) {
        val newRelationship = Relationship(id = newId(), name = name, x = x, y = y)
        edit { it.copy(relationships = it.relationships + newRelationship) }
        selectRelationship(newRelationship.id)
    }

    fun addNote(x: Float, y: Float, text: String) {
        val newNote = Note(id = newId(), text = text, x = x, y = y)
        edit { it.copy(notes = it.notes + newNote) }
        selectNote(newNote.id)
    }

    fun updateEntity(entityId: String, update: (Entity) -> Entity) {
        edit { d ->
            d.copy(entities = d.entities.map { if (it.id == entityId) update(it) else it })
        }
    }

    fun updateEntityWithoutSave(entityId: String, update: (Entity) -> Entity) {
        editWithoutSave { d ->
            d.copy(entities = d.entities.map { if (it.id == entityId) update(it) else it })
        }
    }

    fun updateRelationship(relationshipId: String, update: (Relationship) -> Relationship) {
        edit { d ->
            d.copy(
                relationships =
                    d.relationships.map { if (it.id == relationshipId) update(it) else it },
            )
        }
    }

    fun updateRelationshipWithoutSave(
        relationshipId: String,
        update: (Relationship) -> Relationship,
    ) {
        editWithoutSave { d ->
            d.copy(
                relationships =
                    d.relationships.map { if (it.id == relationshipId) update(it) else it },
            )
        }
    }

    fun updateNote(noteId: String, update: (Note) -> Note) {
        edit { d -> d.copy(notes = d.notes.map { if (it.id == noteId) update(it) else it }) }
    }

    fun updateNoteWithoutSave(noteId: String, update: (Note) -> Note) {
        editWithoutSave { d ->
            d.copy(notes = d.notes.map { if (it.id == noteId) update(it) else it })
        }
    }

    fun deleteEntity(entityId: String) {
        edit { d ->
            d.copy(
                entities = d.entities.filter { it.id != entityId },
                relationships =
                    d.relationships.map { relationship ->
                        relationship.copy(
                            connections =
                                relationship.connections.filter { it.entityId != entityId },
                        )
                    },
            )
        }
        if (selectedEntityId == entityId) {
            selectedEntityId = null
        }
    }

    fun deleteRelationship(relationshipId: String) {
        edit { d -> d.copy(relationships = d.relationships.filter { it.id != relationshipId }) }
        if (selectedRelationshipId == relationshipId) {
            selectedRelationshipId = null
        }
    }

    fun deleteNote(noteId: String) {
        edit { d -> d.copy(notes = d.notes.filter { it.id != noteId }) }
        if (selectedNoteId == noteId) {
            selectedNoteId = null
        }
    }

    fun addAttributeToEntity(entityId: String, attribute: Attribute) {
        updateEntity(entityId) { it.copy(attributes = it.attributes + attribute) }
    }

    fun addAttributeToRelationship(relationshipId: String, attribute: Attribute) {
        updateRelationship(relationshipId) { it.copy(attributes = it.attributes + attribute) }
    }

    fun deleteAttributeFromEntity(entityId: String, attributeId: String) {
        updateEntity(entityId) { entity ->
            entity.copy(attributes = entity.attributes.filter { it.id != attributeId })
        }
    }

    fun deleteAttributeFromRelationship(relationshipId: String, attributeId: String) {
        updateRelationship(relationshipId) { relationship ->
            relationship.copy(attributes = relationship.attributes.filter { it.id != attributeId })
        }
    }

    fun updateAttributeInEntity(entityId: String, attributeId: String, newAttribute: Attribute) {
        updateEntity(entityId) { entity ->
            entity.copy(
                attributes =
                    entity.attributes.map { if (it.id == attributeId) newAttribute else it },
            )
        }
    }

    fun updateAttributeInRelationship(
        relationshipId: String,
        attributeId: String,
        newAttribute: Attribute,
    ) {
        updateRelationship(relationshipId) { relationship ->
            relationship.copy(
                attributes =
                    relationship.attributes.map { if (it.id == attributeId) newAttribute else it },
            )
        }
    }

    fun connectableEntities(relationshipId: String, replacing: Int? = null): List<Entity> {
        val relationship = relationship(relationshipId) ?: return emptyList()
        return diagram.entities.filter { (id) -> relationship.canConnect(id, replacing) }
    }

    fun addConnection(relationshipId: String, connection: Connection) {
        updateRelationship(relationshipId) {
            if (it.canConnect(connection.entityId)) {
                it.copy(connections = it.connections + connection)
            } else {
                it
            }
        }
    }

    fun deleteConnection(relationshipId: String, index: Int) {
        updateRelationship(relationshipId) {
            it.copy(connections = it.connections.take(index) + it.connections.drop(index + 1))
        }
    }

    fun updateConnection(relationshipId: String, index: Int, connection: Connection) {
        updateRelationship(relationshipId) { relationship ->
            if (relationship.canConnect(connection.entityId, index)) {
                relationship.copy(
                    connections =
                        relationship.connections.mapIndexed { position, old ->
                            if (position == index) connection else old
                        },
                )
            } else {
                relationship
            }
        }
    }

    private fun Relationship.canConnect(id: String, replacing: Int? = null) =
        connections
            .filterIndexed { index, (entityId) -> index != replacing && entityId == id }
            .size < MAX_CONNECTIONS_PER_ENTITY

    fun selectEntity(entityId: String?) {
        selectedEntityId = entityId
        selectedRelationshipId = null
        selectedNoteId = null
    }

    fun selectRelationship(relationshipId: String?) {
        selectedRelationshipId = relationshipId
        selectedEntityId = null
        selectedNoteId = null
    }

    fun selectNote(noteId: String?) {
        selectedNoteId = noteId
        selectedEntityId = null
        selectedRelationshipId = null
    }

    override fun clearSelection() {
        selectedEntityId = null
        selectedRelationshipId = null
        selectedNoteId = null
    }

    fun convertToAssociativeEntity(relationshipId: String) {
        val relationship = diagram.relationships.find { it.id == relationshipId } ?: return
        if (!relationship.isManyToMany()) return
        val conn1 = relationship.connections[0]
        val conn2 = relationship.connections[1]
        val entity1 = diagram.entities.find { it.id == conn1.entityId }
        val entity2 = diagram.entities.find { it.id == conn2.entityId }
        val centerX = relationship.x + relationship.width / 2
        val centerY = relationship.y + relationship.height / 2
        val newEntity =
            Entity(
                id = newId(),
                name = relationship.name,
                x = centerX - 70f,
                y = centerY - 35f,
                attributes = relationship.attributes,
                documentation = relationship.documentation,
            )
        val entity1CenterX =
            entity1?.let { (val x, val width) -> x + width / 2 } ?: (centerX - 200f)
        val entity1CenterY = entity1?.let { (val y, val height) -> y + height / 2 } ?: centerY
        val entity2CenterX =
            entity2?.let { (val x, val width) -> x + width / 2 } ?: (centerX + 200f)
        val entity2CenterY = entity2?.let { (val y, val height) -> y + height / 2 } ?: centerY
        val spread =
            if (conn1.entityId == conn2.entityId) {
                val direction = Offset(entity1CenterX - centerX, entity1CenterY - centerY)
                unitNormal(direction) * RECURSIVE_RELATIONSHIP_SPREAD
            } else {
                Offset.Zero
            }
        val rel1X = (entity1CenterX + centerX) / 2 - 60f + spread.x
        val rel1Y = (entity1CenterY + centerY) / 2 - 60f + spread.y
        val rel2X = (entity2CenterX + centerX) / 2 - 60f - spread.x
        val rel2Y = (entity2CenterY + centerY) / 2 - 60f - spread.y
        val newRelationships =
            listOf(
                Relationship(
                    id = newId(),
                    name = ERStrings.NEW_RELATIONSHIP,
                    x = rel1X,
                    y = rel1Y,
                    connections =
                        listOf(
                            Connection(entityId = newEntity.id, cardinality = Cardinality.ONE_ONE),
                            conn1,
                        ),
                ),
                Relationship(
                    id = newId(),
                    name = ERStrings.NEW_RELATIONSHIP,
                    x = rel2X,
                    y = rel2Y,
                    connections =
                        listOf(
                            Connection(entityId = newEntity.id, cardinality = Cardinality.ONE_ONE),
                            conn2,
                        ),
                ),
            )
        edit { d ->
            d.copy(
                entities = d.entities + newEntity,
                relationships =
                    d.relationships.filter { it.id != relationshipId } + newRelationships,
            )
        }
        selectedRelationshipId = null
    }
}
