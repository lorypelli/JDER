package com.jder.domain.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.jder.strings.ClassStrings
import com.jder.strings.CommonStrings
import com.jder.strings.DiagramTypeStrings

class ClassDiagramState : DiagramEditorState<ClassDiagram>({ ClassDiagram(name = "") }) {
    var selectedClassId by mutableStateOf<String?>(null)
        private set

    var selectedRelationId by mutableStateOf<String?>(null)
        private set

    var selectedNoteId by mutableStateOf<String?>(null)
        private set

    var toolMode by mutableStateOf(ClassToolMode.SELECT)
    var pendingRelationSourceId by mutableStateOf<String?>(null)

    override val diagramName: String
        get() = diagram.name.ifEmpty { DiagramTypeStrings.NEW_CLASS_DIAGRAM }

    override val isEmpty: Boolean
        get() = diagram.classes.isEmpty() && diagram.relations.isEmpty() && diagram.notes.isEmpty()

    override val hasSelection: Boolean
        get() = selectedClassId != null || selectedRelationId != null || selectedNoteId != null

    override val isSelectTool: Boolean
        get() = toolMode == ClassToolMode.SELECT

    override fun withName(diagram: ClassDiagram, name: String) = diagram.copy(name = name)

    override fun pruneSelection() {
        if (selectedClassId != null && diagram.classes.none { it.id == selectedClassId })
            selectedClassId = null
        if (selectedRelationId != null && diagram.relations.none { it.id == selectedRelationId })
            selectedRelationId = null
        if (selectedNoteId != null && diagram.notes.none { it.id == selectedNoteId })
            selectedNoteId = null
        pendingRelationSourceId?.let { if (classEntity(it) == null) pendingRelationSourceId = null }
    }

    override fun resetToolMode() {
        toolMode = ClassToolMode.SELECT
        pendingRelationSourceId = null
    }

    override fun deleteSelection(): String? {
        selectedClassId?.let {
            deleteClass(it)
            return ClassStrings.CLASS_DELETED
        }
        selectedRelationId?.let {
            deleteRelation(it)
            return CommonStrings.RELATION_DELETED
        }
        selectedNoteId?.let {
            deleteNote(it)
            return CommonStrings.NOTE_DELETED
        }
        return null
    }

    fun classEntity(id: String?): ClassEntity? = diagram.classes.find { it.id == id }

    fun relation(id: String?): ClassRelation? = diagram.relations.find { it.id == id }

    fun addClass(x: Float, y: Float, name: String, type: ClassEntityType = ClassEntityType.CLASS) {
        val newClass =
            ClassEntity(
                id = newId(),
                name = name,
                x = x,
                y = y,
                type = type,
                isAbstract = type == ClassEntityType.ABSTRACT_CLASS,
            )
        edit { it.copy(classes = it.classes + newClass) }
        selectClass(newClass.id)
    }

    fun addRelation(sourceId: String, targetId: String, type: ClassRelationType) {
        val relation =
            ClassRelation(
                id = newId(),
                sourceId = sourceId,
                targetId = targetId,
                type = type,
            )
        edit { it.copy(relations = it.relations + relation) }
    }

    fun addNote(x: Float, y: Float, text: String) {
        val newNote = Note(id = newId(), text = text, x = x, y = y)
        edit { it.copy(notes = it.notes + newNote) }
        selectNote(newNote.id)
    }

    fun updateClass(classId: String, update: (ClassEntity) -> ClassEntity) {
        edit { d -> d.copy(classes = d.classes.map { if (it.id == classId) update(it) else it }) }
    }

    fun updateClassWithoutSave(classId: String, update: (ClassEntity) -> ClassEntity) {
        editWithoutSave { d ->
            d.copy(classes = d.classes.map { if (it.id == classId) update(it) else it })
        }
    }

    fun updateRelation(relationId: String, update: (ClassRelation) -> ClassRelation) {
        edit { d ->
            d.copy(relations = d.relations.map { if (it.id == relationId) update(it) else it })
        }
    }

    fun updateNote(noteId: String, update: (Note) -> Note) {
        edit { d -> d.copy(notes = d.notes.map { if (it.id == noteId) update(it) else it }) }
    }

    fun updateNoteWithoutSave(noteId: String, update: (Note) -> Note) {
        editWithoutSave { d ->
            d.copy(notes = d.notes.map { if (it.id == noteId) update(it) else it })
        }
    }

    fun deleteClass(classId: String) {
        edit { d ->
            d.copy(
                classes = d.classes.filter { it.id != classId },
                relations =
                    d.relations.filter { (val sourceId, val targetId) ->
                        sourceId != classId && targetId != classId
                    },
            )
        }
        if (selectedClassId == classId) selectedClassId = null
        if (pendingRelationSourceId == classId) pendingRelationSourceId = null
    }

    fun deleteRelation(relationId: String) {
        edit { d -> d.copy(relations = d.relations.filter { it.id != relationId }) }
        if (selectedRelationId == relationId) selectedRelationId = null
    }

    fun deleteNote(noteId: String) {
        edit { d -> d.copy(notes = d.notes.filter { it.id != noteId }) }
        if (selectedNoteId == noteId) selectedNoteId = null
    }

    fun addMemberToClass(classId: String, member: ClassMember, isMethod: Boolean) {
        updateClass(classId) {
            if (isMethod) it.copy(methods = it.methods + member)
            else it.copy(attributes = it.attributes + member)
        }
    }

    fun updateMemberInClass(classId: String, member: ClassMember) {
        updateClass(classId) {
            it.copy(
                attributes = it.attributes.map { old -> if (old.id == member.id) member else old },
                methods = it.methods.map { old -> if (old.id == member.id) member else old },
            )
        }
    }

    fun deleteMemberFromClass(classId: String, memberId: String) {
        updateClass(classId) { classEntity ->
            classEntity.copy(
                attributes = classEntity.attributes.filter { it.id != memberId },
                methods = classEntity.methods.filter { it.id != memberId },
            )
        }
    }

    fun selectClass(classId: String?) {
        selectedClassId = classId
        selectedRelationId = null
        selectedNoteId = null
    }

    fun selectRelation(relationId: String?) {
        selectedRelationId = relationId
        selectedClassId = null
        selectedNoteId = null
    }

    fun selectNote(noteId: String?) {
        selectedNoteId = noteId
        selectedClassId = null
        selectedRelationId = null
    }

    override fun clearSelection() {
        selectedClassId = null
        selectedRelationId = null
        selectedNoteId = null
    }
}
