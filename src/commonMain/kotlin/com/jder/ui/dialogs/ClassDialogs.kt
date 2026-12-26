package com.jder.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.jder.ui.components.FormDialog
import com.jder.ui.components.RadioOptionList
import com.jder.ui.components.SwitchRow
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
    FormDialog(
        icon = CustomIcons.Rectangle,
        title = ClassStrings.CLASS_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(entityName, entityType, abstract, docs)
        },
        canConfirm = entityName.isNotBlank(),
    ) {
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
                SwitchRow(ClassStrings.CLASS_ABSTRACT, abstract) { abstract = it }
            }
            AppTextField(
                value = docs,
                onValueChange = { docs = it },
                label = { Text(CommonStrings.DOCUMENTATION) },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                maxLines = 4,
            )
        }
    }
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
    FormDialog(
        icon = if (initialMember == null) Icons.Default.Add else Icons.Default.Edit,
        title = title,
        onDismiss = onDismiss,
        onConfirm = {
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
        },
        canConfirm = memberName.isNotBlank(),
        isNew = initialMember == null,
    ) {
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
            SwitchRow(ClassStrings.STATIC, isStatic) { isStatic = it }
            if (isMethod) {
                SwitchRow(ClassStrings.METHOD_ABSTRACT, isAbstract) { isAbstract = it }
            }
        }
    }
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
    FormDialog(
        icon = Icons.AutoMirrored.Default.ArrowRightAlt,
        title = CommonStrings.EDIT_RELATION,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(relType, sourceMulti, targetMulti, label)
        },
    ) {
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
    }
}

@Composable
fun SelectClassRelationTypeDialog(
    onDismiss: () -> Unit,
    onConfirm: (type: ClassRelationType) -> Unit,
) {
    var selected by remember { mutableStateOf(ClassRelationType.ASSOCIATION) }
    FormDialog(
        icon = Icons.AutoMirrored.Default.ArrowRightAlt,
        title = CommonStrings.RELATION_TYPE,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(selected)
        },
    ) {
        RadioOptionList(ClassRelationType.entries, selected, { selected = it }) { it.display }
    }
}
