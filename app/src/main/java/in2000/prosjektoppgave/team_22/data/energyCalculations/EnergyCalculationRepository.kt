package in2000.prosjektoppgave.team_22.data.energyCalculations

import android.util.Log
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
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
            val monthlyData = monthlyAverageIrradiationWithLosses(latitude, longitude, elevation, startyear, endyear, selectrad, angle, d2g, azimuth)
            Log.d("EnergyCalculationRepository", "Monthly data: $monthlyData")
            var annualEnergy = 0.0
            for ((_, values) in monthlyData) { // values.seond is the monthly irradiation value on angled plane
                val monthlyIrradiation = values.second.coerceAtLeast(0.0)
                val monthlyEnergy = peakPowerkWp * monthlyIrradiation * areal * systemEfficiency
                annualEnergy += monthlyEnergy
            }
            Log.d("EnergyCalculationRepository", "Yearly energy output: $annualEnergy")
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
}