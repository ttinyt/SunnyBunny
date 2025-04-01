package in2000.prosjektoppgave.team_22.data.energyCalculations

import android.util.Log
import kotlin.math.abs


object LossCalculations {
    private fun calculateTemperatureLoss(temp: Double): Double {
        val temperatureCoeff = -0.004 // PV temperature coefficient (-0.4% per °C)
        return (temp - 25) * temperatureCoeff
    }

    private fun calculateCloudLoss(cloudFraction: Double): Double {
        val maxLossCloud = 0.3 // max 30% loss at 100% cloud cover
        return cloudFraction * maxLossCloud
    }

    private fun calculateSnowLoss(snowDepth: Double): Double {
        val maxAnnualLoss = 0.02 // 2% årlig tap
        val dailyLoss = maxAnnualLoss / 365  // Fordelt daglig

        return when {
            snowDepth <= 5 -> dailyLoss * 30 * (snowDepth / 5)  // Skalerer fra 0% til 2% månedlig
            snowDepth <= 15 -> dailyLoss * 30 * (0.5 + (snowDepth - 5) / 20) // 1% - 2%
            else -> dailyLoss * 30  // Øvre grense på 2% månedlig
        }
    }


    private fun calculateAzimuthLoss(azimuth: Double): Double {
        val optimalAzimuth = 0.0 // South-facing (0°) is optimal
        val deviation = abs(azimuth - optimalAzimuth)  // Difference from South

        return when {
            deviation <= 2 -> 0.0  // No significant loss within ±10° of South
            deviation > 90 -> 0.35 // Around 35% loss at North-facing
            else -> (0.0025 * deviation * deviation) // Quadratic scaling with higher losses
        }
    }

    private fun calculateTotalLoss(losses: List<Double>): Double {
        var remainingEfficiency = 1.0
        for (loss in losses) {
            remainingEfficiency *= (1 - loss)
        }
        val totalLoss = 1 - remainingEfficiency
        Log.d("LossCalculations", "Total Loss: $totalLoss")
        return totalLoss  // Convert to percentage
    }

    fun applyLosses(
        irradiationData: Map<Int, Triple<Double, Double, Double?>>,
        tempMap: Map<Int, Double?>,
        cloudMap: Map<Int, Double?>,
        snowMap: Map<Int, Double?>,
        azimuth: Double
    ): Map<Int, Triple<Double, Double, Double?>> {
        return irradiationData.mapValues { (month, values) ->
            val temp = tempMap[month] ?: 25.0
            val cloudFraction = cloudMap[month] ?: 0.0
            val snowDepth = snowMap[month] ?: 0.0

            val losses = listOf(
                calculateTemperatureLoss(temp),
                calculateCloudLoss(cloudFraction),
                calculateSnowLoss(snowDepth),
                calculateAzimuthLoss(azimuth)
            ).filter { it != 0.0 }
            Log.d("LossCalculations", "Losses for month $month: $losses")
            val totalLossFactor = 1 - calculateTotalLoss(losses)
            Log.d("LossCalculations", "Total Loss Factor for month $month: $totalLossFactor")

            Triple(
                values.first * totalLossFactor,
                values.second * totalLossFactor,
                values.third?.let { it * totalLossFactor }
            )
        }
    }

}