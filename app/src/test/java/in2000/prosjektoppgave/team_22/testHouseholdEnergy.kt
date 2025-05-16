package in2000.prosjektoppgave.team_22

import in2000.prosjektoppgave.team_22.data.elhub.HouseholdEnergyRepository
import kotlinx.coroutines.runBlocking
import org.junit.Test

class TestHouseholdEnergy {

    @Test
    fun `test getEnergyPerPricearea with real API response`() = runBlocking {

        val repository = HouseholdEnergyRepository()

        val result = repository.getEnergyPerPricearea(
            priceArea = "NO1",
            startDate = "2023-09-01",
            endDate = "2023-09-02"
        )
        assert(result != null) { "Result should not be null" }

    }
}