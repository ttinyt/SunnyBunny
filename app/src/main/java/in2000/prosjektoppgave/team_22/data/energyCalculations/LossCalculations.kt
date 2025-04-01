package in2000.prosjektoppgave.team_22.data.energyCalculations

import kotlin.math.cos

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

    fun applyLosses(
        irradiationData: Map<Int, Triple<Double, Double, Double?>>,
        tempMap: Map<Int, Double?>,
        cloudMap: Map<Int, Double?>,
        snowMap: Map<Int, Double?>,
        angle: Double
    ): Map<Int, Triple<Double, Double, Double?>> {
        return irradiationData.mapValues { (month, values) ->
            val temp = tempMap[month] ?: 25.0
            val cloudFraction = cloudMap[month] ?: 0.0
            val snowDepth = snowMap[month] ?: 0.0

            val losses = listOf(
                calculateTemperatureLoss(temp),
                calculateCloudLoss(cloudFraction),
                calculateSnowLoss(snowDepth),
                calculateAngleLoss(angle)
            ).filter { it != 0.0 }

            val totalLossFactor = 1 - (calculateTotalLoss(losses) / 100)

            Triple(
                values.first * totalLossFactor,
                values.second * totalLossFactor,
                values.third?.let { it * totalLossFactor }
            )
        }
    }

}