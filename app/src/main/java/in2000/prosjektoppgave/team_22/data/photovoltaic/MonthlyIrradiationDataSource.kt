package in2000.prosjektoppgave.team_22.data.photovoltaic

import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get
import timber.log.Timber

class MonthlyIrradiationDataSource {
    suspend fun getMonthlyIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        angle: Double // = slope
    ): List<MonthlyIrradiation> {

        val url = "https://re.jrc.ec.europa.eu/api/v5_3/MRcalc?"+
                "lat=$latitude&lon=$longitude&elevation=$elevation&startyear=$startyear&"+"" +
                "endyear=$endyear&selectrad=1&angle=$angle&outputformat=json"
                //selectrad = radiation for selected inclination angle
        return try {
            val response: MonthlyIrradiationResponse = client.get(url).body()
            response.outputs.monthly
        } catch (e: Exception) {
            Timber.e("Error fetching monthly irradiation data: ${e.message}")
            emptyList()
        }
    }
}