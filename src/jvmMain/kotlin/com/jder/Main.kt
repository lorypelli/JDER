package com.jder

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.jder.data.UpdateChecker
import com.jder.domain.model.DiagramType
import com.jder.strings.CommandLineStrings
import com.jder.strings.CommonStrings
import com.jder.strings.FileStrings
import com.jder.ui.components.AppMenuBar
import com.jder.ui.components.DesktopWindow
import com.jder.ui.components.DiagramMenuHost
import com.jder.ui.components.DialogTitle
import com.jder.ui.components.DockMenu
import com.jder.ui.components.IconLabel
import com.jder.ui.components.ThemedCursors
import com.jder.ui.components.Toasts
import com.jder.ui.components.lastUsedDirectory
import com.jder.ui.dialogs.UpdateAvailableDialog
import com.jder.ui.screens.AppShell
import com.jder.ui.screens.DiagramWorkspace
import com.jder.ui.theme.AppFont
import com.jder.ui.theme.ThemeState
import com.jder.ui.utils.bringToFront
import com.jder.ui.utils.isMacOS
import com.jder.ui.utils.resourcePainter
import com.jder.ui.utils.setDockIcon
import java.awt.Color
import java.awt.Dimension
import kotlinx.coroutines.runBlocking

fun main(args: Array<String>) {
    val options = parseCommandLine(args)
    if (options.showHelp) {
        println(CommandLineStrings.COMMAND_LINE_USAGE)
        return
    }
    runBlocking { AppFont.load() }
    options.warnings.forEach(Toasts::warning)
    val workspace = DiagramWorkspace()
    fun openStartupDiagramAs(type: DiagramType, startupOptions: CommandLineOptions) =
        when (type) {
            DiagramType.ER ->
                openStartupDiagram(workspace.erState, workspace.erRepository, startupOptions)
            DiagramType.RELATIONAL ->
                openStartupDiagram(
                    workspace.relationalState,
                    workspace.relationalRepository,
                    startupOptions,
                )
            DiagramType.CLASS ->
                openStartupDiagram(workspace.classState, workspace.classRepository, startupOptions)
            DiagramType.USE_CASE ->
                openStartupDiagram(
                    workspace.useCaseState,
                    workspace.useCaseRepository,
                    startupOptions,
                )
            DiagramType.SEQUENCE ->
                openStartupDiagram(
                    workspace.sequenceState,
                    workspace.sequenceRepository,
                    startupOptions,
                )
            DiagramType.LOGIC ->
                openStartupDiagram(workspace.logicState, workspace.logicRepository, startupOptions)
            DiagramType.MEALY ->
                openStartupDiagram(workspace.mealyState, workspace.mealyRepository, startupOptions)
            DiagramType.MOORE ->
                openStartupDiagram(workspace.mooreState, workspace.mooreRepository, startupOptions)
        }
    val startup = prepareStartupDiagram(options, ::openStartupDiagramAs)
    (options.jsonFile ?: options.pngFile)?.parentFile?.let { lastUsedDirectory = it }
    System.setProperty("apple.awt.application.name", "JDER")
    setDockIcon("jder_icon.png")
    application {
        val windowState = rememberWindowState(placement = WindowPlacement.Maximized)
        val desktopWindow = remember(windowState) { DesktopWindow(windowState) }
        val themeState = remember { ThemeState() }
        val menuHost = remember { DiagramMenuHost() }
        var currentType by remember { mutableStateOf(startup.type) }
        var pendingNewDiagram by remember { mutableStateOf<DiagramType?>(null) }
        var showExitDialog by remember { mutableStateOf(false) }
        var shouldExit by remember { mutableStateOf(false) }
        var updateUrl by remember { mutableStateOf<String?>(null) }
        LaunchedEffect(Unit) {
            updateUrl = UpdateChecker.findUpdate().getOrNull()
        }
        fun selectType(type: DiagramType) {
            if (currentType == null) startup.pendingOptions?.let { openStartupDiagramAs(type, it) }
            currentType = type
        }
        fun requestExit() {
            if (!menuHost.flushAutoSave() || workspace.hasUnsavedChanges) {
                showExitDialog = true
            } else {
                exitApplication()
            }
        }
        if (shouldExit) {
            exitApplication()
        }
        Window(
            onCloseRequest = { requestExit() },
            title = "JDER - Java Diagrammi E/R",
            state = windowState,
            icon = remember { resourcePainter("jder_icon.png") },
        ) {
            window.minimumSize = Dimension(800, 600)
            val scheme =
                with(themeState.selectedPalette) {
                    if (themeState.isDarkTheme) darkScheme else lightScheme
                }
            window.background = Color(scheme.background.toArgb())
            window.contentPane.background = window.background
            val isModified = workspace.hasUnsavedChanges
            LaunchedEffect(isModified) {
                window.rootPane.putClientProperty("Window.documentModified", isModified)
            }
            LaunchedEffect(showExitDialog) { if (showExitDialog) window.bringToFront() }
            LaunchedEffect(pendingNewDiagram, menuHost.commands) {
                val type = pendingNewDiagram
                val commands = menuHost.commands
                if (type != null && commands != null && commands.state == workspace.state(type)) {
                    pendingNewDiagram = null
                    commands.onNewDiagram()
                }
            }
            if (isMacOS) {
                DockMenu(
                    onNewDiagram = {
                        if (currentType != null) pendingNewDiagram = it
                        selectType(it)
                    },
                )
            }
            AppShell(
                workspace = workspace,
                themeState = themeState,
                menuHost = menuHost,
                window = desktopWindow,
                currentType = currentType,
                onTypeChange = { selectType(it) },
                onExit = { requestExit() },
                onKeyEvent = {
                    val isFullscreenShortcut =
                        !isMacOS && it.type == KeyEventType.KeyDown && it.key == Key.F11
                    if (isFullscreenShortcut) desktopWindow.toggleFullscreen()
                    isFullscreenShortcut
                },
                systemMenuBar = { menus, onAbout -> AppMenuBar(menus, onAbout) },
            ) {
                ThemedCursors()
                updateUrl?.let {
                    UpdateAvailableDialog(downloadUrl = it, onDismiss = { updateUrl = null })
                }
                if (showExitDialog) {
                    AlertDialog(
                        onDismissRequest = { showExitDialog = false },
                        title = {
                            DialogTitle(Icons.Default.Warning, FileStrings.CONFIRM_EXIT_TITLE)
                        },
                        text = { Text(FileStrings.CONFIRM_EXIT_MESSAGE) },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    showExitDialog = false
                                    shouldExit = true
                                },
                            ) {
                                IconLabel(Icons.Default.Check, CommonStrings.YES)
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showExitDialog = false }) {
                                IconLabel(Icons.Default.Close, CommonStrings.NO)
                            }
                        },
                    )
                }
            }
        }
    }
}
