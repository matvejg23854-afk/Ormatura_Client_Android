import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.coroutines.runBlocking

@Serializable
data class ServerResponse(val Status: String)

fun getServerStatus(): String = runBlocking {
    val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    try {
        val response: ServerResponse = client.get("https://api.ormatura.ru/").body()
        response.Status
    } finally {
        client.close()
    }
}

fun main() {
    println(getServerStatus())
} //ЙОУУУУУУУУУУУУУУУУНРОПГПНШ