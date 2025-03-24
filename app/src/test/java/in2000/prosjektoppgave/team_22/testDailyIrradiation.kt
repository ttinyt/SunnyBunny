package in2000.prosjektoppgave.team_22

import in2000.prosjektoppgave.team_22.data.photovoltaic.HistoricSunrayRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class HistoricSunrayDataSourceTest {

    @Test
    fun `test getDailyIrradiation with real API response`() = runBlocking {
        val repository = HistoricSunrayRepository()

        val result = repository.fetchDailyIrradiation(
            latitude = 59.943,
            longitude = 10.718,
            elevation = 91.0,
            month = 6,
            global = 1,
            clearsky = 1,
            showtemperatures = 1
        )

        assertTrue(result.isNotEmpty())

        assertEquals(24, result.size)

        assertEquals(6, result[0].month)
        assertEquals("00:30", result[0].time)
        assertEquals(0.0, result[0].globalIrradiance, 0.01)
        assertEquals(0.0, result[0].directIrradiance, 0.01)
        assertEquals(0.0, result[0].diffuseIrradiance, 0.01)
        assertEquals(12.78, result[0].temperature, 0.01)

        // Check another entry (e.g., the 12:30 entry)
        assertEquals(6, result[12].month)
        assertEquals("12:30", result[12].time)
        assertEquals(560.9, result[12].globalIrradiance, 0.01)
        assertEquals(371.56, result[12].directIrradiance, 0.01)
        assertEquals(189.35, result[12].diffuseIrradiance, 0.01)
        assertEquals(18.24, result[12].temperature, 0.01)
    }
}