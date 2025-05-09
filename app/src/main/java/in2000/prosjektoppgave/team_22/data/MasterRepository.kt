package in2000.prosjektoppgave.team_22.data

import android.util.Log
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear
import in2000.prosjektoppgave.team_22.data.room.SavedPanel

class MasterRepository {
    private val climateRepository = ClimateRepository()
    private val monthlyIrradiationRepository = MonthlyIrradiationRepository()
    private val energyCalculationRepository = EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)
    private val energyPriceRepository = EnergyPriceRepository()

    /* Changed Init block to a function because if the user had no internet from the beginning the app would crash because the it would try and
       fetch the FrostAPI. And Since it does that with no internet the app crashes. Thus I have made it into a function and initialized it
       in MapViewModel
    */
    fun initializeFrostApi() {
        try {
            ApiInitializer
        } catch (e: Exception) {
            Log.w("MasterRepository", "Frost API init failed (no internet?)", e)
        }
    }

    suspend fun calculateYearlyEnergyProductionAllPanels(
        panels: MutableList<SavedPanel>,
        longitude: Double,
        latitude: Double): Double = panels.sumOf { panel ->
        getYearlyEnergyProduction(
            latitude  = latitude,
            longitude = longitude,
            panel = panel
        )
    }

    //alt version
    suspend fun getYearlyEnergyProduction(
        latitude: Double,
        longitude: Double,
        //elevation: Double,
        panel: SavedPanel
    ): Double {
        val energyCalculationRoof = energyCalculationRepository.yearlyEnergyOutput(
            latitude,
            longitude,
            elevation = 80.0,
            startyear = 2018,
            endyear = 2023,
            selectrad = 1,
            panel.angle,
            d2g = 1,
            peakPowerWp = 400.0,
            systemEfficiency = 0.85,
            panel.area,
            panel.direction
        )
        panel.yearlyPower = energyCalculationRoof
        return energyCalculationRoof
    }

    /*

    suspend fun getYearlyEnergyProduction(
        latitude: Double,
        longitude: Double,
        //elevation: Double,
        angle: Double, //=slope
        areal: Double,
        azimuth: Double// Area in m²
    ): Double {

        return energyCalculationRepository.yearlyEnergyOutput(
            latitude,
            longitude,
            elevation = 80.0,
            startyear = 2018,
            endyear = 2023,
            selectrad = 1,
            angle,
            d2g = 1,
            peakPowerWp = 400.0,
            systemEfficiency = 0.85,
            areal,
            azimuth
        )
    }
    */
    suspend fun getAvgEnergyPrice(
        priceZone: String,
        year: String
    ): Double {
        return energyPriceRepository.yearlyAvg(
            priceZone,
            year
        )
    }
}