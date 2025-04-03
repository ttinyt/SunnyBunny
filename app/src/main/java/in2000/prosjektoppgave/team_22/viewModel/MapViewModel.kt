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
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.util.Locale
import javax.inject.Inject

@Suppress("DEPRECATION")
@HiltViewModel
class MapViewModel @Inject constructor(): ViewModel(){
    private val masterRepository: MasterRepository = MasterRepository()

    // Endret state til å holde LocationData istedenfor bare LatLng
    private val _selectedLocation = mutableStateOf<LocationData?>(null)
    val selectedLocation: State<LocationData?> = _selectedLocation

    // Oppdatert funksjon for å hente brukerens lokasjon
    fun fetchUserLocation(context: Context, fusedLocationClient: FusedLocationProviderClient) {
        if (ContextCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    location?.let {
                        val userLatLng = LatLng(it.latitude, it.longitude)
                        // Legg til reverse geocoding for å få adresse
                        viewModelScope.launch {
                            val address = getAddressFromLatLng(context, userLatLng)
                            _selectedLocation.value = LocationData(userLatLng, address)
                        }
                    }
                }
            } catch (e: SecurityException) {
                Timber.e("Permission for location access was revoked: ${e.localizedMessage}")
            }
        } else {
            Timber.e("Location permission is not granted.")
        }
    }

    // Hjelpefunksjon for reverse geocoding
    private suspend fun getAddressFromLatLng(context: Context, latLng: LatLng): String {
        return withContext(Dispatchers.IO) {
            try {
                val geocoder = Geocoder(context)
                geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1)
                    ?.firstOrNull()
                    ?.getAddressLine(0)
                    ?: "Ingen adresse funnet"
            } catch (e: Exception) {
                Timber.e("Error getting address from latlng: ${e.localizedMessage}")
                "Ingen adresse funnet"
            }
        }
    }

    // Oppdatert funksjon for å velge lokasjon
    fun selectLocation(selectedPlace: String, context: Context) {
        viewModelScope.launch {
            val geocoder = Geocoder(context)
            val addresses = withContext(Dispatchers.IO) {
                geocoder.getFromLocationName(selectedPlace, 1)
            }
            if (!addresses.isNullOrEmpty()) {
                val address = addresses[0]
                val latLng = LatLng(address.latitude, address.longitude)
                val addressLine = address.getAddressLine(0)
                _selectedLocation.value = LocationData(latLng, addressLine)
            } else {
                Timber.tag("MapScreen").e("No location found for the selected place.")
            }
        }
    }

    fun zoomToRememberedLocation(cameraPositionState: CameraPositionState) {
        _selectedLocation.value?.let { rememberedLocation ->
            Timber.tag("zoomToRememberedLocation").d("Zooms in at ${cameraPositionState.position}")
            cameraPositionState.position = CameraPosition.fromLatLngZoom(rememberedLocation.latLng, 15f)
        }
    }

    fun updateSelectedLocation(latLng: LatLng, context: Context) {
        viewModelScope.launch {
            val address = getAddressFromLatLng(context, latLng)
            _selectedLocation.value = LocationData(latLng, address)
        }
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

data class LocationData(
    val latLng: LatLng,
    val address: String = "Ingen adresse funnet"
)