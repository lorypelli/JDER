package com.jder.data

import com.jder.strings.AppStrings
import java.io.File
import java.io.IOException
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.StandardCopyOption

fun <T> DiagramFileRepository<T>.saveDiagram(diagram: T, file: File) = runCatching {
    file.writeBytesAtomically(encodeDiagram(diagram).toByteArray())
}

fun <T> DiagramFileRepository<T>.loadDiagram(file: File) = runCatching {
    decodeDiagram(file.readText())
}

fun detectDiagramType(file: File) = detectDiagramType(file.readText())

internal fun File.writeBytesAtomically(bytes: ByteArray) {
    val target = toPath()
    if (Files.exists(target) && !Files.isWritable(target)) {
        throw AccessDeniedException(this, reason = AppStrings.READ_ONLY_FILE)
    }
    val temporary = File.createTempFile(".$name.", ".tmp", absoluteFile.parentFile).toPath()
    try {
        Files.write(temporary, bytes)
        try {
            Files.move(
                temporary,
                target,
                StandardCopyOption.ATOMIC_MOVE,
                StandardCopyOption.REPLACE_EXISTING,
            )
        } catch (e: IOException) {
            if (e !is AtomicMoveNotSupportedException) throw e
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING)
        }
    } finally {
        Files.deleteIfExists(temporary)
    }
}
