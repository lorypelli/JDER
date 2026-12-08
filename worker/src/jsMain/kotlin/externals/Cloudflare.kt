@file:JsModule("cloudflare:workers")

package externals

abstract external class WorkerEntrypoint {
    val env: Env
}
