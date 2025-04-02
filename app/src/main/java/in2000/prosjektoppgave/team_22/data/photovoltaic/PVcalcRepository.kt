package in2000.prosjektoppgave.team_22.data.photovoltaic

import kotlinx.coroutines.coroutineScope

class PVcalcRepository {
    private val dataSource = PVcalcDataSource()

    suspend fun calculatePVsystemOutput(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        peakpower: Double,
        mountingplace: String,
        loss: Double,
        angle: Double,
        aspect: Double,
        optimalinclination: Int, //1 or 0
        optimalangles: Int,
    ): PVcalcResponse? = coroutineScope{
        try {
            dataSource.getOutputFromPVsystem(
                latitude,
                longitude,
                elevation,
                peakpower,
                mountingplace,
                loss,
                angle,
                aspect,
                optimalinclination,
                optimalangles
            )
        } catch (e: Exception) {
            println("Error fetching PV system output data: ${e.message}")
            null
        }
    }
}