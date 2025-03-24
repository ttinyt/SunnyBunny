package in2000.prosjektoppgave.team_22.data.photovoltaic

import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get


class HistoricSunrayDataSource {

    suspend fun getDailyIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        month: Int,
        global: Int,
        clearsky: Int,
        showtemperatures: Int
    ): List<DailyIrradiation> {

        val url = "https://re.jrc.ec.europa.eu/api/v5_3/DRcalc?lat=$latitude&lon=$longitude&elevation=$elevation&usehorizon=1&raddatabase=PVGIS-ERA5&month=$month&global=$global&clearsky=$clearsky&showtemperatures=$showtemperatures&localtime=1&outputformat=json"

        return try {
            val response: DailyIrradiationResponse = client.get(url).body()
            response.outputs.dailyProfile
        } catch (e: Exception) {
            println("Error fetching daily irradiation data: ${e.message}")
            emptyList()
        }
    }
}