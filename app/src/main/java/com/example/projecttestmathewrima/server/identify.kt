import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

fun getServerStatus(): Map<String, String> = runBlocking {
    val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 5000 // таймаут запроса 5 секунд
        }
    }

    try {
        val response: HttpResponse = client.get("https://ormatura.ru/")
        val statusCode = response.status.value.toString() // HTTP код
        return@runBlocking if (response.status.isSuccess()) {
            // если 200..299, читаем JSON
            val body = response.body<JsonObject>()
            mapOf(
                "Code" to statusCode,
                "Message" to (body["Status"]?.jsonPrimitive?.content ?: "No message")
            )
        } else {
            // если ошибка HTTP
            mapOf(
                "Code" to statusCode,
                "Message" to "HTTP error"
            )
        }
    } catch (e: HttpRequestTimeoutException) {
        // если сервер не отвечает более 5 секунд
        mapOf(
            "Code" to "Timeout",
            "Message" to "Server did not respond in time"
        )
    } catch (e: Exception) {
        // любая другая ошибка
        mapOf(
            "Code" to "Error",
            "Message" to e.message.orEmpty()
        )
    } finally {
        client.close()
    }
}

fun main() {
    val status = getServerStatus()
    println(status)               // Например: {Code=200, Message=server is running}
    println(status["Message"])
}