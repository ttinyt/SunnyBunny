package in2000.prosjektoppgave.team_22.ui.screens.map

import android.Manifest
import android.annotation.SuppressLint
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.data.room.MapDataStore
import in2000.prosjektoppgave.team_22.data.room.SavedFavorite
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import in2000.prosjektoppgave.team_22.ui.generic_components.Animation
import in2000.prosjektoppgave.team_22.ui.generic_components.GenericAlertDialog
import in2000.prosjektoppgave.team_22.ui.screens.map.components.CheckMark
import in2000.prosjektoppgave.team_22.ui.screens.map.components.DrawPolygon
import in2000.prosjektoppgave.team_22.ui.screens.map.components.NoInternetBanner
import in2000.prosjektoppgave.team_22.ui.screens.map.components.SearchFunction
import in2000.prosjektoppgave.team_22.ui.screens.map.components.ShowSavedMoney
import in2000.prosjektoppgave.team_22.ui.screens.map.components.UseAddress
import in2000.prosjektoppgave.team_22.ui.screens.map.components.UserInputForCalculation
import in2000.prosjektoppgave.team_22.ui.screens.map.components.checkInternet
import in2000.prosjektoppgave.team_22.ui.screens.map.components.keyboardVisibility
import in2000.prosjektoppgave.team_22.viewModel.EnergyCalculationViewModel
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import in2000.prosjektoppgave.team_22.viewModel.MenuScreenViewModel
import kotlinx.coroutines.launch

@SuppressLint("DefaultLocale")
@Composable
fun MapScreen(
    modifier: Modifier,
    favoritesViewModel: FavoritesViewModel,
    navigateToFavorites: () -> Unit,
    mapDataStore: MapDataStore
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // ViewModels
    val mapViewModel: MapViewModel = hiltViewModel()
    val sharedViewModel: MenuScreenViewModel = hiltViewModel()
    val energyCalculationViewModel: EnergyCalculationViewModel = hiltViewModel()

    val keyboardController = LocalSoftwareKeyboardController.current
    val isKeyboardVisible by keyboardVisibility()
    val selectedLocation by mapViewModel.selectedLocation
    val permissionRequest by mapViewModel.permissionRequest

    // Last map location
    val lastMapLocation = mapDataStore.getLastMapPosition.collectAsState("").value
    // 1) One-time flag
    var loadedInitialPosition by remember { mutableStateOf(false) }
    var checkIfCameraMovementIsDone by remember { mutableStateOf(false)}
    val defaultPosition = LatLng(64.4720, 8.4689) // Defaults position to Norway

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(defaultPosition, 3f) // Zoom 5 = country level
    }
    // State for selecting map type. NORMAL // SATELLITE // HYBRID
    val mapType by remember { mutableStateOf(MapType.NORMAL) }

    // Flags controlling which components to show
    var showUseAddressComponent by remember { mutableStateOf(false) }
    var showUserInputForCalculationComponent by remember { mutableStateOf(false) }
    var showSavedMoneyComponent by remember { mutableStateOf(false) }
    var showSaveFavouriteComponent by remember { mutableStateOf(false) }
    var showDrawPolygonComponent by remember { mutableStateOf(false) }

    var showConfirmationDialog by remember {mutableStateOf(false)}
    var confirmationDialogText by remember{mutableStateOf("")}
    var buttonText by remember{mutableStateOf("")}
    var navigateToFavoritesDialog by remember{mutableStateOf(false)}

    // Temporary storage for calculation results
    val yearlySavings by energyCalculationViewModel.yearlyMoneySaving.collectAsState()
    val yearlyProduction by energyCalculationViewModel.yearlyPowerProduction.collectAsState()
    val monthlyPowerPrices by energyCalculationViewModel.monthlyPowerPrices.collectAsState()

    // Temporary storage for address info
    var addressIsResidency by remember { mutableStateOf(false) }
    var calculatedArea by remember { mutableStateOf<Double?>(null) }
    var avgYearlyPrice by remember { mutableDoubleStateOf(0.0) }

    // For adding panels
    val savedPanelList by favoritesViewModel.savedPanelList.collectAsState()
    val navFromFavorites by favoritesViewModel.navFromFavorites.collectAsState()
    val chosenFav by favoritesViewModel.chosenFavorite.collectAsState()

    // Confirmation text
    val confirmationPanelAdded = stringResource(R.string.panel_added)
    val confirmationFavoriteSaved= stringResource(R.string.favorite_is_saved)
    val confirmationSavedFavoriteButtonText = stringResource(R.string.go_to_favorites)
    val confirmButtonText = stringResource(R.string.ok_upper_case)


    // Permission handling
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            mapViewModel.fetchUserLocation()
        }
    }

    // State for checking internet
    val isInternetAvailable by checkInternet(context)

    // Checks if there is internet, if so initializes the API
    LaunchedEffect(isInternetAvailable) {
        if (isInternetAvailable) {
            mapViewModel.initializeIfNeeded()
        }
    }

    // Initial permission check
    LaunchedEffect(Unit) {
        mapViewModel.checkLocationPermission()
    }

    // Trigger permission request when needed
    LaunchedEffect(permissionRequest) {
        if (permissionRequest) {
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    LaunchedEffect(selectedLocation) {
        selectedLocation?.let { newLocation ->
            val currentLocation = cameraPositionState.position.target
            val distance = mapViewModel.distanceCalculator(currentLocation, newLocation.latLng)

            // Duration settings
            val totalDuration = when {
                distance < 4000 -> 600L
                distance < 20000 -> 1400L
                distance < 30000 -> 1800L
                distance < 60000 -> 2500L
                else -> 4000L
            }

            val stepDuration =
                if (totalDuration <= 1000)
                    { totalDuration / 2 }
                else
                    { totalDuration / 3 }

            // Zoom into the selected location
            cameraPositionState.animate(
                update = CameraUpdateFactory.newLatLngZoom(newLocation.latLng, 15f), // Return to the current zoom level
                durationMs = stepDuration.toInt()
            )
        }
        checkIfCameraMovementIsDone = true
    }

    LaunchedEffect(navFromFavorites) {
        if (navFromFavorites) {
            mapDataStore.setLastMapPosition("${chosenFav.latitude}|${chosenFav.longitude}")
            showUserInputForCalculationComponent = true
        }
    }

    // Function for hiding all on-screen components.
    fun hideAllOnScreenComponents() {
        showUseAddressComponent = false
        showUserInputForCalculationComponent = false
        showSavedMoneyComponent = false
        showSaveFavouriteComponent = false
        showDrawPolygonComponent = false
    }

    // Visual component.
    Box(modifier = modifier.fillMaxSize()) {

        val isDarkMode = sharedViewModel.isDarkTheme.collectAsState()
        val mapStyleOptions = remember(isDarkMode.value) {
            if (isDarkMode.value) {
                MapStyleOptions.loadRawResourceStyle(context, R.raw.map_style)
            } else {
                null
            }
        }

        if (!isInternetAvailable) {
            NoInternetBanner()
        }

        if (isInternetAvailable) {
            val mapUiSettings = remember {
                MapUiSettings(
                    zoomGesturesEnabled = true,
                    scrollGesturesEnabled = true,
                    tiltGesturesEnabled = true
                )
            }

            val mapProperties = remember(mapType, mapStyleOptions) {
                MapProperties(
                    mapType = mapType,
                    isBuildingEnabled = true,
                    minZoomPreference = 3f,
                    maxZoomPreference = 20f,
                    mapStyleOptions = mapStyleOptions
                )
            }

            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                onMapLoaded = {
                    if (!loadedInitialPosition) {
                        loadedInitialPosition = true

                        // Restore last map position if set
                        if (lastMapLocation.isNotEmpty() && lastMapLocation != "N/A") {
                            val split = lastMapLocation.split("|")
                            if (split.size == 2) {
                                val latLng = LatLng(split[0].toDouble(), split[1].toDouble())
                                mapViewModel.updateSelectedLocation(latLng)
                            }
                        }
                    }
                },
                onMapClick = { latLng ->
                    // Save map position and update UI state
                    hideAllOnScreenComponents()
                    scope.launch {
                        mapDataStore.setLastMapPosition("${latLng.latitude}|${latLng.longitude}")
                    }
                    if (isKeyboardVisible) {
                        keyboardController?.hide()
                    } else {
                        mapViewModel.updateSelectedLocation(latLng)
                    }
                },
                uiSettings = mapUiSettings,
                properties = mapProperties
            ) {
                selectedLocation?.let { location ->
                    Marker(
                        state = MarkerState(position = location.latLng),
                        title = "Marker",
                        snippet = "Selected location"
                    )
                }
            }

            // Places the CheckMark above zoom controls
            CheckMark(
                onCheckMarkClick = { showUseAddressComponent = true },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 8.dp, bottom = 95.dp)
            )

            // Searchbar at the top of screen.
            SearchFunction(
                modifier = Modifier.padding(top = 12.dp), // Distance from top of screen to start of searchbar
                mapViewModel = mapViewModel,
                cameraPositionState = cameraPositionState,
                onSearchCompleted = {
                    hideAllOnScreenComponents()
                    showUseAddressComponent = true
                }
            )

            when (checkIfCameraMovementIsDone) {
                true -> {
                    // Show address confirmation dialog.
                    if (showUseAddressComponent) {
                        // make sure savedPanelList is new
                        favoritesViewModel.resetPanelList()
                        selectedLocation?.let {
                            UseAddress(
                                address = it.address,
                                onCloseComponentClick = { hideAllOnScreenComponents() },
                                onUseAddressClicked = { isResidency ->
                                    addressIsResidency = isResidency
                                    hideAllOnScreenComponents()
                                    showUserInputForCalculationComponent = true
                                    checkIfCameraMovementIsDone = false
                                }
                            )
                        }
                    }
                }
                false -> {
                    // Do nothing or add optional logic if needed
                }
            }

            // Show calculation input form.
            if (showUserInputForCalculationComponent) {
                if (navFromFavorites) favoritesViewModel.resetPanelList()
                selectedLocation?.let {
                    UserInputForCalculation(
                        initialArea = calculatedArea?.let { String.format("%.0f", it) } ?: "",
                        onBackClick = {
                            hideAllOnScreenComponents()

                        if (navFromFavorites) {
                            favoritesViewModel.setNavFlag(false)
                            navigateToFavorites()
                        } else {
                            showUseAddressComponent = true
                        }
                    },
                    onCloseComponentClick = {
                        hideAllOnScreenComponents()
                        favoritesViewModel.setNavFlag(false)},
                    onDrawOnMapClicked = {
                        hideAllOnScreenComponents()
                        showDrawPolygonComponent = true
                    },
                    updateBooleanValues = {
                        hideAllOnScreenComponents()
                        showSavedMoneyComponent = true
                    },
                    onCalculateClicked = {
                        energyCalculationViewModel.resetCalculateValues()

                        energyCalculationViewModel.calculateValues(
                            latitude = it.latLng.latitude,
                            longitude = it.latLng.longitude,
                            panels = savedPanelList,
                            isResidency = addressIsResidency
                        )

                        if (yearlySavings >= 0 && yearlyProduction >= 0) {
                            hideAllOnScreenComponents()
                            showSavedMoneyComponent = true
                            keyboardController?.hide()
                        }
                    },
                    addRoofButtonClicked = { area: Double, angle: Double, azimuth: Double, roofName: String ->
                        val panel = SavedPanel(
                            id = (savedPanelList.size).toString(),
                            name = roofName,
                            area = area,
                            angle = angle,
                            direction = azimuth,
                        )
                        favoritesViewModel.addPanelToFavorite(panel)
                        confirmationDialogText = confirmationPanelAdded
                        buttonText = confirmButtonText
                        hideAllOnScreenComponents()

                        if (navFromFavorites) {
                            //energyCalculationViewModel.setWaitingFlag(true)
                            favoritesViewModel.setLoadingState(true)
                            favoritesViewModel.setNavFlag(false)
                            energyCalculationViewModel.updateCalculation(chosenFav) { recalculatedFavorite ->
                                favoritesViewModel.editFavorite(recalculatedFavorite)
                            }
                            navigateToFavoritesDialog = true
                        } else {
                            showConfirmationDialog = true
                            showUserInputForCalculationComponent = true
                        }
                    },
                    panelListCount = if (navFromFavorites) chosenFav.panels.size else savedPanelList.size,
                    navFromFavorites = navFromFavorites
                )
            }
        }

        // Show polygon drawing component
        if (showDrawPolygonComponent) {
            selectedLocation?.let {
                DrawPolygon(
                    initialPosition = it.latLng,
                    onBackClick = {
                        hideAllOnScreenComponents()
                        showUserInputForCalculationComponent = true
                    },
                    onAreaSelected = { area ->
                        calculatedArea = area
                        hideAllOnScreenComponents()
                        showUserInputForCalculationComponent = true
                    }
                )
            }
        }

//        // Show save favorite dialog.
//        if (showSaveFavouriteComponent) {
//            selectedLocation?.let {
//                SaveFavorite(
//                    address = it.address,
//                    onBackClick = {
//                        hideAllOnScreenComponents()
//                        showUserInputForCalculationComponent = true
//                    },
//                    onCloseComponentClick = {
//                        hideAllOnScreenComponents()
//                    },
//                    onSaveFavouriteWithPropertyTypeClicked = { isResidency, favoriteName ->
//
//                        val saveFavorite = SavedFavorite(
//                            savedName = favoriteName,
//                            address = it.address,
//                            isResidency = isResidency,
//                            longitude = it.latLng.longitude,
//                            latitude = it.latLng.latitude,
//                            powerGenerated = yearlyProduction, //estimatedPowerProduction.toDouble(),
//                            moneySaved = yearlySavings, // estimatedSavedMoney.toDouble(),
//                            panels = savedPanelList,
//                            monthlyAvgPrices = monthlyPowerPrices,
//                            yearlyAvgPowerPrice = avgYearlyPrice
//                        )
//                        Log.i("TESTINGHKS", saveFavorite.toString())
//
//                        addressInfo = saveFavorite
//                        //favoritesViewModel.addFavorite(saveFavorite)
//                        //favoritesViewModel.resetPanelList()
//
//                        //updates to add support to calculations
////                        favoritesViewModel.setLoadingState(true)
////                        energyCalculationViewModel.updateCalculation(chosenFav) { recalculatedFavorite ->
////                            favoritesViewModel.editFavorite(recalculatedFavorite)
////                        }
//
//                        confirmationDialogText = confirmationFavoriteSaved
//                        buttonText = confirmationSavedFavoriteButtonText
//
//                        //navigateToFavoritesDialog = true
//                        hideAllOnScreenComponents()
//                        showSavedMoneyComponent = true
//                    }
//                )
//            }
//        }

        // Show calculation results.
        if (showSavedMoneyComponent) {
            if (yearlySavings < 0) {
                Animation()
            } else {
                selectedLocation?.let {
                    ShowSavedMoney(
                        address = it.address,
                        estimatedPowerProduction = yearlyProduction.toInt(), //estimatedPowerProduction,
                        estimatedSavedMoney = yearlySavings.toInt(), //estimatedSavedMoney,
                        onBackClick = {
                            hideAllOnScreenComponents()
                            showUserInputForCalculationComponent = true
                        },
                        onCloseComponentClick = { hideAllOnScreenComponents() },
                        onSaveFavoriteClicked = {

                            val saveFavorite = SavedFavorite(
                                savedName = it.address,
                                address = it.address,
                                isResidency = addressIsResidency,
                                longitude = it.latLng.longitude,
                                latitude = it.latLng.latitude,
                                powerGenerated = yearlyProduction, //estimatedPowerProduction.toDouble(),
                                moneySaved = yearlySavings, // estimatedSavedMoney.toDouble(),
                                panels = savedPanelList,
                                monthlyAvgPrices = monthlyPowerPrices,
                                yearlyAvgPowerPrice = avgYearlyPrice
                            )

                            //Log.i("TESTINGHKS", saveFavorite.toString())
                            favoritesViewModel.addFavorite(saveFavorite)
                            favoritesViewModel.resetPanelList()

                            confirmationDialogText = confirmationFavoriteSaved
                            buttonText = confirmationSavedFavoriteButtonText

                            //navigateToFavoritesDialog = true
                            hideAllOnScreenComponents()
                            navigateToFavoritesDialog = true
                        }
                    )
                }
            }
        }



            if (showConfirmationDialog) {
                GenericAlertDialog(
                    titleText = confirmationDialogText,
                    buttonText = buttonText,
                    onDismissRequest = {
                        showConfirmationDialog = false
                    }
                )
            }
            if (navigateToFavoritesDialog) {
                GenericAlertDialog(
                    titleText = confirmationDialogText,
                    onDismissRequest = { navigateToFavorites() },
                    buttonText = buttonText
                )
            }
        }
    }
}