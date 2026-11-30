package com.jder.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.ui.graphics.vector.ImageVector
import com.jder.domain.model.DiagramType
import com.jder.domain.model.LogicComponentType
import com.jder.ui.icons.AccountTree
import com.jder.ui.icons.Lightbulb
import com.jder.ui.icons.ToggleOn

val DiagramType.icon: ImageVector
    get() =
        when (this) {
            DiagramType.ER -> CustomIcons.Diamond
            DiagramType.RELATIONAL -> CustomIcons.Table
            DiagramType.CLASS -> Icons.Default.AccountTree
            DiagramType.USE_CASE -> CustomIcons.Ellipse
            DiagramType.SEQUENCE -> CustomIcons.Lifeline
            DiagramType.LOGIC -> CustomIcons.AndGate
            DiagramType.MEALY -> CustomIcons.Transition
            DiagramType.MOORE -> CustomIcons.MachineState
        }

val LogicComponentType.icon: ImageVector
    get() =
        when (this) {
            LogicComponentType.INPUT -> Icons.Default.ToggleOn
            LogicComponentType.OUTPUT -> Icons.Default.Lightbulb
            else -> CustomIcons.gate(this)
        }
