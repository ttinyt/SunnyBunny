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
        areal: Double,
        azimuth: Double
    ): Double = coroutineScope {
        try {
            val peakPowerkWp = peakPowerWp / 1000
            val monthlyData = monthlyAverageIrradiationWithLosses(
                latitude, longitude, elevation, startyear, endyear, selectrad, angle, d2g, azimuth
            )
            var annualEnergy = 0.0
            for ((_, values) in monthlyData) { // values.second is the monthly irradiation value on angled plane
                val monthlyIrradiation = values.second.coerceAtLeast(0.0)
                val monthlyEnergy = peakPowerkWp * monthlyIrradiation * areal * systemEfficiency
                annualEnergy += monthlyEnergy
            }
            String.format(Locale.US, "%.3f", annualEnergy).toDouble()
        } catch (e: Exception) {
            println("Error fetching yearly energy output: ${e.message}")
            0.0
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
        azimuth: Double
    ): Map<Int, Triple<Double, Double, Double?>> = coroutineScope {
        try {
            climateRepository.getDataFromFrostDataSource(latitude, longitude)
            val weatherDataFrost = climateRepository.fetchWeatherDataFromFrostRepository()

            val irradiationData = monthlyIrradiationRepository.monthlyAverageIrradiation(
                latitude, longitude, elevation, startyear, endyear, selectrad, angle, d2g
            )

            val tempMap = toMonthMap(weatherDataFrost.meanAirTemperatureMonthly)
            val cloudMap = toMonthMap(weatherDataFrost.meanCloudAreaFractionMonthly)
            val snowMap = toMonthMap(weatherDataFrost.meanSurfaceSnowThicknessMonthly)



            LossCalculations.applyLosses(
                irradiationData,
                tempMap,
                cloudMap,
                snowMap,
                azimuth
            )
        } catch (e: Exception) {
            println("Error fetching monthly irradiation data: ${e.message}")
            emptyMap()
        }

    }

    fun toMonthMap(monthlyData: Any?): Map<Int, Double?> {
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
