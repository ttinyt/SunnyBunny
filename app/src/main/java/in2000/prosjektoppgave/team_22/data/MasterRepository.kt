package in2000.prosjektoppgave.team_22.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import in2000.prosjektoppgave.team_22.data.energyCalculations.EnergyCalculationRepository
import in2000.prosjektoppgave.team_22.data.frost.ApiInitializer
import in2000.prosjektoppgave.team_22.data.frost.ClimateRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.EnergyPriceRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear
import in2000.prosjektoppgave.team_22.data.photovoltaic.MonthlyIrradiationRepository
import in2000.prosjektoppgave.team_22.data.room.FavoriteRepository
import in2000.prosjektoppgave.team_22.data.room.SavedFavorite
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import kotlinx.coroutines.flow.StateFlow
import timber.log.Timber
import javax.inject.Inject

class MasterRepository @Inject constructor(
    @ApplicationContext private val appcontext: Context
)  {
    private val climateRepository = ClimateRepository()
    private val monthlyIrradiationRepository = MonthlyIrradiationRepository()
    private val energyCalculationRepository = EnergyCalculationRepository(monthlyIrradiationRepository, climateRepository)
    private val energyPriceRepository = EnergyPriceRepository()
    private val favoritesRepository = FavoriteRepository(appcontext)
    private val powerZoneLocator = PowerZoneLocator()
    private val onBoardingRepository = OnboardingRepository(appcontext)
    private val menuScreenRepository = MenuScreenRepository(appcontext)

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

    // gets yearly power for all panels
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

    //takes a Map of panels / their energy production and returns sum
    fun getYearlyEnergyProduction(
        monthlyEnergy: Map<Int, Double>
        ): Double {
        return monthlyEnergy.values.sum()
    }


    //calculates monthly energy production for a roof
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

        //also updates panel's production per month and yearly production
        panel.monthlyProduction = monthlyPanelEnergy
        panel.yearlyPower =  monthlyPanelEnergy.values.sum()
        return monthlyPanelEnergy
    }

    // uses already fetched monthly average prices and power productions to calculate earnings per month
    fun getYearlyMoneySaved(
        monthlyAvgPrices: MonthlyAvgPerYear,
        monthlyPanelEnergy: Map<Int, Double>,
    ): Double {
        // Multiply energy output by price for each month
        val monthlyMoneySaved = monthlyPanelEnergy.mapValues { (month, energy) ->
            energy * when (month) {
                1 -> monthlyAvgPrices.jan
                2 -> monthlyAvgPrices.feb
                3 -> monthlyAvgPrices.mar
                4 -> monthlyAvgPrices.apr
                5 -> monthlyAvgPrices.may
                6 -> monthlyAvgPrices.jun
                7 -> monthlyAvgPrices.jul
                8 -> monthlyAvgPrices.aug
                9 -> monthlyAvgPrices.sep
                10 -> monthlyAvgPrices.oct
                11 -> monthlyAvgPrices.nov
                12 -> monthlyAvgPrices.dec
                else -> 0.0
            }
        }
        return monthlyMoneySaved.values.sum()
    }


    // get average price per month (with MVA if needed)
    suspend fun getAvgEnergyPrices(
        priceZone: String,
        year: String,
        isResidency: Boolean
    ): MonthlyAvgPerYear {
        return if (isResidency) {
            monthlySupport(
                priceZone,
                energyPriceRepository.monthlyAvgPricesPerYear(
                    priceZone,
                    year,
                )
            )
        } else{
            energyPriceRepository.monthlyAvgPricesPerYear(
                priceZone,
                year,
            )
        }
    }

    //adds power support if necessary
    private fun monthlySupport(
        powerZone: String,
        prices: MonthlyAvgPerYear
    ) : MonthlyAvgPerYear {
        return energyPriceRepository.subtractSupportMonthly(powerZone, prices)
    }


//functions for ROOM database

    suspend fun getAllAddresses() : List<SavedFavorite> {
        return favoritesRepository.getAllAddresses()
    }

    suspend fun insertAddress(address: SavedFavorite)  {
        favoritesRepository.insertAddress(address)
    }

    suspend fun deleteAddress(address: SavedFavorite)  {
        favoritesRepository.deleteAddress(address)
    }

    suspend fun updateAddress(address: SavedFavorite) {
        favoritesRepository.updateAddress(address)
    }

    //onboarding
    suspend fun setOnboardingCompleted(completed: Boolean){
        onBoardingRepository.setOnboardingCompleted(completed)
    }


    //menuScreen

    val isDarkTheme = menuScreenRepository.isDarkTheme

    suspend fun setDarkTheme(enabled: Boolean){
        menuScreenRepository.setDarkTheme(enabled)
    }



}






