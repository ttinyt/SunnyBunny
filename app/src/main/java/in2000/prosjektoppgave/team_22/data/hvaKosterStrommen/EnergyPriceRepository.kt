package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import android.annotation.SuppressLint
import android.util.Log
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import java.text.DecimalFormat
import java.util.Calendar



class EnergyPriceRepository(private val dataSource: EnergyPriceDataSource = EnergyPriceDataSource()) {

    val decimalFormat = DecimalFormat("#.00")
    private val mva: Double = 1.25

    // Threshold is 0.75, 0.9375 with MVA
    private val supportThreshold: Double = 0.75
    private val supportThresholdMVA: Double = 0.9375
    private val supportPercentage: Double = 0.90

    suspend fun energyPrices24Hours(priceZone: String, day: String, month: String, year: String): DailyEnergyPrices {
        return dataSource.getPriceResponse(priceZone = priceZone, day=day, month=month, year=year)
    }

    //gets average daily price
    suspend fun dayAvg(
        priceZone: String,
        day: String,
        month: String,
        year: String): Double {

        val prices = dataSource.getPriceResponse(priceZone = priceZone, day=day, month=month, year=year)

        val sum = prices.entries.fold(0.0) { sum, entry ->
            sum + entry.nokPerKWh
        }
        Log.d("PowerZone", "Finished doing davAvg")
        return sum / prices.entries.size
        //the game
    }

    //gets average monthly price
    @SuppressLint("DefaultLocale")
    suspend fun monthAvg(priceZone: String, month: String, year: String): Double {

        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year.toInt())
        calendar.set(Calendar.MONTH, month.toInt() - 1)
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        //val dayCount = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        var dayCount = 0;
        val results = mutableListOf<Deferred<Double>>()

        //var sum = 0.0;
        coroutineScope {
            while (calendar.get(Calendar.MONTH) == month.toInt()-1) {

                val result = async(Dispatchers.IO) {
                    dayAvg(
                        priceZone = priceZone,
                        day = String.format("%02d", calendar.get(Calendar.DAY_OF_MONTH)),
                        month = month, year = year
                    )
                }
                calendar.add(Calendar.DAY_OF_MONTH, 4)
                dayCount++;

                results.add(result)
            }
        }

        val final = results.awaitAll()

        val sum = final.filterNot { it.isNaN() }.sum()
        Log.d("PowerZone", "Finished doing monthAvg")

        return sum/dayCount

    }

    @SuppressLint("DefaultLocale")
    suspend fun monthlyAvgPricesPerYear(priceZone: String, year: String) : MonthlyAvgPerYear {

        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year.toInt())
        calendar.set(Calendar.MONTH, Calendar.JANUARY)
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        val monthlyAverageList = mutableListOf<Double>()

        while (calendar.get(Calendar.YEAR) == year.toInt()) {
            monthlyAverageList.add(monthAvg(
                priceZone = priceZone,
                month= String.format("%02d", calendar.get(Calendar.MONTH)+1),
                year=year))
            calendar.add(Calendar.MONTH, 1)
        }

        Log.d("PowerZone", "Finished doing monthlyAverageList")

        return MonthlyAvgPerYear(
            jan = monthlyAverageList[0],
            feb = monthlyAverageList[1],
            mar = monthlyAverageList[2],
            apr = monthlyAverageList[3],
            may = monthlyAverageList[4],
            jun = monthlyAverageList[5],
            jul = monthlyAverageList[6],
            aug = monthlyAverageList[7],
            sep = monthlyAverageList[8],
            oct = monthlyAverageList[9],
            nov = monthlyAverageList[10],
            dec = monthlyAverageList[11]
        )
    }

    suspend fun yearlyAvg(priceZone: String, year: String) : Double {

        val yearValues = monthlyAvgPricesPerYear(priceZone = priceZone, year= year)
        val sum = yearValues.toList().fold(0.0) { sum, item ->
            sum + item
        }
        Log.d("PowerZone", "Finished doing yearAvg")
        return sum/12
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
}
