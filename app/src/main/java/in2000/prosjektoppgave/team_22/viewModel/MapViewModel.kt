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
import in2000.prosjektoppgave.team_22.data.MasterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.util.Locale
import javax.inject.Inject

@Suppress("DEPRECATION")
@HiltViewModel
class MapViewModel @Inject constructor(): ViewModel(){

    private val masterRepository: MasterRepository = MasterRepository()

    // State to hold the selected place location as LatLng
    private val _selectedLocation = mutableStateOf<LatLng?>(null)
    val selectedLocation: State<LatLng?> = _selectedLocation

    // Function to fetch the user's location and update the state
    fun fetchUserLocation(context: Context, fusedLocationClient: FusedLocationProviderClient) {
        if (ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            viewModelScope.launch(Dispatchers.IO) {
                try {
                    val location = getLastKnownLocation(fusedLocationClient)
                    location?.let {
                        val userLatLng = LatLng(it.latitude, it.longitude)
                        _selectedLocation.value = userLatLng
                    } ?: Timber.e("Location is null")
                } catch (e: SecurityException) {
                    Timber.e("Permission for location access was revoked: ${e.localizedMessage}")
                }
            }
        } else {
            Timber.e("Location permission is not granted.")
        }
    }

    @androidx.annotation.RequiresPermission(android.Manifest.permission.ACCESS_FINE_LOCATION)
    suspend fun getLastKnownLocation(fusedLocationClient: FusedLocationProviderClient): android.location.Location? =
        suspendCancellableCoroutine {
            continuation ->
            fusedLocationClient.lastLocation
                .addOnSuccessListener { location ->
                    continuation.resume(location) {}
                }
                .addOnFailureListener { e ->
                    continuation.resume(null) {}
                    Timber.e("Failed to get location: ${e.localizedMessage}")
                }
        }

    // Function to geocode the selected place and update the selected location state
    fun selectLocation(selectedPlace: String, context: Context) {
        viewModelScope.launch {
            val geocoder = Geocoder(context)
            val addresses = withContext(Dispatchers.IO) {
                // Perform geocoding on a background thread
                geocoder.getFromLocationName(selectedPlace, 1)
            }
            if (!addresses.isNullOrEmpty()) {
                // Update the selected location in the state
                val address = addresses[0]
                val latLng = LatLng(address.latitude, address.longitude)
                _selectedLocation.value = latLng
            } else {
                Timber.tag("MapScreen").e("No location found for the selected place.")
            }
        }
    }

    fun zoomToRememberedLocation(cameraPositionState: CameraPositionState) {
        _selectedLocation.value?.let { rememberedLocation ->
            Timber.tag("zoomToRememberedLocation").d("Zooms in at ${cameraPositionState.position}")
            cameraPositionState.position = CameraPosition.fromLatLngZoom(rememberedLocation, 15f)
        }
    }

    // TODO! Må endre hvor denne funksjonen ligger. Feil dataflyt.
    fun getLatLng(): Pair<Double, Double>? {
        val location = _selectedLocation.value
        return location?.let {
            val latitude = String.format(Locale.US, "%.3f", it.latitude).toDouble()
            val longitude = String.format(Locale.US, "%.3f", it.longitude).toDouble()
            Timber.tag("latitudeLongitude").d("The latitude and longitude are: $latitude, $longitude")
            Pair(latitude, longitude)
        }
    }

    fun updateSelectedLocation(latLng: LatLng) {
        _selectedLocation.value = latLng // Update the selected location
    }

    fun calculateYearlyEnergyProduction(
        latitude: Double,
        longitude: Double,
        angle: Double,
        area: Double,
        azimuth: Double,
        onResult: (Double) -> Unit
    ) {
        viewModelScope.launch {
            val result = masterRepository.getYearlyEnergyProduction(
                latitude = latitude,
                longitude = longitude,
                angle = angle,
                areal = area,
                azimuth = azimuth
            )
            Log.d("MapViewModel", "Yearly energy production: $result")
            onResult(result)
        }
    }

    fun getAvgEnergyPrice(
        priceZone: String,
        day: String,
        month: String,
        year: String,
        onResult: (Double) -> Unit
    )  {
        viewModelScope.launch {
            val result = masterRepository.getAvgEnergyPrice(
                priceZone = priceZone,
                day = day,
                month = month,
                year = year
            )
            onResult(result)
        }
    }

}