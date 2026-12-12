package com.jder.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jder.domain.model.Attribute
import com.jder.domain.model.Connection
import com.jder.domain.model.ERDiagramState
import com.jder.domain.model.Entity
import com.jder.domain.model.Relationship
import com.jder.domain.model.isManyToMany
import com.jder.strings.CommonStrings
import com.jder.strings.ERStrings
import com.jder.ui.icons.AutoFixHigh
import com.jder.ui.icons.Link

@Composable
fun ERPropertiesPanel(
    state: ERDiagramState,
    onEditEntity: () -> Unit,
    onEditRelationship: () -> Unit,
    onEditNote: () -> Unit,
    onAddAttribute: () -> Unit,
    onAddConnection: () -> Unit,
    onEditAttribute: (attribute: Attribute) -> Unit,
    onDeleteAttribute: (attributeId: String) -> Unit,
    onEditConnection: (index: Int, connection: Connection) -> Unit,
    onDeleteConnection: (index: Int) -> Unit,
    onConvertToAssociativeEntity: () -> Unit,
    onClose: () -> Unit,
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        PropertiesPanelHeader(onClose)
        state.selectedEntityId?.let { selId ->
            val entity = state.diagram.entities.find { it.id == selId }
            entity?.let {
                EntityPropertiesContent(
                    entity = it,
                    onEditEntity = onEditEntity,
                    onAddAttribute = onAddAttribute,
                    onEditAttribute = onEditAttribute,
                    onDeleteAttribute = onDeleteAttribute,
                )
            }
        }
        state.selectedRelationshipId?.let { selId ->
            val relationship = state.diagram.relationships.find { it.id == selId }
            relationship?.let {
                RelationshipPropertiesContent(
                    relationship = it,
                    entities = state.diagram.entities,
                    onEditRelationship = onEditRelationship,
                    onAddAttribute = onAddAttribute,
                    onAddConnection = onAddConnection,
                    onEditAttribute = onEditAttribute,
                    onDeleteAttribute = onDeleteAttribute,
                    onEditConnection = onEditConnection,
                    onDeleteConnection = onDeleteConnection,
                    onConvertToAssociativeEntity = onConvertToAssociativeEntity,
                )
            }
        }
        state.selectedNoteId?.let { selId ->
            val note = state.diagram.notes.find { it.id == selId }
            note?.let { NotePropertiesContent(note = it, onEdit = onEditNote) }
        }
    }
}

@Composable
private fun EntityPropertiesContent(
    entity: Entity,
    onEditEntity: () -> Unit,
    onAddAttribute: () -> Unit,
    onEditAttribute: (attribute: Attribute) -> Unit,
    onDeleteAttribute: (attributeId: String) -> Unit,
) {
    PropertyCard("${ERStrings.ENTITY}: ${entity.name}", CustomIcons.Rectangle) {
        PropertyDetail(
            "${CommonStrings.TYPE}: ${if (entity.isWeak) ERStrings.WEAK else ERStrings.STRONG}",
        )
        PropertyDetail("${CommonStrings.ATTRIBUTES}: ${entity.attributes.size}")
    }
    Spacer(Modifier.height(8.dp))
    PropertyButton(CommonStrings.EDIT_PROPERTIES, Icons.Default.Edit, onEditEntity)
    PropertyOutlinedButton(CommonStrings.ADD_ATTRIBUTE, Icons.Default.Add, onAddAttribute)
    AttributeList(entity.attributes, onEditAttribute, onDeleteAttribute)
    DocumentationCard(entity.documentation)
}

@Composable
private fun RelationshipPropertiesContent(
    relationship: Relationship,
    entities: List<Entity>,
    onEditRelationship: () -> Unit,
    onAddAttribute: () -> Unit,
    onAddConnection: () -> Unit,
    onEditAttribute: (attribute: Attribute) -> Unit,
    onDeleteAttribute: (attributeId: String) -> Unit,
    onEditConnection: (index: Int, connection: Connection) -> Unit,
    onDeleteConnection: (index: Int) -> Unit,
    onConvertToAssociativeEntity: () -> Unit,
) {
    PropertyCard("${CommonStrings.RELATION}: ${relationship.name}", CustomIcons.Diamond) {
        PropertyDetail("${ERStrings.CONNECTIONS}: ${relationship.connections.size}")
        PropertyDetail("${CommonStrings.ATTRIBUTES}: ${relationship.attributes.size}")
    }
    Spacer(Modifier.height(8.dp))
    PropertyButton(CommonStrings.EDIT_PROPERTIES, Icons.Default.Edit, onEditRelationship)
    PropertyOutlinedButton(CommonStrings.ADD_ATTRIBUTE, Icons.Default.Add, onAddAttribute)
    PropertyOutlinedButton(ERStrings.ADD_CONNECTION, Icons.Default.Link, onAddConnection)
    PropertyOutlinedButton(
        ERStrings.CONVERT_TO_ASSOCIATIVE_ENTITY,
        Icons.Default.AutoFixHigh,
        onConvertToAssociativeEntity,
        enabled = relationship.isManyToMany(),
    )
    AttributeList(relationship.attributes, onEditAttribute, onDeleteAttribute)
    if (relationship.connections.isNotEmpty()) {
        PropertyListTitle("${ERStrings.CONNECTIONS}:", Icons.Default.Link)
        relationship.connections.forEachIndexed { index, connection ->
            val cardinality = "${ERStrings.CARDINALITY}: ${connection.cardinality.display}"
            PropertyItemCard(
                title =
                    entities.find { (id) -> id == connection.entityId }?.name
                        ?: ERStrings.UNKNOWN_ENTITY,
                subtitle =
                    if (connection.role.isEmpty()) cardinality
                    else "$cardinality · ${ERStrings.ROLE}: ${connection.role}",
                editDescription = ERStrings.EDIT_CONNECTION,
                onEdit = { onEditConnection(index, connection) },
                deleteDescription = ERStrings.DELETE_CONNECTION,
                onDelete = { onDeleteConnection(index) },
            )
        }
    }
    DocumentationCard(relationship.documentation)
}

@Composable
private fun AttributeList(
    attributes: List<Attribute>,
    onEdit: (attribute: Attribute) -> Unit,
    onDelete: (attributeId: String) -> Unit,
) {
    if (attributes.isEmpty()) return
    PropertyListTitle("${CommonStrings.ATTRIBUTES}:", Icons.AutoMirrored.Default.List)
    attributes.forEach {
        PropertyItemCard(
            title = it.name,
            subtitle = it.type.display,
            isEmphasized = it.isPrimaryKey,
            editDescription = CommonStrings.EDIT_ATTRIBUTE,
            onEdit = { onEdit(it) },
            deleteDescription = CommonStrings.DELETE_ATTRIBUTE,
            onDelete = { onDelete(it.id) },
        )
    }
}
