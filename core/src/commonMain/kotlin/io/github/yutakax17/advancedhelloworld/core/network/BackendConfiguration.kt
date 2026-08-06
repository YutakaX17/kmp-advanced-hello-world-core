package io.github.yutakax17.advancedhelloworld.core.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.http.takeFrom
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

public data class BackendConfiguration(
    public val baseUrl: String,
    public val userAgent: String = "advanced-hello-world-mobile",
    public val connectTimeoutMillis: Long = 15_000,
    public val requestTimeoutMillis: Long = 30_000,
) {
    init {
        val protocol =
            runCatching {
                io.ktor.http
                    .Url(baseUrl)
                    .protocol
            }.getOrNull()
        require(protocol == URLProtocol.HTTP || protocol == URLProtocol.HTTPS) {
            "backend base URL must use HTTP or HTTPS"
        }
        require(userAgent.isNotBlank()) { "user agent must not be blank" }
        require(connectTimeoutMillis > 0) { "connect timeout must be positive" }
        require(requestTimeoutMillis > 0) { "request timeout must be positive" }
    }
}

/**
 * Builds the consistently configured common Ktor client around an
 * assembler-selected engine.
 */
public fun createBackendHttpClient(
    engine: HttpClientEngine,
    configuration: BackendConfiguration,
    json: Json =
        Json {
            ignoreUnknownKeys = true
            explicitNulls = false
        },
): HttpClient =
    HttpClient(engine) {
        expectSuccess = false
        install(ContentNegotiation) {
            json(json)
        }
        install(HttpTimeout) {
            connectTimeoutMillis = configuration.connectTimeoutMillis
            requestTimeoutMillis = configuration.requestTimeoutMillis
        }
        defaultRequest {
            url.takeFrom(configuration.baseUrl)
            headers.append(HttpHeaders.UserAgent, configuration.userAgent)
        }
    }
