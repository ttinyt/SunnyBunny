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
        elevation: Double): Map<Int, Double> {

            val list : MutableList<Map<Int, Double>> = mutableListOf()
            panels.forEach {
                list.add(
                    getMonthlyEnergyProduction(
                        latitude = latitude,
                        longitude = longitude,
                        elevation = elevation,
                        panel = it
                    )
                )
            }

            return list.flatMap { it.entries }
                .groupBy({ it.key }, { it.value })
                .mapValues { it.value.sum() }
    }


    private suspend fun getYearlyEnergyProduction(
        monthlyEnergy: Map<Int, Double>
    ): Double {
        return monthlyEnergy.values.sum()
    }


    private suspend fun getMonthlyEnergyProduction(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        panel: SavedPanel,
        ): Map<Int, Double> {

        val monthlyPanelEnergy = energyCalculationRepository.monthlyEnergyOutput(
            latitude,
            longitude,
            elevation,
            startyear = 2008,
            endyear = 2023,
            panel.angle,
            peakPowerWp = 400.0,
            systemEfficiency = 0.85,
            panel.area,
            panel.direction
        )
        panel.yearlyPower =  monthlyPanelEnergy.values.sum()
        return monthlyPanelEnergy
    }

//
//private suspend fun getYearlyMoneySaved(
//    panel: SavedPanel,
//    priceZone: String,
//    monthlyPanelEnergy: Map<Int, Double>,
//):  {
//
//    // Multiply energy output by price for each month
//    return monthlyPanelEnergy.mapValues { (month, energy) ->
//        energy * when (month) {
//            1 -> monthlyAvgPrices.jan
//            2 -> monthlyAvgPrices.feb
//            3 -> monthlyAvgPrices.mar
//            4 -> monthlyAvgPrices.apr
//            5 -> monthlyAvgPrices.may
//            6 -> monthlyAvgPrices.jun
//            7 -> monthlyAvgPrices.jul
//            8 -> monthlyAvgPrices.aug
//            9 -> monthlyAvgPrices.sep
//            10 -> monthlyAvgPrices.oct
//            11 -> monthlyAvgPrices.nov
//            12 -> monthlyAvgPrices.dec
//            else -> 0.0
//        }
//    }
//}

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
//
    suspend fun getAvgEnergyPrices(
        priceZone: String,
        year: String,
    ): MonthlyAvgPerYear {
        return energyPriceRepository.monthlyAvgPricesPerYear(
            priceZone,
            year,
        )
    }
//
    suspend fun adjustMoneyForSupport(
        priceZone: String,
        price: Double,
        isResidency: Boolean,
    ):Double {
        return if (isResidency) {
            energyPriceRepository.subtractSupportYearly(
                priceZone,
                price
            )
        } else {
            price
        }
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