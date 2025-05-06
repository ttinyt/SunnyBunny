package in2000.prosjektoppgave.team_22.data.energyCalculations

import kotlin.math.abs
import kotlin.math.pow

object LossCalculations {

    private fun calculateTemperatureLoss(temp: Double): Double {
        val temperatureCoeff = -0.004 // PV temperature coefficient (-0.4% per °C)
        return (temp - 25) * temperatureCoeff
    }

    private fun adjustIrradianceForClouds(irradiance: Double, cloudFraction: Double?): Double {
        val fF = (cloudFraction ?: 4.0) / 8.0  // Normalize cloud fraction (default = 0.5)
        val cloudFactor = 1 - (0.75 * fF * fF * fF)  // Scaling factor (0.25 to 1.0)
        return irradiance * cloudFactor
    }

    private fun calculateSnowLoss(snowDepth: Double, temperature: Double): Double {
        val maxAnnualLoss = 0.02 // 2% yearly loss
        val dailyLoss = maxAnnualLoss / 365  // Daily loss

        // Polynomial-based loss calculation
        val baseLoss = when {
            snowDepth <= 5 -> dailyLoss * 30 * (snowDepth / 5)  // Scale from 0% to 2% monthly
            snowDepth <= 15 -> dailyLoss * 30 * (0.5 + (snowDepth - 5) / 15.0) // 1% - 2%
            snowDepth <= 30 -> dailyLoss * 30 * (1 + ((snowDepth - 15) / 15.0).pow(1.5)) // 2% - 3.5%
            snowDepth <= 50 -> dailyLoss * 30 * (1.5 + ((snowDepth - 30) / 20.0).pow(1.8)) // 3.5% - 5%
            else -> dailyLoss * 30 * 5  // Cap at 5%
        }

        // Reduce loss if temperature is above freezing
        val tempFactor = if (temperature > 0) 1 - (temperature / 20.0) else 1.0

        return baseLoss * tempFactor
    }


    private fun calculateAzimuthLoss(azimuth: Double): Double {
        val optimalAzimuth = 0.0 // South-facing (0°) is optimal
        val deviation = abs(azimuth - optimalAzimuth)  // Difference from South

        return when {
            deviation <= 2 -> 0.0  // No significant loss within ±10° of South
            deviation <= 15 -> 0.01  // small deviations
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
        val cappedLoss = totalLoss.coerceAtMost(0.9)  // Cap at 90% loss max
        return cappedLoss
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
            val cloudFraction = cloudMap[month] ?: 4.0  // Default medium cloud cover (4/8)
            val snowDepth = snowMap[month] ?: 0.0

            // Adjust irradiance using cloud cover model
            val adjustedIrradiance = adjustIrradianceForClouds(values.first, cloudFraction)

            // Calculate losses


            val losses = listOf(
                calculateTemperatureLoss(temp),
                calculateSnowLoss(snowDepth, temp),
                calculateAzimuthLoss(azimuth)
            ).filter { it != 0.0 }

            val totalLossFactor = 1 - calculateTotalLoss(losses)

            Triple(
                adjustedIrradiance * totalLossFactor, // irradiance
                values.second * totalLossFactor, // Irradiance on angle
                values.third?.let { it * totalLossFactor } // Diffuse ratio
            )
        }
    }
}
