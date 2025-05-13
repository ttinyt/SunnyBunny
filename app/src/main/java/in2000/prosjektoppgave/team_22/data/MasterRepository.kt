package in2000.prosjektoppgave.team_22.data

import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceRepository
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import timber.log.Timber

class MasterRepository {
    private val climateRepository = ClimateRepository()
    private val monthlyIrradiationRepository = MonthlyIrradiationRepository()
    private val energyCalculationRepository =
        EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)
    private val energyPriceRepository = EnergyPriceRepository()
    private val powerZoneLocator = PowerZoneLocator()

    /* Changed Init block to a function because if the user had no internet from the beginning the app would crash because the it would try and
       fetch the FrostAPI. And Since it does that with no internet the app crashes. Thus I have made it into a function and initialized it
       in MapViewModel
    */
    fun initializeFrostApi() {
        try {
            ApiInitializer
        } catch (e: Exception) {
            Timber.tag("MasterRepository").w(e, "Frost API init failed (no internet?)")
        }
    }

    // Function that returns powerzone of a given location as a String. Ex "N01".
    fun getPowerZone(latitude: Double, longitude: Double): String {
        return powerZoneLocator.findZone(latitude, longitude)
    }

    suspend fun calculateYearlyEnergyProductionAllPanels(
        panels: MutableList<SavedPanel>,
        longitude: Double,
        latitude: Double): Double = panels.sumOf { panel ->
        calculateMonthlyEnergyAndPriceAllPanels(
            panel = panel,
            latitude  = latitude,
            longitude = longitude,
            isResidency = true
        )
    }

    suspend fun calculateMonthlyEnergyAndPriceAllPanels(
        panels: List<SavedPanel>,
        longitude: Double,
        latitude: Double,
        isResidency: Boolean
    ): Pair<Map<Int, Double>, Map<Int, Double>> {
        val powerZone = getPowerZone(latitude, longitude)
        val totalMonthlyEnergy = mutableMapOf<Int, Double>()
        val totalMonthlyPrice = mutableMapOf<Int, Double>()

        panels.forEach { panel ->
            val monthlyEnergy = energyCalculationRepository.monthlyEnergyOutput(
                latitude = latitude,
                longitude = longitude,
                elevation = 80.0,
                startyear = 2008,
                endyear = 2023,
                angle = panel.angle,
                peakPowerWp = 400.0,
                systemEfficiency = 0.85,
                areal = panel.area,
                azimuth = panel.direction
            )

            val monthlyPrice = energyPriceRepository.monthlyAvgPricesPerYear(
                powerZone,
                year= "2025",
                isResidency
            )

            monthlyEnergy.forEach { (month, energy) ->
                val pricePerKWh = when (month) {
                    in 1..12 -> monthlyPrice(month)
                    else -> 0.0
                }
                totalMonthlyEnergy[month] = (totalMonthlyEnergy[month] ?: 0.0) + energy
                totalMonthlyPrice[month] =
                    (totalMonthlyPrice[month] ?: 0.0) + (energy * pricePerKWh)
            }
        }

        return Pair(totalMonthlyEnergy, totalMonthlyPrice)
    }

}

//    private suspend fun getYearlyEnergyProduction(
//        latitude: Double,
//        longitude: Double,
//        //elevation: Double,
//        panel: SavedPanel
//    ): Double {
//        val energyCalculationRoof = energyCalculationRepository.monthlyEnergyOutput(
//            latitude,
//            longitude,
//            elevation = 80.0,
//            startyear = 2018,
//            endyear = 2023,
//            panel.angle,
//            peakPowerWp = 400.0,
//            systemEfficiency = 0.85,
//            panel.area,
//            panel.direction
//        )
//        panel.yearlyPower = energyCalculationRoof.values.sum()
//        return panel.yearlyPower
//    }
//
//
//    suspend fun getMonthlyAvgPrice(
//        priceZone: String,
//        year: String
//    ): Double {
//        return energyPriceRepository.monthlyAvgPricesPerYear(
//            priceZone,
//            year
//        )
//    }

