package in2000.prosjektoppgave.team_22.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.gson.gson
//Ktor client use for the whole application
private val client = HttpClient {
    install(ContentNegotiation) {
        gson()
    }
}