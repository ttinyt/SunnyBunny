package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import android.util.Log
import kotlinx.coroutines.runBlocking
import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat

class EnergyPriceRepository(private val dataSource: EnergyPriceDataSource = EnergyPriceDataSource()) {

    /*
    val timeStart = OffsetDateTime.parse("2022-03-15T00:00:00+01:00", DateTimeFormatter.ISO_OFFSET_DATE_TIME)
    val timeEnd = OffsetDateTime.parse("2022-03-15T01:00:00+01:00", DateTimeFormatter.ISO_OFFSET_DATE_TIME)
    */
    val decimalFormat = DecimalFormat("#.00")
    private val mva: Double = 1.25

    // Treshold is 0.75, 0.9375 with MVA
    private val supportTreshold: Double = 0.75
    private val supportTresholdMVA: Double = 0.9375
    private val supportPercentage: Double = 0.90

    suspend fun energyPrices24Hours(priceZone: String, day: String, month: String, year: String): DailyEnergyPrices {
        return dataSource.getPriceResponse(priceZone = priceZone, day=day, month=month, year=year)
    }


    suspend fun getEnergyPrices(priceZone: String, day: String, month: String, year: String): List<EnergyPriceHour> {
        val dayEnergyPrices: DailyEnergyPrices =
            energyPrices24Hours(priceZone=priceZone, day=day, month=month, year=year)

        addMva(dayEnergyPrices.priceZone, dayEnergyPrices.entries)

        //subtractSupport(dayEnergyPrices.priceZone, dayEnergyPrices.entries)

       dayEnergyPrices.entries.forEach {
           it.nokPerKWh = BigDecimal(it.nokPerKWh).setScale(2, RoundingMode.HALF_EVEN).toDouble() }

        return dayEnergyPrices.entries
    }


    fun addMva(priceZone: String, prices: List<EnergyPriceHour>): List<EnergyPriceHour> {
        if (priceZone != "NO4") {
            prices.map {
                it.nokPerKWh *= mva
            }
        }
        return prices
    }

    //Support only subtracted if plot is a residence
    fun subtractSupport(priceZone: String, prices: List<EnergyPriceHour>) : List<EnergyPriceHour> {

        //fortsatt usikker på nøyaktig hvordan prisstøtten skal utregnes?
        val treshold: Double = if (priceZone == "NO4") supportTreshold else supportTresholdMVA

        prices.map {
            if (it.nokPerKWh > treshold) {
                val powerSupport: Double = (it.nokPerKWh - treshold)*supportPercentage
                it.nokPerKWh -= powerSupport
            }
        }
        return prices
    }

    //gjennomsnittlig pris på en dag? er det nødvendig
    suspend fun energyPricesDayAvg(priceZone: String, day: String, month: String, year: String): Double {
        val dayEnergyPrices: DailyEnergyPrices = energyPrices24Hours(priceZone=priceZone, day=day, month=month, year=year)
        var avg: Double = 0.0
        dayEnergyPrices.entries.forEach {
            avg += it.nokPerKWh
        }
        return avg/dayEnergyPrices.entries.size
    }

    /*suspend fun energyPricesMonthAvg(priceZone: String, month: String, year: String ): Double {

    }*/
}

fun main() {
   // val datasource=  EnergyPriceDataSource()
    println("testing")

    runBlocking {
        val repo = EnergyPriceRepository()
        try {

            val energyPricesClass: DailyEnergyPrices = repo.energyPrices24Hours("NO4", "12", "03", "2024")
            val energyPrices = energyPricesClass.entries
            val count: Int = 5
            print(" ")
            energyPrices.take(count).forEach {
                println(it.toString())
            }

            val pricesDone = repo.getEnergyPrices(priceZone = "NO4", "12", "03", "2024")
            pricesDone.forEach {
                println(it.toString())
            }
            print(" ")

            for (i in energyPrices.indices) {
                println("${energyPrices[i].nokPerKWh}, ${pricesDone[i].nokPerKWh} ")
            }
            print(" ")

            println("avg")
            println(repo.energyPricesDayAvg("NO4", "12", "03", "2024"))


        } catch (e: Exception) {
            println("Error fetching energy prices: ${e.message}")
        }
    }
}

