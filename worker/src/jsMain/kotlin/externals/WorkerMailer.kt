@file:JsModule("worker-mailer")

package externals

import kotlin.js.Promise

external class WorkerMailer {
    fun send(email: Any): Promise<Unit>

    fun close(): Promise<Unit>

    companion object {
        fun connect(options: Any): Promise<WorkerMailer>
    }
}

external object LogLevel {
    val NONE: Int
}
