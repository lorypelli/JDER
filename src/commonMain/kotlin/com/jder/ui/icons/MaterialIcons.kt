package com.jder.ui.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.materialIcon
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser

private fun icon(name: String, vararg paths: String, autoMirror: Boolean = false): ImageVector =
    materialIcon(name, autoMirror) {
        paths.fold(this) { builder, path ->
            builder.addPath(
                PathParser().parsePathString(path).toNodes(),
                fill = SolidColor(Color.Black),
            )
        }
    }

val Icons.Filled.AccountTree: ImageVector by lazy {
    icon("Filled.AccountTree", "M22 11V3h-7v3H9V3H2v8h7V8h2v10h4v3h7v-8h-7v3h-2V8h2v3Z")
}

val Icons.AutoMirrored.Filled.ArrowRightAlt: ImageVector by lazy {
    icon(
        "AutoMirrored.Filled.ArrowRightAlt",
        "M16.01 11H4v2h12.01v3L20 12l-3.99 -4Z",
        autoMirror = true,
    )
}

val Icons.Filled.AutoFixHigh: ImageVector by lazy {
    icon(
        "Filled.AutoFixHigh",
        "M7.5 5.6L10 7L8.6 4.5L10 2L7.5 3.4L5 2l1.4 2.5L5 7ZM19.5 15.4L17 14l1.4 2.5L17 19l2.5 -1.4L22 19l-1.4 -2.5L22 14ZM22 2l-2.5 1.4L17 2l1.4 2.5L17 7l2.5 -1.4L22 7l-1.4 -2.5ZM14.37 7.29c-0.39 -0.39 -1.02 -0.39 -1.41 0L1.29 18.96c-0.39 0.39 -0.39 1.02 0 1.41l2.34 2.34c0.39 0.39 1.02 0.39 1.41 0L16.7 11.05c0.39 -0.39 0.39 -1.02 0 -1.41l-2.33 -2.35ZM13.34 12.78l-2.12 -2.12l2.44 -2.44l2.12 2.12l-2.44 2.44Z",
    )
}

val Icons.Filled.BugReport: ImageVector by lazy {
    icon(
        "Filled.BugReport",
        "M20 8h-2.81c-0.45 -0.78 -1.07 -1.45 -1.82 -1.96L17 4.41L15.59 3l-2.17 2.17C12.96 5.06 12.49 5 12 5c-0.49 0 -0.96 0.06 -1.41 0.17L8.41 3L7 4.41l1.62 1.63C7.88 6.55 7.26 7.22 6.81 8L4 8v2h2.09c-0.05 0.33 -0.09 0.66 -0.09 1v1L4 12v2h2v1c0 0.34 0.04 0.67 0.09 1L4 16v2h2.81c1.04 1.79 2.97 3 5.19 3s4.15 -1.21 5.19 -3L20 18v-2h-2.09c0.05 -0.33 0.09 -0.66 0.09 -1v-1h2v-2h-2v-1c0 -0.34 -0.04 -0.67 -0.09 -1L20 10L20 8ZM14 16h-4v-2h4v2ZM14 12h-4v-2h4v2Z",
    )
}

val Icons.Filled.CenterFocusWeak: ImageVector by lazy {
    icon(
        "Filled.CenterFocusWeak",
        "M5 15L3 15v4c0 1.1 0.9 2 2 2h4v-2L5 19v-4ZM5 5h4L9 3L5 3c-1.1 0 -2 0.9 -2 2v4h2L5 5ZM19 3h-4v2h4v4h2L21 5c0 -1.1 -0.9 -2 -2 -2ZM19 19h-4v2h4c1.1 0 2 -0.9 2 -2v-4h-2v4ZM12 8c-2.21 0 -4 1.79 -4 4s1.79 4 4 4s4 -1.79 4 -4s-1.79 -4 -4 -4ZM12 14c-1.1 0 -2 -0.9 -2 -2s0.9 -2 2 -2s2 0.9 2 2s-0.9 2 -2 2Z",
    )
}

val Icons.Filled.CheckBox: ImageVector by lazy {
    icon(
        "Filled.CheckBox",
        "M19 3L5 3c-1.11 0 -2 0.9 -2 2v14c0 1.1 0.89 2 2 2h14c1.11 0 2 -0.9 2 -2L21 5c0 -1.1 -0.89 -2 -2 -2ZM10 17l-5 -5l1.41 -1.41L10 14.17l7.59 -7.59L19 8l-9 9Z",
    )
}

val Icons.Filled.CheckBoxOutlineBlank: ImageVector by lazy {
    icon(
        "Filled.CheckBoxOutlineBlank",
        "M19 5v14H5V5h14m0 -2H5c-1.1 0 -2 0.9 -2 2v14c0 1.1 0.9 2 2 2h14c1.1 0 2 -0.9 2 -2V5c0 -1.1 -0.9 -2 -2 -2Z",
    )
}

val Icons.Filled.ChevronRight: ImageVector by lazy {
    icon("Filled.ChevronRight", "M10 6L8.59 7.41L13.17 12l-4.58 4.59L10 18l6 -6Z")
}

val Icons.Filled.Code: ImageVector by lazy {
    icon(
        "Filled.Code",
        "M9.4 16.6L4.8 12l4.6 -4.6L8 6l-6 6l6 6l1.4 -1.4ZM14.6 16.6l4.6 -4.6l-4.6 -4.6L16 6l6 6l-6 6l-1.4 -1.4Z",
    )
}

val Icons.Filled.ContentCopy: ImageVector by lazy {
    icon(
        "Filled.ContentCopy",
        "M16 1L4 1c-1.1 0 -2 0.9 -2 2v14h2L4 3h12L16 1ZM19 5L8 5c-1.1 0 -2 0.9 -2 2v14c0 1.1 0.9 2 2 2h11c1.1 0 2 -0.9 2 -2L21 7c0 -1.1 -0.9 -2 -2 -2ZM19 21L8 21L8 7h11v14Z",
    )
}

val Icons.Filled.CropSquare: ImageVector by lazy {
    icon(
        "Filled.CropSquare",
        "M18 4L6 4c-1.1 0 -2 0.9 -2 2v12c0 1.1 0.9 2 2 2h12c1.1 0 2 -0.9 2 -2L20 6c0 -1.1 -0.9 -2 -2 -2ZM18 18L6 18L6 6h12v12Z",
    )
}

val Icons.Filled.Description: ImageVector by lazy {
    icon(
        "Filled.Description",
        "M14 2L6 2c-1.1 0 -1.99 0.9 -1.99 2L4 20c0 1.1 0.89 2 1.99 2L18 22c1.1 0 2 -0.9 2 -2L20 8l-6 -6ZM16 18L8 18v-2h8v2ZM16 14L8 14v-2h8v2ZM13 9L13 3.5L18.5 9L13 9Z",
    )
}

val Icons.Filled.Download: ImageVector by lazy {
    icon("Filled.Download", "M5 20h14v-2H5V20ZM19 9h-4V3H9v6H5l7 7L19 9Z")
}

val Icons.Filled.Error: ImageVector by lazy {
    icon(
        "Filled.Error",
        "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10s10 -4.48 10 -10S17.52 2 12 2ZM13 17h-2v-2h2v2ZM13 13h-2L11 7h2v6Z",
    )
}

val Icons.Filled.ErrorOutline: ImageVector by lazy {
    icon(
        "Filled.ErrorOutline",
        "M11 15h2v2h-2ZM11 7h2v6h-2ZM11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2ZM12 20c-4.42 0 -8 -3.58 -8 -8s3.58 -8 8 -8s8 3.58 8 8s-3.58 8 -8 8Z",
    )
}

val Icons.Filled.FileOpen: ImageVector by lazy {
    icon(
        "Filled.FileOpen",
        "M14 2H6C4.9 2 4 2.9 4 4v16c0 1.1 0.89 2 1.99 2H15v-8h5V8L14 2ZM13 9V3.5L18.5 9H13ZM17 21.66V16h5.66v2h-2.24l2.95 2.95l-1.41 1.41L19 19.41l0 2.24H17Z",
    )
}

val Icons.Filled.FlashOff: ImageVector by lazy {
    icon(
        "Filled.FlashOff",
        "M3.27 3L2 4.27l5 5V13h3v9l3.58 -6.14L17.73 20L19 18.73L3.27 3ZM17 10h-4l4 -8H7v2.18l8.46 8.46L17 10Z",
    )
}

val Icons.Filled.FlashOn: ImageVector by lazy {
    icon("Filled.FlashOn", "M7 2v11h3v9l7 -12h-4l4 -8Z")
}

val Icons.Filled.Folder: ImageVector by lazy {
    icon(
        "Filled.Folder",
        "M10 4H4c-1.1 0 -1.99 0.9 -1.99 2L2 18c0 1.1 0.9 2 2 2h16c1.1 0 2 -0.9 2 -2V8c0 -1.1 -0.9 -2 -2 -2h-8l-2 -2Z",
    )
}

val Icons.Filled.FolderOpen: ImageVector by lazy {
    icon(
        "Filled.FolderOpen",
        "M20 6h-8l-2 -2L4 4c-1.1 0 -1.99 0.9 -1.99 2L2 18c0 1.1 0.9 2 2 2h16c1.1 0 2 -0.9 2 -2L22 8c0 -1.1 -0.9 -2 -2 -2ZM20 18L4 18L4 8h16v10Z",
    )
}

val Icons.Filled.FormatListNumbered: ImageVector by lazy {
    icon(
        "Filled.FormatListNumbered",
        "M2 17h2v0.5L3 17.5v1h1v0.5L2 19v1h3v-4L2 16v1ZM3 8h1L4 4L2 4v1h1v3ZM2 11h1.8L2 13.1v0.9h3v-1L3.2 13L5 10.9L5 10L2 10v1ZM7 5v2h14L21 5L7 5ZM7 19h14v-2L7 17v2ZM7 13h14v-2L7 11v2Z",
    )
}

val Icons.Filled.Image: ImageVector by lazy {
    icon(
        "Filled.Image",
        "M21 19V5c0 -1.1 -0.9 -2 -2 -2H5c-1.1 0 -2 0.9 -2 2v14c0 1.1 0.9 2 2 2h14c1.1 0 2 -0.9 2 -2ZM8.5 13.5l2.5 3.01L14.5 12l4.5 6H5l3.5 -4.5Z",
    )
}

val Icons.AutoMirrored.Filled.HelpOutline: ImageVector by lazy {
    icon(
        "AutoMirrored.Filled.HelpOutline",
        "M11 18h2v-2h-2v2ZM12 2C6.48 2 2 6.48 2 12s4.48 10 10 10s10 -4.48 10 -10S17.52 2 12 2ZM12 20c-4.41 0 -8 -3.59 -8 -8s3.59 -8 8 -8s8 3.59 8 8s-3.59 8 -8 8ZM12 6c-2.21 0 -4 1.79 -4 4h2c0 -1.1 0.9 -2 2 -2s2 0.9 2 2c0 2 -3 1.75 -3 5h2c0 -2.25 3 -2.5 3 -5c0 -2.21 -1.79 -4 -4 -4Z",
        autoMirror = true,
    )
}

val Icons.AutoMirrored.Filled.InsertDriveFile: ImageVector by lazy {
    icon(
        "AutoMirrored.Filled.InsertDriveFile",
        "M6 2c-1.1 0 -1.99 0.9 -1.99 2L4 20c0 1.1 0.89 2 1.99 2L18 22c1.1 0 2 -0.9 2 -2L20 8l-6 -6L6 2ZM13 9L13 3.5L18.5 9L13 9Z",
        autoMirror = true,
    )
}

val Icons.Filled.Key: ImageVector by lazy {
    icon(
        "Filled.Key",
        "M21 10h-8.35C11.83 7.67 9.61 6 7 6c-3.31 0 -6 2.69 -6 6s2.69 6 6 6c2.61 0 4.83 -1.67 5.65 -4H13l2 2l2 -2l2 2l4 -4.04L21 10ZM7 15c-1.65 0 -3 -1.35 -3 -3c0 -1.65 1.35 -3 3 -3s3 1.35 3 3C10 13.65 8.65 15 7 15Z",
    )
}

val Icons.Filled.Language: ImageVector by lazy {
    icon(
        "Filled.Language",
        "M11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2ZM18.92 8h-2.95c-0.32 -1.25 -0.78 -2.45 -1.38 -3.56c1.84 0.63 3.37 1.91 4.33 3.56ZM12 4.04c0.83 1.2 1.48 2.53 1.91 3.96h-3.82c0.43 -1.43 1.08 -2.76 1.91 -3.96ZM4.26 14C4.1 13.36 4 12.69 4 12s0.1 -1.36 0.26 -2h3.38c-0.08 0.66 -0.14 1.32 -0.14 2c0 0.68 0.06 1.34 0.14 2L4.26 14ZM5.08 16h2.95c0.32 1.25 0.78 2.45 1.38 3.56c-1.84 -0.63 -3.37 -1.9 -4.33 -3.56ZM8.03 8L5.08 8c0.96 -1.66 2.49 -2.93 4.33 -3.56C8.81 5.55 8.35 6.75 8.03 8ZM12 19.96c-0.83 -1.2 -1.48 -2.53 -1.91 -3.96h3.82c-0.43 1.43 -1.08 2.76 -1.91 3.96ZM14.34 14L9.66 14c-0.09 -0.66 -0.16 -1.32 -0.16 -2c0 -0.68 0.07 -1.35 0.16 -2h4.68c0.09 0.65 0.16 1.32 0.16 2c0 0.68 -0.07 1.34 -0.16 2ZM14.59 19.56c0.6 -1.11 1.06 -2.31 1.38 -3.56h2.95c-0.96 1.65 -2.49 2.93 -4.33 3.56ZM16.36 14c0.08 -0.66 0.14 -1.32 0.14 -2c0 -0.68 -0.06 -1.34 -0.14 -2h3.38c0.16 0.64 0.26 1.31 0.26 2s-0.1 1.36 -0.26 2h-3.38Z",
    )
}

val Icons.Filled.Lightbulb: ImageVector by lazy {
    icon(
        "Filled.Lightbulb",
        "M9 21c0 0.5 0.4 1 1 1h4c0.6 0 1 -0.5 1 -1v-1L9 20v1ZM12 2C8.1 2 5 5.1 5 9c0 2.4 1.2 4.5 3 5.7L8 17c0 0.5 0.4 1 1 1h6c0.6 0 1 -0.5 1 -1v-2.3c1.8 -1.3 3 -3.4 3 -5.7c0 -3.9 -3.1 -7 -7 -7Z",
    )
}

val Icons.Filled.Link: ImageVector by lazy {
    icon(
        "Filled.Link",
        "M3.9 12c0 -1.71 1.39 -3.1 3.1 -3.1h4L11 7L7 7c-2.76 0 -5 2.24 -5 5s2.24 5 5 5h4v-1.9L7 15.1c-1.71 0 -3.1 -1.39 -3.1 -3.1ZM8 13h8v-2L8 11v2ZM17 7h-4v1.9h4c1.71 0 3.1 1.39 3.1 3.1s-1.39 3.1 -3.1 3.1h-4L13 17h4c2.76 0 5 -2.24 5 -5s-2.24 -5 -5 -5Z",
    )
}

val Icons.AutoMirrored.Filled.MenuBook: ImageVector by lazy {
    icon(
        "AutoMirrored.Filled.MenuBook",
        "M21 5c-1.11 -0.35 -2.33 -0.5 -3.5 -0.5c-1.95 0 -4.05 0.4 -5.5 1.5c-1.45 -1.1 -3.55 -1.5 -5.5 -1.5S2.45 4.9 1 6v14.65c0 0.25 0.25 0.5 0.5 0.5c0.1 0 0.15 -0.05 0.25 -0.05C3.1 20.45 5.05 20 6.5 20c1.95 0 4.05 0.4 5.5 1.5c1.35 -0.85 3.8 -1.5 5.5 -1.5c1.65 0 3.35 0.3 4.75 1.05c0.1 0.05 0.15 0.05 0.25 0.05c0.25 0 0.5 -0.25 0.5 -0.5V6C22.4 5.55 21.75 5.25 21 5ZM21 18.5c-1.1 -0.35 -2.3 -0.5 -3.5 -0.5c-1.7 0 -4.15 0.65 -5.5 1.5V8c1.35 -0.85 3.8 -1.5 5.5 -1.5c1.2 0 2.4 0.15 3.5 0.5V18.5Z",
        "M17.5 10.5c0.88 0 1.73 0.09 2.5 0.26V9.24C19.21 9.09 18.36 9 17.5 9c-1.7 0 -3.24 0.29 -4.5 0.83v1.66C14.13 10.85 15.7 10.5 17.5 10.5Z",
        "M13 12.49v1.66c1.13 -0.64 2.7 -0.99 4.5 -0.99c0.88 0 1.73 0.09 2.5 0.26V11.9c-0.79 -0.15 -1.64 -0.24 -2.5 -0.24C15.8 11.66 14.26 11.96 13 12.49Z",
        "M17.5 14.33c-1.7 0 -3.24 0.29 -4.5 0.83v1.66c1.13 -0.64 2.7 -0.99 4.5 -0.99c0.88 0 1.73 0.09 2.5 0.26v-1.52C19.21 14.41 18.36 14.33 17.5 14.33Z",
        autoMirror = true,
    )
}

val Icons.Filled.NearMe: ImageVector by lazy {
    icon("Filled.NearMe", "M21 3L3 10.53v0.98l6.84 2.65L12.48 21h0.98L21 3Z")
}

val Icons.Filled.NoteAdd: ImageVector by lazy {
    icon(
        "Filled.NoteAdd",
        "M14 2L6 2c-1.1 0 -1.99 0.9 -1.99 2L4 20c0 1.1 0.89 2 1.99 2L18 22c1.1 0 2 -0.9 2 -2L20 8l-6 -6ZM16 16h-3v3h-2v-3L8 16v-2h3v-3h2v3h3v2ZM13 9L13 3.5L18.5 9L13 9Z",
    )
}

val Icons.Filled.Palette: ImageVector by lazy {
    icon(
        "Filled.Palette",
        "M12 2C6.49 2 2 6.49 2 12s4.49 10 10 10c1.38 0 2.5 -1.12 2.5 -2.5c0 -0.61 -0.23 -1.2 -0.64 -1.67c-0.08 -0.1 -0.13 -0.21 -0.13 -0.33c0 -0.28 0.22 -0.5 0.5 -0.5H16c3.31 0 6 -2.69 6 -6C22 6.04 17.51 2 12 2ZM17.5 13c-0.83 0 -1.5 -0.67 -1.5 -1.5c0 -0.83 0.67 -1.5 1.5 -1.5s1.5 0.67 1.5 1.5C19 12.33 18.33 13 17.5 13ZM14.5 9C13.67 9 13 8.33 13 7.5C13 6.67 13.67 6 14.5 6S16 6.67 16 7.5C16 8.33 15.33 9 14.5 9ZM5 11.5C5 10.67 5.67 10 6.5 10S8 10.67 8 11.5C8 12.33 7.33 13 6.5 13S5 12.33 5 11.5ZM11 7.5C11 8.33 10.33 9 9.5 9S8 8.33 8 7.5C8 6.67 8.67 6 9.5 6S11 6.67 11 7.5Z",
    )
}

val Icons.Filled.Public: ImageVector by lazy {
    icon(
        "Filled.Public",
        "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10s10 -4.48 10 -10S17.52 2 12 2ZM11 19.93c-3.95 -0.49 -7 -3.85 -7 -7.93c0 -0.62 0.08 -1.21 0.21 -1.79L9 15v1c0 1.1 0.9 2 2 2v1.93ZM17.9 17.39c-0.26 -0.81 -1 -1.39 -1.9 -1.39h-1v-3c0 -0.55 -0.45 -1 -1 -1L8 12v-2h2c0.55 0 1 -0.45 1 -1L11 7h2c1.1 0 2 -0.9 2 -2v-0.41c2.93 1.19 5 4.06 5 7.41c0 2.08 -0.8 3.97 -2.1 5.39Z",
    )
}

val Icons.AutoMirrored.Filled.Redo: ImageVector by lazy {
    icon(
        "AutoMirrored.Filled.Redo",
        "M18.4 10.6C16.55 8.99 14.15 8 11.5 8c-4.65 0 -8.58 3.03 -9.96 7.22L3.9 16c1.05 -3.19 4.05 -5.5 7.6 -5.5c1.95 0 3.73 0.72 5.12 1.88L13 16h9V7l-3.6 3.6Z",
        autoMirror = true,
    )
}

val Icons.Filled.Remove: ImageVector by lazy {
    icon("Filled.Remove", "M19 13H5v-2h14v2Z")
}

val Icons.Filled.Save: ImageVector by lazy {
    icon(
        "Filled.Save",
        "M17 3L5 3c-1.11 0 -2 0.9 -2 2v14c0 1.1 0.89 2 2 2h14c1.1 0 2 -0.9 2 -2L21 7l-4 -4ZM12 19c-1.66 0 -3 -1.34 -3 -3s1.34 -3 3 -3s3 1.34 3 3s-1.34 3 -3 3ZM15 9L5 9L5 5h10v4Z",
    )
}

val Icons.Filled.SaveAs: ImageVector by lazy {
    icon(
        "Filled.SaveAs",
        "M21 12.4V7l-4 -4H5C3.89 3 3 3.9 3 5v14c0 1.1 0.89 2 2 2h7.4L21 12.4ZM15 15c0 1.66 -1.34 3 -3 3s-3 -1.34 -3 -3s1.34 -3 3 -3S15 13.34 15 15ZM6 6h9v4H6V6ZM19.99 16.25l1.77 1.77L16.77 23H15v-1.77L19.99 16.25ZM23.25 16.51l-0.85 0.85l-1.77 -1.77l0.85 -0.85c0.2 -0.2 0.51 -0.2 0.71 0l1.06 1.06C23.45 16 23.45 16.32 23.25 16.51Z",
    )
}

val Icons.Filled.Schedule: ImageVector by lazy {
    icon(
        "Filled.Schedule",
        "M11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2ZM12 20c-4.42 0 -8 -3.58 -8 -8s3.58 -8 8 -8s8 3.58 8 8s-3.58 8 -8 8Z",
        "M12.5 7H11v6l5.25 3.15l0.75 -1.23l-4.5 -2.67Z",
    )
}

val Icons.Filled.SwapHoriz: ImageVector by lazy {
    icon(
        "Filled.SwapHoriz",
        "M6.99 11L3 15l3.99 4v-3H14v-2H6.99v-3ZM21 9l-3.99 -4v3H10v2h7.01v3L21 9Z",
    )
}

val Icons.Filled.SystemUpdate: ImageVector by lazy {
    icon(
        "Filled.SystemUpdate",
        "M17 1.01L7 1c-1.1 0 -2 0.9 -2 2v18c0 1.1 0.9 2 2 2h10c1.1 0 2 -0.9 2 -2L19 3c0 -1.1 -0.9 -1.99 -2 -1.99ZM17 19L7 19L7 5h10v14ZM16 13h-3L13 8h-2v5L8 13l4 4l4 -4Z",
    )
}

val Icons.Filled.TableChart: ImageVector by lazy {
    icon(
        "Filled.TableChart",
        "M10 10.02h5L15 21h-5ZM17 21h3c1.1 0 2 -0.9 2 -2v-9h-5v11ZM20 3L5 3c-1.1 0 -2 0.9 -2 2v3h19L22 5c0 -1.1 -0.9 -2 -2 -2ZM3 19c0 1.1 0.9 2 2 2h3L8 10L3 10v9Z",
    )
}

val Icons.Filled.ToggleOn: ImageVector by lazy {
    icon(
        "Filled.ToggleOn",
        "M17 7L7 7c-2.76 0 -5 2.24 -5 5s2.24 5 5 5h10c2.76 0 5 -2.24 5 -5s-2.24 -5 -5 -5ZM17 15c-1.66 0 -3 -1.34 -3 -3s1.34 -3 3 -3s3 1.34 3 3s-1.34 3 -3 3Z",
    )
}

val Icons.Filled.Tune: ImageVector by lazy {
    icon(
        "Filled.Tune",
        "M3 17v2h6v-2L3 17ZM3 5v2h10L13 5L3 5ZM13 21v-2h8v-2h-8v-2h-2v6h2ZM7 9v2L3 11v2h4v2h2L9 9L7 9ZM21 13v-2L11 11v2h10ZM15 9h2L17 7h4L21 5h-4L17 3h-2v6Z",
    )
}

val Icons.AutoMirrored.Filled.Undo: ImageVector by lazy {
    icon(
        "AutoMirrored.Filled.Undo",
        "M12.5 8c-2.65 0 -5.05 0.99 -6.9 2.6L2 7v9h9l-3.62 -3.62c1.39 -1.16 3.16 -1.88 5.12 -1.88c3.54 0 6.55 2.31 7.6 5.5l2.37 -0.78C21.08 11.03 17.15 8 12.5 8Z",
        autoMirror = true,
    )
}

val Icons.Filled.Visibility: ImageVector by lazy {
    icon(
        "Filled.Visibility",
        "M12 4.5C7 4.5 2.73 7.61 1 12c1.73 4.39 6 7.5 11 7.5s9.27 -3.11 11 -7.5c-1.73 -4.39 -6 -7.5 -11 -7.5ZM12 17c-2.76 0 -5 -2.24 -5 -5s2.24 -5 5 -5s5 2.24 5 5s-2.24 5 -5 5ZM12 9c-1.66 0 -3 1.34 -3 3s1.34 3 3 3s3 -1.34 3 -3s-1.34 -3 -3 -3Z",
    )
}

val Icons.Filled.ZoomIn: ImageVector by lazy {
    icon(
        "Filled.ZoomIn",
        "M15.5 14h-0.79l-0.28 -0.27C15.41 12.59 16 11.11 16 9.5C16 5.91 13.09 3 9.5 3S3 5.91 3 9.5S5.91 16 9.5 16c1.61 0 3.09 -0.59 4.23 -1.57l0.27 0.28v0.79l5 4.99L20.49 19l-4.99 -5ZM9.5 14C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5S14 7.01 14 9.5S11.99 14 9.5 14Z",
        "M12 10h-2v2H9v-2H7V9h2V7h1v2h2v1Z",
    )
}

val Icons.Filled.ZoomOut: ImageVector by lazy {
    icon(
        "Filled.ZoomOut",
        "M15.5 14h-0.79l-0.28 -0.27C15.41 12.59 16 11.11 16 9.5C16 5.91 13.09 3 9.5 3S3 5.91 3 9.5S5.91 16 9.5 16c1.61 0 3.09 -0.59 4.23 -1.57l0.27 0.28v0.79l5 4.99L20.49 19l-4.99 -5ZM9.5 14C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5S14 7.01 14 9.5S11.99 14 9.5 14ZM7 9h5v1L7 10Z",
    )
}
