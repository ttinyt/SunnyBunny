package in2000.prosjektoppgave.team_22.ui.screens

// import in2000.prosjektoppgave.team_22.ui.components.BottomBar
import android.content.pm.PackageManager
import android.graphics.Rect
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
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
import in2000.prosjektoppgave.team_22.ui.components.SearchFunction
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import timber.log.Timber

/*
CHANGES MADE!

Added new function that checks if the keyboard is visible (can be moved to a different folder later)
MapScreen zoom buttons are not overlapping with the BottomBar
Marker is placed when map is clicked
Additional UI tweaks, (small things such as if you click on the map you wont be moved to where you clicked but stay in the same spot)
*/

@Composable
fun MapScreen(mapViewModel: MapViewModel, modifier: Modifier) {
    val cameraPositionState = rememberCameraPositionState()
    val context = LocalContext.current
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    val keyboardController = LocalSoftwareKeyboardController.current

    //Check if Map is clicked and if keyboard is open
    var mapClicked = false
    val isKeyboardVisible by keyboardVisibility()

    // Observe the single marker location
    val markerLocation by mapViewModel.selectedLocation

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            mapViewModel.fetchUserLocation(context, fusedLocationClient)
        } else {
            Timber.e("Location permission was denied by the user.")
        }
    }

    LaunchedEffect(Unit) {
        when (PackageManager.PERMISSION_GRANTED) {
            ContextCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) -> {
                mapViewModel.fetchUserLocation(context, fusedLocationClient)
            }
            else -> permissionLauncher.launch(android.Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 50.dp),
            cameraPositionState = cameraPositionState,
            onMapClick = { latLng ->
                if (isKeyboardVisible) {
                    keyboardController?.hide()
                }
                else {
                    mapViewModel.updateSelectedLocation(latLng)
                    mapClicked = true
                    mapViewModel.getLatLng()
                }

            },
            uiSettings = MapUiSettings(
                zoomControlsEnabled = true, // Hides zoom buttons
                zoomGesturesEnabled = true
            )
        ) {
            // Single marker that updates based on either user location or selected location
            markerLocation?.let {
                Marker(
                    state = MarkerState(position = it),
                    title = "Marker",
                    snippet = "This is your current location or selected place."
                )
                if (!mapClicked) {
                    cameraPositionState.position = CameraPosition.fromLatLngZoom(it, 15f)
                    mapViewModel.getLatLng()
                }
                mapClicked = false
            }
        }

        SearchFunction(
            modifier = Modifier
                .padding(top = 32.dp)
                .height(50.dp),
            mapViewModel,
            cameraPositionState
        )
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