package in2000.prosjektoppgave.team_22

import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceRepository
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.runBlocking
import org.junit.Test

class TestHvaKosterStrommen {

    private val hksRepository = EnergyPriceRepository()
    private val pz = "NO1"


    @Test
    fun `test collecting daily avg`() = runBlocking {

        val result1 = hksRepository.dayAvgPrice(priceZone = pz, day="01", month="02", year="2025")
        assert(!result1.isNaN())
        assert(result1 > 0)
        println(result1)

        val result2 = hksRepository.dayAvgPrice(priceZone = "NO4", day="03", month="02", year="2025")
        assert(!result2.isNaN())
        assert(result2 > 0)
        println(result1)

        val result3 = hksRepository.dayAvgPrice(priceZone = pz, day="01", month="02", year="2025")
        assert(!result3.isNaN())
        assert(result3 > 0)
        println(result3)

        //should be the same value
        assert(result3 == result1)
    }

    @Test
    fun `test collecting monthly avg`() = runBlocking {
        val monthly1 = hksRepository.monthAvgPrice(
            priceZone = pz,
            month="03",
            year="2022",
        )
        println(monthly1)
        assert(!monthly1.isNaN())
        assert(monthly1 > 0)

        val monthly2 = hksRepository.monthAvgPrice(
            priceZone = pz,
            month="04",
            year="2022",
        )
        println(monthly2)
        assert(!monthly2.isNaN())
        assert(monthly2 > 0)
    }

    @Test
    fun `test collecting monthly avg per year`() = runBlocking {

        val monthlyAvgPerYear = hksRepository.monthlyAvgPricesPerYear(priceZone = pz, year="2022")
        monthlyAvgPerYear.toList().forEach {
            assert(!it.isNaN())
            assert(it > 0)
        }

    }

    @Test
    fun `test addMva`() = runBlocking {
        val price1 =  hksRepository.dayAvgPrice(priceZone = pz, day="01", month="02", year="2025")
        val priceWithMva1 = hksRepository.addMVA(priceZone = pz, price1)
        assert(priceWithMva1 >= price1)
        println(priceWithMva1)

        //should not add MVA
        val price2 = hksRepository.dayAvgPrice(priceZone = "NO4", day="01", month="02", year="2025")
        val priceWithMva2 = hksRepository.addMVA(priceZone = "NO4", price2)
        assertEquals(priceWithMva2, price2)
        println(priceWithMva1.toString())
    }

    @Test
    fun `test subtractSupport`() = runBlocking {

        val monthlyAvgPerYear = hksRepository.monthlyAvgPricesPerYear(priceZone = pz, year="2022")
        val priceWithSupport = hksRepository.subtractSupportMonthly(priceZone = pz, monthlyAvgPerYear)

        //assert subtractSupport doesnt make prices higher
        assert (priceWithSupport.jan <= monthlyAvgPerYear.jan)
        assert (priceWithSupport.mar <= monthlyAvgPerYear.mar)
        assert (priceWithSupport.aug <= monthlyAvgPerYear.aug)
        assert (priceWithSupport.nov <= monthlyAvgPerYear.nov)


        println(priceWithSupport.toString())
    }
}