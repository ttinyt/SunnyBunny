package in2000.prosjektoppgave.team_22.ui.screens

import android.content.pm.PackageManager
import android.graphics.Rect
import android.location.Geocoder
import android.util.Log
import android.view.ViewTreeObserver
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import in2000.prosjektoppgave.team_22.ui.components.CheckMark
import in2000.prosjektoppgave.team_22.ui.components.SearchFunction
import in2000.prosjektoppgave.team_22.ui.components.ShowSavedMoney
import in2000.prosjektoppgave.team_22.ui.components.UserInputForCalculation
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber

@Composable
fun MapScreen(mapViewModel: MapViewModel, modifier: Modifier) {
    val context = LocalContext.current
    val cameraPositionState = rememberCameraPositionState()
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val isKeyboardVisible by keyboardVisibility()

    // State for UI
    var mapClicked by remember { mutableStateOf(false) }
    var currentAddress by remember { mutableStateOf("") }
    val geocoder = remember { Geocoder(context) }

    // States for components
    var showUseAddressComponent by remember { mutableStateOf(false) }
    var showUserInputForCalculationComponent by remember { mutableStateOf(false)}
    var showSavedMoneyComponent by remember { mutableStateOf(false) }

    var estimatedPowerProduction by remember { mutableIntStateOf(0) }
    var estimatedSavedMoney by remember { mutableIntStateOf(0)}

    // Permission handling
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            mapViewModel.fetchUserLocation(context, fusedLocationClient)
        } else {
            Timber.e("Location permission denied")
        }
    }

    // Initial location permission check
    LaunchedEffect(Unit) {
        when (PackageManager.PERMISSION_GRANTED) {
            ContextCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) -> {
                mapViewModel.fetchUserLocation(context, fusedLocationClient)
            }
            else -> permissionLauncher.launch(android.Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    // Update address when location changes and dialog is shown
    LaunchedEffect(mapViewModel.selectedLocation.value, showUseAddressComponent) {
        if (showUseAddressComponent) {
            mapViewModel.selectedLocation.value?.let { location ->
                try {
                    val addresses = withContext(Dispatchers.IO) {
                        geocoder.getFromLocation(location.latitude, location.longitude, 1)
                    }
                    currentAddress = addresses?.firstOrNull()?.getAddressLine(0) ?: "Ukjent adresse"
                } catch (e: Exception) {
                    Timber.e("Geocoding failed: ${e.message}")
                    currentAddress = "Kunne ikke hente adresse"
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 88.dp),
            cameraPositionState = cameraPositionState,
            onMapClick = { latLng ->
                // Hides showUseAddress
                showUseAddressComponent = false
                showUserInputForCalculationComponent = false
                showSavedMoneyComponent = false

                if (isKeyboardVisible) {
                    keyboardController?.hide()
                } else {
                    mapViewModel.updateSelectedLocation(latLng)
                    mapClicked = true
                }
            },
            uiSettings = MapUiSettings(
                zoomControlsEnabled = true,
                zoomGesturesEnabled = true
            )
        ) {
            mapViewModel.selectedLocation.value?.let { location ->
                Marker(
                    state = MarkerState(position = location),
                    title = "Marker",
                    snippet = "Valgt lokasjon"
                )
                if (!mapClicked) {
                    cameraPositionState.position = CameraPosition.fromLatLngZoom(location, 15f)
                }
                mapClicked = false
            }
        }

        SearchFunction(
            modifier = Modifier
                .padding(top = 64.dp)
                .height(65.dp),
            mapViewModel = mapViewModel,
            cameraPositionState = cameraPositionState,
            onSearchCompleted = { showUseAddressComponent = true }
        )

        CheckMark(
            address = currentAddress,
            latitude = mapViewModel.selectedLocation.value?.latitude ?: 0.0,
            longitude = mapViewModel.selectedLocation.value?.longitude ?: 0.0,
            onUseAddressClicked = {
                showUserInputForCalculationComponent = true
            },
            onExitClicked = {
                showUserInputForCalculationComponent = false
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 190.dp)
        )

        if (showUserInputForCalculationComponent) {
            mapViewModel.selectedLocation.value?.let { location ->
                UserInputForCalculation(
                    address = currentAddress,
                    latitude = location.latitude,
                    longitude = location.longitude,
                    onCalculateClicked = { area, angle, azimuth ->
                        mapViewModel.getAvgEnergyPrice(
                            priceZone = "NO1",
                            day = "01",
                            month = "04",
                            year = "2024"
                        ) { energyPrice ->
                            mapViewModel.calculateYearlyEnergyProduction(
                                latitude = location.latitude,
                                longitude = location.longitude,
                                angle = angle,
                                area = area,
                                azimuth = azimuth
                            ) { result ->
                                estimatedPowerProduction = result.toInt()
                                estimatedSavedMoney = (result * energyPrice).toInt()
                                Log.d("MapScreen","Estimated Power Production: $estimatedPowerProduction")
                                showUserInputForCalculationComponent = false
                                showSavedMoneyComponent = true
                                if (isKeyboardVisible) {
                                    keyboardController?.hide()
                                }
                            }
                        }
                    }
                )
            }
        }

        if (showSavedMoneyComponent) {
            mapViewModel.selectedLocation.value?.let { location ->
                ShowSavedMoney(
                    address = currentAddress,
                    latitude = location.latitude,
                    longitude = location.longitude,
                    estimatedPowerProduction = estimatedPowerProduction,
                    estimatedSavedMoney = estimatedSavedMoney,
                    //onSaveFavouriteClicked = {
                    //   showSavedMoneyComponent = false
                    //}
                )
            }
        }
    }
}

@Composable
fun keyboardVisibility(): State<Boolean> {
    val keyboardVisibilityState = rememberSaveable { mutableStateOf(false) }
    val view = LocalView.current
    DisposableEffect(view) {
        val onGlobalListener = ViewTreeObserver.OnGlobalLayoutListener {
            val rect = Rect()
            view.getWindowVisibleDisplayFrame(rect)
            val screenHeight = view.rootView.height
            val keypadHeight = screenHeight - rect.bottom
            keyboardVisibilityState.value = keypadHeight > screenHeight * 0.15
        }
        view.viewTreeObserver.addOnGlobalLayoutListener(onGlobalListener)
        onDispose {
            view.viewTreeObserver.removeOnGlobalLayoutListener(onGlobalListener)
        }
    }
    return keyboardVisibilityState
}