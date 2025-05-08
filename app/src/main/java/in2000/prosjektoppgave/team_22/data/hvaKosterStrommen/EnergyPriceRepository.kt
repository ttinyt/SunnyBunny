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
        private const val NO4_SUPPORT_THRESHOLD = 0.75
        private const val OTHER_ZONES_SUPPORT_THRESHOLD = 0.9375
        private const val SUPPORT_PERCENTAGE = 0.90
        private const val DECIMAL_FORMAT_PATTERN = "#.00"
        private const val DAYS_TO_ADD = 1
    }

    private val priceFormatter = DecimalFormat(DECIMAL_FORMAT_PATTERN)

    suspend fun getEnergyPricesFor24Hours(
        priceZone: String,
        day: String,
        month: String,
        year: String
    ): DailyEnergyPrices {
        return dataSource.getPriceResponse(priceZone, day, month, year)
    }

    suspend fun getAverageDailyPrice(priceZone: String, day: String, month: String, year: String): Double =
        withContext(Dispatchers.IO) {
            val prices = dataSource.getPriceResponse(priceZone, day, month, year)
            prices.entries.map { it.nokPerKWh }.average()
        }

    suspend fun getAverageMonthlyPrice(priceZone: String, month: String, year: String): Double =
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
                        getAverageDailyPrice(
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

    suspend fun getMonthlyAveragePricesPerYear(priceZone: String, year: String): MonthlyAvgPerYear =
        withContext(Dispatchers.IO) {
            val calendar = Calendar.getInstance().apply {
                set(Calendar.YEAR, year.toInt())
                set(Calendar.MONTH, Calendar.JANUARY)
                set(Calendar.DAY_OF_MONTH, 1)
            }

            val monthlyAverages = mutableListOf<Double>()
            while (calendar.get(Calendar.YEAR) == year.toInt()) {
                monthlyAverages.add(
                    getAverageMonthlyPrice(
                        priceZone = priceZone,
                        month = String.format(Locale.getDefault(), "%02d", calendar.get(Calendar.MONTH) + 1),
                        year = year
                    )
                )
                calendar.add(Calendar.MONTH, 1)
            }

            MonthlyAvgPerYear(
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

    suspend fun getAverageYearlyPrice(priceZone: String, year: String): Double =
        withContext(Dispatchers.IO) {
            val yearlyAverages = getMonthlyAveragePricesPerYear(priceZone, year)
            yearlyAverages.toList().average()
        }

    fun addMvaToPrices(priceZone: String, prices: List<EnergyPriceHour>): List<EnergyPriceHour> {
        return if (priceZone != "NO4") {
            prices.map { it.copy(nokPerKWh = it.nokPerKWh * MVA_RATE) }
        } else {
            prices
        }
    }

    fun subtractSupportFromPrices(priceZone: String, prices: List<EnergyPriceHour>): List<EnergyPriceHour> {
        val threshold = if (priceZone == "NO4") NO4_SUPPORT_THRESHOLD else OTHER_ZONES_SUPPORT_THRESHOLD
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