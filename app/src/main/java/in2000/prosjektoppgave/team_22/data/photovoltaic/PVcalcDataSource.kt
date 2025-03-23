package in2000.prosjektoppgave.team_22.data.photovoltaic

import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get

class PVcalcDataSource {

    suspend fun getOutputFromPVsystem(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        peakpower: Double,
        mountingplace: String,
        loss: Double,
        angle: Double,
        aspect: Double, //azimuth
        optimalinclination: Int, //1 or 0
        optimalangles: Int,
    ): PVcalcResponse?{
        val url = "https://re.jrc.ec.europa.eu/api/v5_3/PVcalc?"+
                "lat=$latitude&lon=$longitude&elevation=$elevation&peakpower=$peakpower&mountingplace=$mountingplace&loss=$loss&"+
                "angle=$angle&aspect=$aspect&optimalinclination=$optimalinclination&optimalangles=$optimalangles&outputformat=json"
        return try {
            client.get(url).body<PVcalcResponse>()
        } catch (e: Exception) {
            println("Error fetching daily irradiation data: ${e.message}")
            null
        }
    }
}