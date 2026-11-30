package com.jder.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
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
import com.jder.domain.model.ClassEntityType
import com.jder.domain.model.ClassMember
import com.jder.domain.model.ClassRelation
import com.jder.domain.model.ClassRelationType
import com.jder.domain.model.Visibility
import com.jder.domain.model.newId
import com.jder.strings.ClassStrings
import com.jder.strings.CommonStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.IconLabel
import com.jder.ui.components.RadioOptionList
import com.jder.ui.icons.ArrowRightAlt

@Composable
fun ClassPropertiesDialog(
    entityId: String,
    name: String,
    type: ClassEntityType,
    isAbstract: Boolean,
    documentation: String,
    onDismiss: () -> Unit,
    onConfirm:
        (name: String, type: ClassEntityType, isAbstract: Boolean, documentation: String) -> Unit,
) {
    var entityName by remember(entityId) { mutableStateOf(name) }
    var entityType by remember(entityId) { mutableStateOf(type) }
    var abstract by remember(entityId) { mutableStateOf(isAbstract) }
    var docs by remember(entityId) { mutableStateOf(documentation) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(CustomIcons.Rectangle, ClassStrings.CLASS_PROPERTIES) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppTextField(
                    value = entityName,
                    onValueChange = { entityName = it },
                    label = { Text(CommonStrings.NAME) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
                Text("${CommonStrings.TYPE}:", style = MaterialTheme.typography.labelMedium)
                RadioOptionList(ClassEntityType.entries, entityType, { entityType = it }) {
                    it.display
                }
                if (entityType == ClassEntityType.CLASS) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            ClassStrings.CLASS_ABSTRACT,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Switch(checked = abstract, onCheckedChange = { abstract = it })
                    }
                }
                AppTextField(
                    value = docs,
                    onValueChange = { docs = it },
                    label = { Text(CommonStrings.DOCUMENTATION) },
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    maxLines = 4,
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(entityName, entityType, abstract, docs)
                    onDismiss()
                },
                enabled = entityName.isNotBlank(),
            ) {
                IconLabel(Icons.Default.Check, CommonStrings.CONFIRM)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CANCEL) }
        },
    )
}

@Composable
fun ClassMemberDialog(
    isMethod: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (member: ClassMember) -> Unit,
    initialMember: ClassMember? = null,
) {
    var memberName by remember { mutableStateOf(initialMember?.name.orEmpty()) }
    var memberType by remember { mutableStateOf(initialMember?.type.orEmpty()) }
    var visibility by remember { mutableStateOf(initialMember?.visibility ?: Visibility.PUBLIC) }
    var isStatic by remember { mutableStateOf(initialMember?.isStatic ?: false) }
    var isAbstract by remember { mutableStateOf(initialMember?.isAbstract ?: false) }
    val title =
        when {
            initialMember == null && isMethod -> CommonStrings.ADD_METHOD
            initialMember == null -> CommonStrings.ADD_ATTRIBUTE
            isMethod -> ClassStrings.EDIT_METHOD
            else -> CommonStrings.EDIT_ATTRIBUTE
        }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogTitle(if (initialMember == null) Icons.Default.Add else Icons.Default.Edit, title)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    AppTextField(
                        value = memberName,
                        onValueChange = { memberName = it },
                        label = { Text(CommonStrings.NAME) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                    )
                    AppTextField(
                        value = memberType,
                        onValueChange = { memberType = it },
                        label = { Text(CommonStrings.TYPE) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                    )
                }
                Text("${ClassStrings.VISIBILITY}:", style = MaterialTheme.typography.labelMedium)
                RadioOptionList(Visibility.entries, visibility, { visibility = it }) {
                    "${it.symbol}  ${it.display}"
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(ClassStrings.STATIC, style = MaterialTheme.typography.bodyMedium)
                    Switch(checked = isStatic, onCheckedChange = { isStatic = it })
                }
                if (isMethod) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            ClassStrings.METHOD_ABSTRACT,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Switch(checked = isAbstract, onCheckedChange = { isAbstract = it })
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(
                        ClassMember(
                            id = initialMember?.id ?: newId(),
                            name = memberName,
                            type = memberType,
                            visibility = visibility,
                            isStatic = isStatic,
                            isAbstract = isAbstract,
                        ),
                    )
                    onDismiss()
                },
                enabled = memberName.isNotBlank(),
            ) {
                IconLabel(
                    if (initialMember == null) Icons.Default.Add else Icons.Default.Check,
                    if (initialMember == null) CommonStrings.ADD else CommonStrings.CONFIRM,
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CANCEL) }
        },
    )
}

@Composable
fun ClassRelationPropertiesDialog(
    relation: ClassRelation,
    onDismiss: () -> Unit,
    onConfirm:
        (
            type: ClassRelationType,
            sourceMultiplicity: String,
            targetMultiplicity: String,
            label: String,
        ) -> Unit,
) {
    var relType by remember(relation.id) { mutableStateOf(relation.type) }
    var sourceMulti by remember(relation.id) { mutableStateOf(relation.sourceMultiplicity) }
    var targetMulti by remember(relation.id) { mutableStateOf(relation.targetMultiplicity) }
    var label by remember(relation.id) { mutableStateOf(relation.label) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogTitle(Icons.AutoMirrored.Default.ArrowRightAlt, CommonStrings.EDIT_RELATION)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("${CommonStrings.TYPE}:", style = MaterialTheme.typography.labelMedium)
                RadioOptionList(ClassRelationType.entries, relType, { relType = it }) { it.display }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppTextField(
                        value = sourceMulti,
                        onValueChange = { sourceMulti = it },
                        label = { Text(ClassStrings.SOURCE_MULTIPLICITY_SHORT) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                    )
                    AppTextField(
                        value = targetMulti,
                        onValueChange = { targetMulti = it },
                        label = { Text(ClassStrings.TARGET_MULTIPLICITY_SHORT) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                    )
                }
                AppTextField(
                    value = label,
                    onValueChange = { label = it },
                    label = { Text(CommonStrings.LABEL) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(relType, sourceMulti, targetMulti, label)
                    onDismiss()
                },
            ) {
                IconLabel(Icons.Default.Check, CommonStrings.CONFIRM)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CANCEL) }
        },
    )
}

@Composable
fun SelectClassRelationTypeDialog(
    onDismiss: () -> Unit,
    onConfirm: (type: ClassRelationType) -> Unit,
) {
    var selected by remember { mutableStateOf(ClassRelationType.ASSOCIATION) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogTitle(Icons.AutoMirrored.Default.ArrowRightAlt, CommonStrings.RELATION_TYPE)
        },
        text = {
            RadioOptionList(ClassRelationType.entries, selected, { selected = it }) { it.display }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(selected)
                    onDismiss()
                },
            ) {
                IconLabel(Icons.Default.Check, CommonStrings.CONFIRM)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CANCEL) }
        },
    )
}
