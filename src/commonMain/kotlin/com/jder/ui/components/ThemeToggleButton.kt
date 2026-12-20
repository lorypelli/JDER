package com.jder.ui.components

import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import com.jder.strings.MenuStrings
import com.jder.ui.utils.sharedData

private val sun: ImageVector by lazy {
    materialIcon("Theme.Sun") {
        addPath(
                PathParser().parsePathString(sharedData.themeIcons.sun).toNodes(),
                fill = SolidColor(Color.Black),
            )
            .addPath(
                PathParser().parsePathString(sharedData.themeIcons.rays).toNodes(),
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
            )
    }
}

private val moon: ImageVector by lazy {
    materialIcon("Theme.Moon") {
        addPath(
            PathParser().parsePathString(sharedData.themeIcons.moon).toNodes(),
            fill = SolidColor(Color.Black),
        )
    }
}

@Composable
fun ThemeToggleButton(isDarkTheme: Boolean, onToggle: () -> Unit, modifier: Modifier = Modifier) {
    IconButton(onClick = onToggle, modifier = modifier) {
        Icon(if (isDarkTheme) moon else sun, MenuStrings.DARK_THEME)
    }
}
