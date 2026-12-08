package com.jder.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.window.FrameWindowScope
import com.jder.domain.model.DiagramType
import com.jder.strings.DiagramTypeStrings
import com.jder.strings.Localization
import com.jder.ui.utils.bringToFront
import java.awt.MenuItem
import java.awt.PopupMenu
import java.awt.Taskbar

@Composable
fun FrameWindowScope.DockMenu(onNewDiagram: (DiagramType) -> Unit) {
    val currentOnNewDiagram by rememberUpdatedState(onNewDiagram)
    DisposableEffect(Localization.language) {
        val isSupported =
            Taskbar.isTaskbarSupported() && Taskbar.getTaskbar().isSupported(Taskbar.Feature.MENU)
        if (isSupported) {
            Taskbar.getTaskbar().menu =
                PopupMenu().apply {
                    DiagramType.entries.forEach { type ->
                        add(
                            MenuItem(type.newDiagramLabel).apply {
                                addActionListener {
                                    window.bringToFront()
                                    currentOnNewDiagram(type)
                                }
                            },
                        )
                    }
                }
        }
        onDispose { if (isSupported) Taskbar.getTaskbar().menu = null }
    }
}

private val DiagramType.newDiagramLabel: String
    get() =
        when (this) {
            DiagramType.ER -> DiagramTypeStrings.NEW_ER_DIAGRAM
            DiagramType.RELATIONAL -> DiagramTypeStrings.NEW_RELATIONAL_SCHEMA
            DiagramType.CLASS -> DiagramTypeStrings.NEW_CLASS_DIAGRAM
            DiagramType.USE_CASE -> DiagramTypeStrings.NEW_USE_CASE_DIAGRAM
            DiagramType.SEQUENCE -> DiagramTypeStrings.NEW_SEQUENCE_DIAGRAM
            DiagramType.LOGIC -> DiagramTypeStrings.NEW_LOGIC_DIAGRAM
            DiagramType.MEALY -> DiagramTypeStrings.NEW_MEALY_MACHINE
            DiagramType.MOORE -> DiagramTypeStrings.NEW_MOORE_MACHINE
        }
