package in2000.prosjektoppgave.team_22

import in2000.prosjektoppgave.team_22.data.photovoltaic.PVcalcRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TestPVcalcEnergyOutput {

    @Test
    fun `test getEnergyOutput with real API response`() = runBlocking {
        val repository = PVcalcRepository()

        val result = repository.calculatePVsystemOutput(
            latitude = 66.209,
            longitude = 13.741,
            elevation = 520.0,
            peakpower = 1.0,
            mountingplace = "free",
            loss = 14.0,
            angle = 35.0,
            aspect = 0.0,
            optimalinclination = 0, //1 or 0
            optimalangles = 0,
        )

        assertNotNull("Result should not be null", result)
        println("Result: $result")



        val monthlyEnergyOutputs = result?.outputs?.monthly?.fixed
        assertNotNull("Monthly energy outputs should not be null", monthlyEnergyOutputs)
        assertEquals("Monthly energy outputs size should be 12", 12, monthlyEnergyOutputs?.size)


        println("Monthly: $monthlyEnergyOutputs")

        val firstMonth = monthlyEnergyOutputs?.get(0)
        assertNotNull("First month data should not be null", firstMonth)
        assertEquals(1, firstMonth?.month)
        assertEquals(0.11, firstMonth?.dailyEnergy ?: 0.0, 0.01)
        assertEquals(3.48, firstMonth?.monthlyEnergyOutputForMonth ?: 0.0, 0.01)
        assertEquals(0.15, firstMonth?.dailySumIrradiationForMonth ?: 0.0, 0.01)
        assertEquals(4.75, firstMonth?.monthlySumIrradiationForMonth ?: 0.0, 0.01)
        assertEquals(1.95, firstMonth?.standardDeviationOfMonthlyEnergyForMonth ?: 0.0, 0.01)


        // Check a random month (e.g., March)
        val randomMonth = monthlyEnergyOutputs?.get(2)
        assertNotNull("Random month data should not be null", randomMonth)
        assertEquals(3, randomMonth?.month)
        assertEquals(2.67, randomMonth?.dailyEnergy ?: 0.0, 0.01)
        assertEquals(82.9, randomMonth?.monthlyEnergyOutputForMonth ?: 0.0, 0.01)
        assertEquals(3.08, randomMonth?.dailySumIrradiationForMonth ?: 0.0, 0.01)
        assertEquals(95.48, randomMonth?.monthlySumIrradiationForMonth ?: 0.0, 0.01)
        assertEquals(15.14, randomMonth?.standardDeviationOfMonthlyEnergyForMonth ?: 0.0, 0.01)


        // Check the totals
        val totals = result?.outputs?.totals?.fixed
        println("Totals: $totals")
        assertNotNull("Totals should not be null", totals)
        assertEquals(2.19, totals?.dailyEnergy ?: 0.0, 0.01)
        assertEquals(66.56, totals?.monthlyEnergyOutput ?: 0.0, 0.01)
        assertEquals(798.77, totals?.yearlyEnergyOutput ?: 0.0, 0.01)
        assertEquals(2.71, totals?.dailySumIrradiation ?: 0.0, 0.01)
        assertEquals(82.3, totals?.monthlySumIrradiation ?: 0.0, 0.01)
        assertEquals(987.54, totals?.yearlySumIrradiation ?: 0.0, 0.01)
        assertEquals(2.95, totals?.standardDeviationOfMonthlyEnergy ?: 0.0, 0.01)
        assertEquals(35.43, totals?.standardDeviationOfYearlyEnergy ?: 0.0, 0.01)
        assertEquals(-3.16, totals?.angleOfIncidenceLoss ?: 0.0, 0.01)
        assertEquals("?(0)", totals?.spectralLoss)
        assertEquals(-2.88, totals?.temperatureAndIrradianceLoss ?: 0.0, 0.01)
        assertEquals(-19.12, totals?.totalSystemLoss ?: 0.0, 0.01)

    }

}
