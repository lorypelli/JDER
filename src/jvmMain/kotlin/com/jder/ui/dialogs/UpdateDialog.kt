package com.jder.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jder.data.Update
import com.jder.data.UpdateChecker
import com.jder.strings.AppStrings
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.IconLabel
import com.jder.ui.components.Toasts
import com.jder.ui.icons.Download
import com.jder.ui.icons.Schedule
import com.jder.ui.icons.SystemUpdate
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay

@Composable
fun UpdateAvailableDialog(update: Update, onDownloaded: () -> Unit, onDismiss: () -> Unit) {
    var isDownloading by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    if (isDownloading) {
        LaunchedEffect(Unit) {
            try {
                UpdateChecker.download(update)
                onDownloaded()
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                Toasts.error(AppStrings.UPDATE_FAILED, e)
                onDismiss()
            }
        }
        LaunchedEffect(Unit) {
            while (true) {
                progress = update.download.length().toFloat() / update.size
                delay(200.milliseconds)
            }
        }
    }
    AlertDialog(
        onDismissRequest = { if (!isDownloading) onDismiss() },
        title = { DialogTitle(Icons.Default.SystemUpdate, AppStrings.UPDATE_AVAILABLE) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(AppStrings.UPDATE_AVAILABLE_MESSAGE)
                if (isDownloading) {
                    LinearProgressIndicator(
                        { progress },
                        Modifier.fillMaxWidth(),
                        drawStopIndicator = {},
                    )
                }
            }
        },
        confirmButton = {
            if (!isDownloading) {
                TextButton(onClick = { isDownloading = true }) {
                    IconLabel(Icons.Default.Download, AppStrings.UPDATE)
                }
            }
        },
        dismissButton = {
            if (!isDownloading) {
                TextButton(onClick = onDismiss) {
                    IconLabel(Icons.Default.Schedule, AppStrings.LATER)
                }
            }
        },
    )
}
