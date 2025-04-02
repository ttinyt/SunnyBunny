package in2000.prosjektoppgave.team_22.data.photovoltaic

import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get

class MonthlyIrradiationDataSource {
    suspend fun getMonthlyIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        selectrad: Int,
        angle: Double, //=slope
        d2g: Int //diffuse to global irr
    ): List<MonthlyIrradiation> {

        val url = "https://re.jrc.ec.europa.eu/api/v5_3/MRcalc?"+
                "lat=$latitude&lon=$longitude&elevation=$elevation&startyear=$startyear&endyear=$endyear"+
                "&optrad=1&selectrad=$selectrad&angle=$angle&d2g=$d2g&outputformat=json"
        return try {
            val response: MonthlyIrradiationResponse = client.get(url).body()
            response.outputs.monthly
        } catch (e: Exception) {
            println("Error fetching monthly irradiation data: ${e.message}")
            emptyList()
        }
    }
}