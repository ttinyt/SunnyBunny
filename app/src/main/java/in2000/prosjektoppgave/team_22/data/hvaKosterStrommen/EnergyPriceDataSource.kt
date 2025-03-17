package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen


import android.util.Log
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import com.google.gson.annotations.SerializedName
import com.google.gson.reflect.TypeToken
import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import java.time.LocalDateTime
//import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.JsonElement

// @Serializable



// GET https://www.hvakosterstrommen.no/api/v1/prices/[ÅR]/[MÅNED]-[DAG]_[PRISOMRÅDE].json
class EnergyPriceDataSource {

    private val ktorclient = client


    suspend fun getPriceResponse(priceZone: String, day: String, month: String, year: String) : DailyEnergyPrices {
        val gson = Gson()
        try {
            val response:  HttpResponse = ktorclient.get("https://www.hvakosterstrommen.no/api/v1/prices/${year}/${month}-${day}_${priceZone}.json")
            //Validate response
            //trengs dette med try catch?
            if (response.status != HttpStatusCode.OK) {
                throw IllegalStateException("Failed request with status: ${response.status}")
            }

            val body = response.bodyAsText()

            val type = object : TypeToken<List<EnergyPriceHour>>() {}.type
            val entries: List<EnergyPriceHour> = gson.fromJson(body, type)

            return DailyEnergyPrices(priceZone=priceZone, entries = entries)


        } catch(e: Exception) {
            println("Fail")
            //fiks tomliste håndtering (if priceZone.isEmpty)
            return DailyEnergyPrices()
        }
    }

}
