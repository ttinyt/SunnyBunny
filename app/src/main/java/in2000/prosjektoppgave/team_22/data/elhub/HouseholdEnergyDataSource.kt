package in2000.prosjektoppgave.team_22.data.elhub

import com.google.gson.Gson
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.serialization.gson.gson
import timber.log.Timber

class HouseholdEnergyDataSource {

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

    // --- GETTING DATA ----

    //Gets energy produced for a pricearea in a set time, hour by hour
    //Variables which can be changed: price area, start and end date(i have used date and not time, YYYY-MM-DD)
    //Variables which are set: dataset(production) and production group(solar)

    suspend fun fetchEnergyPerPricearea(priceArea: String, startDate: String, endDate: String) : ApiResponse?{

        val url = "https://api.tadata.no/energy-data/v0/price-areas/$priceArea?dataset=PRODUCTION_PER_GROUP_MBA_HOUR&startDate=$startDate&endDate=$endDate&productionGroup=solar"

        return try {
            val response : HttpResponse = client.get(url)

            val responseBody = response.bodyAsText()

            //Deserialize responseBody into ApiResponse data object
            val apiResponse = Gson().fromJson(responseBody, ApiResponse::class.java)

            Timber.tag("API_RESPONSE").d("Response Status: ${response.status}")
            Timber.tag("API_RESPONSE").d("Response Body: $responseBody")

            return apiResponse

        }
        catch (e: Exception){
            Timber.tag("API_ERROR").e("Error fetching data: ${e.message}")
            null
        }
    }
}