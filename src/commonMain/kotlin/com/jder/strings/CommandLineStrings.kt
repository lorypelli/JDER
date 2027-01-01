@file:Suppress("PropertyName")

package com.jder.strings

interface CommandLineTexts {
    val COMMAND_LINE_USAGE: String
    val JSON_CANNOT_BE_OPENED: String

    fun unexpectedArgument(argument: String): String

    fun unknownOption(option: String): String

    fun missingFileAfter(option: String): String

    fun repeatedOption(option: String): String

    fun isFolder(path: String): String

    fun missingFolder(path: String): String

    fun optionIgnored(option: String, reason: String): String
}

val CommandLineStrings: CommandLineTexts
    get() = Localization.language.translation.commandLine
