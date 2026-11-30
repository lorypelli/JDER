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
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import com.jder.domain.model.RelationalColumn
import com.jder.domain.model.RelationalReference
import com.jder.domain.model.RelationalTable
import com.jder.domain.model.newId
import com.jder.strings.CommonStrings
import com.jder.strings.RelationalStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.IconLabel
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
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(CustomIcons.Table, RelationalStrings.TABLE_PROPERTIES) },
        text = {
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
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(
                        name.trim(),
                        width.toFloatOrNull()?.coerceAtLeast(140f) ?: tableWidth,
                        documentation,
                    )
                    onDismiss()
                },
                enabled = name.isNotBlank(),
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

@OptIn(ExperimentalMaterial3Api::class)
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
    var expanded by remember { mutableStateOf(false) }
    val options = tables.flatMap { table ->
        table.columns
            .filter {
                it.id != initialColumn?.id &&
                    (it.isPrimaryKey ||
                        it.isUnique ||
                        RelationalReference(table.id, it.id) == initialColumn?.reference)
            }
            .map {
                ReferenceOption(RelationalReference(table.id, it.id), "${table.name}.${it.name}")
            }
    }
    val selectedOption = options.find { it.reference == reference }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogTitle(if (initialColumn == null) Icons.Default.Add else Icons.Default.Edit, title)
        },
        text = {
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
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                    AppTextField(
                        value = selectedOption?.label ?: RelationalStrings.NO_REFERENCE,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(RelationalStrings.FOREIGN_KEY_TARGET) },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                        },
                        modifier =
                            Modifier.fillMaxWidth()
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                    ) {
                        DropdownMenuItem(
                            text = { Text(RelationalStrings.NO_REFERENCE) },
                            onClick = {
                                reference = null
                                expanded = false
                            },
                        )
                        options.forEach { (optionReference, label) ->
                            DropdownMenuItem(
                                text = { Text(label) },
                                onClick = {
                                    reference = optionReference
                                    expanded = false
                                },
                            )
                        }
                    }
                }
                if (options.isEmpty()) {
                    Text(
                        RelationalStrings.FOREIGN_KEY_REQUIREMENT,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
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
                    onDismiss()
                },
                enabled = name.isNotBlank(),
            ) {
                IconLabel(
                    if (initialColumn != null) Icons.Default.Check else Icons.Default.Add,
                    if (initialColumn != null) CommonStrings.CONFIRM else CommonStrings.ADD,
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CANCEL) }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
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
    var expanded by remember { mutableStateOf(false) }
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
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(Icons.Default.Key, RelationalStrings.NEW_FOREIGN_KEY) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "${CommonStrings.FROM}: ${sourceTable.name}",
                    style = MaterialTheme.typography.bodyMedium,
                )
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                    AppTextField(
                        value = target?.name ?: "",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(RelationalStrings.REFERENCED_TABLE) },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                        },
                        modifier =
                            Modifier.fillMaxWidth()
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                    ) {
                        tables.forEach { (id, name) ->
                            DropdownMenuItem(
                                text = { Text(name) },
                                onClick = {
                                    targetId = id
                                    expanded = false
                                },
                            )
                        }
                    }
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
        },
        confirmButton = {
            TextButton(
                onClick = {
                    target?.let { (id) ->
                        onConfirm(
                            keyColumns.map {
                                RelationalColumn(
                                    id = newId(),
                                    name = columnNames[it.id].orEmpty().trim(),
                                    type = it.type,
                                    isPrimaryKey = isPartOfPrimaryKey,
                                    isNullable = isNullable && !isPartOfPrimaryKey,
                                    reference = RelationalReference(id, it.id),
                                )
                            },
                        )
                    }
                    onDismiss()
                },
                enabled =
                    keyColumns.isNotEmpty() &&
                        keyColumns.all { columnNames[it.id].orEmpty().isNotBlank() },
            ) {
                IconLabel(Icons.Default.Add, CommonStrings.ADD)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CANCEL) }
        },
    )
}

@Composable
private fun SwitchRow(
    label: String,
    checked: Boolean,
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange, enabled = enabled)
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
