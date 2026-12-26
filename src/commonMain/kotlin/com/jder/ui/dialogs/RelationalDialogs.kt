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
import com.jder.domain.model.RelationalColumn
import com.jder.domain.model.RelationalReference
import com.jder.domain.model.RelationalTable
import com.jder.domain.model.newId
import com.jder.strings.CommonStrings
import com.jder.strings.RelationalStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.DropdownField
import com.jder.ui.components.FormDialog
import com.jder.ui.components.SwitchRow
import com.jder.ui.icons.Key

private data class ReferenceOption(val reference: RelationalReference, val label: String)

@Composable
fun TablePropertiesDialog(
    tableId: String,
    tableName: String,
    tableWidth: Float,
    tableDocumentation: String,
    onDismiss: () -> Unit,
    onConfirm: (name: String, width: Float, documentation: String) -> Unit,
) {
    var name by remember(tableId) { mutableStateOf(tableName) }
    var width by remember(tableId) { mutableStateOf(tableWidth.toInt().toString()) }
    var documentation by remember(tableId) { mutableStateOf(tableDocumentation) }
    FormDialog(
        icon = CustomIcons.Table,
        title = RelationalStrings.TABLE_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(
                name.trim(),
                width.toFloatOrNull()?.coerceAtLeast(140f) ?: tableWidth,
                documentation,
            )
        },
        canConfirm = name.isNotBlank(),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            AppTextField(
                value = documentation,
                onValueChange = { documentation = it },
                label = { Text(CommonStrings.DOCUMENTATION) },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                maxLines = 4,
            )
        }
    }
}

@Composable
fun AddColumnDialog(
    tables: List<RelationalTable>,
    onDismiss: () -> Unit,
    onConfirm: (column: RelationalColumn) -> Unit,
) {
    ColumnDialog(
        title = CommonStrings.ADD_COLUMN,
        initialColumn = null,
        tables = tables,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
fun EditColumnDialog(
    column: RelationalColumn,
    tables: List<RelationalTable>,
    onDismiss: () -> Unit,
    onConfirm: (column: RelationalColumn) -> Unit,
) {
    ColumnDialog(
        title = RelationalStrings.EDIT_COLUMN,
        initialColumn = column,
        tables = tables,
        onDismiss = onDismiss,
        onConfirm = onConfirm,
    )
}

@Composable
private fun ColumnDialog(
    title: String,
    initialColumn: RelationalColumn?,
    tables: List<RelationalTable>,
    onDismiss: () -> Unit,
    onConfirm: (column: RelationalColumn) -> Unit,
) {
    val columnId = initialColumn?.id
    var name by remember(columnId) { mutableStateOf(initialColumn?.name ?: "") }
    var type by remember(columnId) { mutableStateOf(initialColumn?.type ?: "") }
    var isPrimaryKey by remember(columnId) { mutableStateOf(initialColumn?.isPrimaryKey ?: false) }
    var isNullable by remember(columnId) { mutableStateOf(initialColumn?.isNullable ?: false) }
    var isUnique by remember(columnId) { mutableStateOf(initialColumn?.isUnique ?: false) }
    var reference by remember(columnId) { mutableStateOf(initialColumn?.reference) }
    val options = tables.flatMap { table ->
        table.columns
            .filter {
                it.id != initialColumn?.id &&
                    (it.isPrimaryKey ||
                        it.isUnique ||
                        RelationalReference(table.id, it.id) == initialColumn?.reference)
            }
            .map { (id, name) ->
                ReferenceOption(RelationalReference(table.id, id), "${table.name}.$name")
            }
    }
    val selectedOption = options.find { it.reference == reference }
    FormDialog(
        icon = if (initialColumn == null) Icons.Default.Add else Icons.Default.Edit,
        title = title,
        onDismiss = onDismiss,
        onConfirm = {
            onConfirm(
                RelationalColumn(
                    id = initialColumn?.id ?: newId(),
                    name = name.trim(),
                    type = type.trim(),
                    isPrimaryKey = isPrimaryKey,
                    isNullable = isNullable && !isPrimaryKey,
                    isUnique = isUnique && !isPrimaryKey,
                    reference = selectedOption?.reference,
                ),
            )
        },
        canConfirm = name.isNotBlank(),
        isNew = initialColumn == null,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AppTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(CommonStrings.NAME) },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                )
                AppTextField(
                    value = type,
                    onValueChange = { type = it },
                    label = { Text(CommonStrings.TYPE) },
                    placeholder = { Text(CommonStrings.example("INT")) },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                )
            }
            SwitchRow(CommonStrings.PRIMARY_KEY, isPrimaryKey) { isPrimaryKey = it }
            SwitchRow(RelationalStrings.NULLABLE, isNullable && !isPrimaryKey, !isPrimaryKey) {
                isNullable = it
            }
            SwitchRow(
                RelationalStrings.UNIQUE_VALUE,
                isUnique && !isPrimaryKey,
                !isPrimaryKey,
            ) {
                isUnique = it
            }
            DropdownField(
                label = RelationalStrings.FOREIGN_KEY_TARGET,
                value = selectedOption?.label ?: RelationalStrings.NO_REFERENCE,
                options = listOf(null) + options,
                optionLabel = { it?.label ?: RelationalStrings.NO_REFERENCE },
            ) {
                reference = it?.reference
            }
            if (options.isEmpty()) {
                Text(
                    RelationalStrings.FOREIGN_KEY_REQUIREMENT,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
fun ForeignKeyDialog(
    sourceTable: RelationalTable,
    tables: List<RelationalTable>,
    initialTargetId: String?,
    onDismiss: () -> Unit,
    onConfirm: (columns: List<RelationalColumn>) -> Unit,
) {
    var targetId by remember { mutableStateOf(initialTargetId) }
    var isPartOfPrimaryKey by remember { mutableStateOf(false) }
    var isNullable by remember { mutableStateOf(false) }
    val target = tables.find { it.id == targetId }
    val keyColumns = target?.primaryKey.orEmpty()
    var columnNames by
        remember(targetId) {
            mutableStateOf(
                target
                    ?.let { referenced ->
                        referenced.primaryKey.associate {
                            it.id to defaultForeignKeyName(sourceTable, referenced, it)
                        }
                    }
                    .orEmpty(),
            )
        }
    FormDialog(
        icon = Icons.Default.Key,
        title = RelationalStrings.NEW_FOREIGN_KEY,
        onDismiss = onDismiss,
        onConfirm = {
            target?.let { (id) ->
                onConfirm(
                    keyColumns.map { (val keyId = id, val type) ->
                        RelationalColumn(
                            id = newId(),
                            name = columnNames[keyId].orEmpty().trim(),
                            type = type,
                            isPrimaryKey = isPartOfPrimaryKey,
                            isNullable = isNullable && !isPartOfPrimaryKey,
                            reference = RelationalReference(id, keyId),
                        )
                    },
                )
            }
        },
        canConfirm =
            keyColumns.isNotEmpty() && keyColumns.all { columnNames[it.id].orEmpty().isNotBlank() },
        isNew = true,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                "${CommonStrings.FROM}: ${sourceTable.name}",
                style = MaterialTheme.typography.bodyMedium,
            )
            DropdownField(
                RelationalStrings.REFERENCED_TABLE,
                target?.name ?: "",
                tables,
                { it.name },
            ) {
                targetId = it.id
            }
            target?.let { referenced ->
                if (keyColumns.isEmpty()) {
                    Text(
                        RelationalStrings.tableWithoutPrimaryKey(referenced.name),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
                keyColumns.forEach { (id, name) ->
                    AppTextField(
                        value = columnNames[id].orEmpty(),
                        onValueChange = { columnNames = columnNames + (id to it) },
                        label = {
                            Text(RelationalStrings.columnFor("${referenced.name}.${name}"))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }
            }
            if (keyColumns.isNotEmpty()) {
                SwitchRow(RelationalStrings.PART_OF_PRIMARY_KEY, isPartOfPrimaryKey) {
                    isPartOfPrimaryKey = it
                }
                SwitchRow(
                    RelationalStrings.NULLABLE,
                    isNullable && !isPartOfPrimaryKey,
                    !isPartOfPrimaryKey,
                ) {
                    isNullable = it
                }
            }
        }
    }
}

private fun defaultForeignKeyName(
    source: RelationalTable,
    target: RelationalTable,
    keyColumn: RelationalColumn,
): String =
    if (source.columns.none { it.name.equals(keyColumn.name, ignoreCase = true) }) {
        keyColumn.name
    } else {
        "${keyColumn.name}_${target.name.lowercase()}"
    }
