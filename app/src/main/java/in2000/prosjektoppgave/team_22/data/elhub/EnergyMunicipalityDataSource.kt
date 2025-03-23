package in2000.prosjektoppgave.team_22.data.elhub

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.serialization.gson.gson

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

    suspend fun fetchEnergyMunicipality(municipality: String, startDate: String, endDate: String, consumptionGroup: String) : String?{

        val url = "https://api.tadata.no/energy-data/v0/municipalities/$municipality?startDate=$startDate" +
                    "&endDate=$endDate&dataset=CONSUMPTION_PER_GROUP_MUNICIPALITY_BASIC_STATISTICAL_UNIT_HOUR&consumptionGroup=$consumptionGroup"

        return try {

            val response: HttpResponse = client.get(url)
            val responseBody = response.bodyAsText()
            responseBody

        }
        catch (e: Exception){
            Log.e("API_ERROR", "Error fetching data: ${e.message}")
            null
        }
    }
}