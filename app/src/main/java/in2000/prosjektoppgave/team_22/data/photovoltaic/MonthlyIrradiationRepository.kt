package in2000.prosjektoppgave.team_22.data.photovoltaic

import kotlinx.coroutines.coroutineScope

class MonthlyIrradiationRepository{
    private val dataSource = MonthlyIrradiationDataSource()

    suspend fun fetchMonthlyIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        selectrad: Int,
        angle: Double, //=slope
        d2g: Int //diffuse to global irr
    ): List<MonthlyIrradiation> = coroutineScope{
        try {
            dataSource.getMonthlyIrradiation(
                latitude,
                longitude,
                elevation,
                startyear,
                endyear,
                selectrad,
                angle, //=slope
                d2g //diffuse to global irr
            )
        }
        catch(e: Exception){
            println("Error fetching monthly irradiation data: ${e.message}")
            emptyList()
        }
    }

    suspend fun monthlyAverageIrradiation(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        selectrad: Int,
        angle: Double, //=slope
        d2g: Int //diffuse to global irr
    ): Map<Int, Triple<Double, Double, Double?>> = coroutineScope{
        try {
            val data = fetchMonthlyIrradiation(
                latitude,
                longitude,
                elevation,
                startyear,
                endyear,
                selectrad,
                angle, //=slope
                d2g //diffuse to global irr
            )
            calculateMonthlyAverages(data)
        } catch (e: Exception) {
            println("Error fetching monthly irradiation data: ${e.message}")
            emptyMap()
        }
    }

    private fun calculateMonthlyAverages(data: List<MonthlyIrradiation>): Map<Int, Triple<Double, Double, Double?>> {
        val monthlySums = mutableMapOf<Int, Triple<Double, Double, Double?>>()
        val monthlyCounts = mutableMapOf<Int, Int>()

        for (entry in data) {
            val month = entry.month

            val currentSum = monthlySums[month] ?: Triple(0.0, 0.0, 0.0)
            val newSum = Triple(
                currentSum.first + entry.optimallyInclinedIrradiation,
                currentSum.second + entry.planeIrradiationOnAngle,
                (currentSum.third ?: 0.0) + (entry.diffuseRatioToGlobalIrradiation)
            )

            monthlySums[month] = newSum
            monthlyCounts[month] = (monthlyCounts[month] ?: 0) + 1
        }

        return monthlySums.mapValues { (month, sum) ->
            val count = monthlyCounts[month] ?: 1
            Triple(
                "%.3f".format(sum.first / count).toDouble(), // Format to 3 decimals
                "%.3f".format(sum.second / count).toDouble(),
                sum.third?.let { "%.3f".format(it / count).toDouble() } // Average Kd, handling null values
            )
        }

    }

}

