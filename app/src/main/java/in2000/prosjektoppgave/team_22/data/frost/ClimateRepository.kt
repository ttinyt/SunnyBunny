package in2000.prosjektoppgave.team_22.data.frost

class ClimateRepository {
    private var weatherDataFrost = WeatherDataFrost()

    suspend fun getDataFromFrostDataSource(latitude: Double, longitude: Double) {
        weatherDataFrost = fetchClimateDataFromFrostAPI(latitude, longitude)
    }

    fun fetchWeatherDataFromFrostRepository(): WeatherDataFrost {
        return weatherDataFrost
    }
}