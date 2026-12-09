@file:JsModule("email-reply-parser")

package externals

external interface Fragment {
    fun isHidden(): Boolean

    fun isQuoted(): Boolean
}

external interface Email {
    fun getFragments(): Array<Fragment>

    fun getVisibleText(): String
}

@JsName("default")
external class EmailReplyParser {
    fun read(text: String): Email
}
