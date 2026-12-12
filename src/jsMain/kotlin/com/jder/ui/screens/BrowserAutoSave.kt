package com.jder.ui.screens

import com.jder.domain.model.DiagramType
import com.jder.strings.FileStrings
import com.jder.ui.components.Toasts
import com.jder.web.localStorageItem
import com.jder.web.removeLocalStorageItem
import com.jder.web.setLocalStorageItem
import com.jder.web.storageKey
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
internal class AutoSave(val fileName: String, val isEnabled: Boolean, val diagram: String)

private fun autoSaveKey(type: DiagramType) = storageKey("autoSave-${type.key}")

internal fun readAutoSave(type: DiagramType): AutoSave? = runCatching {
    localStorageItem(autoSaveKey(type))?.let {
        Json.decodeFromString(AutoSave.serializer(), it)
    }
}
    .getOrNull()

internal fun writeAutoSave(type: DiagramType, autoSave: AutoSave) =
    setLocalStorageItem(autoSaveKey(type), Json.encodeToString(AutoSave.serializer(), autoSave))

internal fun removeAutoSave(type: DiagramType) {
    if (readAutoSave(type) == null) return
    try {
        removeLocalStorageItem(autoSaveKey(type))
    } catch (e: Throwable) {
        Toasts.error(FileStrings.AUTO_SAVE_FAILED, e)
    }
}

internal fun disableAutoSave(type: DiagramType) {
    val autoSave = readAutoSave(type) ?: return
    try {
        writeAutoSave(type, AutoSave(autoSave.fileName, false, autoSave.diagram))
    } catch (e: Throwable) {
        Toasts.error(FileStrings.AUTO_SAVE_FAILED, e)
    }
}

fun restoreAutoSaves(workspace: DiagramWorkspace) {
    DiagramType.entries.forEach { restore(workspace.slot(it)) }
}

private fun <T> restore(slot: DiagramSlot<T>) {
    val autoSave = readAutoSave(slot.repository.type) ?: return
    try {
        slot.state.loadDiagram(slot.repository.decodeDiagram(autoSave.diagram), autoSave.fileName)
        slot.state.isAutoSaveEnabled = autoSave.isEnabled
        Toasts.success(FileStrings.diagramRestored(autoSave.fileName))
    } catch (e: Throwable) {
        Toasts.error(FileStrings.LOAD_FAILED, e)
    }
}
