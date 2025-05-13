package in2000.prosjektoppgave.team_22.data

import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import timber.log.Timber

class MasterRepository {
    private val climateRepository = ClimateRepository()
    private val monthlyIrradiationRepository = MonthlyIrradiationRepository()
    private val energyCalculationRepository = EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)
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
        latitude: Double,
        elevation: Double): Double = panels.sumOf { panel ->
            getYearlyEnergyProduction(
                latitude = latitude,
                longitude = longitude,
                elevation = elevation,
                panel
            )
    }

    private suspend fun getYearlyEnergyProduction(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        panel: SavedPanel,
        ): Double {

        val monthlyPanelEnergy = energyCalculationRepository.monthlyEnergyOutput(
            latitude,
            longitude,
            elevation,
            startyear = 2018,
            endyear = 2023,
            panel.angle,
            peakPowerWp = 400.0,
            systemEfficiency = 0.85,
            panel.area,
            panel.direction
        )

        val energyCalculationRoof = monthlyPanelEnergy.values.sum()

        panel.yearlyPower = energyCalculationRoof
        return energyCalculationRoof
    }

/*
    suspend fun getAvgEnergyPrice(
        priceZone: String,
        year: String
    ): Double {
        return energyPriceRepository.yearAvgPrice(
            priceZone,
            year
        )
    }

 */

    suspend fun getAvgEnergyPrices(
        priceZone: String,
        year: String,
    ): MonthlyAvgPerYear {
        return energyPriceRepository.monthlyAvgPricesPerYear(
            priceZone,
            year,
        )
    }

    suspend fun adjustMoneyForMvaAndSupport(
        priceZone: String,
        price: Double,
        isResidency: Boolean,
    ) {
        val adjustedPrice = if (isResidency) {
            energyPriceRepository.subtractSupportYearly(
                priceZone,
                price)
        } else {
            energyPriceRepository.addMvaYearly(
                priceZone,
                price
            )
        }
        adjustedPrice
    }

//    suspend fun getYearlyAvgPrice(
//        priceZone: String,
//        year: String,
//        prices: MonthlyAvgPerYear
//    ): Double {
//        return energyPriceRepository.yearAvgPrice(priceZone, prices)
//    }

    /*suspend fun subtractSupport(
        priceZone: String,

    )*/

//    suspend fun getMonthlyMoneySaved(
//        priceZone: String,
//        year: String,
//        isResidency: Boolean
//    ): Double {
//
//        return energyPriceRepository.monthlyAvgPricesPerYear(
//            priceZone,
//            year,
//            isResidency
//        )
//    }



}