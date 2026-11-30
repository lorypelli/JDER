package com.jder.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.isMetaPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalUriHandler
import com.jder.domain.model.DiagramType
import com.jder.ui.components.AppMenu
import com.jder.ui.components.AppWindow
import com.jder.ui.components.DiagramMenuHost
import com.jder.ui.components.LocalDiagramMenuHost
import com.jder.ui.components.ToastHost
import com.jder.ui.components.WindowMenuBar
import com.jder.ui.components.appMenus
import com.jder.ui.components.diagramTypeKeys
import com.jder.ui.dialogs.AboutDialog
import com.jder.ui.theme.JDERTheme
import com.jder.ui.theme.ThemeState
import com.jder.ui.utils.usesSystemMenuBar

@Composable
fun AppShell(
    workspace: DiagramWorkspace,
    themeState: ThemeState,
    menuHost: DiagramMenuHost,
    window: AppWindow,
    currentType: DiagramType?,
    onTypeChange: (DiagramType) -> Unit,
    onExit: (() -> Unit)? = null,
    onKeyEvent: (KeyEvent) -> Boolean = { false },
    systemMenuBar: (@Composable (List<AppMenu>, onAbout: () -> Unit) -> Unit)? = null,
    overlays: @Composable () -> Unit = {},
) {
    var showAboutDialog by remember { mutableStateOf(false) }
    val menus =
        appMenus(
            commands = menuHost.commands,
            themeState = themeState,
            window = window,
            currentType = currentType,
            onTypeChange = onTypeChange,
            onAbout = { showAboutDialog = true },
            onExit = onExit,
            uriHandler = LocalUriHandler.current,
        )
    if (usesSystemMenuBar) {
        systemMenuBar?.invoke(menus) { showAboutDialog = true }
    }
    JDERTheme(darkTheme = themeState.isDarkTheme, colorPalette = themeState.selectedPalette) {
        Column(
            modifier =
                Modifier.fillMaxSize().onPreviewKeyEvent {
                    val typeIndex = diagramTypeKeys.indexOf(it.key)
                    val isTypeShortcut =
                        it.type == KeyEventType.KeyDown &&
                            (it.isCtrlPressed || it.isMetaPressed) &&
                            typeIndex >= 0
                    if (isTypeShortcut) onTypeChange(DiagramType.entries[typeIndex])
                    isTypeShortcut || onKeyEvent(it)
                },
        ) {
            if (!usesSystemMenuBar) {
                WindowMenuBar(menus)
            }
            CompositionLocalProvider(LocalDiagramMenuHost provides menuHost) {
                AppScreen(
                    workspace = workspace,
                    themeState = themeState,
                    currentType = currentType,
                    onTypeChange = onTypeChange,
                )
            }
        }
        ToastHost(isDarkTheme = themeState.isDarkTheme)
        if (showAboutDialog) {
            AboutDialog(onDismiss = { showAboutDialog = false })
        }
        overlays()
    }
}
