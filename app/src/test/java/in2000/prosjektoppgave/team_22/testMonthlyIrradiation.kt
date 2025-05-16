package in2000.prosjektoppgave.team_22

import com.google.gson.GsonBuilder
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test


class MonthlyIrradiationTest {

    companion object {
        @BeforeClass
        @JvmStatic
        fun setup() {
            ApiInitializer // Initialize once before all tests
        }
    }

    @Test
    fun `test getMonthlyIrradiation with real API response`() = runBlocking {
        val repository = MonthlyIrradiationRepository()

        val result = repository.fetchMonthlyIrradiation(
            latitude = 69.666,
            longitude = 29.986,
            elevation = 80.0,
            startyear = 2022,
            endyear =  2023,
            angle = 80.0 //=slope
        )

        assertTrue(result.isNotEmpty())

        assertEquals(24, result.size)

        assertEquals(2022, result[0].year)
        assertEquals(1, result[0].month)
        assertEquals(0.67, result[0].planeIrradiationOnAngle, 0.01)

        // Check another entry (e.g., the 12:30 entry)
        assertEquals(2023, result[16].year)
        assertEquals(5, result[16].month)
        assertEquals(137.97, result[16].planeIrradiationOnAngle, 0.01)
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
            angle = 80.0 //=slope
        )
        assertTrue(result.isNotEmpty())

        println(result)

        val sumOfPlaneIrradiationOnAngle = result.values.sumOf { it }

        val gson = GsonBuilder().setPrettyPrinting().create()
        println(gson.toJson(result))
        println("Sum of plane irradiation on angle: $sumOfPlaneIrradiationOnAngle")

    }

}