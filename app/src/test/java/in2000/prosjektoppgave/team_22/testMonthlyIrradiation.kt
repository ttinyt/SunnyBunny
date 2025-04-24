package in2000.prosjektoppgave.team_22

import com.google.gson.GsonBuilder
import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MonthlyIrradiationTest {



    @Test
    fun `test getMonthlyIrradiation with real API response`() = runBlocking {
        val repository = MonthlyIrradiationRepository()

        val result = repository.fetchMonthlyIrradiation(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startyear = 2022,
            endyear =  2023,
            selectrad = 1,
            angle = 80.0, //=slope
            d2g = 1 //diffuse to global ir
        )

        assertTrue(result.isNotEmpty())

        assertEquals(24, result.size)

        assertEquals(2022, result[0].year)
        assertEquals(1, result[0].month)
        assertEquals(0.61, result[0].optimallyInclinedIrradiation, 0.01)
        assertEquals(0.67, result[0].planeIrradiationOnAngle, 0.01)
        assertEquals(0.93, result[0].diffuseRatioToGlobalIrradiation, 0.01)

        // Check another entry (e.g., the 12:30 entry)
        assertEquals(2023, result[16].year)
        assertEquals(5, result[16].month)
        assertEquals(166.73, result[16].optimallyInclinedIrradiation, 0.01)
        assertEquals(137.97, result[16].planeIrradiationOnAngle, 0.01)
        assertEquals(0.46, result[16].diffuseRatioToGlobalIrradiation, 0.01)
    }

    @Test
    fun `test getMonthlyAverageIrradiation with real API response`() = runBlocking {
        val repository = MonthlyIrradiationRepository()

        val result = repository.monthlyAverageIrradiation(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startyear = 2022,
            endyear =  2023,
            selectrad = 1,
            angle = 80.0, //=slope
            d2g = 1 //diffuse to global ir
        )
        assertTrue(result.isNotEmpty())

        println(result)

        var sumOfOptimallyInclinedIrradiation = result.values.sumOf { it.first }
        var sumOfPlaneIrradiationOnAngle = result.values.sumOf { it.second }
        var sumOfDiffuseRatioToGlobalIrradiation = result.values.sumOf { it.third ?: 0.0 }

        val gson = GsonBuilder().setPrettyPrinting().create()
        println(gson.toJson(result))
        println("Sum of optimally inclined irradiation: $sumOfOptimallyInclinedIrradiation")
        println("Sum of plane irradiation on angle: $sumOfPlaneIrradiationOnAngle")
        println("Sum of diffuse ratio to global irradiation: $sumOfDiffuseRatioToGlobalIrradiation")

    }


    @Test
    fun `test monthlyAverageIrradiationWithLosses with real API responses`() = runBlocking {
        val climateRepository = ClimateRepository()
        val monthlyIrradiationRepository = MonthlyIrradiationRepository()
        val repository = EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)

        val result = repository.monthlyAverageIrradiationWithLosses(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startyear = 2022,
            endyear =  2023,
            selectrad = 1,
            angle = 80.0, //=slope
            d2g = 1,
            azimuth = 0.0
        )

        assertTrue(result.isNotEmpty())
        println(result)


        val gson = GsonBuilder().setPrettyPrinting().create()
        println(gson.toJson(result))

    }

    @Test
    fun `test yearlyEnergyOutput with real API responses`() = runBlocking {
        ApiInitializer
        val climateRepository = ClimateRepository()
        val monthlyIrradiationRepository = MonthlyIrradiationRepository()
        val repository = EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)

        val result = repository.yearlyEnergyOutput(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startyear = 2022,
            endyear = 2023,
            selectrad = 1,
            angle = 80.0, //=slope
            d2g = 1,
            peakPowerWp = 400.0,  // Installert effekt i Wp
            systemEfficiency = 1.0, // Systemeffektivitet (80-90% typisk)
            areal = 42.5,
            azimuth = 0.0
        )

        assertTrue(result > 0.0)
        println(result)
    }
}