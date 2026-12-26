package com.jder.ui.dialogs

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jder.domain.model.Note
import com.jder.strings.CommonStrings
import com.jder.ui.components.AppTextField
import com.jder.ui.components.CustomIcons
import com.jder.ui.components.FormDialog
import com.jder.ui.components.Toasts

@Composable
fun NotePropertiesDialog(
    note: Note,
    onDismiss: () -> Unit,
    onUpdate: (noteId: String, update: (Note) -> Note) -> Unit,
) {
    var text by remember(note.id) { mutableStateOf(note.text) }
    FormDialog(
        icon = CustomIcons.StickyNote,
        title = CommonStrings.NOTE_PROPERTIES,
        onDismiss = onDismiss,
        onConfirm = {
            onUpdate(note.id) { it.copy(text = text) }
            Toasts.success(CommonStrings.NOTE_UPDATED)
        },
    ) {
        AppTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text(CommonStrings.NOTE_TEXT) },
            modifier = Modifier.fillMaxWidth().height(200.dp),
            maxLines = 10,
        )
    }
}
