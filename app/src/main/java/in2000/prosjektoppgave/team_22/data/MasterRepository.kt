package in2000.prosjektoppgave.team_22.data

import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository

class MasterRepository {
    private val climateRepository = ClimateRepository()
    private val monthlyIrradiationRepository = MonthlyIrradiationRepository()
    private val energyCalculationRepository = EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)

    init {
        ApiInitializer // Ensure Frost API is initialized
    }

    suspend fun getYearlyEnergyProduction(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        startyear: Int,
        endyear: Int,
        selectrad: Int,
        angle: Double, //=slope
        d2g: Int, //diffuse to global irr
        peakPowerWp: Double, // Installed power in Wp
        systemEfficiency: Double, // System efficiency (80-90% typical)
        areal: Double // Area in m²
    ): Double {
        return energyCalculationRepository.yearlyEnergyOutput(
            latitude,
            longitude,
            elevation,
            startyear,
            endyear,
            selectrad,
            angle,
            d2g,
            peakPowerWp,
            systemEfficiency,
            areal
        )
    }
}