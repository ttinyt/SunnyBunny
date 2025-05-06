package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode


class EnergyPriceDataSource {

    private val ktorclient = client


    suspend fun getPriceResponse(priceZone: String, day: String, month: String, year: String) : DailyEnergyPrices {
        val gson = Gson()
        try {
            val response:  HttpResponse = ktorclient.get("https://www.hvakosterstrommen.no/api/v1/prices/${year}/${month}-${day}_${priceZone}.json")

            Log.d("PowerZone", "Link used for API is https://www.hvakosterstrommen.no/api/v1/prices/${year}/${month}-${day}_${priceZone}.json")
            if (response.status != HttpStatusCode.OK) {
                throw IllegalStateException("Failed request with status: ${response.status}")
                Log.d("PowerZone", "Failed :(")
            }

            val body = response.bodyAsText()

            val type = object : TypeToken<List<EnergyPriceHour>>() {}.type
            val entries: List<EnergyPriceHour> = gson.fromJson(body, type)

            return DailyEnergyPrices(priceZone=priceZone, entries = entries)

        } catch(e: Exception) {
            //handle empty?
            return DailyEnergyPrices()
        }
    }
}
