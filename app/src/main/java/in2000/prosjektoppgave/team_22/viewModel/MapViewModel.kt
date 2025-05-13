package in2000.prosjektoppgave.team_22.viewModel

import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import in2000.prosjektoppgave.team_22.data.MasterRepository
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import in2000.prosjektoppgave.team_22.ui.screens.map.components.getElevation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val fusedLocationClient: FusedLocationProviderClient,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val masterRepository: MasterRepository = MasterRepository()
    private val geocoder by lazy { Geocoder(context) }

    // State to hold selected location data (coordinates + address)
    private val _selectedLocation = mutableStateOf<LocationData?>(null)
    val selectedLocation: State<LocationData?> = _selectedLocation

    // State to trigger permission request from UI
    private val _permissionRequest = mutableStateOf(false)
    val permissionRequest: State<Boolean> = _permissionRequest

    // State for checking Internet
    private val _initialized = mutableStateOf(false)
    val initialized: State<Boolean> = _initialized

    // State to remember the LatLng
    private val _userLatLng = mutableStateOf(LatLng(0.0,0.0))
    val userLatLng: State<LatLng> = _userLatLng


    private val _monthlyPowerPrices = MutableStateFlow(MonthlyAvgPerYear())
    private val monthlyPowerPrices = _monthlyPowerPrices.asStateFlow()

    private val _yearlyPowerProduction = MutableStateFlow(-1.0)
    val yearlyPowerProduction = _yearlyPowerProduction.asStateFlow()

    private val _yearlyMoneySaving = MutableStateFlow(-1.0)
    val yearlyMoneySaving = _yearlyMoneySaving.asStateFlow()

    // Elevation variable
    private var elevation: Double = 0.0



    // Initializes the FrostApi if there is internet
    fun initializeIfNeeded() {
        if (_initialized.value) return

        viewModelScope.launch(Dispatchers.IO) {
            try {
                masterRepository.initializeFrostApi()
            } catch (t: Throwable) {
               // already caught in MasterRepository
            }
            _initialized.value = true
        }
    }

    // Check and handle location permission status
    fun checkLocationPermission() {
        viewModelScope.launch(Dispatchers.IO) {
            if (hasLocationPermission()) {
                fetchUserLocation()
            } else {
                _permissionRequest.value = true
            }
        }
    }

    // Fetch the evaluation of the selected place
    suspend fun fetchElevation(context: Context, latitude: Double, longitude: Double): Double {
        elevation = getElevation(context, latitude, longitude)
        Log.d("Elevation Value:", "Elevation Value is $elevation")
        return elevation
    }


    // Fetch user's current location if permission granted
    fun fetchUserLocation() {
        if (hasLocationPermission()) {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    location?.let {
                        _userLatLng.value = LatLng(it.latitude, it.longitude)
                        viewModelScope.launch(Dispatchers.IO) {
                            val address = getAddressFromLatLng(_userLatLng.value)
                            _selectedLocation.value = LocationData(_userLatLng.value, address)
                        }
                    }
                }
            } catch (e: SecurityException) {
                Timber.e("Permission for location access was revoked: ${e.localizedMessage}")
            }
        }
    }

    // Helper to check location permission
    private fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            android.Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    // Reverse geocoding: Convert coordinates to address
    private suspend fun getAddressFromLatLng(latLng: LatLng): String {
        return withContext(Dispatchers.IO) {
            try {
                geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1)
                    ?.firstOrNull()
                    ?.getAddressLine(0)
                    ?: "No address found"
            } catch (e: Exception) {
                Timber.e("Error getting address from latlng: ${e.localizedMessage}")
                "No address found"
            }
        }
    }

    // Geocoding: Convert address to coordinates
    fun selectLocation(selectedPlace: String) {
        viewModelScope.launch {
            try {
                val addresses = withContext(Dispatchers.IO) {
                    geocoder.getFromLocationName(selectedPlace, 1)
                }
                addresses?.firstOrNull()?.let { address ->
                    val latLng = LatLng(address.latitude, address.longitude)
                    val addressLine = address.getAddressLine(0) ?: "No address found"
                    _selectedLocation.value = LocationData(latLng, addressLine)
                } ?: run {
                    Timber.tag("MapScreen").e("No location found for the selected place.")
                }
            } catch (e: Exception) {
                Timber.e("Geocoding error: ${e.localizedMessage}")
            }
        }
    }

    // Update selected location with new coordinates
    fun updateSelectedLocation(latLng: LatLng) {
        viewModelScope.launch(Dispatchers.IO) {
            val address = getAddressFromLatLng(latLng)
            _selectedLocation.value = LocationData(latLng, address)
        }
    }

    // Center camera on remembered location
    fun zoomToRememberedLocation(cameraPositionState: CameraPositionState) {
        _selectedLocation.value?.let { rememberedLocation ->
            Timber.tag("zoomToRememberedLocation").d("Zooms in at ${cameraPositionState.position}")
            cameraPositionState.position = CameraPosition.fromLatLngZoom(rememberedLocation.latLng, 15f)
        }
    }

    fun resetCalculateValues() {
        _yearlyMoneySaving.value = -1.0
        _yearlyPowerProduction.value = -1.0
    }

    fun calculateValues(
        latitude: Double,
        longitude: Double,
        panels: MutableList<SavedPanel>,
        onResult: (Double) -> Unit
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val priceZone = getPowerZone(
                latitude = latitude,
                longitude = longitude,
            )
            val monthlyAvg= async { masterRepository.getAvgEnergyPrices(
                priceZone = priceZone,
                year = "2024"
            ) }
            val yearlyProduction = async {
                val grabbingElevation = fetchElevation(context, latitude, longitude)

                masterRepository.calculateYearlyEnergyProductionAllPanels(
                    panels = panels, longitude = longitude, latitude = latitude, elevation = grabbingElevation
                )
            }

            val monthlyAvgPrices = monthlyAvg.await()
            Log.i("TESTINGHKS", monthlyAvgPrices.toString())
            val avgYearlyPrice = masterRepository.getYearlyAvgPrice(priceZone, monthlyAvgPrices)
            Log.i("TESTINGHKS", avgYearlyPrice.toString())
            val estimatedProduction = yearlyProduction.await()
            Log.i("TESTINGHKS", estimatedProduction.toString())
            val estimatedEarnings = estimatedProduction*avgYearlyPrice
            Log.i("TESTINGHKS", estimatedEarnings.toString())

            _yearlyMoneySaving.value = estimatedEarnings
            _yearlyPowerProduction.value = estimatedProduction
            onResult(avgYearlyPrice)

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
            if (!initialized.value) {
                initializeIfNeeded()
                // optionally wait until _initialized flips true, or just proceed
            }
            val grabbingElevation = fetchElevation(context, latitude, longitude)

            val result = masterRepository.calculateYearlyEnergyProductionAllPanels(
                panels = panels, longitude = longitude, latitude = latitude, elevation = grabbingElevation
            )
            onResult(result)
        }
    }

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
    // Get average energy price for given parameters
    fun getYearlyAvgPrice(
        priceZone: String,
        monthlyValues: MonthlyAvgPerYear,
        onResult: (Double) -> Unit
    ) {
        Log.d("PowerZone", "PowerZone is $priceZone")
        viewModelScope.launch(Dispatchers.IO) {
            val result = masterRepository.getYearlyAvgPrice(priceZone, monthlyValues)
            onResult(result)
        }
    }

    // Function that returns powerzone of a given location as a String. Ex "N01".
    fun getPowerZone(latitude: Double, longitude: Double): String {
        return masterRepository.getPowerZone(latitude, longitude)
    }
}

// Data class holding location information
data class LocationData(
    val latLng: LatLng,
    val address: String = "No address found"
)