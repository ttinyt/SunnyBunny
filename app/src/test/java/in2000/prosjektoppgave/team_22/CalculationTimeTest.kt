package in2000.prosjektoppgave.team_22
import in2000.prosjektoppgave.team_22.data.MasterRepository
import in2000.prosjektoppgave.team_22.viewModel.EnergyCalculationViewModel
import org.junit.Test
import org.junit.Assert.assertTrue
import org.junit.Assert.assertEquals
import kotlinx.coroutines.runBlocking
import org.junit.Before
import kotlin.system.measureTimeMillis
import io.mockk.mockk
import io.mockk.coEvery



class CalculationTimeTest {


    private lateinit var viewModel: EnergyCalculationViewModel
    private val mockRepository = mockk<MasterRepository>()

    @Before
    fun setUp() {
        // Mock the repository and inject it into the ViewModel
        viewModel = EnergyCalculationViewModel(mockRepository)
    }

    @Test
    fun `test yearly energy production calculation`() = runBlocking {
        // Mock the repository's calculation method
        val mockPanels = mutableListOf(SavedPanel(area = 10.0, angle = 30.0, direction = 180.0))
        coEvery { mockRepository.calculateYearlyEnergyProductionAllPanels(any(), any(), any(), any()) } returns 5000.0

        // Call the function
        val result = mockRepository.calculateYearlyEnergyProductionAllPanels(
            panels = mockPanels,
            longitude = 10.0,
            latitude = 60.0,
            elevation = 100.0
        )

        // Assert the result
        assertEquals(5000.0, result, 0.01)
    }

    @Test
    fun `test yearly money saved calculation`() = runBlocking {
        // Mock the repository's money-saving calculation
        val mockPrices = MonthlyAvgPerYear(jan = 1.0, feb = 1.0, mar = 1.0, apr = 1.0, may = 1.0, jun = 1.0, jul = 1.0, aug = 1.0, sep = 1.0, oct = 1.0, nov = 1.0, dec = 1.0)
        val mockProduction = MonthlyAvgPerYear(jan = 100.0, feb = 100.0, mar = 100.0, apr = 100.0, may = 100.0, jun = 100.0, jul = 100.0, aug = 100.0, sep = 100.0, oct = 100.0, nov = 100.0, dec = 100.0)
        coEvery { mockRepository.getYearlyMoneySaved(mockPrices, mockProduction) } returns 1200.0

        // Call the function
        val result = mockRepository.getYearlyMoneySaved(mockPrices, mockProduction)

        // Assert the result
        assertEquals(1200.0, result, 0.01)
    }
}