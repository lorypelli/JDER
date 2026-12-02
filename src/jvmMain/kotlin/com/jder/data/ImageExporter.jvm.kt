package com.jder.data

import androidx.compose.ui.graphics.ImageBitmap
import java.io.File

fun exportPng(imageBitmap: ImageBitmap, file: File): Result<Unit> = runCatching {
    file.writeBytesAtomically(encodePng(imageBitmap))
}
