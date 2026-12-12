package com.jder.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.jder.strings.CommonStrings
import com.jder.strings.Language
import com.jder.strings.Localization
import com.jder.strings.MenuStrings
import com.jder.ui.icons.CenterFocusWeak
import com.jder.ui.icons.CheckBox
import com.jder.ui.icons.CheckBoxOutlineBlank
import com.jder.ui.icons.Description
import com.jder.ui.icons.FolderOpen
import com.jder.ui.icons.Image
import com.jder.ui.icons.Language
import com.jder.ui.icons.NoteAdd
import com.jder.ui.icons.Save
import com.jder.ui.icons.SaveAs
import com.jder.ui.icons.Visibility
import com.jder.ui.icons.ZoomIn
import com.jder.ui.icons.ZoomOut
import com.jder.ui.theme.ThemeState
import com.jder.ui.utils.hasNewDiagramShortcut
import com.jder.ui.utils.shortcutLabel
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable expect fun WithTooltip(text: String, content: @Composable () -> Unit)

@Composable
fun ToolbarToggleButton(icon: ImageVector, label: String, checked: Boolean, onClick: () -> Unit) {
    WithTooltip(label) {
        IconToggleButton(
            checked = checked,
            onCheckedChange = { onClick() },
            colors =
                IconButtonDefaults.iconToggleButtonColors(
                    checkedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                    checkedContentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                ),
        ) {
            Icon(icon, label)
        }
    }
}

@Composable
fun ToolbarIconButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    tint: Color = LocalContentColor.current,
) {
    WithTooltip(label) {
        IconButton(onClick = onClick, enabled = enabled) {
            Icon(
                icon,
                label,
                tint =
                    if (enabled) tint else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
            )
        }
    }
}

@Composable
fun ToolbarTool(tool: DiagramTool) {
    when (tool) {
        is DiagramTool.Mode ->
            ToolbarToggleButton(tool.icon, tool.label, tool.isSelected, tool.onSelect)
        is DiagramTool.Toggle ->
            ToolbarToggleButton(tool.icon, tool.label, tool.isChecked, tool.onToggle)
        is DiagramTool.Action -> ToolbarIconButton(tool.icon, tool.label, tool.onClick)
        is DiagramTool.Group -> tool.tools.forEach { ToolbarTool(it) }
        DiagramTool.Divider -> ToolbarVerticalDivider()
    }
}

@Composable
private fun ToolbarMenuItem(
    text: String,
    icon: ImageVector,
    shortcut: String? = null,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    DropdownMenuItem(
        text = { Text(text) },
        onClick = onClick,
        leadingIcon = { Icon(icon, null) },
        trailingIcon =
            shortcut?.let {
                {
                    Text(
                        it,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
        enabled = enabled,
    )
}

@Composable
private fun ToolbarMenuToggleItem(toggle: AppMenuEntry.Toggle, onClick: () -> Unit) {
    ToolbarMenuItem(
        toggle.label,
        if (toggle.isChecked) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
        enabled = toggle.isEnabled,
        onClick = onClick,
    )
}

@Composable
fun ToolbarFileMenu(
    onNewDiagram: () -> Unit,
    onOpenDiagram: () -> Unit,
    onSaveDiagram: () -> Unit,
    onSaveAsDiagram: () -> Unit,
    autoSave: AppMenuEntry.Toggle?,
    onExportPNG: () -> Unit,
    autoExport: AppMenuEntry.Toggle?,
    hasSelection: Boolean,
    onDeleteSelected: () -> Unit,
) {
    val coroutineScope = rememberCoroutineScope()
    var showFileMenu by remember { mutableStateOf(false) }
    fun runAction(action: () -> Unit) {
        coroutineScope.launch {
            delay(150.milliseconds)
            showFileMenu = false
            action()
        }
    }
    Box {
        TextButton(onClick = { showFileMenu = true }) {
            IconLabel(Icons.Default.Description, MenuStrings.FILE)
        }
        DropdownMenu(expanded = showFileMenu, onDismissRequest = { showFileMenu = false }) {
            ToolbarMenuItem(
                MenuStrings.NEW_DIAGRAM,
                Icons.Default.NoteAdd,
                shortcutLabel("N").takeIf { hasNewDiagramShortcut },
            ) {
                runAction(onNewDiagram)
            }
            ToolbarMenuItem(
                MenuStrings.OPEN_DIAGRAM_ELLIPSIS,
                Icons.Default.FolderOpen,
                shortcutLabel("O"),
            ) {
                runAction(onOpenDiagram)
            }
            HorizontalDivider()
            ToolbarMenuItem(CommonStrings.SAVE, Icons.Default.Save, shortcutLabel("S")) {
                runAction(onSaveDiagram)
            }
            ToolbarMenuItem(
                MenuStrings.SAVE_AS_ELLIPSIS,
                Icons.Default.SaveAs,
                shortcutLabel("S", hasShift = true),
            ) {
                runAction(onSaveAsDiagram)
            }
            autoSave?.let { ToolbarMenuToggleItem(it) { runAction(it.onToggle) } }
            ToolbarMenuItem(
                MenuStrings.EXPORT_PNG_ELLIPSIS,
                Icons.Default.Image,
                shortcutLabel("E"),
            ) {
                runAction(onExportPNG)
            }
            autoExport?.let { ToolbarMenuToggleItem(it) { runAction(it.onToggle) } }
            HorizontalDivider()
            ToolbarMenuItem(
                MenuStrings.DELETE_SELECTED,
                Icons.Default.Delete,
                enabled = hasSelection,
            ) {
                runAction(onDeleteSelected)
            }
        }
    }
}

@Composable
fun ToolbarExportMenu(onExportPNG: () -> Unit, autoExport: AppMenuEntry.Toggle?) {
    val coroutineScope = rememberCoroutineScope()
    var showExportMenu by remember { mutableStateOf(false) }
    fun runAction(action: () -> Unit) {
        coroutineScope.launch {
            delay(150.milliseconds)
            showExportMenu = false
            action()
        }
    }
    Box {
        TextButton(onClick = { showExportMenu = true }) {
            IconLabel(Icons.Default.Image, MenuStrings.EXPORT)
        }
        DropdownMenu(expanded = showExportMenu, onDismissRequest = { showExportMenu = false }) {
            ToolbarMenuItem(
                MenuStrings.EXPORT_PNG_ELLIPSIS,
                Icons.Default.Image,
                shortcutLabel("E"),
            ) {
                runAction(onExportPNG)
            }
            autoExport?.let { ToolbarMenuToggleItem(it) { runAction(it.onToggle) } }
        }
    }
}

@Composable
fun ToolbarViewMenuBox(onZoomIn: () -> Unit, onZoomOut: () -> Unit, onResetZoom: () -> Unit) {
    val coroutineScope = rememberCoroutineScope()
    var showViewMenu by remember { mutableStateOf(false) }
    fun runAction(action: () -> Unit) {
        coroutineScope.launch {
            delay(150.milliseconds)
            showViewMenu = false
            action()
        }
    }
    Box {
        TextButton(onClick = { showViewMenu = true }) {
            IconLabel(Icons.Default.Visibility, MenuStrings.VIEW)
        }
        DropdownMenu(expanded = showViewMenu, onDismissRequest = { showViewMenu = false }) {
            ToolbarMenuItem(MenuStrings.ZOOM_IN, Icons.Default.ZoomIn, shortcutLabel("+")) {
                runAction(onZoomIn)
            }
            ToolbarMenuItem(MenuStrings.ZOOM_OUT, Icons.Default.ZoomOut, shortcutLabel("-")) {
                runAction(onZoomOut)
            }
            ToolbarMenuItem(
                MenuStrings.RESET_ZOOM,
                Icons.Default.CenterFocusWeak,
                shortcutLabel("0"),
            ) {
                runAction(onResetZoom)
            }
        }
    }
}

@Composable
fun ToolbarPaletteTheme(themeState: ThemeState, showsLanguageName: Boolean = true) {
    LanguageSelector(
        showsName = showsLanguageName,
        modifier = Modifier.padding(horizontal = 4.dp),
    )
    PaletteSelector(
        selectedPalette = themeState.selectedPalette,
        onPaletteSelected = themeState::selectPalette,
        modifier = Modifier.padding(horizontal = 4.dp),
    )
    ThemeToggleButton(
        isDarkTheme = themeState.isDarkTheme,
        onToggle = themeState::toggleTheme,
        modifier = Modifier.padding(horizontal = 4.dp),
    )
}

@Composable
fun ToolbarZoomControls(
    zoomPercentage: String,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    onResetZoom: () -> Unit,
) {
    Text(
        text = zoomPercentage,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(horizontal = 8.dp),
    )
    ToolbarIconButton(
        Icons.Default.ZoomOut,
        "${MenuStrings.ZOOM_OUT} (${shortcutLabel("-")})",
        onZoomOut,
    )
    ToolbarIconButton(
        Icons.Default.CenterFocusWeak,
        "${MenuStrings.RESET_ZOOM} (${shortcutLabel("0")})",
        onResetZoom,
    )
    ToolbarIconButton(
        Icons.Default.ZoomIn,
        "${MenuStrings.ZOOM_IN} (${shortcutLabel("+")})",
        onZoomIn,
    )
}

@Composable
fun ToolbarVerticalDivider() {
    Box(
        modifier =
            Modifier.height(32.dp).width(1.dp).background(MaterialTheme.colorScheme.outlineVariant),
    )
}

@Composable
private fun LanguageSelector(showsName: Boolean, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier = modifier) {
        WithTooltip(MenuStrings.LANGUAGE) {
            if (showsName) {
                TextButton(
                    onClick = { expanded = true },
                    colors =
                        ButtonDefaults.textButtonColors(contentColor = LocalContentColor.current),
                ) {
                    Icon(Icons.Default.Language, MenuStrings.LANGUAGE, Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(Localization.language.displayName)
                }
            } else {
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Default.Language, MenuStrings.LANGUAGE)
                }
            }
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            Language.entries.forEach {
                DropdownMenuItem(
                    text = { Text(it.displayName) },
                    onClick = {
                        expanded = false
                        Localization.selectLanguage(it)
                    },
                    leadingIcon = {
                        if (it == Localization.language) {
                            Icon(Icons.Default.Check, contentDescription = null)
                        } else {
                            Spacer(modifier = Modifier.size(24.dp))
                        }
                    },
                )
            }
        }
    }
}
