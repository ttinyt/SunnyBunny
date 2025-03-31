package in2000.prosjektoppgave.team_22.data.photovoltaic

import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.frost.WeatherDataFrost
import kotlinx.coroutines.coroutineScope
import kotlin.math.cos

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

    suspend fun monthlyAverageIrradiationWithLosses(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        selectrad: Int,
        angle: Double, //=slope
        d2g: Int, // diffuse to global irr
    ): Map<Int, Triple<Double, Double, Double?>> = coroutineScope {
        try {
            // Fetch weather data from Frost API
            var weatherDataFrost = WeatherDataFrost()
            ApiInitializer

            val climateRepository = ClimateRepository() // Create instance
            climateRepository.getDataFromFrostDataSource(latitude, longitude)
            weatherDataFrost = climateRepository.fetchWeatherDataFromFrostRepository()


            val data = monthlyAverageIrradiation(
                latitude, longitude, elevation, startyear, endyear, selectrad, angle, d2g
            )

            val tempMap: Map<Int, Double?> = mapOf(
                1 to weatherDataFrost.meanAirTemperatureMonthly?.january, 2 to weatherDataFrost.meanAirTemperatureMonthly?.february,
                3 to weatherDataFrost.meanAirTemperatureMonthly?.march, 4 to weatherDataFrost.meanAirTemperatureMonthly?.april,
                5 to weatherDataFrost.meanAirTemperatureMonthly?.may, 6 to weatherDataFrost.meanAirTemperatureMonthly?.june,
                7 to weatherDataFrost.meanAirTemperatureMonthly?.july, 8 to weatherDataFrost.meanAirTemperatureMonthly?.august,
                9 to weatherDataFrost.meanAirTemperatureMonthly?.september, 10 to weatherDataFrost.meanAirTemperatureMonthly?.october,
                11 to weatherDataFrost.meanAirTemperatureMonthly?.november, 12 to weatherDataFrost.meanAirTemperatureMonthly?.december
            )

            val cloudMap: Map<Int, Double?> = mapOf(
                1 to weatherDataFrost.meanCloudAreaFractionMonthly?.january, 2 to weatherDataFrost.meanCloudAreaFractionMonthly?.february,
                3 to weatherDataFrost.meanCloudAreaFractionMonthly?.march, 4 to weatherDataFrost.meanCloudAreaFractionMonthly?.april,
                5 to weatherDataFrost.meanCloudAreaFractionMonthly?.may, 6 to weatherDataFrost.meanCloudAreaFractionMonthly?.june,
                7 to weatherDataFrost.meanCloudAreaFractionMonthly?.july, 8 to weatherDataFrost.meanCloudAreaFractionMonthly?.august,
                9 to weatherDataFrost.meanCloudAreaFractionMonthly?.september, 10 to weatherDataFrost.meanCloudAreaFractionMonthly?.october,
                11 to weatherDataFrost.meanCloudAreaFractionMonthly?.november, 12 to weatherDataFrost.meanCloudAreaFractionMonthly?.december
            )

            val snowMap: Map<Int, Double?> = mapOf(
                1 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.january, 2 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.february,
                3 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.march, 4 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.april,
                5 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.may, 6 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.june,
                7 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.july, 8 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.august,
                9 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.september, 10 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.october,
                11 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.november, 12 to weatherDataFrost.meanSurfaceSnowThicknessMonthly?.december
            )

            data.mapValues { (month, values) ->
                val temp = tempMap[month] ?: 25.0
                val cloudFraction = cloudMap[month] ?: 0.0
                val snowDepth = snowMap[month] ?: 0.0

                val lossTemp = calculateTemperatureLoss(temp)
                val lossCloud = calculateCloudLoss(cloudFraction)
                val lossSnow = calculateSnowLoss(snowDepth)
                val lossAngle = calculateAngleLoss(angle)

                val losses = listOf(lossTemp, lossCloud, lossSnow, lossAngle).filter { it != 0.0 }
                val totalLossFactor = 1 - (calculateTotalLoss(losses) / 100)

                Triple(
                    values.first * totalLossFactor,
                    values.second * totalLossFactor,
                    values.third?.let { it * totalLossFactor }
                )
            }
        } catch (e: Exception) {
            println("Error fetching monthly irradiation data: ${e.message}")
            emptyMap()
        }
    }

    private fun calculateTemperatureLoss(temp: Double): Double {
        val temperatureCoeff = -0.004 // PV temperature coefficient (-0.4% per °C)
        return (temp - 25) * temperatureCoeff
    }

    private fun calculateCloudLoss(cloudFraction: Double): Double {
        val maxLossCloud = 0.3 // max 30% loss at 100% cloud cover
        return cloudFraction * maxLossCloud
    }

    private fun calculateSnowLoss(snowDepth: Double): Double {
        val snowThreshold = 10.0 // snow loss if snow depth > 10 cm
        val snowFactor = 0.2 // 20% loss if snow cover
        return if (snowDepth > snowThreshold) snowFactor else 0.0
    }

    private fun calculateAngleLoss(angle: Double): Double {
        return 1 - cos(Math.toRadians(angle))
    }

    private fun calculateTotalLoss(losses: List<Double>): Double {
        var remainingEfficiency = 1.0
        for (loss in losses) {
            remainingEfficiency *= (1 - loss)
        }
        val totalLoss = 1 - remainingEfficiency
        return totalLoss * 100  // Convert to percentage
    }



    suspend fun yearlyEnergyOutput(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        selectrad: Int,
        angle: Double, //=slope
        d2g: Int, // diffuse to global irr
        peakPowerWp: Double,  // Installert effekt i Wp
        systemEfficiency: Double, // Systemeffektivitet (80-90% typisk)
        areal: Double
    ): Double = coroutineScope {
        try {
            val monthlyData = monthlyAverageIrradiationWithLosses(latitude, longitude, elevation, startyear, endyear, selectrad, angle, d2g)
            var annualEnergy = 0.0
            for ((_, values) in monthlyData) {
                val monthlyEnergy = (peakPowerWp / 1000) * values.second * systemEfficiency * areal * 30 // Approximate days in a month
                annualEnergy += monthlyEnergy
            }
            annualEnergy
        } catch (e: Exception) {
            println("Error fetching yearly energy output: ${e.message}")
            0.0
        }
    }

}

