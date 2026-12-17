@file:OptIn(ExperimentalJsExport::class)

import externals.Env
import externals.WorkerEntrypoint
import externals.fetch
import io.ktor.server.engine.embeddedServer
import kotlin.js.Promise
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.await
import kotlinx.coroutines.promise
import kotlinx.serialization.json.Json
import org.w3c.dom.url.URL
import org.w3c.fetch.Request
import org.w3c.fetch.RequestInit
import org.w3c.fetch.Response
import org.w3c.fetch.ResponseInit

private const val repo = "https://github.com/LoryPelli/JDER"

val codec = Json {
    ignoreUnknownKeys = true
    coerceInputValues = true
    explicitNulls = false
    encodeDefaults = true
}

suspend inline fun <reified T> Response.decode(): T = codec.decodeFromString(text().await())

private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)

private fun server() = embeddedServer(Workers, watchPaths = emptyList()) { admin() }

private val engine =
    scope.async(start = CoroutineStart.LAZY) {
        val server = server()
        server.startSuspend()
        server.engine
    }

private suspend fun download(request: Request): Response {
    val res =
        fetch("$repo/releases/download/JDER/JDER.jar", RequestInit(method = request.method)).await()
    return if (res.ok) res else Response.redirect("$repo/releases/tag/JDER", 302)
}

private suspend fun route(request: Request, env: Env): Response {
    val path = URL(request.url).pathname
    val reading = request.method == "GET" || request.method == "HEAD"
    return when {
        reading && path == "/download/JDER.jar" -> download(request)
        path.startsWith("/admin/") && path != "/admin/" || path == "/rating/send" ->
            engine.await().handle(request, env)
        else -> Response(null, ResponseInit(status = 404))
    }
}

@JsExport.Default
class Api : WorkerEntrypoint() {
    fun fetch(request: Request): Promise<Response> = scope.promise { route(request, env) }
}
