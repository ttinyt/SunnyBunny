package in2000.prosjektoppgave.team_22
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.fetchClimateDataFromFrostAPI
import kotlinx.coroutines.runBlocking
import org.junit.Test

class FrostApiTest {
    @Test
    fun testFetchClimateData() = runBlocking {
        // Arrange

        ApiInitializer // Loads all stations.
        // For Florø
        val latitude = 61.599 // sett testverdier
        val longitude = 5.034 // sett testverdier

        // For Oslo
//        val longitude = 10.752 // sett testverdier
//        val latitude = 59.913 // sett testverdier

        // Act
        val result = fetchClimateDataFromFrostAPI(latitude, longitude)

        // Print result for observation
//        println(result)
    }
}
