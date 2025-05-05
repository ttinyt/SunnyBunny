package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import java.text.DecimalFormat
import java.util.Calendar
import java.util.Locale

class EnergyPriceRepository(private val dataSource: EnergyPriceDataSource = EnergyPriceDataSource()) {

    companion object {
        private const val MVA_RATE = 1.25
        private const val SUPPORT_THRESHOLD_NO4 = 0.75
        private const val SUPPORT_THRESHOLD_OTHER = 0.9375
        private const val SUPPORT_PERCENTAGE = 0.90
        private const val DECIMAL_FORMAT_PATTERN = "#.00"
        private const val DAYS_TO_ADD = 1
    }

    private val decimalFormat = DecimalFormat(DECIMAL_FORMAT_PATTERN)

    suspend fun energyPrices24Hours(
        priceZone: String,
        day: String,
        month: String,
        year: String
    ): DailyEnergyPrices {
        return dataSource.getPriceResponse(priceZone, day, month, year)
    }

    suspend fun dayAvg(priceZone: String, day: String, month: String, year: String): Double =
        withContext(Dispatchers.IO) {
            val prices = dataSource.getPriceResponse(priceZone, day, month, year)
            prices.entries.map { it.nokPerKWh }.average()
        }

    suspend fun monthAvg(priceZone: String, month: String, year: String): Double =
        withContext(Dispatchers.IO) {
            val calendar = Calendar.getInstance().apply {
                set(Calendar.YEAR, year.toInt())
                set(Calendar.MONTH, month.toInt() - 1)
                set(Calendar.DAY_OF_MONTH, 1)
            }

            val dailyAverages = mutableListOf<Double>()
            coroutineScope {
                while (calendar.get(Calendar.MONTH) == month.toInt() - 1) {
                    val result = async(Dispatchers.IO) {
                        dayAvg(
                            priceZone = priceZone,
                            day = String.format(Locale.getDefault(), "%02d", calendar.get(Calendar.DAY_OF_MONTH)),
                            month = month,
                            year = year
                        )
                    }
                    dailyAverages.add(result.await())
                    calendar.add(Calendar.DAY_OF_MONTH, DAYS_TO_ADD)
                }
            }
            dailyAverages.filter { it.isFinite() }.average().takeIf { it.isFinite() } ?: 0.0
        }

    suspend fun monthlyAvgPricesPerYear(priceZone: String, year: String): MonthlyAvgPerYear =
        withContext(Dispatchers.IO) {
            val calendar = Calendar.getInstance().apply {
                set(Calendar.YEAR, year.toInt())
                set(Calendar.MONTH, Calendar.JANUARY)
                set(Calendar.DAY_OF_MONTH, 1)
            }

            val monthlyAverageList = mutableListOf<Double>()
            while (calendar.get(Calendar.YEAR) == year.toInt()) {
                monthlyAverageList.add(
                    monthAvg(
                        priceZone = priceZone,
                        month = String.format(Locale.getDefault(), "%02d", calendar.get(Calendar.MONTH) + 1),
                        year = year
                    )
                )
                calendar.add(Calendar.MONTH, 1)
            }

            MonthlyAvgPerYear(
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

    suspend fun yearlyAvg(priceZone: String, year: String): Double =
        withContext(Dispatchers.IO) {
            val yearValues = monthlyAvgPricesPerYear(priceZone, year)
            yearValues.toList().average()
        }

    fun addMva(priceZone: String, prices: List<EnergyPriceHour>): List<EnergyPriceHour> {
        return if (priceZone != "NO4") {
            prices.map { it.copy(nokPerKWh = it.nokPerKWh * MVA_RATE) }
        } else {
            prices
        }
    }

    fun subtractSupport(priceZone: String, prices: List<EnergyPriceHour>): List<EnergyPriceHour> {
        val threshold = if (priceZone == "NO4") SUPPORT_THRESHOLD_NO4 else SUPPORT_THRESHOLD_OTHER
        return prices.map { price ->
            if (price.nokPerKWh > threshold) {
                val powerSupport = (price.nokPerKWh - threshold) * SUPPORT_PERCENTAGE
                price.copy(nokPerKWh = price.nokPerKWh - powerSupport)
            } else {
                price
            }
        }
    }
}