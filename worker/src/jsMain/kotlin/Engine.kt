import externals.Env
import io.ktor.events.Events
import io.ktor.http.Headers
import io.ktor.http.HeadersBuilder
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.RequestConnectionPoint
import io.ktor.http.Url
import io.ktor.http.content.OutgoingContent
import io.ktor.http.fullPath
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationCall
import io.ktor.server.application.ApplicationEnvironment
import io.ktor.server.engine.ApplicationEngineFactory
import io.ktor.server.engine.BaseApplicationCall
import io.ktor.server.engine.BaseApplicationEngine
import io.ktor.server.engine.BaseApplicationRequest
import io.ktor.server.engine.BaseApplicationResponse
import io.ktor.server.request.RequestCookies
import io.ktor.server.response.ResponseHeaders
import io.ktor.util.AttributeKey
import io.ktor.utils.io.ByteChannel
import io.ktor.utils.io.ByteReadChannel
import io.ktor.utils.io.readBuffer
import kotlinx.coroutines.await
import kotlinx.io.readByteArray
import org.khronos.webgl.Int8Array
import org.w3c.fetch.Request
import org.w3c.fetch.Response
import org.w3c.fetch.ResponseInit

private class Bindings(val env: Env)

private val bindings = AttributeKey<Bindings>("bindings")

val ApplicationCall.env: Env
    get() = attributes[bindings].env

object Workers : ApplicationEngineFactory<WorkersEngine, BaseApplicationEngine.Configuration> {
    override fun configuration(configure: BaseApplicationEngine.Configuration.() -> Unit) =
        BaseApplicationEngine.Configuration().apply(configure)

    override fun create(
        environment: ApplicationEnvironment,
        monitor: Events,
        developmentMode: Boolean,
        configuration: BaseApplicationEngine.Configuration,
        applicationProvider: () -> Application,
    ) = WorkersEngine(environment, monitor, developmentMode, applicationProvider)
}

class WorkersEngine(
    environment: ApplicationEnvironment,
    monitor: Events,
    developmentMode: Boolean,
    private val application: () -> Application,
) : BaseApplicationEngine(environment, monitor, developmentMode) {
    override fun start(wait: Boolean) = this

    override fun stop(gracePeriodMillis: Long, timeoutMillis: Long) {}

    suspend fun handle(request: Request, env: Env): Response {
        val body = Int8Array(request.arrayBuffer().await()).unsafeCast<ByteArray>()
        val call = WorkerCall(application(), request, body)
        call.attributes.put(bindings, Bindings(env))
        pipeline.execute(call, Unit)
        return call.response.toResponse()
    }
}

private class WorkerCall(application: Application, request: Request, body: ByteArray) :
    BaseApplicationCall(application) {
    override val coroutineContext = application.coroutineContext
    override val request = WorkerRequest(this, request, body)
    override val response = WorkerResponse(this)

    init {
        putResponseAttribute()
    }
}

private class WorkerRequest(call: WorkerCall, request: Request, body: ByteArray) :
    BaseApplicationRequest(call) {
    private val url = Url(request.url)

    override val engineHeaders = Headers.build {
        request.headers.asDynamic().forEach { value: String, name: String -> append(name, value) }
    }
    override val engineReceiveChannel = ByteReadChannel(body)
    override val queryParameters = url.parameters
    override val rawQueryParameters = url.parameters
    override val cookies = RequestCookies(this)
    override val local =
        object : RequestConnectionPoint {
            override val scheme = url.protocol.name
            override val version = "HTTP/1.1"
            override val method = HttpMethod.parse(request.method)
            override val uri = url.fullPath
            @Deprecated("Use localHost or serverHost instead") override val host = url.host
            @Deprecated("Use localPort or serverPort instead") override val port = url.port
            override val localHost = url.host
            override val serverHost = url.host
            override val localAddress = url.host
            override val localPort = url.port
            override val serverPort = url.port
            override val remoteHost = ""
            override val remotePort = 0
            override val remoteAddress = ""
        }
}

private class WorkerResponse(call: WorkerCall) : BaseApplicationResponse(call) {
    private val builder = HeadersBuilder()
    private var code = HttpStatusCode.OK
    private var bytes: ByteArray? = null
    private var channel: ByteChannel? = null

    override val headers =
        object : ResponseHeaders() {
            override fun engineAppendHeader(name: String, value: String) =
                builder.append(name, value)

            override fun getEngineHeaderNames() = builder.names().toList()

            override fun getEngineHeaderValues(name: String) = builder.getAll(name).orEmpty()
        }

    override fun setStatus(statusCode: HttpStatusCode) {
        code = statusCode
    }

    override suspend fun respondFromBytes(bytes: ByteArray) {
        this.bytes = bytes
    }

    override suspend fun responseChannel() = ByteChannel(autoFlush = true).also { channel = it }

    override suspend fun respondUpgrade(upgrade: OutgoingContent.ProtocolUpgrade) =
        error("Upgrades are not supported")

    suspend fun toResponse(): Response {
        val body = bytes ?: channel?.readBuffer()?.readByteArray()
        val entries =
            builder.build().entries().flatMap { [name, values] ->
                values.map { arrayOf(name, it) }
            }
        return Response(
            body?.takeIf { it.isNotEmpty() }?.unsafeCast<Int8Array>(),
            ResponseInit(status = code.value.toShort(), headers = entries.toTypedArray()),
        )
    }
}
