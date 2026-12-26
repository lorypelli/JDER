package com.jder.ui.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jder.domain.model.UseCaseRelation
import com.jder.domain.model.UseCaseRelationType
import com.jder.strings.CommonStrings
import com.jder.strings.UseCaseStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.FormDialog
import com.jder.ui.components.RadioOptionList
import com.jder.ui.icons.ArrowRightAlt
import com.jder.ui.icons.CropSquare

@Composable
fun ActorPropertiesDialog(
    actorId: String,
    actorName: String,
    onDismiss: () -> Unit,
    onConfirm: (name: String) -> Unit,
) {
    var name by remember(actorId) { mutableStateOf(actorName) }
    FormDialog(
        icon = Icons.Default.Person,
        title = UseCaseStrings.ACTOR_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(name)
        },
        canConfirm = name.isNotBlank(),
    ) {
        AppTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(CommonStrings.NAME) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
        )
    }
}

@Composable
fun UseCasePropertiesDialog(
    useCaseId: String,
    useCaseName: String,
    useCaseDocumentation: String,
    onDismiss: () -> Unit,
    onConfirm: (name: String, documentation: String) -> Unit,
) {
    var name by remember(useCaseId) { mutableStateOf(useCaseName) }
    var documentation by remember(useCaseId) { mutableStateOf(useCaseDocumentation) }
    FormDialog(
        icon = CustomIcons.Ellipse,
        title = UseCaseStrings.USE_CASE_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(name, documentation)
        },
        canConfirm = name.isNotBlank(),
    ) {
        Column {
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
                modifier = Modifier.fillMaxWidth().height(120.dp).padding(top = 8.dp),
                maxLines = 5,
            )
        }
    }
}

@Composable
fun SelectRelationTypeDialog(
    onDismiss: () -> Unit,
    onConfirm: (type: UseCaseRelationType) -> Unit,
) {
    RelationTypeDialog(
        title = CommonStrings.RELATION_TYPE,
        relationId = null,
        initialType = UseCaseRelationType.ASSOCIATION,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
fun EditRelationTypeDialog(
    relation: UseCaseRelation,
    onDismiss: () -> Unit,
    onConfirm: (type: UseCaseRelationType) -> Unit,
) {
    RelationTypeDialog(
        title = UseCaseStrings.EDIT_RELATION_TYPE,
        relationId = relation.id,
        initialType = relation.type,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
private fun RelationTypeDialog(
    title: String,
    relationId: String?,
    initialType: UseCaseRelationType,
    onDismiss: () -> Unit,
    onConfirm: (type: UseCaseRelationType) -> Unit,
) {
    var selected by remember(relationId) { mutableStateOf(initialType) }
    FormDialog(
        icon = Icons.AutoMirrored.Default.ArrowRightAlt,
        title = title,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(selected)
        },
    ) {
        RadioOptionList(UseCaseRelationType.entries, selected, { selected = it }) { it.display }
    }
}

@Composable
fun SystemBoundaryPropertiesDialog(
    boundaryId: String,
    boundaryName: String,
    boundaryWidth: Float,
    boundaryHeight: Float,
    onDismiss: () -> Unit,
    onConfirm: (name: String, width: Float, height: Float) -> Unit,
) {
    var name by remember(boundaryId) { mutableStateOf(boundaryName) }
    var width by remember(boundaryId) { mutableStateOf(boundaryWidth.toInt().toString()) }
    var height by remember(boundaryId) { mutableStateOf(boundaryHeight.toInt().toString()) }
    FormDialog(
        icon = Icons.Default.CropSquare,
        title = UseCaseStrings.SYSTEM_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(
                name,
                width.toFloatOrNull()?.coerceAtLeast(100f) ?: boundaryWidth,
                height.toFloatOrNull()?.coerceAtLeast(80f) ?: boundaryHeight,
            )
        },
        canConfirm = name.isNotBlank(),
    ) {
        Column {
            AppTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(CommonStrings.NAME) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            AppTextField(
                value = width,
                onValueChange = { text -> width = text.filter { it.isDigit() } },
                label = { Text(CommonStrings.WIDTH) },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                singleLine = true,
            )
            AppTextField(
                value = height,
                onValueChange = { text -> height = text.filter { it.isDigit() } },
                label = { Text(CommonStrings.HEIGHT) },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                singleLine = true,
            )
        }
    }
}
