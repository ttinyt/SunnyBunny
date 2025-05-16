package in2000.prosjektoppgave.team_22.data.energyCalculations

import kotlin.math.abs
import kotlin.math.pow

object LossCalculations {

    // Calculates temperature loss based on deviation from nominal temp (25°C)
    private fun calculateTemperatureLoss(temp: Double): Double {
        val temperatureCoeff = -0.004 // PV temperature coefficient (-0.4% per °c)
        return (temp - 25) * temperatureCoeff
    }

    // Adjusts irradiance based on cloud cover using a polynomial model
    private fun adjustIrradianceForClouds(irradiance: Double, cloudFraction: Double?): Double {
        val fF = (cloudFraction ?: 4.0) / 8.0  // Normalize cloud fraction (default = 0.5)
        val cloudFactor = 1 - (0.75 * fF * fF * fF)  // Scaling factor (0.25 to 1.0)
        return irradiance * cloudFactor
    }

    // Calculates snow loss, factoring in snow depth and temperature's effect on melt-off
    private fun calculateSnowLoss(snowDepth: Double, temperature: Double): Double {
        val maxAnnualLoss = 0.02 // 2% yearly loss
        val dailyLoss = maxAnnualLoss / 365  // Daily loss

        // Polynomial-based loss calculation
        val baseLoss = when {
            snowDepth <= 5 -> dailyLoss * 30 * (snowDepth / 5)  // Linearly scales from 0-1x dailyLoss (i.e., 0%–1%) for snow depths 0–5 cm
            snowDepth <= 15 -> dailyLoss * 30 * (0.5 + (snowDepth - 5) / 15.0) //from 1-2x dailyLoss for 5–15 cm
            snowDepth <= 30 -> dailyLoss * 30 * (1 + ((snowDepth - 15) / 15.0).pow(1.5)) //nonlinearly from 2-3.5x for 15–30 cm
            snowDepth <= 50 -> dailyLoss * 30 * (1.5 + ((snowDepth - 30) / 20.0).pow(1.8)) //nonlinearly from 3.5-5x for 30–50 cm
            else -> dailyLoss * 30 * 5  // Cap at 5 x dailyLoss for >50 cm
        }

        // Reduce loss if temperature is above freezing
        val tempFactor = if (temperature > 0) 1 - (temperature / 20.0) else 1.0

        return baseLoss * tempFactor
    }

    // Calculates azimuth loss adjusted by tilt
    private fun calculateAzimuthLoss(azimuth: Double, tilt: Double): Double {
        val optimalAzimuth = 180.0 // South-facing (180°) is optimal
        val deviation = abs(azimuth - optimalAzimuth)  // Difference from South

        // Determine efficiency penalty for north-facing modules
        val northFacingPenalty = when {
            tilt <= 10 -> 0.08 // Shallow roofs
            tilt <= 20 -> 0.16 // Moderate roofs
            tilt <= 30 -> 0.29 // Steeper roofs
            else -> 0.57 // Very steep roofs
        }

        return when {
            deviation <= 2 -> 0.0  // No significant loss within ±2° of South
            deviation > 90 -> northFacingPenalty.coerceAtMost(0.5) // Cap north-facing loss at 50%
            else -> (0.0025 * deviation * deviation).coerceAtMost(0.7) // Quadratic scaling with cap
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
        irradiationData: Map<Int, Double>,
        tempMap: Map<Int, Double?>,
        cloudMap: Map<Int, Double?>,
        snowMap: Map<Int, Double?>,
        azimuth: Double,
        tilt: Double
    ): Map<Int, Double> {
        return irradiationData.mapValues { (month, values) ->
            val temp = tempMap[month] ?: 0.4 // Median temperature ( 0.4°C in Norway)
            val cloudFraction = cloudMap[month] ?: 3.0  // Default medium cloud cover (3/8)
            val snowDepth = snowMap[month] ?: 0.0

            // Adjust irradiance using cloud cover model
            val adjustedIrradiance = adjustIrradianceForClouds(values, cloudFraction)

            // Calculate losses
            val losses = listOf(
                calculateTemperatureLoss(temp),
                calculateSnowLoss(snowDepth, temp),
                calculateAzimuthLoss(azimuth, tilt)
            ).filter { it != 0.0 }

            val totalLossFactor = 1 - calculateTotalLoss(losses)

            adjustedIrradiance * totalLossFactor
        }
    }
}
