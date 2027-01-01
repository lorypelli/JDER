package com.jder.strings

import com.jder.data.readPreference
import com.jder.data.savePreference
import com.jder.strings.langs.Chinese
import com.jder.strings.langs.English
import com.jder.strings.langs.French
import com.jder.strings.langs.German
import com.jder.strings.langs.Italian
import com.jder.strings.langs.Japanese
import com.jder.strings.langs.Portuguese
import com.jder.strings.langs.Russian
import com.jder.strings.langs.Spanish
import com.jder.ui.components.Toasts

private const val LANGUAGE_KEY = "language"

enum class Language(
    val displayName: String,
    val code: String,
    internal val translation: Translation,
) {
    GERMAN("Deutsch", "de", German),
    ENGLISH("English", "en", English),
    SPANISH("Español", "es", Spanish),
    FRENCH("Français", "fr", French),
    ITALIAN("Italiano", "it", Italian),
    JAPANESE("日本語", "ja", Japanese),
    PORTUGUESE("Português", "pt", Portuguese),
    RUSSIAN("Русский", "ru", Russian),
    CHINESE("中文", "zh", Chinese);

    companion object {
        fun saved() =
            runCatching { readPreference(LANGUAGE_KEY) }.getOrNull()?.let(::fromCode) ?: ENGLISH

        fun save(language: Language) =
            savePreference(LANGUAGE_KEY, language.code) {
                Toasts.error(MenuStrings.LANGUAGE_SAVE_FAILED, it)
            }

        private fun fromCode(code: String) = entries.find { it.code == code }
    }
}
