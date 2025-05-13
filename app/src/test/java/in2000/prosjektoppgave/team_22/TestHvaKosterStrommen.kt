package in2000.prosjektoppgave.team_22

import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceHour
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceRepository
import kotlinx.coroutines.runBlocking
import org.junit.Test

class TestHvaKosterStrommen {

    private val hksRepository = EnergyPriceRepository()
    private val pz = "NO1"



    @Test
    fun `test collecting daily avg`() = runBlocking {

        /*
        val result1 = hksRepository.dayAvg(priceZone = pz, day="01", month="02", year="2025")
        assert(!result1.isNaN())
        assert(result1 > 0)

        val result2 = hksRepository.dayAvg(priceZone = pz, day="03", month="02", year="2025")
        assert(!result2.isNaN())
        assert(result2 > 0)*/

        val result3 = hksRepository.dayAvgPrice(priceZone = pz, day="15", month="03", year="2022")
        assert(!result3.isNaN())
        assert(result3 > 0)
        println(result3)
    }

    @Test
    fun `test collecting monthly avg`() = runBlocking {
        val monthly1 = hksRepository.monthAvgPrice(
            priceZone = pz,
            month="03",
            year="2022",
            isResidency = isResidency
        )
        println(monthly1)
        assert(!monthly1.isNaN())
        assert(monthly1 > 0)

        val monthly2 = hksRepository.monthAvgPrice(
            priceZone = pz,
            month="04",
            year="2022",
            isResidency = isResidency
        )
        println(monthly2)
        assert(!monthly2.isNaN())
        assert(monthly2 > 0)
    }

    @Test
    fun `test collecting yearly avg`() = runBlocking {
        val yearly = hksRepository.yearAvgPrice(priceZone = pz, year="2022")
        println(yearly)
    }

    @Test
    fun `test collecting monthly avg per year`() = runBlocking {

        val monthlyprices = hksRepository.monthlyAvgPricesPerYear(
            priceZone = pz,
            year="2022",
            isResidency = isResidency
        )
        println(monthlyprices.toString())

        val monthlyprices2 = hksRepository.monthlyAvgPricesPerYear(
            priceZone = pz,
            year="2023",
            isResidency = isResidency
        )
        println(monthlyprices2.toString())

    }
    @Test
    fun `test addMva`() = runBlocking {
        val prices = listOf(
            EnergyPriceHour(nokPerKWh = 0.5),
            EnergyPriceHour(nokPerKWh = 0.6),
            EnergyPriceHour(nokPerKWh = 0.7)
        )
        val priceWithMva = hksRepository.addMva(priceZone = pz, prices = prices)
        println(priceWithMva)
    }

    @Test
    fun `test subtractSupport`() = runBlocking {
        val prices = listOf(
            EnergyPriceHour(nokPerKWh = 0.5),
            EnergyPriceHour(nokPerKWh = 0.6),
            EnergyPriceHour(nokPerKWh = 0.7)
        )
        val priceWithSupport = hksRepository.subtractSupport(priceZone = pz, prices = prices)
        println(priceWithSupport)
    }
}