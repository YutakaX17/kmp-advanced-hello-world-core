package io.github.yutakax17.advancedhelloworld.core.network

import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class BackendHttpClientTest {
    @Test
    fun appliesBaseUrlAndUserAgent() =
        runTest {
            val engine =
                MockEngine { request ->
                    assertEquals("https://example.test/api/v1/messages", request.url.toString())
                    assertEquals("core-contract-test", request.headers[HttpHeaders.UserAgent])
                    respond(
                        content = "ok",
                        status = HttpStatusCode.OK,
                        headers = headersOf(HttpHeaders.ContentType, "text/plain"),
                    )
                }
            val client =
                createBackendHttpClient(
                    engine,
                    BackendConfiguration(
                        baseUrl = "https://example.test/api/v1/",
                        userAgent = "core-contract-test",
                    ),
                )

            assertEquals("ok", client.get("messages").bodyAsText())
            client.close()
        }

    @Test
    fun rejectsNonHttpBackendUrl() {
        assertFailsWith<IllegalArgumentException> {
            BackendConfiguration(baseUrl = "file:///private/backend")
        }
    }
}
