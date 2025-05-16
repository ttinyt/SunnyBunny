package in2000.prosjektoppgave.team_22.data.photovoltaic

import kotlinx.coroutines.coroutineScope
import timber.log.Timber

class MonthlyIrradiationRepository{
    private val dataSource = MonthlyIrradiationDataSource()

    suspend fun fetchMonthlyIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        angle: Double,
    ): List<MonthlyIrradiation> = coroutineScope{
        try {
            dataSource.getMonthlyIrradiation(
                latitude,
                longitude,
                elevation,
                startyear,
                endyear,
                angle
            )
        }
        catch(e: Exception){
            Timber.e("Error fetching monthly irradiation data: ${e.message}")
            emptyList()
        }
    }

    suspend fun monthlyAverageIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        angle: Double
    ): Map<Int, Double> = coroutineScope{
        try {
            val data = fetchMonthlyIrradiation(
                latitude,
                longitude,
                elevation,
                startyear,
                endyear,
                angle
            )
            calculateMonthlyAverages(data)
        } catch (e: Exception) {
            Timber.e("Error fetching monthly irradiation data: ${e.message}")
            emptyMap()
        }
    }

    private fun calculateMonthlyAverages(data: List<MonthlyIrradiation>): Map<Int, Double> {
        val monthlySums = mutableMapOf<Int, Double>()
        val monthlyCounts = mutableMapOf<Int, Int>()

        for (entry in data) {
            val month = entry.month
            val currentSum = monthlySums[month] ?: 0.0
            val newSum = currentSum + entry.planeIrradiationOnAngle

            monthlySums[month] = newSum
            monthlyCounts[month] = (monthlyCounts[month] ?: 0) + 1
        }

        return monthlySums.mapValues { (month, sum) ->
            val count = monthlyCounts[month] ?: 1
                "%.3f".format(sum / count).toDouble()
        }
    }
}

