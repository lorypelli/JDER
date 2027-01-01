@file:Suppress("PropertyName")

package com.jder.strings

interface AppTexts {
    val FONT_LOAD_FAILED: String
    val READ_ONLY_FILE: String
    val IMAGE_ENCODING_FAILED: String
    val UPDATE_AVAILABLE: String
    val UPDATE_AVAILABLE_MESSAGE: String
    val UPDATE: String
    val UPDATE_FAILED: String
    val CORRUPTED_DOWNLOAD: String
    val LATER: String
    val ABOUT_TEXT: String

    fun gitHubStatus(code: Int): String
}

val AppStrings: AppTexts
    get() = Localization.language.translation.app
