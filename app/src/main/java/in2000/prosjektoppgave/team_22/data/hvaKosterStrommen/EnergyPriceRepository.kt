package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import com.mapbox.maps.extension.style.expressions.dsl.generated.switchCase
import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Calendar
import java.util.Date


class EnergyPriceRepository(private val dataSource: EnergyPriceDataSource = EnergyPriceDataSource()) {

    val decimalFormat = DecimalFormat("#.00")
    private val mva: Double = 1.25

    // Threshold is 0.75, 0.9375 with MVA
    private val supportThreshold: Double = 0.75
    private val supportThresholdMVA: Double = 0.9375
    private val supportPercentage: Double = 0.90

    //returns
    suspend fun energyPrices24Hours(
        priceZone: String,
        day: String,
        month: String,
        year: String):
            DailyEnergyPrices {
        return dataSource.getPriceResponse(priceZone = priceZone, day=day, month=month, year=year)
    }

    //gets average daily price
    suspend fun dayAvg(
        priceZone: String,
        day: String,
        month: String,
        year: String): Double {

        val prices = dataSource.getPriceResponse(priceZone = priceZone, day=day, month=month, year=year)

        return prices.entries.fold(0.0) { sum, entry ->
            sum + entry.nokPerKWh
        } / prices.entries.size

    }

    //gets average daily price
    suspend fun monthAvg(
        priceZone: String,
        month: String,
        year: String): Double {

        val calendar = Calendar.getInstance()

        calendar.set(Calendar.YEAR, year.toInt())
        calendar.set(Calendar.MONTH, month.toInt() - 1)
        val dayCount = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)

        for (day in 1..dayCount) {
            val prices = dataSource.getPriceResponse(priceZone = priceZone, day=day.toString(), month=month, year=year)

        }



    }

    suspend fun monthlyAvgPricesPerYear(priceZone: String, year: String) {



    }


    suspend fun getEnergyPrices(
        priceZone: String,
        day: String,
        month: String,
        year: String):
            List<EnergyPriceHour> {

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
    fun subtractSupport(
        priceZone: String,
        prices: List<EnergyPriceHour>) : 
            List<EnergyPriceHour> {

        val threshold: Double = if (priceZone == "NO4") supportThreshold else supportThresholdMVA

        prices.map {
            if (it.nokPerKWh > threshold) {
                val powerSupport: Double = (it.nokPerKWh - threshold)*supportPercentage
                it.nokPerKWh -= powerSupport
            }
        }
        return prices
    }

    suspend fun energyPricesDayAvg(priceZone: String, day: String, month: String, year: String): Double {
        val dayEnergyPrices: DailyEnergyPrices = energyPrices24Hours(priceZone=priceZone, day=day, month=month, year=year)
        var avg: Double = 0.0
        dayEnergyPrices.entries.forEach {
            avg += it.nokPerKWh
        }

        return avg/dayEnergyPrices.entries.size
    }
}
