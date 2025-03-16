package in2000.prosjektoppgave.team_22.data.photovoltaic


class HistoricSunrayRepository {
    private val dataSource = HistoricSunrayDataSource()

    suspend fun getDailyIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        month: Int,
        global: Int,
        clearsky: Int,
        showtemperatures: Int
    ): List<DailyIrradiation> {
        return try {
            dataSource.getDailyIrradiation(
                latitude,
                longitude,
                elevation,
                month,
                global,
                clearsky,
                showtemperatures
            )
        } catch (e: Exception) {
            println("Error fetching daily irradiation data: ${e.message}")
            emptyList()
        }
    }
}