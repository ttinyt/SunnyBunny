package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import com.mapbox.maps.extension.style.expressions.dsl.generated.switchCase
import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Calendar
import java.util.Date
import java.util.Locale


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

    /*
    fun getYearInterval(amountOfYears: Int): String {
        val calendar = Calendar.getInstance()
        val endYear = calendar.get(Calendar.YEAR)
        val endMonth = calendar.get(Calendar.MONTH) + 1
        val endDay = calendar.get(Calendar.DAY_OF_MONTH)

        calendar.add(Calendar.YEAR, -amountOfYears)
        val startYear = calendar.get(Calendar.YEAR)
        val startMonth = calendar.get(Calendar.MONTH) + 1
        val startDay = calendar.get(Calendar.DAY_OF_MONTH)

        return String.format(
            Locale.US, "%04d-%02d-%02dT00:00:00Z/%04d-%02d-%02dT23:59:59Z",
            startYear, startMonth, startDay, endYear, endMonth, endDay)
    } */

    //gets average daily price
    suspend fun monthAvg(priceZone: String, month: String, year: String): Double {

        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year.toInt())
        calendar.set(Calendar.MONTH, month.toInt() - 1)
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        val dayCount = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        var sum = 0.0;

        while (calendar.get(Calendar.MONTH) == month.toInt()-1) {
            sum += dayAvg(
                priceZone = priceZone,
                day=calendar.get(Calendar.DAY_OF_MONTH).toString(),
                month=month, year=year)
            calendar.add(Calendar.DAY_OF_MONTH, 1)
        }

        return sum/dayCount


    }

    suspend fun monthlyAvgPricesPerYear(priceZone: String, year: String) : Double {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year.toInt())
        calendar.set(Calendar.MONTH, 1)
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        var sum = 0.0;

        while (calendar.get(Calendar.YEAR) == year.toInt()) {
            sum += monthAvg(
                priceZone = priceZone,
                month= calendar.get(Calendar.MONTH).toString(),
                year=year)
            calendar.add(Calendar.MONTH, 1)
        }

        //supposed to give average per month, but only has yearly average for now
        return sum/12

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
