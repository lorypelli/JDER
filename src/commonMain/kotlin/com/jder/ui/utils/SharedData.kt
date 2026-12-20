package com.jder.ui.utils

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
class SharedData(
    val defaultPalette: Int,
    val themeTransitionMs: Int,
    val themeIcons: SharedThemeIcons,
    val palettes: List<SharedPalette>,
    val cursorMetrics: SharedCursorMetrics,
    val cursors: Map<String, SharedCursor>,
)

@Serializable class SharedThemeIcons(val sun: String, val rays: String, val moon: String)

@Serializable
class SharedPalette(
    val id: Int,
    val italian: String,
    val english: String,
    val light: SharedColors,
    val dark: SharedColors,
)

@Serializable
class SharedColors(
    val primary: List<String>,
    val secondary: List<String>,
    val tertiary: List<String>,
)

@Serializable class SharedCursorMetrics(val size: Int, val padding: Float, val stroke: Float)

@Serializable class SharedCursor(val path: String, val x: Int, val y: Int)

val sharedData: SharedData by lazy { Json.decodeFromString(readSharedJson()) }
