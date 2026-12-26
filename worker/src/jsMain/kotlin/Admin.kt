import io.ktor.http.ContentDisposition
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.csrf.CSRF
import io.ktor.server.plugins.csrf.CSRFConfig
import io.ktor.server.plugins.defaultheaders.DefaultHeaders
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.request.receive
import io.ktor.server.request.receiveText
import io.ktor.server.response.header
import io.ktor.server.response.respond
import io.ktor.server.response.respondBytes
import io.ktor.server.routing.Route
import io.ktor.server.routing.RoutingContext
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.serialization.Serializable

private val senderName = Regex("""(?:(?!["<>\\])[ -~]){1,50}""")

private const val receipt =
    "Hi,\n\nthank you for your feedback! We have received your message and will get back to you as soon as possible.\n\nIf you have any further questions or want to add something, just reply to this email.\n\nJDER Support"

private const val resolution =
    "Hi,\n\nwe have marked your request as resolved.\n\nIf you still need help or want to add something, just reply to this email.\n\nYou can rate our support at the following link:"

private const val commentLimit = 5000

private val securityHeaders =
    mapOf(
        "Cross-Origin-Resource-Policy" to "same-origin",
        "Cross-Origin-Opener-Policy" to "same-origin",
        "Origin-Agent-Cluster" to "?1",
        "Referrer-Policy" to "no-referrer",
        "Strict-Transport-Security" to "max-age=31536000; includeSubDomains; preload",
        "X-Content-Type-Options" to "nosniff",
        "X-DNS-Prefetch-Control" to "off",
        "X-Download-Options" to "noopen",
        "X-Frame-Options" to "SAMEORIGIN",
        "X-Permitted-Cross-Domain-Policies" to "none",
        "X-XSS-Protection" to "0",
    )

@Serializable private data class Draft(val text: String = "", val name: String = "")

@Serializable
private data class Rating(val token: String = "", val stars: Int = 0, val comment: String = "")

@Serializable private data class Hook(val event: String, val message: Target? = null)

@Serializable private data class Target(val id: Long = 0)

private fun CSRFConfig.sameOrigin() {
    originMatchesHost()
    onFailure { respond(HttpStatusCode.Forbidden) }
}

private fun Route.guardedPost(path: String, handle: suspend RoutingContext.() -> Unit) =
    route(path) {
        install(CSRF) { sameOrigin() }
        post { handle() }
    }

private fun RoutingContext.id() =
    call.parameters["id"]?.toLongOrNull() ?: throw Failure(HttpStatusCode.NotFound)

fun Application.admin() {
    install(DefaultHeaders) { securityHeaders.forEach { [name, value] -> header(name, value) } }
    install(ContentNegotiation) { json(codec) }
    install(StatusPages) {
        exception<Failure> { call, failure -> call.respond(failure.status) }
        exception<Throwable> { call, error ->
            call.respond(
                if (error is BadRequestException) HttpStatusCode.BadRequest
                else HttpStatusCode.InternalServerError,
            )
        }
    }
    routing {
        route("/admin") {
            get("/login") { call.login() }

            get("/callback") { call.callback() }

            guardedPost("/logout") {
                call.removeCookie(sessionCookie)
                call.respond(HttpStatusCode.NoContent)
            }

            route("/api/messages") {
                install(Session)

                get {
                    val offset = call.parameters["offset"].orEmpty().ifEmpty { "0" }.toIntOrNull()
                    if (offset == null || offset < 0) {
                        call.respond(HttpStatusCode.BadRequest)
                    } else {
                        call.respond(inbox(call.env, offset))
                    }
                }

                route("/{id}") {
                    get {
                        val form = read(call.env, id())
                        val thread = conversation(call.env, form)
                        val unread = thread.filter { it.unread }.mapNotNull { it.id }
                        (listOf(form.id) + unread).parallel { mark(call.env, it, seen = true) }
                        call.respond(
                            form.copy(conversation = thread, resolved = isResolved(thread)),
                        )
                    }

                    get("/attachments/{index}") { attachment() }

                    guardedPost("/reply") { answer() }

                    guardedPost("/resolve") { resolve() }
                }
            }

            post("/webhook") { webhook() }
        }

        get("/rating/send") { checkRating() }

        guardedPost("/rating/send") { rating() }
    }
}

private suspend fun RoutingContext.attachment() {
    val index = call.parameters["index"]?.toIntOrNull() ?: throw Failure(HttpStatusCode.NotFound)
    val file = download(call.env, id(), index)
    val type = runCatching {
        ContentType.parse(file.type)
    }
        .getOrDefault(ContentType.Application.OctetStream)
    call.response.header(HttpHeaders.ContentDisposition, ContentDisposition.Attachment.toString())
    call.respondBytes(file.bytes, type)
}

private suspend fun RoutingContext.answer() {
    (val text, val name) = call.receive<Draft>()
    val form = read(call.env, id())
    val sender = name.trim()
    if (text.isBlank() || !form.canReply || !senderName.matches(sender)) {
        return call.respond(HttpStatusCode.BadRequest)
    }
    call.respond(deliver(call.env, form, conversation(call.env, form), sender, text))
}

private suspend fun RoutingContext.resolve() {
    val form = read(call.env, id())
    if (!form.canReply) {
        return call.respond(HttpStatusCode.BadRequest)
    }
    val thread = conversation(call.env, form)
    val text = "$resolution\n${call.ratingUrl(form.id)}\n\nJDER Support"
    call.respond(deliver(call.env, form, thread, resolver, text, "auto-generated"))
}

private suspend fun RoutingContext.ratable(token: String): Pair<Form, List<Turn>> {
    val form = read(call.env, call.ratedMessage(token))
    if (!form.canReply) throw Failure(HttpStatusCode.NotFound)
    val thread = conversation(call.env, form)
    if (isRated(thread)) throw Failure(HttpStatusCode.Conflict)
    return form to thread
}

private suspend fun RoutingContext.checkRating() {
    ratable(call.request.queryParameters["token"].orEmpty())
    call.respond(HttpStatusCode.NoContent)
}

private suspend fun RoutingContext.rating() {
    (val token, val stars, val comment) = call.receive<Rating>()
    if (stars !in 1..5 || comment.length > commentLimit) {
        return call.respond(HttpStatusCode.BadRequest)
    }
    val [form, thread] = ratable(token)
    rate(call.env, form, thread, stars, comment.trim())
    call.respond(HttpStatusCode.NoContent)
}

private suspend fun RoutingContext.webhook() {
    val body = call.receiveText()
    if (!call.signed(body)) return call.respond(HttpStatusCode.Unauthorized)
    val [event, message] = codec.decodeFromString<Hook>(body)
    if (event == "message.received" && message != null) {
        val form =
            try {
                read(call.env, message.id)
            } catch (failure: Failure) {
                if (failure.status != HttpStatusCode.NotFound) throw failure
                null
            }
        if (form != null && form.canReply) {
            val thread = conversation(call.env, form)
            if (thread.isEmpty()) {
                deliver(call.env, form, thread, "JDER Support", receipt, "auto-replied")
            }
        }
    }
    call.respond(HttpStatusCode.NoContent)
}
