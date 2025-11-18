package org.example.app

// Import necessary libraries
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
data class KanyeQuote(val quote: String)


fun main() {
    println("Starting API call...")
    // use runBlocking to start a coroutine for the main thread
    runBlocking {
        makeApiCall()
    }
    println("Finished.")
}

suspend fun makeApiCall() {
    // create the HttpClient
    val client = HttpClient(CIO) {
        // install the ContentNegotiation plugin
        install(ContentNegotiation) {
            // configure plugin JSON
            json(Json {
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true // for ignoring JSON fields not in data class
            })
        }
    }

    val url = "https://api.kanye.rest"

    try {
        // make the GET request and parse response
        println("Fetching data from $url ...")

        val response: KanyeQuote = client.get(url).body()
        println("==================================")
        println(response.quote)
        println("==================================")

    } catch (e: Exception) {
        // handle errors
        println("Error making API call: ${e.message}")
    } finally {
        // auto close the client
        client.close()
    }
}

