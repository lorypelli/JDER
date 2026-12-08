package externals

import kotlin.js.Promise
import org.w3c.fetch.RequestInit
import org.w3c.fetch.Response

external fun fetch(url: String, init: RequestInit = definedExternally): Promise<Response>

external interface Env {
    @JsName("POLPO_CLIENT_ID") val clientId: String
    @JsName("POLPO_CLIENT_SECRET") val clientSecret: String
    @JsName("POLPO_ACCESS_TOKEN") val accessToken: String
    @JsName("POLPO_WEBHOOK_TOKEN") val webhookToken: String
}
