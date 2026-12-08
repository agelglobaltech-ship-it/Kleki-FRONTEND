
package com.example.klexifrontend.network

import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

fun getBaseUrl(): String = "https://klexi-backend-zclp.onrender.com"

val klexiHttpClient = HttpClient {

    expectSuccess = false

    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true
            isLenient = true
        })
    }

    install(HttpTimeout) {
        requestTimeoutMillis = 120_000
        connectTimeoutMillis = 60_000
        socketTimeoutMillis = 120_000
    }
}
