package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import android.annotation.SuppressLint
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import java.util.Calendar


class EnergyPriceRepository(private val dataSource: EnergyPriceDataSource = EnergyPriceDataSource()) {

    private val mva: Double = 1.25
    // Threshold is 0.75, 0.9375 with MVA
    private val supportThreshold: Double = 0.75
    private val supportThresholdMVA: Double = 0.9375
    private val supportPercentage: Double = 0.90


    // gets average daily price
    suspend fun dayAvgPrice(priceZone: String, day: String, month: String, year: String) : Double {

        val prices = dataSource.getPriceResponse(
            priceZone=priceZone, day=day, month=month, year=year
        )
        //average for the day in NOK/kWh
        return prices.entries.map { it.nokPerKWh }.average()
    }

    // gets average monthly price in NOK/kWh
    @SuppressLint("DefaultLocale")
    suspend fun monthAvgPrice(priceZone: String, month: String, year: String, isResidency: Boolean) : Double {

        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year.toInt())
        calendar.set(Calendar.MONTH, month.toInt() - 1)
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        var dayCount = 0
        val results = mutableListOf<Deferred<Double>>()

        coroutineScope {
            while (calendar.get(Calendar.MONTH) == month.toInt()-1) {

                val result = async(Dispatchers.IO) {
                    val dailyPrice = dayAvgPrice(
                        priceZone = priceZone,
                        day = String.format("%02d", calendar.get(Calendar.DAY_OF_MONTH)),
                        month = month, year = year
                    )

                    val adjustedPrice = if (isResidency) {
                        subtractSupport(
                            priceZone,
                            listOf(EnergyPriceHour(nokPerKWh = dailyPrice))
                        ).first().nokPerKWh
                    } else {
                        addMva(
                            priceZone,
                            listOf(EnergyPriceHour(nokPerKWh = dailyPrice))
                        ).first().nokPerKWh
                    }
                    adjustedPrice
                }
                calendar.add(Calendar.DAY_OF_MONTH, 4) // from every 4th day for performance
                dayCount++

                results.add(result)
            }
        }

        val final = results.awaitAll()
        val sum = final.filterNot { it.isNaN() }.sum()

        return sum/dayCount
    }

    // gets average monthly price in NOK/kWh throghout a year
    @SuppressLint("DefaultLocale")
    suspend fun monthlyAvgPricesPerYear(priceZone: String, year: String, isResidency: Boolean) : MonthlyAvgPerYear {

        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year.toInt())
        calendar.set(Calendar.MONTH, Calendar.JANUARY)
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        val monthlyAverages = mutableListOf<Double>()

        while (calendar.get(Calendar.YEAR) == year.toInt()) {
            monthlyAverages.add(monthAvgPrice(
                priceZone = priceZone,
                month= String.format("%02d", calendar.get(Calendar.MONTH)+1),
                year=year,
                isResidency = isResidency
            ))
            calendar.add(Calendar.MONTH, 1)
        }

        return MonthlyAvgPerYear(
            jan = monthlyAverages[0],
            feb = monthlyAverages[1],
            mar = monthlyAverages[2],
            apr = monthlyAverages[3],
            may = monthlyAverages[4],
            jun = monthlyAverages[5],
            jul = monthlyAverages[6],
            aug = monthlyAverages[7],
            sep = monthlyAverages[8],
            oct = monthlyAverages[9],
            nov = monthlyAverages[10],
            dec = monthlyAverages[11]
        )
    }

    // gets average yearly price in NOK/kWh
    suspend fun yearAvgPrice(priceZone: String, year: String) : Double {

        val yearValues = monthlyAvgPricesPerYear(priceZone = priceZone, year= year)
        val sum = yearValues.toList().fold(0.0) { sum, item ->
            sum + item
        }

        return sum/12
    }

    // adds MVA to the price, if priceZone is not NO4
    fun addMva(priceZone: String, prices: List<EnergyPriceHour>): List<EnergyPriceHour> {

        return if (priceZone != "NO4") {
            prices.map {
                it.copy(nokPerKWh = it.nokPerKWh * mva) // use copy to preserve immutability
            }
        } else{
            prices
        }
    }

    fun addMvaYearly(priceZone: String, price: Double): Double {
        return if (priceZone != "NO4") {
            price * mva // use copy to preserve immutability
        } else {
            price
        }

    }




    // Support only subtracted if plot is a residence
    fun subtractSupportMonthly(priceZone: String, prices: List<EnergyPriceHour>)
    : List<EnergyPriceHour> {

        val threshold: Double = if (priceZone == "NO4") supportThreshold else supportThresholdMVA

        return prices.map { price ->
            if (price.nokPerKWh > threshold) {
                val support = (price.nokPerKWh - threshold) * supportPercentage
                price.copy(nokPerKWh = price.nokPerKWh - support)
            } else {
                price
            }
        }
    }

    fun subtractSupportYearly(priceZone: String, price: Double)
            : Double {

        val threshold: Double = if (priceZone == "NO4") supportThreshold else supportThresholdMVA

        return if (price > threshold ) {
            (price - threshold)*supportPercentage
        } else {
            price
        }
    }
}
