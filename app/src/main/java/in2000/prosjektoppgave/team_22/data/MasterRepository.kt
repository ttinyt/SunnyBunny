package in2000.prosjektoppgave.team_22.data

import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear

class MasterRepository {
    private val climateRepository = ClimateRepository()
    private val monthlyIrradiationRepository = MonthlyIrradiationRepository()
    private val energyCalculationRepository = EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)
    private val energyPriceRepository = EnergyPriceRepository()

    init {
        ApiInitializer // Ensure Frost API is initialized
    }

    suspend fun getYearlyEnergyProduction(
        latitude: Double,
        longitude: Double,
        //elevation: Double,
        angle: Double, //=slope
        areal: Double,
        azimuth: Double// Area in m²
    ): Double {

        return energyCalculationRepository.calculateYearlyEnergyOutput(
            latitude,
            longitude,
            elevation = 80.0,
            startYear = 2018,
            endYear = 2023,
            radiationSelection = 1,
            panelAngle = angle,
            diffuseToGlobalRatio = 1,
            peakPowerWp = 400.0,
            systemEfficiency = 0.85,
            panelArea = areal,
            panelAzimuth = azimuth
        )
    }
    suspend fun getAvgEnergyPrice(
        priceZone: String,
        year: String
    ): Double {
        return energyPriceRepository.getAverageYearlyPrice(
            priceZone,
            year
        )
    }
}

