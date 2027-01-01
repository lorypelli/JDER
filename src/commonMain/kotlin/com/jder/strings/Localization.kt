package com.jder.strings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object Localization {
    var language by mutableStateOf(Language.saved())
        private set

    fun selectLanguage(selected: Language) {
        if (selected == language) return
        language = selected
        Language.save(selected)
    }
}
