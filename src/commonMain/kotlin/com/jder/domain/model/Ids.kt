package com.jder.domain.model

import kotlin.uuid.Uuid

fun newId() = Uuid.random().toString()

interface Identified {
    val id: String
}

fun <T : Identified> List<T>.updated(id: String, update: (T) -> T) = map {
    if (it.id == id) update(it) else it
}
