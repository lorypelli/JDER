package com.jder.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.jder.ui.utils.sharedData

@Composable
fun JDERTheme(
    darkTheme: Boolean,
    colorPalette: ColorPalette = ColorPalettes.default,
    content: @Composable () -> Unit,
) {
    val colorScheme =
        (if (darkTheme) colorPalette.darkScheme else colorPalette.lightScheme).animated()
    val typography = remember { Typography().withAppFont() }
    MaterialTheme(colorScheme = colorScheme, typography = typography, content = content)
}

@Composable
private fun ColorScheme.animated(): ColorScheme {
    val spec = tween<Color>(sharedData.themeTransitionMs)
    @Composable fun Color.fade() = animateColorAsState(this, spec).value
    return copy(
        primary = primary.fade(),
        onPrimary = onPrimary.fade(),
        primaryContainer = primaryContainer.fade(),
        onPrimaryContainer = onPrimaryContainer.fade(),
        inversePrimary = inversePrimary.fade(),
        secondary = secondary.fade(),
        onSecondary = onSecondary.fade(),
        secondaryContainer = secondaryContainer.fade(),
        onSecondaryContainer = onSecondaryContainer.fade(),
        tertiary = tertiary.fade(),
        onTertiary = onTertiary.fade(),
        tertiaryContainer = tertiaryContainer.fade(),
        onTertiaryContainer = onTertiaryContainer.fade(),
        background = background.fade(),
        onBackground = onBackground.fade(),
        surface = surface.fade(),
        onSurface = onSurface.fade(),
        surfaceVariant = surfaceVariant.fade(),
        onSurfaceVariant = onSurfaceVariant.fade(),
        surfaceTint = surfaceTint.fade(),
        inverseSurface = inverseSurface.fade(),
        inverseOnSurface = inverseOnSurface.fade(),
        error = error.fade(),
        onError = onError.fade(),
        errorContainer = errorContainer.fade(),
        onErrorContainer = onErrorContainer.fade(),
        outline = outline.fade(),
        outlineVariant = outlineVariant.fade(),
        scrim = scrim.fade(),
        surfaceBright = surfaceBright.fade(),
        surfaceDim = surfaceDim.fade(),
        surfaceContainer = surfaceContainer.fade(),
        surfaceContainerHigh = surfaceContainerHigh.fade(),
        surfaceContainerHighest = surfaceContainerHighest.fade(),
        surfaceContainerLow = surfaceContainerLow.fade(),
        surfaceContainerLowest = surfaceContainerLowest.fade(),
    )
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
