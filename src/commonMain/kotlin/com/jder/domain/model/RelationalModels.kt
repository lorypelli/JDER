package com.jder.domain.model

import com.jder.strings.RelationalStrings
import kotlinx.serialization.Serializable

@Serializable data class RelationalReference(val tableId: String, val columnId: String)

@Serializable
data class RelationalColumn(
    override val id: String,
    val name: String,
    val type: String = "",
    val isPrimaryKey: Boolean = false,
    val isNullable: Boolean = false,
    val isUnique: Boolean = false,
    val reference: RelationalReference? = null,
) : Identified

@Serializable
data class RelationalTable(
    override val id: String,
    val name: String,
    val x: Float,
    val y: Float,
    val width: Float = 220f,
    val columns: List<RelationalColumn> = emptyList(),
    val documentation: String = "",
) : Identified {
    val primaryKey: List<RelationalColumn>
        get() = columns.filter { it.isPrimaryKey }
}

@Serializable
data class RelationalDiagram(
    val name: String,
    val tables: List<RelationalTable> = emptyList(),
    val notes: List<Note> = emptyList(),
)

fun RelationalDiagram.validateReferences() {
    val tablesById = tables.associateBy { it.id }
    val errors = mutableListOf<String>()
    tables.forEach tableLoop@{ (val ownerId = id, val columns) ->
        columns.forEach columnLoop@{ (val id, val reference) ->
            val (tableId, columnId) = reference ?: return@columnLoop
            val referencedTable =
                tablesById[tableId]
                    ?: run {
                        errors +=
                            RelationalStrings.columnReferencesMissingTable(
                                "$ownerId.$id",
                                tableId,
                            )
                        return@columnLoop
                    }
            if (referencedTable.columns.none { it.id == columnId }) {
                errors +=
                    RelationalStrings.columnReferencesMissingColumn(
                        "$ownerId.$id",
                        "$tableId.$columnId",
                    )
            }
        }
    }
    if (errors.isNotEmpty()) throw DiagramValidationException(errors)
}

class RelationalForeignKey(
    val table: RelationalTable,
    val column: RelationalColumn,
    val referencedTable: RelationalTable,
    val referencedColumn: RelationalColumn,
)

fun RelationalDiagram.foreignKeys(): List<RelationalForeignKey> {
    val tablesById = tables.associateBy { it.id }
    return tables.flatMap { table ->
        table.columns.mapNotNull { column ->
            val (tableId, columnId) = column.reference ?: return@mapNotNull null
            val referencedTable = tablesById[tableId] ?: return@mapNotNull null
            referencedTable.columns
                .find { it.id == columnId }
                ?.let {
                    RelationalForeignKey(
                        table = table,
                        column = column,
                        referencedTable = referencedTable,
                        referencedColumn = it,
                    )
                }
        }
    }
}

fun RelationalDiagram.foreignKey(columnId: String?): RelationalForeignKey? =
    foreignKeys().find { it.column.id == columnId }

fun RelationalDiagram.qualifiedColumnName(reference: RelationalReference): String? {
    (val tableName = name, val columns) = tables.find { it.id == reference.tableId } ?: return null
    val column = columns.find { it.id == reference.columnId } ?: return null
    return "$tableName.${column.name}"
}
