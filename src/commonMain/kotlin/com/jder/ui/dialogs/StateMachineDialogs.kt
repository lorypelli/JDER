package com.jder.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.jder.domain.model.MachineState
import com.jder.domain.model.MachineTransition
import com.jder.domain.model.StateMachineAnalyzer
import com.jder.domain.model.StateMachineDiagram
import com.jder.domain.model.StateMachineKind
import com.jder.domain.model.StateMachineRun
import com.jder.domain.model.TransitionTable
import com.jder.domain.model.parseInputSymbols
import com.jder.strings.CommonStrings
import com.jder.strings.Localization
import com.jder.strings.LogicStrings
import com.jder.strings.StateMachineStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.IconLabel
import com.jder.ui.icons.ContentCopy
import com.jder.ui.icons.TableChart
import com.jder.ui.utils.copyToClipboard

private val stateColumnWidth = 132.dp
private val valueColumnWidth = 88.dp
private val stepColumnWidth = 44.dp
private const val MISSING = "—"

@Composable
fun MachineStatePropertiesDialog(
    machineState: MachineState,
    kind: StateMachineKind,
    isInitial: Boolean,
    otherNames: Set<String>,
    onDismiss: () -> Unit,
    onConfirm: (name: String, output: String, isInitial: Boolean, isFinal: Boolean) -> Unit,
) {
    var name by remember(machineState.id) { mutableStateOf(machineState.name) }
    var output by remember(machineState.id) { mutableStateOf(machineState.output) }
    var initial by remember(machineState.id) { mutableStateOf(isInitial) }
    var final by remember(machineState.id) { mutableStateOf(machineState.isFinal) }
    val isDuplicate = name.trim() in otherNames
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(CustomIcons.MachineState, StateMachineStrings.STATE_PROPERTIES) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(CommonStrings.NAME) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = isDuplicate,
                )
                if (isDuplicate) ErrorText(StateMachineStrings.DUPLICATE_STATE_NAME)
                if (kind.hasStateOutputs) {
                    AppTextField(
                        value = output,
                        onValueChange = { output = it },
                        label = { Text(LogicStrings.OUTPUT) },
                        placeholder = { Text(CommonStrings.example("0")) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                    HintText(StateMachineStrings.MOORE_STATE_OUTPUT_HINT)
                }
                SwitchRow(StateMachineStrings.INITIAL_STATE, initial) { initial = it }
                SwitchRow(StateMachineStrings.FINAL_STATE, final) { final = it }
                HintText(StateMachineStrings.FINAL_STATES_HINT)
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(name.trim(), output.trim(), initial, final)
                    onDismiss()
                },
                enabled = name.isNotBlank() && !isDuplicate,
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
fun MachineTransitionPropertiesDialog(
    title: String,
    kind: StateMachineKind,
    sourceName: String,
    targetName: String,
    initialInput: String,
    initialOutput: String,
    usedSymbols: Set<String>,
    onDismiss: () -> Unit,
    onConfirm: (input: String, output: String) -> Unit,
) {
    var input by remember { mutableStateOf(initialInput) }
    var output by remember { mutableStateOf(initialOutput) }
    val repeated = parseInputSymbols(input).filter { it in usedSymbols }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(CustomIcons.Transition, title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    if (sourceName == targetName) StateMachineStrings.selfTransition(sourceName)
                    else StateMachineStrings.transitionBetween(sourceName, targetName),
                    style = MaterialTheme.typography.bodyMedium,
                )
                AppTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text(LogicStrings.INPUT) },
                    placeholder = { Text(CommonStrings.example("1")) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
                if (repeated.isEmpty()) {
                    HintText(StateMachineStrings.MULTIPLE_INPUTS_HINT)
                } else {
                    ErrorText(
                        StateMachineStrings.repeatedInputs(sourceName, repeated.joinToString(", ")),
                    )
                }
                if (kind.hasTransitionOutputs) {
                    AppTextField(
                        value = output,
                        onValueChange = { output = it },
                        label = { Text(LogicStrings.OUTPUT) },
                        placeholder = { Text(CommonStrings.example("0")) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                    HintText(StateMachineStrings.MEALY_TRANSITION_OUTPUT_HINT)
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(input.trim(), output.trim())
                    onDismiss()
                },
                enabled = parseInputSymbols(input).isNotEmpty(),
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
fun TransitionTableDialog(
    diagram: StateMachineDiagram,
    kind: StateMachineKind,
    onDismiss: () -> Unit,
) {
    val table = remember(diagram) { StateMachineAnalyzer.transitionTable(diagram) }
    val issues =
        remember(diagram, kind, Localization.language) {
            StateMachineAnalyzer.issues(diagram, kind)
        }
    val names = remember(diagram) { diagram.states.associate { (id, name) -> id to name } }
    val hasStates = diagram.states.isNotEmpty()
    fun cellText(cell: List<MachineTransition>): String =
        if (cell.isEmpty()) MISSING
        else
            cell
                .map { (val targetId, val output) ->
                    val target = names[targetId].orEmpty()
                    if (kind.hasTransitionOutputs) {
                        "$target/${output.trim().ifEmpty { "?" }}"
                    } else {
                        target
                    }
                }
                .distinct()
                .joinToString(", ")
    val hasFinalStates = diagram.states.any { it.isFinal }
    fun stateLabel(state: MachineState): String {
        val initialMark = if (state.id == diagram.initialStateId) "→" else ""
        val marks = initialMark + if (state.isFinal) "*" else ""
        return if (marks.isEmpty()) state.name else "$marks ${state.name}"
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogTitle(Icons.Default.TableChart, StateMachineStrings.TRANSITION_TABLE_TITLE)
        },
        text = {
            if (!hasStates) {
                Text(StateMachineStrings.NO_STATES_FOR_TABLE)
            } else {
                val cellHint =
                    if (kind.hasTransitionOutputs) StateMachineStrings.MEALY_TABLE_HINT
                    else StateMachineStrings.MOORE_TABLE_HINT
                val markHint =
                    if (hasFinalStates) StateMachineStrings.INITIAL_AND_FINAL_MARKS_HINT
                    else StateMachineStrings.INITIAL_MARK_HINT
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    HintText("$cellHint $markHint")
                    TransitionTableContent(table, kind, ::stateLabel, ::cellText)
                    if (issues.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                "${StateMachineStrings.TO_CHECK}:",
                                style = MaterialTheme.typography.labelMedium,
                            )
                            issues.forEach { ErrorText("• $it") }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CLOSE) }
        },
        dismissButton =
            if (hasStates) {
                {
                    TextButton(
                        onClick = {
                            val header = buildList {
                                add(StateMachineStrings.STATE)
                                addAll(table.symbols)
                                if (kind.hasStateOutputs) add(LogicStrings.OUTPUT)
                            }
                            val rows =
                                table.rows.map { (state, cells) ->
                                    buildList {
                                        add(stateLabel(state))
                                        addAll(cells.map(::cellText))
                                        if (kind.hasStateOutputs) {
                                            add(state.output.trim().ifEmpty { MISSING })
                                        }
                                    }
                                }
                            val text =
                                (listOf(header) + rows).joinToString("\n") { it.joinToString("\t") }
                            copyToClipboard(text)
                        },
                    ) {
                        IconLabel(Icons.Default.ContentCopy, CommonStrings.COPY)
                    }
                }
            } else null,
    )
}

@Composable
private fun TransitionTableContent(
    table: TransitionTable,
    kind: StateMachineKind,
    stateLabel: (MachineState) -> String,
    cellText: (List<MachineTransition>) -> String,
) {
    val outputColumns = if (kind.hasStateOutputs) 1 else 0
    val tableWidth =
        stateColumnWidth + valueColumnWidth * (table.symbols.size + outputColumns) + 9.dp
    Box(modifier = Modifier.horizontalScroll(rememberScrollState())) {
        Column(modifier = Modifier.width(tableWidth)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TableCell(StateMachineStrings.STATE, stateColumnWidth, isHeader = true)
                TableSeparator()
                table.symbols.forEach { TableCell(it, valueColumnWidth, isHeader = true) }
                if (kind.hasStateOutputs) {
                    TableCell(
                        LogicStrings.OUTPUT,
                        valueColumnWidth,
                        isHeader = true,
                        isOutput = true,
                    )
                }
            }
            HorizontalDivider()
            LazyColumn(modifier = Modifier.heightIn(max = 320.dp)) {
                itemsIndexed(table.rows) { index, (state, cells) ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.background(stripeColor(index)),
                    ) {
                        TableCell(stateLabel(state), stateColumnWidth, isHeader = true)
                        TableSeparator()
                        cells.forEach {
                            TableCell(
                                cellText(it),
                                valueColumnWidth,
                                isError = StateMachineAnalyzer.isConflict(it, kind),
                                isOutput = kind.hasTransitionOutputs && it.isNotEmpty(),
                            )
                        }
                        if (kind.hasStateOutputs) {
                            TableCell(
                                state.output.trim().ifEmpty { MISSING },
                                valueColumnWidth,
                                isOutput = true,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StateMachineSimulationDialog(
    diagram: StateMachineDiagram,
    kind: StateMachineKind,
    sequence: String,
    onSequenceChange: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val inputs =
        remember(diagram, sequence) { StateMachineAnalyzer.parseInputSequence(diagram, sequence) }
    val run =
        remember(diagram, kind, inputs, Localization.language) {
            StateMachineAnalyzer.run(diagram, kind, inputs)
        }
    val alphabet = remember(diagram) { StateMachineAnalyzer.inputAlphabet(diagram) }
    val example = sequenceExample(alphabet)
    val rows = remember(run) { simulationRows(run, kind) }
    val headers =
        if (kind.hasStateOutputs) {
            listOf(
                "t",
                StateMachineStrings.STATE,
                LogicStrings.OUTPUT,
                LogicStrings.INPUT,
                StateMachineStrings.NEXT_STATE,
            )
        } else {
            listOf(
                "t",
                StateMachineStrings.STATE,
                LogicStrings.INPUT,
                LogicStrings.OUTPUT,
                StateMachineStrings.NEXT_STATE,
            )
        }
    val outputIndex = headers.indexOf(LogicStrings.OUTPUT)
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogTitle(Icons.Default.PlayArrow, StateMachineStrings.SIMULATE_SEQUENCE_TITLE)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    AppTextField(
                        value = sequence,
                        onValueChange = onSequenceChange,
                        label = { Text(StateMachineStrings.INPUT_SEQUENCE) },
                        placeholder = { Text(CommonStrings.example(example)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                    HintText(
                        if (alphabet.isNotEmpty() && alphabet.all { it.length == 1 }) {
                            StateMachineStrings.typeSymbolsHint(example)
                        } else {
                            StateMachineStrings.SEPARATE_SYMBOLS_HINT
                        },
                    )
                }
                if (run.initialState != null && rows.isNotEmpty()) {
                    Box(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        Column(
                            modifier =
                                Modifier.width(
                                    stepColumnWidth + valueColumnWidth * 2 + stateColumnWidth * 2,
                                ),
                        ) {
                            SimulationRow(headers, outputIndex, isHeader = true)
                            HorizontalDivider()
                            LazyColumn(modifier = Modifier.heightIn(max = 260.dp)) {
                                itemsIndexed(rows) { index, row ->
                                    Box(modifier = Modifier.background(stripeColor(index))) {
                                        SimulationRow(row, outputIndex)
                                    }
                                }
                            }
                        }
                    }
                    if (inputs.isNotEmpty()) {
                        val outputs = run.outputs.joinToString(" ") { it.ifEmpty { "?" } }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                "${StateMachineStrings.OUTPUT_SEQUENCE}: $outputs",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                            )
                            val reached = run.reachedState?.name.orEmpty()
                            Text(
                                "${StateMachineStrings.REACHED_STATE}: $reached",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            run.isAccepted?.let { isAccepted ->
                                Text(
                                    when {
                                        isAccepted -> StateMachineStrings.sequenceAccepted(reached)
                                        run.error != null -> StateMachineStrings.SEQUENCE_STOPPED
                                        else -> StateMachineStrings.sequenceRejected(reached)
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color =
                                        if (isAccepted) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.error,
                                )
                            }
                        }
                    }
                }
                run.error?.let { ErrorText(it) }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Close, CommonStrings.CLOSE) }
        },
        dismissButton =
            if (rows.isNotEmpty() && inputs.isNotEmpty()) {
                {
                    TextButton(
                        onClick = {
                            val text = buildString {
                                append(
                                    (listOf(headers) + rows).joinToString("\n") {
                                        it.joinToString("\t")
                                    },
                                )
                                append("\n\n${StateMachineStrings.OUTPUT_SEQUENCE}\t")
                                append(run.outputs.joinToString(" "))
                                run.isAccepted?.let {
                                    append("\n${StateMachineStrings.OUTCOME}\t")
                                    append(
                                        if (it) StateMachineStrings.ACCEPTED
                                        else StateMachineStrings.REJECTED,
                                    )
                                }
                            }
                            copyToClipboard(text)
                        },
                    ) {
                        IconLabel(Icons.Default.ContentCopy, CommonStrings.COPY)
                    }
                }
            } else null,
    )
}

private fun simulationRows(run: StateMachineRun, kind: StateMachineKind): List<List<String>> {
    val initial = run.initialState ?: return emptyList()
    val rows =
        run.steps.mapIndexed { index, step ->
            if (kind.hasStateOutputs) {
                listOf("$index", step.state.name, step.output, step.input, step.nextState.name)
            } else {
                listOf("$index", step.state.name, step.input, step.output, step.nextState.name)
            }
        }
    if (!kind.hasStateOutputs) return rows.map { row -> row.map { it.ifEmpty { "?" } } }
    (val name, val output) = run.reachedState ?: initial
    val last = listOf("${run.steps.size}", name, output.trim(), MISSING, MISSING)
    return (rows + listOf(last)).map { row -> row.map { it.ifEmpty { "?" } } }
}

private fun sequenceExample(alphabet: List<String>): String =
    when {
        alphabet.isEmpty() || listOf("0", "1").containsAll(alphabet) -> "0110"
        alphabet.all { it.length == 1 } -> alphabet.take(4).joinToString("")
        else -> alphabet.take(3).joinToString(" ")
    }

@Composable
private fun SimulationRow(cells: List<String>, outputIndex: Int, isHeader: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        cells.forEachIndexed { index, text ->
            val width =
                when (index) {
                    0 -> stepColumnWidth
                    1,
                    4 -> stateColumnWidth
                    else -> valueColumnWidth
                }
            TableCell(text, width, isHeader = isHeader, isOutput = index == outputIndex)
        }
    }
}

@Composable
private fun stripeColor(index: Int): Color =
    if (index % 2 == 1) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    else Color.Transparent

@Composable
private fun TableSeparator() {
    Box(
        modifier =
            Modifier.padding(horizontal = 4.dp)
                .width(1.dp)
                .heightIn(min = 28.dp)
                .background(MaterialTheme.colorScheme.outline),
    )
}

@Composable
private fun TableCell(
    text: String,
    width: Dp,
    isHeader: Boolean = false,
    isOutput: Boolean = false,
    isError: Boolean = false,
) {
    Text(
        text = text,
        modifier = Modifier.width(width).padding(horizontal = 4.dp, vertical = 4.dp),
        textAlign = TextAlign.Center,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        fontWeight = if (isHeader || isOutput || isError) FontWeight.Bold else FontWeight.Normal,
        color =
            when {
                isError -> MaterialTheme.colorScheme.error
                isOutput -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.onSurface
            },
        style = MaterialTheme.typography.bodyMedium,
    )
}

@Composable
private fun SwitchRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun HintText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.widthIn(max = 520.dp),
    )
}

@Composable
private fun ErrorText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.widthIn(max = 520.dp),
    )
}
