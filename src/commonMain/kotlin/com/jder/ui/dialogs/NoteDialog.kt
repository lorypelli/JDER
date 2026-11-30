package com.jder.ui.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jder.strings.CommonStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.IconLabel

@Composable
fun NotePropertiesDialog(
    noteId: String,
    noteText: String,
    onDismiss: () -> Unit,
    onConfirm: (text: String) -> Unit,
) {
    var text by remember(noteId) { mutableStateOf(noteText) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(CustomIcons.StickyNote, CommonStrings.NOTE_PROPERTIES) },
        text = {
            Column {
                AppTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text(CommonStrings.NOTE_TEXT) },
                    modifier = Modifier.fillMaxWidth().height(200.dp),
                    maxLines = 10,
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(text)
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
