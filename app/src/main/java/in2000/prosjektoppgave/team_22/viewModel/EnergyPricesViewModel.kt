package in2000.prosjektoppgave.team_22.viewModel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.FusedLocationProviderClient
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

    private val _waitingForRecalculation = MutableStateFlow(false)
    val waitingForRecalculation = _waitingForRecalculation.asStateFlow()


    private var elevation by  mutableStateOf(0.0)
    private var priceZone by mutableStateOf("")

    fun setWaitingFlag(bool: Boolean) {
        _waitingForRecalculation.value = bool
    }

    //resets fields used for calculation
    fun resetCalculateValues() {
        _yearlyMoneySaving.value = -1.0
        _yearlyPowerProduction.value = -1.0
    }

    /*
    fun recalculateYearlyPower(favorite: SavedFavorite) {
        _waitingForRecalculation.value = true
        viewModelScope.launch {
            //favorite.powerGenerated = favorite.panels.sumOf {it.yearlyPower}
            //favorite.moneySaved = favorite.powerGenerated*favorite.yearlyAvgPowerPrice


            //editFavorite(favorite)
            //_waitingForRecalculation.value = false
        }
    }
    */

    fun updateCalculation(
        favorite: SavedFavorite,
        onResult: (SavedFavorite) -> Unit
    ) {
        _waitingForRecalculation.value = true;

        viewModelScope.launch(Dispatchers.IO) {
            Log.i("TESTINGHKS", favorite.panels.toString())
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
            Log.i("TESTINGHKS", estimatedProduction.toString())

            val moneySaved = favorite.panels.sumOf {
                masterRepository.getYearlyMoneySaved(favorite.monthlyAvgPrices, it.monthlyProduction)
            }
            Log.i("TESTINGHKS", moneySaved.toString())

            favorite.powerGenerated = masterRepository.getYearlyEnergyProduction(estimatedProduction)
            favorite.moneySaved = moneySaved

            onResult(favorite)

        }
        _waitingForRecalculation.value = false;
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

    // Calculate yearly energy production for solar panels
    fun calculateYearlyEnergyProductionAllPanels(
        panels: MutableList<SavedPanel>,
        longitude: Double,
        latitude: Double,
        onResult: (Double) -> Unit
    ) {

        viewModelScope.launch(Dispatchers.IO) {

            val grabbingElevation = fetchElevation(context, latitude, longitude)

            val result = masterRepository.calculateYearlyEnergyProductionAllPanels(
                panels = panels, longitude = longitude, latitude = latitude, elevation = grabbingElevation
            )
            onResult(result.values.sum())
        }
    }



    fun addMonthlySupport(
        priceZone: String = "",
        prices: MonthlyAvgPerYear
    ) : MonthlyAvgPerYear {
       return masterRepository.monthlySupport(priceZone, prices)
    }



    /*
     fun getMonthlyAvgPrices(
         priceZone: String,
         year: String,
         onResult: (MonthlyAvgPerYear) -> Unit
     ) {
         viewModelScope.launch(Dispatchers.IO) {
             if (!initialized.value) {
                 initializeIfNeeded()
                 // optionally wait until _initialized flips true, or just proceed
             }
             _monthlyPowerPrices.value = masterRepository.getAvgEnergyPrices(
                 priceZone = priceZone,
                 year = year
             )
             onResult(_monthlyPowerPrices.value)
         }
     }
     */

    // Function that returns powerzone of a given location as a String. Ex "N01".
    fun getPowerZone(latitude: Double, longitude: Double): String {
        return masterRepository.getPowerZone(latitude, longitude)
    }

    suspend fun fetchElevation(context: Context, latitude: Double, longitude: Double): Double {
        elevation = getElevation(context, latitude, longitude)
        //Log.d("Elevation Value:", "Elevation Value is $elevation")
        return elevation
    }
}