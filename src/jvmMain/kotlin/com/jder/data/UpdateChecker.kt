package com.jder.data

import com.jder.strings.AppStrings
import java.io.File
import java.io.IOException
import java.io.OutputStream
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.security.DigestInputStream
import java.security.MessageDigest
import java.time.Duration
import java.util.HexFormat
import kotlin.jvm.optionals.getOrNull
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

private const val LATEST_RELEASE_URL = "https://api.github.com/repos/LoryPelli/JDER/releases/latest"
private const val DOWNLOAD_URL = "https://jder.it/download/JDER.jar"
private val requestTimeout = Duration.ofSeconds(10)

private val isWindows = System.getProperty("os.name").startsWith("Windows")

private val releaseJson = Json { ignoreUnknownKeys = true }

@Serializable private class GitHubRelease(val assets: List<GitHubAsset> = emptyList())

@Serializable
private class GitHubAsset(
    val name: String,
    val size: Long,
    val digest: String? = null,
)

class Update(val jar: File, val size: Long, private val sha256: String?) {
    val download = File(jar.parentFile, "${jar.name}.download")

    fun matches(file: File) =
        file.length() == size && (sha256 == null || sha256.equals(hash(file), ignoreCase = true))

    private fun hash(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        DigestInputStream(file.inputStream(), digest).use {
            it.copyTo(OutputStream.nullOutputStream())
        }
        return HexFormat.of().formatHex(digest.digest())
    }
}

object UpdateChecker {
    suspend fun findUpdate() = withContext(Dispatchers.IO) { runCatching { checkLatestRelease() } }

    suspend fun download(update: Update) =
        runInterruptible(Dispatchers.IO) {
            runCatching {
                update.download.delete()
                val request = request(DOWNLOAD_URL).build()
                send(request, HttpResponse.BodyHandlers.ofFile(update.download.toPath()))
                if (!update.matches(update.download)) {
                    throw IOException(AppStrings.CORRUPTED_DOWNLOAD)
                }
            }
                .onFailure { update.download.delete() }
                .getOrThrow()
        }

    fun install(update: Update) {
        val java = ProcessHandle.current().info().command().getOrNull() ?: "java"
        if (isWindows) {
            val script =
                "Wait-Process -Id ${ProcessHandle.current().pid()}; " +
                    "Move-Item -Force -LiteralPath ${quoted(update.download)} " +
                    "-Destination ${quoted(update.jar)}; " +
                    "& ${quoted(java)} -jar ${quoted(update.jar)}"
            start("powershell", "-NoProfile", "-Command", script)
        } else {
            Files.move(
                update.download.toPath(),
                update.jar.toPath(),
                StandardCopyOption.ATOMIC_MOVE,
                StandardCopyOption.REPLACE_EXISTING,
            )
            start(java, "-jar", update.jar.path)
        }
    }

    private fun start(vararg command: String) = ProcessBuilder(*command).inheritIO().start()

    private fun quoted(value: Any) = "'${value.toString().replace("'", "''")}'"

    private fun checkLatestRelease(): Update? {
        val jar = runningJar() ?: return null
        val asset = latestReleaseJar() ?: return null
        val sha256 = asset.digest?.takeIf { it.startsWith("sha256:") }?.substringAfter(':')
        return Update(jar, asset.size, sha256).takeUnless { it.matches(jar) }
    }

    private fun runningJar(): File? {
        val location = javaClass.protectionDomain.codeSource?.location ?: return null
        return File(location.toURI()).takeIf { it.isFile }
    }

    private fun latestReleaseJar(): GitHubAsset? {
        val request =
            request(LATEST_RELEASE_URL)
                .timeout(requestTimeout)
                .header("Accept", "application/vnd.github+json")
                .build()
        val response = send(request, HttpResponse.BodyHandlers.ofString())
        if (response.statusCode() !in 200..299) {
            throw IOException(AppStrings.gitHubStatus(response.statusCode()))
        }
        return releaseJson
            .decodeFromString(GitHubRelease.serializer(), response.body())
            .assets
            .firstOrNull { it.name.endsWith(".jar") }
    }

    private fun request(url: String) = HttpRequest.newBuilder(URI(url)).header("User-Agent", "JDER")

    private fun <T> send(request: HttpRequest, handler: HttpResponse.BodyHandler<T>) =
        HttpClient.newBuilder()
            .connectTimeout(requestTimeout)
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build()
            .use { it.send(request, handler) }
}
