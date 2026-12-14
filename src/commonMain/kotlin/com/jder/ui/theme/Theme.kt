package com.jder.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle

@Composable
fun JDERTheme(
    darkTheme: Boolean,
    colorPalette: ColorPalette = ColorPalettes.default,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) colorPalette.darkScheme else colorPalette.lightScheme
    val typography = remember { Typography().withAppFont() }
    MaterialTheme(colorScheme = colorScheme, typography = typography, content = content)
}

private fun Typography.withAppFont() =
    Typography(
        displayLarge = displayLarge.withAppFont(),
        displayMedium = displayMedium.withAppFont(),
        displaySmall = displaySmall.withAppFont(),
        headlineLarge = headlineLarge.withAppFont(),
        headlineMedium = headlineMedium.withAppFont(),
        headlineSmall = headlineSmall.withAppFont(),
        titleLarge = titleLarge.withAppFont(),
        titleMedium = titleMedium.withAppFont(),
        titleSmall = titleSmall.withAppFont(),
        bodyLarge = bodyLarge.withAppFont(),
        bodyMedium = bodyMedium.withAppFont(),
        bodySmall = bodySmall.withAppFont(),
        labelLarge = labelLarge.withAppFont(),
        labelMedium = labelMedium.withAppFont(),
        labelSmall = labelSmall.withAppFont(),
    )

private fun TextStyle.withAppFont() =
    copy(fontFamily = AppFont.family, platformStyle = AppFont.platformStyle)
