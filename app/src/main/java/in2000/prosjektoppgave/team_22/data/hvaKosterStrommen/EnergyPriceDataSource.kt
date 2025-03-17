package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.gson.gson


class EnergyPriceDataSource {
    private val client = HttpClient {
        install(ContentNegotiation) {
            gson()
        }
    }
}