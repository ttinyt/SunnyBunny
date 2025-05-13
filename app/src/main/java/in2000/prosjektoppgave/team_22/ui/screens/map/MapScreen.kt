package in2000.prosjektoppgave.team_22.ui.screens.map

import android.Manifest
import android.annotation.SuppressLint
import android.util.Log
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
import androidx.compose.runtime.mutableIntStateOf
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
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear
import in2000.prosjektoppgave.team_22.data.room.MapDataStore
import in2000.prosjektoppgave.team_22.data.room.SavedFavorite
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import in2000.prosjektoppgave.team_22.ui.generic_components.Animation
import in2000.prosjektoppgave.team_22.ui.generic_components.ConfirmationDialog
import in2000.prosjektoppgave.team_22.ui.generic_components.GenericAlertDialog
import in2000.prosjektoppgave.team_22.ui.screens.map.components.CheckMark
import in2000.prosjektoppgave.team_22.ui.screens.map.components.DrawPolygon
import in2000.prosjektoppgave.team_22.ui.screens.map.components.NoInternetBanner
import in2000.prosjektoppgave.team_22.ui.screens.map.components.SaveFavorite
import in2000.prosjektoppgave.team_22.ui.screens.map.components.SearchFunction
import in2000.prosjektoppgave.team_22.ui.screens.map.components.ShowSavedMoney
import in2000.prosjektoppgave.team_22.ui.screens.map.components.UseAddress
import in2000.prosjektoppgave.team_22.ui.screens.map.components.UserInputForCalculation
import in2000.prosjektoppgave.team_22.ui.screens.map.components.checkInternet
import in2000.prosjektoppgave.team_22.ui.screens.map.components.keyboardVisibility
import in2000.prosjektoppgave.team_22.utils.ManifestUtils.getApiKeyFromManifest
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import in2000.prosjektoppgave.team_22.viewModel.MenuScreenViewModel
import kotlinx.coroutines.launch

@SuppressLint("DefaultLocale")
@Composable
fun MapScreen(
    modifier: Modifier,
    mapViewModel: MapViewModel,
    favoritesViewModel: FavoritesViewModel,
    sharedViewModel: MenuScreenViewModel,
    navigateToFavorites: () -> Unit,
    mapDataStore: MapDataStore
    ) {
    val context = LocalContext.current
    val googleKey = getApiKeyFromManifest(context).toString()
    val scope = rememberCoroutineScope()

    // ViewModels
//    val mapViewModel: MapViewModel = hiltViewModel()
//    val sharedViewModel: MenuScreenViewModel = hiltViewModel()

    val cameraPositionState = rememberCameraPositionState()
    val keyboardController = LocalSoftwareKeyboardController.current
    val isKeyboardVisible by keyboardVisibility()
    val selectedLocation by mapViewModel.selectedLocation
    val permissionRequest by mapViewModel.permissionRequest

    // Last map location
    val lastMapLocation = mapDataStore.getLastMapPosition.collectAsState("").value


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
    var estimatedPowerProduction by remember { mutableIntStateOf(-1) }
    var estimatedSavedMoney by remember { mutableIntStateOf(-1) }
    var calculatedArea by remember { mutableStateOf<Double?>(null) }
    var avgYearlyPrice by remember { mutableDoubleStateOf(0.0) }
    var monthlyAvgPerYear by remember { mutableStateOf(MonthlyAvgPerYear()) }

    // State for checking if map is currently clicked
    var mapClicked by remember {
        estimatedPowerProduction = -1
        estimatedSavedMoney = -1
        mutableStateOf(false)
    }

    //for adding panels
    val savedPanelList by favoritesViewModel.savedPanelList.collectAsState()
    val navFromFavorites = favoritesViewModel.navFromFavorites.collectAsState()
    val chosenFav = favoritesViewModel.chosenFavorite.collectAsState()

    //confirmation text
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

    LaunchedEffect(navFromFavorites.value) {
        if (navFromFavorites.value) {
            mapDataStore.setLastMapPosition("${chosenFav.value.latitude}|${chosenFav.value.longitude}")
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
                    zoomControlsEnabled = true,
                    zoomGesturesEnabled = true
                )
            }

            val mapProperties = remember(mapType, mapStyleOptions) {
                MapProperties(
                    mapType = mapType,
                    isBuildingEnabled = true,
                    minZoomPreference = 5f,
                    maxZoomPreference = 20f,
                    mapStyleOptions = mapStyleOptions
                )
            }

            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                onMapLoaded = {
                    if (lastMapLocation != "" && lastMapLocation != "N/A") {
                        val split = lastMapLocation.split("|")
                        mapViewModel.updateSelectedLocation(latLng = LatLng(split[0].toDouble(), split[1].toDouble()))
                    }
                },
                onMapClick = { latLng ->
                    hideAllOnScreenComponents() // Hide all components when map is clicked

                    scope.launch {
                        mapDataStore.setLastMapPosition("${latLng.latitude}|${latLng.longitude}")
                    }

                    if (isKeyboardVisible) {
                        keyboardController?.hide()
                    } else {
                        mapViewModel.updateSelectedLocation(latLng)
                        mapClicked = true
                    }
                },
                uiSettings = mapUiSettings,
                properties = mapProperties,
            ) {
                // Show marker at selected location
                selectedLocation?.let { location ->
                    Marker(
                        state = MarkerState(position = location.latLng),
                        title = "Marker",
                        snippet = "Selected location"
                    )
                    // Center camera if not from user click
                    if (!mapClicked) {
                        cameraPositionState.position =
                            CameraPosition.fromLatLngZoom(location.latLng, 15f)
                    }
                    mapClicked = false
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

            // Show address confirmation dialog.
            if (showUseAddressComponent) {
                //make sure savedPanelList is new
                favoritesViewModel.resetPanelList()
                selectedLocation?.let {
                    UseAddress(
                        address = it.address,
                        onCloseComponentClick = { hideAllOnScreenComponents() },
                        onUseAddressClicked = {
                            hideAllOnScreenComponents()
                            showUserInputForCalculationComponent = true
                        }
                    )
                }
            }
        }
        // Show calculation input form.
        if (showUserInputForCalculationComponent) {
            if (navFromFavorites.value) favoritesViewModel.resetPanelList()
            selectedLocation?.let {
                UserInputForCalculation(
                    initialArea = calculatedArea?.let { String.format("%.0f", it) } ?: "",
                    onBackClick = {
                        hideAllOnScreenComponents()

                        if (navFromFavorites.value) {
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
                        val priceZone = mapViewModel.getPowerZone(
                            latitude = it.latLng.latitude,
                            longitude = it.latLng.longitude
                        )
                        Log.i("TESTINGHKS", "$priceZone")
                         mapViewModel.getMonthlyAvgPrices(
                            priceZone = priceZone,
                            year = "2024"
                        ) { energyPrice ->
                             monthlyAvgPerYear = energyPrice
                             Log.i("TESTINGHKS", "${monthlyAvgPerYear.toString()}")

                             mapViewModel.getYearlyAvgPrice(priceZone, monthlyAvgPerYear) { avgPrice ->
                                 avgYearlyPrice = avgPrice
                                 Log.i("TESTINGHKS", avgYearlyPrice.toString())

                                 mapViewModel.calculateYearlyEnergyProductionAllPanels(
                                     panels = savedPanelList,
                                     longitude = it.latLng.longitude,
                                     latitude = it.latLng.latitude
                                 ) {
                                         result ->
                                     estimatedPowerProduction = result.toInt()
                                     estimatedSavedMoney = (result * avgYearlyPrice).toInt() // EGENTLIG energyprice (the avg) istedenfor 1.5, vil ikke bli banned
                                     hideAllOnScreenComponents()
                                     showSavedMoneyComponent = true
                                     keyboardController?.hide()
                                 }
                             }
                         }

                    },
                    addRoofButtonClicked = { area: Double, angle: Double, azimuth: Double, roofName: String ->
                        val panel = SavedPanel(
                            id = (savedPanelList.size).toString(),
                            name = roofName,
                            area = area,
                            angle = angle,
                            direction = azimuth,
                            yearlyPower = 0.0//energyPrice
                        )

                        favoritesViewModel.addPanelToFavorite(panel)
                        confirmationDialogText = confirmationPanelAdded
                        buttonText = confirmButtonText
                        hideAllOnScreenComponents()

                        if (navFromFavorites.value) {
                            favoritesViewModel.setWaitingFlag(true)
                            favoritesViewModel.setNavFlag(false)

                            mapViewModel.calculateYearlyEnergyProductionAllPanels(
                                panels = savedPanelList,
                                longitude = it.latLng.longitude,
                                latitude = it.latLng.latitude
                            ) {
                                favoritesViewModel.recalculateYearlyPower(chosenFav.value)
                            }
                            navigateToFavoritesDialog = true
                        } else {
                            showConfirmationDialog = true
                            showUserInputForCalculationComponent = true
                        }
                    },
                    panelListCount = if (navFromFavorites.value) chosenFav.value.panels.size else savedPanelList.size,
                    navFromFavorites = navFromFavorites.value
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

        // Show calculation results.
        if (showSavedMoneyComponent) {
            if (estimatedSavedMoney < 0) {
                Animation()
            } else {
                selectedLocation?.let {
                    ShowSavedMoney(
                        address = it.address,
                        estimatedPowerProduction = estimatedPowerProduction,
                        estimatedSavedMoney = estimatedSavedMoney,
                        onBackClick = {
                            hideAllOnScreenComponents()
                            showUserInputForCalculationComponent = true
                        },
                        onCloseComponentClick = { hideAllOnScreenComponents() },
                        onSaveFavoriteClicked = {
                            hideAllOnScreenComponents()
                            showSaveFavouriteComponent = true
                        },
                    )
                }
            }
        }

        // Show save favorite dialog.
        if (showSaveFavouriteComponent) {
            selectedLocation?.let {
                SaveFavorite(
                    address = it.address,
                    onBackClick = {
                        hideAllOnScreenComponents()
                        showSavedMoneyComponent = true
                    },
                    onCloseComponentClick = {
                        hideAllOnScreenComponents()
                    },
                    onSaveFavouriteWithPropertyTypeClicked = { isResidency, favoriteName ->
                        val saveFavorite = SavedFavorite(
                            savedName = favoriteName,
                            address = it.address,
                            isResidency = isResidency,
                            longitude = it.latLng.longitude,
                            latitude = it.latLng.latitude,
                            powerGenerated = estimatedPowerProduction.toDouble(),
                            moneySaved = estimatedSavedMoney.toDouble(),
                            panels = savedPanelList,
                            monthlyAvgPrices = monthlyAvgPerYear,
                            yearlyAvgPowerPrice = avgYearlyPrice
                        )
                        favoritesViewModel.addFavorite(saveFavorite)
                        favoritesViewModel.resetPanelList()
                        confirmationDialogText = confirmationFavoriteSaved
                        buttonText = confirmationSavedFavoriteButtonText
                        navigateToFavoritesDialog = true
                        hideAllOnScreenComponents()
                    }
                )
            }
        }


        if (showConfirmationDialog) {
            ConfirmationDialog(
                text = confirmationDialogText,
                onDismissRequest = {
                    showConfirmationDialog = false
                }
            )
        }
        if (navigateToFavoritesDialog) {
            GenericAlertDialog(
                titleText = confirmationDialogText,
                onDismissRequest = { navigateToFavorites()},
                buttonText = buttonText
            )
        }

    }
}
