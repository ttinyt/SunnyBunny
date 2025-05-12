package in2000.prosjektoppgave.team_22.data.elhub

import in2000.prosjektoppgave.team_22.data.kartverket.getMunicipalityId
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.serialization.gson.gson
import timber.log.Timber

class EnergyMunicipalityDataSource {

    private val client = HttpClient{
        install(ContentNegotiation){
            gson()
        }
        defaultRequest {
            header("Tadata-Api-Key", "114d67dd-3f72-42d5-a475-69ec4485697b")
            header("Tadata-Client-Id", "tuvaet@uio.no")
            header("Tadata-Forward-To", "elhub")
        }
    }

    /* ConsumptionGroup is not an alternative because it doesnt work to aggregate on it.
    * getMuniciplaityId from MuniciplaityRepository.kt
    * Needs latitude and longitude as a parameter to pass into getMuniciplaityId().
    */
    suspend fun fetchEnergyMunicipality(latitude: Double, longitude: Double, startDate: String, endDate: String) : String?{

        val municipalityId = getMunicipalityId(latitude, longitude)

        val url = "https://api.tadata.no/energy-data/v0/municipalities/$municipalityId?startDate=$startDate" +
                    "&endDate=$endDate&dataset=CONSUMPTION_PER_GROUP_MUNICIPALITY_BASIC_STATISTICAL_UNIT_HOUR"

        return try {
            val response: HttpResponse = client.get(url)
            val responseBody = response.bodyAsText()

            // Logging
            Timber.tag("API_RESPONSE").d("Response Status: ${response.status}")
            Timber.tag("API_RESPONSE").d("Response Body: $responseBody")

            responseBody
        }
        catch (e: Exception){
            Timber.tag("API_ERROR").e("Error fetching data: ${e.message}")
            null
        }
    }
}