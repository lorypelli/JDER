@file:JsModule("email-reply-parser")

package externals

@JsName("default")
external class EmailReplyParser {
    fun parseReply(text: String): String
}
