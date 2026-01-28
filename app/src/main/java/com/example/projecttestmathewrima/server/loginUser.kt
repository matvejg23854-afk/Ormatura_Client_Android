package com.example.projecttestmathewrima.server

import android.content.Context
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class Auth(private val context: Context) {

    private val serverUrl: String = try {
        context.assets.open("server_url.txt")
            .bufferedReader()
            .use { it.readLine() } ?: ""
    } catch (e: Exception) {
        e.printStackTrace()
        ""
    }

    suspend fun login(username: String, password: String): Map<String, String> = withContext(Dispatchers.IO) {
        val client = HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 5000
            }
        }

        try {
            val response: HttpResponse = client.post(serverUrl) {
                contentType(ContentType.Application.Json)
                setBody(
                    buildJsonObject {
                        put("username", username)
                        put("password", password)
                    }
                )
            }

            if (response.status.value <= 299) {
                val bodyText = response.body<String>()
                mapOf(
                    "Code" to response.status.value.toString(),
                    "Message" to bodyText
                )
            } else {
                mapOf(
                    "Code" to response.status.value.toString(),
                    "Message" to "HTTP error"
                )
            }
        } catch (e: HttpRequestTimeoutException) {
            mapOf(
                "Code" to "Timeout",
                "Message" to "Server did not respond in time"
            )
        } catch (e: Exception) {
            mapOf(
                "Code" to "Error",
                "Message" to e.message.orEmpty()
            )
        } finally {
            client.close()
        }
    }
}