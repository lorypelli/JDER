package com.jder.ui.dialogs

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jder.domain.model.Attribute
import com.jder.domain.model.AttributeType
import com.jder.domain.model.Cardinality
import com.jder.domain.model.Connection
import com.jder.domain.model.Entity
import com.jder.domain.model.Relationship
import com.jder.domain.model.newId
import com.jder.strings.CommonStrings
import com.jder.strings.ERStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.DropdownField
import com.jder.ui.components.FormDialog
import com.jder.ui.components.IconLabel
import com.jder.ui.components.SwitchRow
import com.jder.ui.icons.Link

@Composable
fun EntityPropertiesDialog(
    entity: Entity,
    onDismiss: () -> Unit,
    onConfirm: (entity: Entity) -> Unit,
) {
    var name by remember(entity.id) { mutableStateOf(entity.name) }
    var isWeak by remember(entity.id) { mutableStateOf(entity.isWeak) }
    var documentation by remember(entity.id) { mutableStateOf(entity.documentation) }
    FormDialog(
        icon = CustomIcons.Rectangle,
        title = ERStrings.ENTITY_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(
                entity.copy(name = name, isWeak = isWeak, documentation = documentation),
            )
        },
        canConfirm = name.isNotBlank(),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(CommonStrings.NAME) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            SwitchRow(ERStrings.WEAK_ENTITY, isWeak) { isWeak = it }
            AppTextField(
                value = documentation,
                onValueChange = { documentation = it },
                label = { Text(CommonStrings.DOCUMENTATION) },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                maxLines = 5,
            )
        }
    }
}

@Composable
fun RelationshipPropertiesDialog(
    relationship: Relationship,
    onDismiss: () -> Unit,
    onConfirm: (relationship: Relationship) -> Unit,
) {
    var name by remember(relationship.id) { mutableStateOf(relationship.name) }
    var documentation by remember(relationship.id) { mutableStateOf(relationship.documentation) }
    FormDialog(
        icon = CustomIcons.Diamond,
        title = ERStrings.RELATIONSHIP_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(relationship.copy(name = name, documentation = documentation))
        },
        canConfirm = name.isNotBlank(),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(CommonStrings.NAME) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            AppTextField(
                value = documentation,
                onValueChange = { documentation = it },
                label = { Text(CommonStrings.DOCUMENTATION) },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                maxLines = 5,
            )
        }
    }
}

@Composable
fun AddAttributeDialog(onDismiss: () -> Unit, onConfirm: (attribute: Attribute) -> Unit) {
    AttributeDialog(
        title = CommonStrings.ADD_ATTRIBUTE,
        initialAttribute = null,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
fun EditAttributeDialog(
    attribute: Attribute,
    onDismiss: () -> Unit,
    onConfirm: (attribute: Attribute) -> Unit,
) {
    AttributeDialog(
        title = CommonStrings.EDIT_ATTRIBUTE,
        initialAttribute = attribute,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
private fun AttributeDialog(
    title: String,
    initialAttribute: Attribute?,
    onDismiss: () -> Unit,
    onConfirm: (attribute: Attribute) -> Unit,
) {
    val attributeId = initialAttribute?.id
    var name by remember(attributeId) { mutableStateOf(initialAttribute?.name ?: "") }
    var isPrimaryKey by
        remember(attributeId) { mutableStateOf(initialAttribute?.isPrimaryKey ?: false) }
    var attributeType by
        remember(attributeId) { mutableStateOf(initialAttribute?.type ?: AttributeType.NORMAL) }
    var multiplicity by
        remember(attributeId) { mutableStateOf(initialAttribute?.multiplicity ?: "") }
    var components by
        remember(attributeId) { mutableStateOf(initialAttribute?.components ?: emptyList()) }
    var showAddComponentDialog by remember { mutableStateOf(false) }
    FormDialog(
        icon = if (initialAttribute == null) Icons.Default.Add else Icons.Default.Edit,
        title = title,
        onDismiss = onDismiss,
        onConfirm = {
            val finalIsPrimaryKey = attributeType == AttributeType.KEY || isPrimaryKey
            val base =
                initialAttribute
                    ?: Attribute(
                        id = newId(),
                        name = name,
                        type = attributeType,
                    )
            val newAttribute =
                base.copy(
                    name = name,
                    type = attributeType,
                    isPrimaryKey = finalIsPrimaryKey,
                    components =
                        if (attributeType == AttributeType.COMPOSITE) components else emptyList(),
                    multiplicity =
                        if (attributeType == AttributeType.MULTIVALUED) multiplicity else "",
                )
            onConfirm(newAttribute)
        },
        canConfirm =
            name.isNotBlank() &&
                (attributeType != AttributeType.COMPOSITE || components.isNotEmpty()),
        isNew = initialAttribute == null,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(CommonStrings.NAME) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            SwitchRow(
                CommonStrings.PRIMARY_KEY,
                isPrimaryKey,
                attributeType != AttributeType.KEY,
            ) {
                isPrimaryKey = it
            }
            AnimatedVisibility(
                visible = attributeType == AttributeType.KEY,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut(),
            ) {
                Text(
                    text = ERStrings.KEY_ATTRIBUTES_HINT,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            DropdownField(
                CommonStrings.TYPE,
                attributeType.display,
                AttributeType.entries,
                { it.display },
            ) {
                attributeType = it
                if (it == AttributeType.KEY) isPrimaryKey = true
                if (it == AttributeType.COMPOSITE) isPrimaryKey = false
            }
            AnimatedVisibility(
                visible = attributeType == AttributeType.MULTIVALUED,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut(),
            ) {
                AppTextField(
                    value = multiplicity,
                    onValueChange = { multiplicity = it },
                    label = { Text(ERStrings.MULTIPLICITY_EXAMPLE) },
                    placeholder = { Text("1..N") },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            AnimatedVisibility(
                visible = attributeType == AttributeType.COMPOSITE,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut(),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    HorizontalDivider()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            "${ERStrings.COMPONENTS} (${components.size})",
                            style = MaterialTheme.typography.titleSmall,
                        )
                        IconButton(onClick = { showAddComponentDialog = true }) {
                            Icon(Icons.Default.Add, ERStrings.ADD_COMPONENT)
                        }
                    }
                    if (components.isNotEmpty()) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            components.forEach { (id, name) ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors =
                                        CardDefaults.cardColors(
                                            containerColor =
                                                MaterialTheme.colorScheme.secondaryContainer,
                                        ),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(name, style = MaterialTheme.typography.bodyMedium)
                                        IconButton(
                                            onClick = {
                                                components = components.filter { it.id != id }
                                            },
                                        ) {
                                            Icon(
                                                Icons.Default.Delete,
                                                ERStrings.REMOVE_COMPONENT,
                                                tint = MaterialTheme.colorScheme.error,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        Text(
                            ERStrings.NO_COMPONENTS,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 8.dp),
                        )
                    }
                }
            }
        }
    }
    if (showAddComponentDialog) {
        var componentName by remember { mutableStateOf("") }
        FormDialog(
            icon = Icons.Default.Add,
            title = ERStrings.ADD_COMPONENT,
            onDismiss = { showAddComponentDialog = false },
            onConfirm = {
                val newComponent =
                    Attribute(
                        id = newId(),
                        name = componentName,
                        type = AttributeType.NORMAL,
                        isPrimaryKey = false,
                        components = emptyList(),
                    )
                components = components + newComponent
            },
            canConfirm = componentName.isNotBlank(),
            isNew = true,
        ) {
            AppTextField(
                value = componentName,
                onValueChange = { componentName = it },
                label = { Text(ERStrings.COMPONENT_NAME) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
        }
    }
}

@Composable
fun CreateConnectionDialog(
    entities: List<Entity>,
    emptyMessage: String,
    onDismiss: () -> Unit,
    onConfirm: (Connection) -> Unit,
) {
    ConnectionDialog(
        title = ERStrings.CREATE_CONNECTION,
        entities = entities,
        emptyMessage = emptyMessage,
        initial = null,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
fun EditConnectionDialog(
    entities: List<Entity>,
    current: Connection,
    onDismiss: () -> Unit,
    onConfirm: (Connection) -> Unit,
) {
    ConnectionDialog(
        title = ERStrings.EDIT_CONNECTION,
        entities = entities,
        emptyMessage = ERStrings.NO_ENTITY_AVAILABLE,
        initial = current,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
private fun ConnectionDialog(
    title: String,
    entities: List<Entity>,
    emptyMessage: String,
    initial: Connection?,
    onDismiss: () -> Unit,
    onConfirm: (Connection) -> Unit,
) {
    var selectedEntity by remember { mutableStateOf(entities.find { it.id == initial?.entityId }) }
    var selectedCardinality by remember {
        mutableStateOf(initial?.cardinality ?: Cardinality.ONE)
    }
    var role by remember { mutableStateOf(initial?.role.orEmpty()) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(Icons.Default.Link, title) },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (entities.isEmpty()) {
                    Text(text = emptyMessage, modifier = Modifier.fillMaxWidth())
                } else {
                    DropdownField(
                        ERStrings.ENTITY,
                        selectedEntity?.name ?: "",
                        entities,
                        { it.name },
                    ) {
                        selectedEntity = it
                    }
                    DropdownField(
                        ERStrings.CARDINALITY,
                        selectedCardinality.display,
                        Cardinality.entries,
                        { it.display },
                    ) {
                        selectedCardinality = it
                    }
                    AppTextField(
                        value = role,
                        onValueChange = { role = it },
                        label = { Text(ERStrings.OPTIONAL_ROLE) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }
            }
        },
        confirmButton = {
            if (entities.isNotEmpty()) {
                TextButton(
                    onClick = {
                        selectedEntity?.let {
                            onConfirm(Connection(it.id, selectedCardinality, role.trim()))
                        }
                    },
                    enabled = selectedEntity != null,
                ) {
                    IconLabel(Icons.Default.Check, CommonStrings.CONFIRM)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                IconLabel(
                    Icons.Default.Close,
                    if (entities.isEmpty()) CommonStrings.CLOSE else CommonStrings.CANCEL,
                )
            }
        },
    )
}
