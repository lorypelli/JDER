import co.touchlab.kjwt.Jwt
import co.touchlab.kjwt.cryptography.ext.parse
import co.touchlab.kjwt.cryptography.ext.parsePublicKey
import co.touchlab.kjwt.cryptography.ext.verifyWith
import co.touchlab.kjwt.ext.getClaim
import co.touchlab.kjwt.ext.getClaimOrNull
import co.touchlab.kjwt.model.algorithm.SigningAlgorithm
import dev.whyoleg.cryptography.CryptographyProvider
import dev.whyoleg.cryptography.algorithms.HMAC
import dev.whyoleg.cryptography.algorithms.RSA
import dev.whyoleg.cryptography.algorithms.SHA256
import dev.whyoleg.cryptography.random.CryptographyRandom
import externals.Env
import externals.fetch
import io.ktor.http.Cookie
import io.ktor.http.CookieEncoding
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.formUrlEncode
import io.ktor.http.parameters
import io.ktor.http.path
import io.ktor.server.application.ApplicationCall
import io.ktor.server.application.createRouteScopedPlugin
import io.ktor.server.response.header
import io.ktor.server.response.respond
import io.ktor.server.response.respondRedirect
import io.ktor.server.util.url
import kotlin.coroutines.cancellation.CancellationException
import kotlin.io.encoding.Base64
import kotlin.js.json
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Instant
import kotlinx.coroutines.await
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.w3c.fetch.RequestInit

const val issuer = "https://polpomail.com"

const val sessionCookie = "jder-admin"

private const val loginCookie = "jder-login"
private const val deniedCookie = "jder-denied"
private val sessionDuration = 12.hours
private const val ratingSignatureSize = 12
private val ratingWindow = 3.days
private val ratingFormat = Regex("""((\d+)\.(\d+))\.([\w-]+)""")
private val signature = Regex("""t=(\d+),v1=([0-9a-f]{64})""")
private val tolerance = 5.minutes
private val provider = CryptographyProvider.Default

@Serializable private data class Token(@SerialName("id_token") val idToken: String)

@Serializable private data class Jwks(val keys: List<JsonObject>)

private fun base64url(bytes: ByteArray) =
    Base64.UrlSafe.withPadding(Base64.PaddingOption.ABSENT).encode(bytes)

private fun random() = base64url(CryptographyRandom.nextBytes(32))

private fun ApplicationCall.cookie(name: String) =
    request.cookies["__Host-$name", CookieEncoding.RAW]?.ifEmpty { null }

private fun ApplicationCall.setCookie(
    name: String,
    value: String,
    maxAge: Long,
    sameSite: String = "Strict",
) =
    response.cookies.append(
        Cookie(
            name = "__Host-$name",
            value = value,
            encoding = CookieEncoding.RAW,
            maxAge = maxAge.toInt(),
            path = "/",
            secure = true,
            httpOnly = true,
            extensions = mapOf("SameSite" to sameSite),
        ),
    )

fun ApplicationCall.removeCookie(name: String) = setCookie(name, "", 0)

private suspend fun sessionKey(env: Env) =
    SigningAlgorithm.HS256.parse(env.clientSecret.encodeToByteArray())

private suspend fun ApplicationCall.signedIn(): Boolean {
    val token = cookie(sessionCookie) ?: return false
    val parser = Jwt.parser().verifyWith(sessionKey(env)).requireAudience(sessionCookie).build()
    try {
        parser.parseSigned(token)
    } catch (e: CancellationException) {
        throw e
    } catch (_: Throwable) {
        return false
    }
    return true
}

private suspend fun hmacKey(secret: String) =
    provider
        .get(HMAC)
        .keyDecoder(SHA256)
        .decodeFromByteArray(HMAC.Key.Format.RAW, secret.encodeToByteArray())

private suspend fun ratingSignature(env: Env, payload: String): String {
    val signature =
        hmacKey(env.clientSecret)
            .signatureGenerator()
            .generateSignature("rating:$payload".encodeToByteArray())
    return base64url(signature.copyOf(ratingSignatureSize))
}

private fun matches(expected: String, given: String) =
    expected.indices.fold(expected.length xor given.length) { difference, i ->
        difference or (expected[i].code xor given.getOrElse(i) { ' ' }.code)
    } == 0

suspend fun ApplicationCall.ratingUrl(id: Long): String {
    val payload = "$id.${(Clock.System.now() + ratingWindow).epochSeconds}"
    val token = "$payload.${ratingSignature(env, payload)}"
    return url {
        path("rating")
        parameters.clear()
        parameters.append("token", token)
    }
}

suspend fun ApplicationCall.ratedMessage(token: String): Long {
    val [payload, id, expiry, given] =
        ratingFormat.matchEntire(token)?.destructured ?: throw Failure(HttpStatusCode.NotFound)
    if (!matches(ratingSignature(env, payload), given)) throw Failure(HttpStatusCode.NotFound)
    if (Clock.System.now().epochSeconds >= expiry.toLong()) throw Failure(HttpStatusCode.Forbidden)
    return id.toLong()
}

val Session =
    createRouteScopedPlugin("Session") {
        onCall { call ->
            call.response.header(HttpHeaders.CacheControl, "no-store")
            if (call.cookie(deniedCookie) != null) {
                call.removeCookie(deniedCookie)
                call.respond(HttpStatusCode.Forbidden)
            } else if (!call.signedIn()) {
                call.respond(HttpStatusCode.Unauthorized)
            }
        }
    }

private fun ApplicationCall.redirectUri() = url {
    path("admin", "callback")
    parameters.clear()
}

suspend fun ApplicationCall.login() {
    val [state, nonce, verifier] = List(3) { random() }
    val challenge = provider.get(SHA256).hasher().hash(verifier.encodeToByteArray())
    removeCookie(deniedCookie)
    setCookie(loginCookie, "$state.$nonce.$verifier", 5.minutes.inWholeSeconds, "Lax")
    val query = parameters {
        append("response_type", "code")
        append("client_id", env.clientId)
        append("redirect_uri", redirectUri())
        append("scope", "openid email")
        append("state", state)
        append("nonce", nonce)
        append("code_challenge", base64url(challenge))
        append("code_challenge_method", "S256")
    }
        .formUrlEncode()
    respondRedirect("$issuer/oauth/authorize?$query")
}

private suspend fun ApplicationCall.identify() {
    val [state, nonce, verifier] = cookie(loginCookie).orEmpty().split('.')
    val code = request.queryParameters["code"]
    check(state.isNotEmpty() && request.queryParameters["state"] == state)
    check(request.queryParameters["iss"] == issuer && !code.isNullOrEmpty())
    val clientId = env.clientId
    val credentials = "$clientId:${env.clientSecret}".encodeToByteArray()
    val form = parameters {
        append("grant_type", "authorization_code")
        append("code", code)
        append("redirect_uri", redirectUri())
        append("code_verifier", verifier)
    }
        .formUrlEncode()
    val token =
        fetch(
                "$issuer/oauth/token",
                RequestInit(
                    method = "POST",
                    headers =
                        json(
                            "Authorization" to "Basic ${Base64.encode(credentials)}",
                            "Content-Type" to "application/x-www-form-urlencoded",
                        ),
                    body = form,
                ),
            )
            .await()
    val jwks = fetch("$issuer/oauth/jwks.json").await()
    val parser = Jwt.parser().requireIssuer(issuer).requireAudience(clientId)
    jwks
        .decode<Jwks>()
        .keys
        .filter { it["kty"]?.jsonPrimitive?.content == "RSA" }
        .forEach {
            parser.verifyWith(
                SigningAlgorithm.RS256.parsePublicKey(
                    it.toString().encodeToByteArray(),
                    it["kid"]?.jsonPrimitive?.content,
                    RSA.PublicKey.Format.JWK,
                ),
            )
        }
    val idToken = token.decode<Token>().idToken
    val claims = parser.build().parseSigned(idToken).payload
    val email = claims.getClaim<String>("email")
    check(claims.getClaimOrNull<String>("nonce") == nonce)
    check(claims.getClaimOrNull<Boolean>("email_verified") == true)
    check(email.endsWith("@jder.it"))
}

suspend fun ApplicationCall.callback() {
    try {
        identify()
        val token =
            Jwt.builder()
                .audience(sessionCookie)
                .expiresIn(sessionDuration)
                .signWith(sessionKey(env))
                .compact()
        setCookie(sessionCookie, token, sessionDuration.inWholeSeconds)
    } catch (e: CancellationException) {
        throw e
    } catch (_: Throwable) {
        setCookie(deniedCookie, "1", 15)
    }
    removeCookie(loginCookie)
    respondRedirect("/admin")
}

suspend fun ApplicationCall.signed(body: String): Boolean {
    val header = request.headers["X-Polpo-Signature"].orEmpty()
    val [time, digest] = signature.matchEntire(header)?.destructured ?: return false
    val sent = Instant.fromEpochSeconds(time.toLongOrNull() ?: return false)
    if ((Clock.System.now() - sent).absoluteValue > tolerance) return false
    return hmacKey(env.webhookToken)
        .signatureVerifier()
        .tryVerifySignature("$time.$body".encodeToByteArray(), digest.hexToByteArray())
}
