package in2000.prosjektoppgave.team_22.viewModel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import in2000.prosjektoppgave.team_22.data.MasterRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear
import in2000.prosjektoppgave.team_22.data.room.SavedFavorite
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import in2000.prosjektoppgave.team_22.ui.screens.map.components.getElevation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class EnergyCalculationViewModel @Inject constructor(
    @ApplicationContext private val context: Context
) : ViewModel()  {

    private val masterRepository: MasterRepository = MasterRepository()

    private val _monthlyPowerPrices = MutableStateFlow(MonthlyAvgPerYear())
    val monthlyPowerPrices = _monthlyPowerPrices.asStateFlow()

    private val _yearlyPowerProduction = MutableStateFlow(-1.0)
    val yearlyPowerProduction = _yearlyPowerProduction.asStateFlow()

    private val _yearlyMoneySaving = MutableStateFlow(-1.0)
    val yearlyMoneySaving = _yearlyMoneySaving.asStateFlow()


    private var elevation by  mutableDoubleStateOf(0.0)
    private var priceZone by mutableStateOf("")


    //resets fields used for calculation
    fun resetCalculateValues() {
        _yearlyMoneySaving.value = -1.0
        _yearlyPowerProduction.value = -1.0
    }

    //updates calculations for an existing favorite after deletion/adding of a roof, or after powerSupport has been added
    fun updateCalculation(
        favorite: SavedFavorite,
        onResult: (SavedFavorite) -> Unit
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            //gets deferred monthly average energy production
            val yearlyProduction = async {
                val grabbingElevation = fetchElevation(context, favorite.latitude, favorite.longitude)
                masterRepository.calculateYearlyEnergyProductionAllPanels(
                    panels = favorite.panels,
                    longitude = favorite.longitude,
                    latitude = favorite.latitude,
                    elevation = grabbingElevation
                )
            }

            val estimatedProduction = yearlyProduction.await()

            val moneySaved = favorite.panels.sumOf {
                masterRepository.getYearlyMoneySaved(favorite.monthlyAvgPrices, it.monthlyProduction)
            }

            favorite.powerGenerated = masterRepository.getYearlyEnergyProduction(estimatedProduction)
            favorite.moneySaved = moneySaved

            onResult(favorite)

        }
    }

    //does calculation when adding a new favorite (only the first time)
    fun calculateValues(
        latitude: Double,
        longitude: Double,
        panels: MutableList<SavedPanel>,
        prices: MonthlyAvgPerYear? = null
    ) {
        viewModelScope.launch(Dispatchers.IO) {

            val priceZone = getPowerZone(
                latitude = latitude,
                longitude = longitude,
            )

            //gets deferred monthly average energy production
            val yearlyProduction = async {
                val grabbingElevation = fetchElevation(context, latitude, longitude)
                masterRepository.calculateYearlyEnergyProductionAllPanels(
                    panels = panels, longitude = longitude, latitude = latitude, elevation = grabbingElevation
                )
            }

            //gets deferred monthly average energy prices
            val monthlyAvgPrices = if (prices == null) {
                val monthlyAvg= async { masterRepository.getAvgEnergyPrices(
                    priceZone = priceZone,
                    year = "2024"
                ) }
                monthlyAvg.await()
            } else prices

            val estimatedProduction = yearlyProduction.await()
            val estimatedEarnings = masterRepository.getYearlyMoneySaved(monthlyAvgPrices, estimatedProduction)

            _monthlyPowerPrices.value = monthlyAvgPrices
            _yearlyMoneySaving.value = estimatedEarnings
            _yearlyPowerProduction.value = masterRepository.getYearlyEnergyProduction(estimatedProduction)

        }
    }

    //adds energy support to favorites that are recidencies
    fun addMonthlySupport(
        priceZone: String = "",
        prices: MonthlyAvgPerYear
    ) : MonthlyAvgPerYear {
       return masterRepository.monthlySupport(priceZone, prices)
    }


    // Function that returns powerzone of a given location as a String. Ex "N01".
    private fun getPowerZone(latitude: Double, longitude: Double): String {
        return masterRepository.getPowerZone(latitude, longitude)
    }

    // Fetch the evaluation of the selected place
    private suspend fun fetchElevation(context: Context, latitude: Double, longitude: Double): Double {
        elevation = getElevation(context, latitude, longitude)
        Log.d("Elevation Value:", "Elevation Value is $elevation")
        return elevation
    }
}