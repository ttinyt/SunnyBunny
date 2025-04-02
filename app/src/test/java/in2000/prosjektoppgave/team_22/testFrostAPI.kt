package in2000.prosjektoppgave.team_22
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.frost.WeatherDataFrost
import in2000.prosjektoppgave.team_22.data.frost.meanAirTemperatureStations
import in2000.prosjektoppgave.team_22.data.frost.meanCloudAreaFractionStations
import in2000.prosjektoppgave.team_22.data.frost.meanSurfaceSnowThicknessStations
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.runBlocking
import org.junit.BeforeClass
import org.junit.Test

class FrostApiTest {
    /* Initializes the DataSource. This normally runs once when first opening DataSource,
    but manual initializing is needed for JUnit testing.
    */
    companion object {
        @BeforeClass
        @JvmStatic
        fun setup() {
            ApiInitializer // Initialize once before all tests
        }
    }

    // Tests if all stationIds fetched from ApiInitializer are not empty.
    @Test
    fun testInitializedStations() {
        assertTrue(meanAirTemperatureStations.isNotEmpty())
        assertTrue(meanCloudAreaFractionStations.isNotEmpty())
        assertTrue(meanSurfaceSnowThicknessStations.isNotEmpty())
    }

    // Tests proper response when full data is fetched.
    @Test
    fun testFetchWeatherDataFromFrostRepositoryShouldReturnTrue() = runBlocking {
        // Arrange - For Oslo
        val longitude = 10.752
        val latitude = 59.913
        var weatherDataFrost = WeatherDataFrost()

        // Act
        val climateRepository = ClimateRepository() // Create instance
        climateRepository.getDataFromFrostDataSource(latitude, longitude)
        weatherDataFrost = climateRepository.fetchWeatherDataFromFrostRepository()

        // Assert - None of the fields should be null.
        assertTrue(weatherDataFrost.meanAirTemperatureMonthly != null)
        assertTrue(weatherDataFrost.meanCloudAreaFractionMonthly != null)
        assertTrue(weatherDataFrost.meanSurfaceSnowThicknessMonthly != null)
    }

    // Tests proper response when not all data is fetched because of lack of observations,.
    @Test
    fun testFetchWeatherDataFromFrostRepositoryShouldReturnExpectedValues() = runBlocking {
        // Arrange - For Florø
        val latitude = 61.599
        val longitude = 5.034
        var weatherDataFrost = WeatherDataFrost()

        // Act
        val climateRepository = ClimateRepository() // Create instance
        climateRepository.getDataFromFrostDataSource(latitude, longitude)
        weatherDataFrost = climateRepository.fetchWeatherDataFromFrostRepository()

        // Assert - Only meanCloudAreaFraction should be null for Florø.
        assertTrue(weatherDataFrost.meanAirTemperatureMonthly != null)
        assertNull(weatherDataFrost.meanCloudAreaFractionMonthly) // This is null
        assertTrue(weatherDataFrost.meanSurfaceSnowThicknessMonthly != null)
    }
}
