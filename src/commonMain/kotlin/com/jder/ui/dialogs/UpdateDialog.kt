package com.jder.ui.dialogs

import androidx.compose.material.icons.Icons
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalUriHandler
import com.jder.strings.AppStrings
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.IconLabel
import com.jder.ui.icons.Download
import com.jder.ui.icons.Schedule
import com.jder.ui.icons.SystemUpdate
import com.jder.ui.utils.openSafely

@Composable
fun UpdateAvailableDialog(downloadUrl: String, onDismiss: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { DialogTitle(Icons.Default.SystemUpdate, AppStrings.UPDATE_AVAILABLE) },
        text = { Text(AppStrings.UPDATE_AVAILABLE_MESSAGE) },
        confirmButton = {
            TextButton(
                onClick = {
                    uriHandler.openSafely(downloadUrl)
                    onDismiss()
                },
            ) {
                IconLabel(Icons.Default.Download, AppStrings.DOWNLOAD)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { IconLabel(Icons.Default.Schedule, AppStrings.LATER) }
        },
    )
}
