package com.jder.ui.screens

import com.jder.data.DiagramFileRepository
import com.jder.domain.model.DiagramEditorState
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
    restore(workspace.erState, workspace.erRepository)
    restore(workspace.relationalState, workspace.relationalRepository)
    restore(workspace.classState, workspace.classRepository)
    restore(workspace.useCaseState, workspace.useCaseRepository)
    restore(workspace.sequenceState, workspace.sequenceRepository)
    restore(workspace.logicState, workspace.logicRepository)
    restore(workspace.mealyState, workspace.mealyRepository)
    restore(workspace.mooreState, workspace.mooreRepository)
}

private fun <T> restore(state: DiagramEditorState<T>, repository: DiagramFileRepository<T>) {
    val autoSave = readAutoSave(repository.type) ?: return
    try {
        state.loadDiagram(repository.decodeDiagram(autoSave.diagram), autoSave.fileName)
        state.isAutoSaveEnabled = autoSave.isEnabled
        Toasts.success(FileStrings.diagramRestored(autoSave.fileName))
    } catch (e: Throwable) {
        Toasts.error(FileStrings.LOAD_FAILED, e)
    }
}
