package in2000.prosjektoppgave.team_22.data.energyCalculations

import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.frost.MeanAirTemperatureMonthly
import in2000.prosjektoppgave.team_22.data.frost.MeanCloudAreaFractionMonthly
import in2000.prosjektoppgave.team_22.data.frost.MeanSurfaceSnowThicknessMonthly
import in2000.prosjektoppgave.team_22.data.frost.WeatherDataFrost
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import kotlinx.coroutines.coroutineScope
import java.util.Locale

/**
 * Repository for calculating energy-related data, specifically for photovoltaic systems.
 *
 * This class provides functionality to calculate the yearly energy output and monthly
 * average irradiation with losses based on various parameters.
 *
 * @param monthlyIrradiationRepository Repository for fetching monthly irradiation data.
 * @param climateRepository Repository for fetching climate data.
 */
class EnergyCalculationRepository(
    private val monthlyIrradiationRepository: MonthlyIrradiationRepository,
    private val climateRepository: ClimateRepository
) {

    /**
     * Calculates the yearly energy output of a photovoltaic system.
     *
     * @param latitude The latitude of the location.
     * @param longitude The longitude of the location.
     * @param elevation The elevation of the location.
     * @param startYear The start year for data consideration.
     * @param endYear The end year for data consideration.
     * @param radiationSelection The radiation selection parameter.
     * @param panelAngle The angle/slope of the photovoltaic panel.
     * @param diffuseToGlobalRatio The diffuse to global irradiation ratio.
     * @param peakPowerWp The peak power of the system in Wp.
     * @param systemEfficiency The system efficiency percentage.
     * @param panelArea The area of the photovoltaic panels.
     * @param panelAzimuth The azimuth angle of the photovoltaic panel.
     * @return The calculated yearly energy output in kWh.
     */
    suspend fun calculateYearlyEnergyOutput(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startYear: Int,
        endYear: Int,
        radiationSelection: Int,
        panelAngle: Double,
        diffuseToGlobalRatio: Int,
        peakPowerWp: Double,
        systemEfficiency: Double,
        panelArea: Double,
        panelAzimuth: Double
    ): Double = coroutineScope {
        try {
            val peakPowerkWp = convertWpToKwp(peakPowerWp)
            val monthlyIrradiationData = calculateMonthlyIrradiationWithLosses(
                latitude, longitude, elevation, startYear, endYear, radiationSelection, panelAngle, diffuseToGlobalRatio, panelAzimuth
            )
            calculateTotalYearlyEnergy(monthlyIrradiationData, peakPowerkWp, panelArea, systemEfficiency)
        } catch (e: Exception) {
            println("Error calculating yearly energy output: ${e.message}")
            0.0 // Return 0.0 in case of an error
        }
    }

    /**
     * Calculates the total yearly energy output based on monthly irradiation data.
     *
     * @param monthlyIrradiationData The monthly irradiation data.
     * @param peakPowerkWp The peak power of the system in kWp.
     * @param panelArea The area of the photovoltaic panels.
     * @param systemEfficiency The system efficiency.
     * @return The total yearly energy output.
     */
    private fun calculateTotalYearlyEnergy(
        monthlyIrradiationData: Map<Int, Triple<Double, Double, Double?>>,
        peakPowerkWp: Double,
        panelArea: Double,
        systemEfficiency: Double
    ): Double {
        return monthlyIrradiationData.values.sumOf { (_, monthlyIrradiation, _) ->
            val correctedIrradiation = monthlyIrradiation.coerceAtLeast(0.0)
            peakPowerkWp * correctedIrradiation * panelArea * systemEfficiency
        }.formatToThreeDecimals()
    }

    /**
     * Converts peak power from Wp to kWp.
     *
     * @param peakPowerWp The peak power in Wp.
     * @return The peak power in kWp.
     */
    private fun convertWpToKwp(peakPowerWp: Double): Double {
        return peakPowerWp / 1000
    }

    /**
     * Calculates the monthly average irradiation with losses for a given location and system configuration.
     *
     * @param latitude The latitude of the location.
     * @param longitude The longitude of the location.
     * @param elevation The elevation of the location.
     * @param startYear The start year for data consideration.
     * @param endYear The end year for data consideration.
     * @param radiationSelection The radiation selection parameter.
     * @param panelAngle The angle/slope of the photovoltaic panel.
     * @param diffuseToGlobalRatio The diffuse to global irradiation ratio.
     * @param panelAzimuth The azimuth angle of the photovoltaic panel.
     * @return A map where keys are month numbers (1-12) and values are triples containing:
     *         - globalIrradiation: The average global irradiation for the month.
     *         - irradiationOnAngledPlane: The average irradiation on the angled plane for the month.
     *         - optionalLoss: An optional value representing losses for the month.
     */
    suspend fun calculateMonthlyIrradiationWithLosses(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startYear: Int,
        endYear: Int,
        radiationSelection: Int,
        panelAngle: Double,
        diffuseToGlobalRatio: Int,
        panelAzimuth: Double
    ): Map<Int, Triple<Double, Double, Double?>> = coroutineScope {
        try {
            // Fetch weather and climate data
            climateRepository.getDataFromFrostDataSource(latitude, longitude)
            val weatherDataFrost = climateRepository.fetchWeatherDataFromFrostRepository()

            // Fetch monthly average irradiation data
            val irradiationData = monthlyIrradiationRepository.monthlyAverageIrradiation(
                latitude, longitude, elevation, startYear, endYear, radiationSelection, panelAngle, diffuseToGlobalRatio
            )

            // Apply losses to the irradiation data
            applyLossesAndReturnData(irradiationData, weatherDataFrost, panelAzimuth)
        } catch (e: Exception) {
            println("Error fetching monthly irradiation data: ${e.message}")
            emptyMap() // Return an empty map in case of an error
        }
    }

    /**
     * Applies losses to the irradiation data and returns the result.
     *
     * @param irradiationData The irradiation data.
     * @param weatherDataFrost The weather data from the Frost API.
     * @param panelAzimuth The azimuth of the panel.
     * @return The irradiation data with losses applied.
     */
    private fun applyLossesAndReturnData(
        irradiationData: Map<Int, Triple<Double, Double, Double?>>,
        weatherDataFrost: WeatherDataFrost,
        panelAzimuth: Double
    ): Map<Int, Triple<Double, Double, Double?>> {
        val monthlyTemperatureMap = createMonthlyMap(weatherDataFrost.meanAirTemperatureMonthly)
        val monthlyCloudMap = createMonthlyMap(weatherDataFrost.meanCloudAreaFractionMonthly)
        val monthlySnowMap = createMonthlyMap(weatherDataFrost.meanSurfaceSnowThicknessMonthly)

        return LossCalculations.applyLosses(
            irradiationData,
            monthlyTemperatureMap,
            monthlyCloudMap,
            monthlySnowMap,
            panelAzimuth
        )
    }

    /**
     * Helper function to create a map of month number to value from the different monthly data objects.
     *
     * @param monthlyData The monthly data object to extract data from (MeanAirTemperatureMonthly, MeanCloudAreaFractionMonthly, MeanSurfaceSnowThicknessMonthly).
     * @return A map where keys are month numbers (1-12) and values are the corresponding data values.
     */
    private fun createMonthlyMap(monthlyData: Any?): Map<Int, Double?> {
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

    /**
     * Extension function to format a Double to three decimal places.
     *
     * @return The formatted Double as a Double.
     */
    private fun Double.formatToThreeDecimals(): Double {
        return String.format(Locale.US, "%.3f", this).toDouble()
    }
}