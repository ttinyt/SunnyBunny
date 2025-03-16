package in2000.prosjektoppgave.team_22.data.photovoltaic

import kotlinx.coroutines.coroutineScope


class HistoricSunrayRepository {
    private val dataSource = HistoricSunrayDataSource()

    suspend fun fetchDailyIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        month: Int,
        global: Int,
        clearsky: Int,
        showtemperatures: Int
    ): List<DailyIrradiation> = coroutineScope {
        try {
            val result = dataSource.getDailyIrradiation(
                latitude,
                longitude,
                elevation,
                month,
                global,
                clearsky,
                showtemperatures
            )
            println("Repository result: $result")
            result
        } catch (e: Exception) {
            println("Error fetching daily irradiation data: ${e.message}")
            emptyList()
        }
    }
}