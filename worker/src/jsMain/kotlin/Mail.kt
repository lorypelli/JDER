import externals.EmailReplyParser
import externals.Env
import externals.LogLevel
import externals.WorkerMailer
import externals.fetch
import io.ktor.http.HttpStatusCode
import io.ktor.http.formUrlEncode
import io.ktor.http.toHttpDate
import io.ktor.util.date.GMTDate
import kotlin.coroutines.cancellation.CancellationException
import kotlin.js.json
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Instant
import kotlin.uuid.Uuid
import kotlinx.coroutines.async
import kotlinx.coroutines.await
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.khronos.webgl.Int8Array
import org.w3c.fetch.RequestInit
import org.w3c.fetch.Response

private const val mailbox = "support@jder.it"
private const val smtpHost = "mx.polpomail.com"
private const val formAddress = "no-reply@mx.polpomail.com"
private const val automaticIdPrefix = "auto."
private const val addressPart = """[^\s<>"(),;:]+"""
const val resolver = "JDER Support - Resolved"
private const val rater = "JDER Support - Rating"
private val ratingWindow = 3.days

private val formSender =
    Regex(
        """^"?(.*?)\s*\(web form\).*<${Regex.escape(formAddress)}>$""",
        RegexOption.IGNORE_CASE,
    )
private val automatic =
    Regex(
        """^auto-submitted:[ \t]*(?!no[ \t]*(?:;|$))\S""",
        setOf(RegexOption.IGNORE_CASE, RegexOption.MULTILINE),
    )
private val unsupportedName = Regex("""[^ -~]|["<>\\]""")
private val headerEnd = Regex("""\r?\n\r?\n""")
private val quotedName = Regex(""""(?:\\.|[^"\\])*"""")
private val bracketed = Regex("""<([^<>]*)>""")
private val emailAddress = Regex("$addressPart@$addressPart")
private val messageIds = Regex("""[^\s<>,]+""")

class Failure(val status: HttpStatusCode) : Exception()

@Serializable
data class Summary(
    val id: Long,
    val date: Instant,
    val mailbox: String = "",
    val from: String = "",
    val to: String = "",
    val subject: String = "",
    val seen: Boolean = false,
)

@Serializable
data class Attachment(
    val index: Int,
    val filename: String = "",
    @SerialName("content_type") val contentType: String = "",
    val size: Long = 0,
)

class Download(val bytes: ByteArray, val type: String)

@Serializable
private data class Detail(
    val message: Summary,
    val text: String = "",
    val html: String = "",
    @SerialName("message_id") val messageId: String = "",
    @SerialName("in_reply_to") val inReplyTo: String = "",
    val references: String = "",
    @SerialName("reply_to") val replyTo: String = "",
    @SerialName("sent_at") val sentAt: Instant? = null,
    val attachments: List<Attachment> = emptyList(),
) {
    val date
        get() = sentAt ?: message.date
}

@Serializable private data class Listing(val messages: List<Summary>, val total: Int)

@Serializable private data class Mailbox(val name: String, val role: String = "")

@Serializable private data class Mailboxes(val mailboxes: List<Mailbox>)

@Serializable
data class Item(
    val id: Long,
    val date: Instant,
    val subject: String,
    val address: String?,
    val name: String?,
    val updated: Instant,
    val seen: Boolean,
    val resolved: Boolean,
)

@Serializable data class Page(val messages: List<Item>, val next: Int?)

@Serializable data class Reply(val to: String?, val name: String, val subject: String)

@Serializable
data class Form(
    val id: Long,
    val text: String?,
    val html: String?,
    val messageId: String?,
    val date: Instant,
    val title: String,
    val reply: Reply,
    val conversation: List<Turn> = emptyList(),
    val resolved: Boolean = false,
)

@Serializable
data class Turn(
    val id: Long? = null,
    val messageId: String? = null,
    val mine: Boolean,
    val auto: Boolean,
    val unread: Boolean,
    val name: String?,
    val to: String?,
    val date: Instant,
    val text: String,
    val attachments: List<Attachment> = emptyList(),
    val resolution: Boolean = false,
    val rating: Boolean = false,
)

@Serializable private data class Sender(val name: String, val email: String)

@Serializable
private data class Mail(
    val from: Sender,
    val to: Sender,
    val subject: String,
    val text: String?,
    val html: String? = null,
    val bcc: String? = null,
    val headers: Map<String, String>,
)

@Serializable private data class Credentials(val username: String, val password: String)

@Serializable
private data class Smtp(
    val credentials: Credentials,
    val logLevel: Int,
    val host: String = smtpHost,
    val port: Int = 465,
    val secure: Boolean = true,
    val authType: String = "plain",
)

private class Candidate(val summary: Summary, val detail: Detail) {
    val messageId = ids(detail.messageId).firstOrNull()
    val refs = ids("${detail.inReplyTo} ${detail.references}")
}

private inline fun <reified T> T.toJs(): Any = JSON.parse(codec.encodeToString(this))

suspend fun <T, R> List<T>.parallel(block: suspend (T) -> R): List<R> = coroutineScope {
    map { async { block(it) } }.awaitAll()
}

private fun ids(header: String) = messageIds.findAll(header).map { "<${it.value}>" }.toList()

private fun address(header: String): String? {
    val unquoted = header.replace(quotedName, "")
    return bracketed.find(unquoted)?.groupValues?.get(1) ?: emailAddress.find(unquoted)?.value
}

private fun displayName(header: String) =
    header.substringBeforeLast('<', "").trim().removeSurrounding("\"")

private fun reply(parser: EmailReplyParser, text: String): String {
    val email = parser.read(text)
    val visible = email.getVisibleText().trim()
    val fragments = email.getFragments()
    val quoted = fragments.drop(fragments.indexOfLast { !it.isHidden() } + 1).any { it.isQuoted() }
    val lines = visible.lines()
    val last = lines.last()
    return if (quoted && last.endsWith(':') && emailAddress.containsMatchIn(last)) {
        lines.dropLast(1).joinToString("\n").trim()
    } else {
        visible
    }
}

private suspend fun polpo(
    env: Env,
    path: String,
    method: String = "GET",
    body: String? = null,
): Response {
    val headers =
        json(
            "Authorization" to "Bearer ${env.accessToken}",
            "Content-Type" to "application/json",
        )
    val init = RequestInit(method = method, headers = headers, body = body)
    val res = fetch("$issuer/api/v1/$path", init).await()
    if (!res.ok) {
        throw Failure(
            if (res.status.toInt() == 404) HttpStatusCode.NotFound else HttpStatusCode.BadGateway,
        )
    }
    return res
}

private suspend inline fun <reified T> get(env: Env, path: String): T = polpo(env, path).decode()

private suspend fun page(env: Env, offset: Int, vararg filters: Pair<String, String>): Listing {
    val query = listOf(*filters, "limit" to "50", "offset" to "$offset").formUrlEncode()
    return get(env, "messages?$query")
}

suspend fun download(env: Env, id: Long, index: Int): Download {
    val res = polpo(env, "messages/$id/attachments/$index")
    val bytes = Int8Array(res.arrayBuffer().await()).unsafeCast<ByteArray>()
    return Download(bytes, res.headers.get("Content-Type").orEmpty())
}

private suspend fun <T> runSuspendCatching(block: suspend () -> T): Result<T> =
    try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Result.failure(e)
    }

suspend fun mark(
    env: Env,
    id: Long,
    seen: Boolean? = null,
    answered: Boolean? = null,
    box: String? = null,
) = runSuspendCatching {
    val flags = buildJsonObject {
        seen?.let { put("seen", it) }
        answered?.let { put("answered", it) }
        box?.let { put("mailbox", it) }
    }
    polpo(env, "messages/$id", "PATCH", flags.toString())
}

private suspend fun smtp(env: Env, mails: List<Mail>) {
    val options = Smtp(Credentials(mailbox, env.accessToken), LogLevel.NONE)
    val mailer = runSuspendCatching {
        WorkerMailer.connect(options.toJs()).await()
    }
        .getOrElse { throw Failure(HttpStatusCode.BadGateway) }
    try {
        mails.parallel { mailer.send(it.toJs()).await() }
    } catch (_: Throwable) {
        throw Failure(HttpStatusCode.BadGateway)
    } finally {
        mailer.close().await()
    }
}

private fun isForm(from: String) = formSender.containsMatchIn(from)

private fun formTitle(from: String) = formSender.find(from)?.groupValues?.get(1)

private fun submitter(subject: String) =
    emailAddress.findAll(subject.substringAfterLast('(').substringBefore(')')).singleOrNull()?.value

private fun submitterName(subject: String) =
    subject.substringBeforeLast('(').substringAfter(" from ", "").trim()

private fun headerName(name: String) =
    name
        .asDynamic()
        .normalize("NFD")
        .unsafeCast<String>()
        .replace(unsupportedName, "")
        .trim()
        .take(50)

private fun headline(subject: String, title: String) =
    subject.substring(subject.indexOf(title).coerceAtLeast(0))

val Form.canReply
    get() = emailAddress.matches(reply.to.orEmpty())

private fun isResolution(from: String) = displayName(from) == resolver && address(from) == mailbox

private fun isRating(from: String) = displayName(from) == rater && address(from) == mailbox

private fun isSupport(from: String) = address(from) == mailbox && !isRating(from)

fun isResolved(thread: List<Turn>) =
    thread.lastOrNull { !it.rating && (!it.mine || it.resolution) }?.resolution == true

fun isRated(thread: List<Turn>) =
    thread.lastOrNull { (val rating, val resolution) -> rating || resolution }?.rating == true

fun isExpired(thread: List<Turn>): Boolean {
    val resolved = thread.lastOrNull { it.resolution }?.date ?: return false
    return Clock.System.now() - resolved > ratingWindow
}

suspend fun read(env: Env, id: Long): Form {
    val detail = get<Detail>(env, "messages/$id")
    val title = formTitle(detail.message.from) ?: throw Failure(HttpStatusCode.NotFound)
    val subject = detail.message.subject
    return Form(
        id = id,
        text = detail.text.ifEmpty { null },
        html = detail.html.ifEmpty { null },
        messageId = ids(detail.messageId).firstOrNull(),
        date = detail.date,
        title = title,
        reply =
            Reply(
                address(detail.replyTo) ?: submitter(subject),
                submitterName(subject),
                headline(subject, title),
            ),
    )
}

private suspend fun listing(
    env: Env,
    vararg filters: Pair<String, String>,
    since: Instant = Instant.DISTANT_PAST,
    offset: Int = 0,
): List<Summary> {
    val [messages, total] = page(env, offset, *filters)
    val next = offset + messages.size
    val reached = messages.any { it.date < since }
    return if (messages.isNotEmpty() && next < total && !reached) {
        messages + listing(env, *filters, since = since, offset = next)
    } else {
        messages
    }
}

private suspend fun boxes(env: Env) =
    get<Mailboxes>(env, "mailboxes")
        .mailboxes
        .filter { it.role !in setOf("drafts", "trash") }
        .map { it.name }

private fun related(candidates: List<Candidate>, form: Form): List<Candidate> {
    tailrec fun grow(joined: List<Candidate>): List<Candidate> {
        val known = listOfNotNull(form.messageId) + joined.mapNotNull { it.messageId }
        val found = candidates.filter { it !in joined && known.any(it.refs::contains) }
        return if (found.isEmpty()) joined else grow(joined + found)
    }
    return grow(
        candidates.filter {
            it.refs.isEmpty() &&
                form.reply.subject in it.detail.message.subject &&
                it.detail.date >= form.date
        },
    )
}

private suspend fun isAutomatic(env: Env, id: Long): Boolean {
    val raw = polpo(env, "messages/$id/raw").text().await()
    return automatic.containsMatchIn(headerEnd.split(raw, 2).first())
}

suspend fun conversation(env: Env, form: Form): List<Turn> {
    val to = form.reply.to ?: return emptyList()
    val candidates =
        boxes(env)
            .parallel { listing(env, "mailbox" to it, "q" to to) }
            .flatten()
            .filter { !isForm(it.from) }
            .parallel { Candidate(it, get(env, "messages/${it.id}")) }
    val thread =
        related(candidates.filter { it.messageId != form.messageId }, form).sortedBy {
            it.detail.date
        }
    thread
        .filter { it.summary.mailbox == "INBOX" && isSupport(it.summary.from) }
        .parallel { mark(env, it.summary.id, seen = true, box = "Sent") }
    val parser = EmailReplyParser()
    return thread
        .associateBy { it.messageId }
        .values
        .toList()
        .parallel {
            val from = it.summary.from
            val mine = isSupport(from)
            val rating = isRating(from)
            Turn(
                id = it.summary.id,
                messageId = it.messageId,
                mine = mine,
                auto =
                    when {
                        mine -> it.messageId?.startsWith("<$automaticIdPrefix") == true
                        rating -> false
                        else ->
                            runSuspendCatching { isAutomatic(env, it.summary.id) }
                                .getOrDefault(false)
                    },
                unread = !mine && !it.summary.seen,
                name =
                    form.reply.name.takeIf { name ->
                        !mine &&
                            name.isNotEmpty() &&
                            (rating || address(from).equals(to, ignoreCase = true))
                    } ?: if (rating) to else displayName(from).ifEmpty { address(from) },
                to = address(it.summary.to),
                date = it.detail.date,
                text = reply(parser, it.detail.text),
                attachments = it.detail.attachments,
                resolution = isResolution(from),
                rating = rating,
            )
        }
}

suspend fun inbox(env: Env, offset: Int): Page {
    val [messages, total] = page(env, offset, "mailbox" to "INBOX", "q" to formAddress)
    val next = offset + messages.size
    val forms = messages.filter { isForm(it.from) }
    val others =
        forms
            .minOfOrNull { it.date }
            ?.let { since ->
                boxes(env)
                    .parallel { listing(env, "mailbox" to it, since = since) }
                    .flatten()
                    .filter { !isForm(it.from) }
            }
            .orEmpty()
    return Page(
        forms.map { item(it, others) },
        next.takeIf { messages.isNotEmpty() && next < total },
    )
}

private fun item(form: Summary, others: List<Summary>): Item {
    val address = submitter(form.subject)
    val original = headline(form.subject, formTitle(form.from).orEmpty())
    val thread = others.filter {
        address != null &&
            "${it.from} ${it.to}".contains(address, ignoreCase = true) &&
            it.date >= form.date &&
            original in it.subject
    }
    return Item(
        id = form.id,
        date = form.date,
        subject = form.subject,
        address = address,
        name = address?.let { submitterName(form.subject) },
        updated = (thread + form).maxOf { it.date },
        seen = form.seen && thread.all { (val seen, val from) -> seen || isSupport(from) },
        resolved =
            thread
                .filter { isResolution(it.from) || address(it.from) != mailbox }
                .maxByOrNull { it.date }
                ?.let { isResolution(it.from) } == true,
    )
}

private fun threadHeaders(form: Form, thread: List<Turn>): Map<String, String> {
    val ids = thread.filterNot { it.rating }.mapNotNull { it.messageId }
    val root = listOfNotNull(form.messageId)
    return mapOf(
        "In-Reply-To" to (ids.lastOrNull() ?: form.messageId.orEmpty()),
        "References" to (root + ids).joinToString(" "),
    )
}

suspend fun rate(env: Env, form: Form, thread: List<Turn>, stars: Int, comment: String) {
    val score = "★".repeat(stars) + "☆".repeat(5 - stars) + " ($stars/5)"
    val mail =
        Mail(
            from = Sender(rater, mailbox),
            to = Sender(form.reply.to.orEmpty(), mailbox),
            subject = form.reply.subject,
            text = listOf(score, comment).filter { it.isNotEmpty() }.joinToString("\n\n"),
            headers = threadHeaders(form, thread),
        )
    smtp(env, listOf(mail))
}

suspend fun deliver(
    env: Env,
    form: Form,
    thread: List<Turn>,
    name: String,
    text: String,
    autoSubmitted: String? = null,
): Turn {
    val automaticHeaders =
        autoSubmitted
            ?.let {
                val messageId = "<$automaticIdPrefix${Uuid.random()}@jder.it>"
                mapOf("Auto-Submitted" to it, "Message-ID" to messageId)
            }
            .orEmpty()
    val to = Sender(headerName(form.reply.name), form.reply.to.orEmpty())
    val copy =
        Mail(
            from = Sender(form.title, mailbox),
            to = to,
            subject = form.reply.subject,
            text = form.text,
            html = form.html,
            headers =
                buildMap {
                    form.messageId?.let { put("Message-ID", it) }
                    put("Date", GMTDate(form.date.toEpochMilliseconds()).toHttpDate())
                },
        )
    val answer =
        Mail(
            from = Sender(name, mailbox),
            to = to,
            bcc = mailbox,
            subject = form.reply.subject,
            text = text,
            headers = automaticHeaders + threadHeaders(form, thread),
        )
    smtp(env, if (thread.isEmpty()) listOf(copy, answer) else listOf(answer))
    mark(env, form.id, answered = true)
    return Turn(
        mine = true,
        auto = autoSubmitted != null,
        unread = false,
        name = name,
        to = form.reply.to,
        date = Clock.System.now(),
        text = text,
        resolution = name == resolver,
    )
}
