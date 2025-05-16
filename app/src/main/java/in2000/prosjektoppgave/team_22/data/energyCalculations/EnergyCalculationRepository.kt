package in2000.prosjektoppgave.team_22.data.energyCalculations

import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.frost.MeanAirTemperatureMonthly
import in2000.prosjektoppgave.team_22.data.frost.MeanCloudAreaFractionMonthly
import in2000.prosjektoppgave.team_22.data.frost.MeanSurfaceSnowThicknessMonthly
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import kotlinx.coroutines.coroutineScope
import java.util.Locale

class EnergyCalculationRepository(
    private val monthlyIrradiationRepository: MonthlyIrradiationRepository,
    private val climateRepository: ClimateRepository
) {
    suspend fun monthlyEnergyOutput(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        angle: Double,
        peakPowerWp: Double,  // Installed power in Wp
        systemEfficiency: Double, // System efficiency (typically 80-90%)
        areal: Double,
        azimuth: Double
    ): Map<Int, Double> = coroutineScope {
        try {
            val peakPowerkWp = peakPowerWp / 1000
            val monthlyData = monthlyAverageIrradiationWithLosses(
                latitude, longitude, elevation, startyear, endyear, angle, azimuth
            )
            monthlyData.mapValues { (_, irradiation) ->
                val adjustedIrradiation = irradiation.coerceAtLeast(0.0)
                String.format(Locale.US, "%.3f", peakPowerkWp * adjustedIrradiation * areal * systemEfficiency).toDouble()
            }
        } catch (e: Exception) {
            println("Error fetching monthly energy output: ${e.message}")
            emptyMap()
        }
    }

    suspend fun monthlyAverageIrradiationWithLosses(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        angle: Double,
        azimuth: Double
    ): Map<Int, Double> = coroutineScope {
        try {
            climateRepository.getDataFromFrostDataSource(latitude, longitude)
            val weatherDataFrost = climateRepository.fetchWeatherDataFromFrostRepository()

            val irradiationData = monthlyIrradiationRepository.monthlyAverageIrradiation(
                latitude, longitude, elevation, startyear, endyear, angle
            )

            val tempMap = toMonthMap(weatherDataFrost.meanAirTemperatureMonthly)
            val cloudMap = toMonthMap(weatherDataFrost.meanCloudAreaFractionMonthly)
            val snowMap = toMonthMap(weatherDataFrost.meanSurfaceSnowThicknessMonthly)

            LossCalculations.applyLosses(
                irradiationData,
                tempMap,
                cloudMap,
                snowMap,
                angle,
                azimuth
            )
        } catch (e: Exception) {
            println("Error fetching monthly irradiation data: ${e.message}")
            emptyMap()
        }
    }

    private fun toMonthMap(monthlyData: Any?): Map<Int, Double?> {
        return when (monthlyData) {
            is MeanAirTemperatureMonthly -> mapOf(
                1 to monthlyData.january, 2 to monthlyData.february,
                3 to monthlyData.march, 4 to monthlyData.april,
                5 to monthlyData.may, 6 to monthlyData.june,
                7 to monthlyData.july, 8 to monthlyData.august,
                9 to monthlyData.september, 10 to monthlyData.october,
                11 to monthlyData.november, 12 to monthlyData.december
            )
            is MeanCloudAreaFractionMonthly -> mapOf(
                1 to monthlyData.january, 2 to monthlyData.february,
                3 to monthlyData.march, 4 to monthlyData.april,
                5 to monthlyData.may, 6 to monthlyData.june,
                7 to monthlyData.july, 8 to monthlyData.august,
                9 to monthlyData.september, 10 to monthlyData.october,
                11 to monthlyData.november, 12 to monthlyData.december
            )
            is MeanSurfaceSnowThicknessMonthly -> mapOf(
                1 to monthlyData.january, 2 to monthlyData.february,
                3 to monthlyData.march, 4 to monthlyData.april,
                5 to monthlyData.may, 6 to monthlyData.june,
                7 to monthlyData.july, 8 to monthlyData.august,
                9 to monthlyData.september, 10 to monthlyData.october,
                11 to monthlyData.november, 12 to monthlyData.december
            )
            else -> emptyMap()
        }
    }
}
