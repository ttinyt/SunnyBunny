package in2000.prosjektoppgave.team_22
import com.google.gson.GsonBuilder
import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test

class TestEnergyCalculationRepository {

    // Initialize the API
    companion object {
        @BeforeClass
        @JvmStatic
        fun setup() {
            ApiInitializer // Initialize once before all tests
        }
    }
    private val repository = EnergyCalculationRepository(
        MonthlyIrradiationRepository(),
        ClimateRepository()
    )

    @Test
    fun `test calculateMonthlyIrradiationWithLosses with real API responses`() = runBlocking {

        val result = repository.calculateMonthlyIrradiationWithLosses(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startYear = 2022,
            endYear  =  2023,
            radiationSelection = 1,
            panelAngle = 80.0, //=slope
            diffuseToGlobalRatio = 1,
            panelAzimuth = 0.0
        )

        assertTrue(result.isNotEmpty())
        assertTrue(result.size == 12) //checking if its for 12 months

        println(result)

        val gson = GsonBuilder().setPrettyPrinting().create()
        println(gson.toJson(result))

    }


    @Test
    fun `test calculateMonthlyIrradiationWithLosses is not negative`() = runBlocking {
        val result = repository.calculateMonthlyIrradiationWithLosses(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startYear = 2022,
            endYear  =  2023,
            radiationSelection = 1,
            panelAngle = 80.0, //=slope
            diffuseToGlobalRatio = 1,
            panelAzimuth = 0.0
        )

        result.forEach { (_, value) ->
            assertTrue(value.second >= 0.0)
        }

        println(result)

        val gson = GsonBuilder().setPrettyPrinting().create()
        println(gson.toJson(result))

    }

    @Test
    fun `test calculateYearlyEnergyOutput with real API responses`() = runBlocking {

        val result = repository.calculateYearlyEnergyOutput(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startYear = 2022,
            endYear  =  2023,
            radiationSelection = 1,
            panelAngle = 80.0, //=slope
            diffuseToGlobalRatio = 1,
            peakPowerWp = 400.0,  // Installert effekt i Wp
            systemEfficiency = 1.0, // Systemeffektivitet (80-90% typisk)
            panelArea = 42.5,
            panelAzimuth = 0.0,
        )

        assertTrue(result > 0.0)

        println(result)
    }

}