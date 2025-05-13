package in2000.prosjektoppgave.team_22

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import in2000.prosjektoppgave.team_22.data.room.MapDataStore
import in2000.prosjektoppgave.team_22.ui.screens.OnBoardingScreen
import in2000.prosjektoppgave.team_22.ui.screens.SplashScreen
import in2000.prosjektoppgave.team_22.ui.screens.favorites.EditRoofsScreen
import in2000.prosjektoppgave.team_22.ui.screens.favorites.FavoritesScreen
import in2000.prosjektoppgave.team_22.ui.screens.map.MapScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.AboutUsScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.CalculationInfoScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.ElectricitySubsidyScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.MenuScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.SolarPanelInfoScreen
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import in2000.prosjektoppgave.team_22.viewModel.MenuScreenViewModel
import in2000.prosjektoppgave.team_22.viewModel.OnboardingViewModel

@SuppressLint("SuspiciousIndentation")
@Composable
fun Navigation(
    navController: NavHostController,
    modifier: Modifier,
    startDestination: String) {

    //to remember state in favoritescreen after navigating
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
    }

    //Initiate ViewModels once
    val mapViewModel: MapViewModel = hiltViewModel(viewModelStoreOwner)
    val favoritesViewModel: FavoritesViewModel = hiltViewModel(viewModelStoreOwner)
    val onboardingViewModel: OnboardingViewModel = hiltViewModel(viewModelStoreOwner)
    val menuScreenViewModel: MenuScreenViewModel = hiltViewModel(viewModelStoreOwner)

    // Load last map position
    val context = LocalContext.current
    val mapDataStore = MapDataStore(context)

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("Splash"){
            SplashScreen(navController)
        }
        composable("OnBoardingScreen"){
            OnBoardingScreen(navController, onboardingViewModel)
        }
        composable("MapScreen") {
            MapScreen(
                modifier = modifier,
                favoritesViewModel = favoritesViewModel,
                mapViewModel = mapViewModel,
                sharedViewModel = menuScreenViewModel,
                navigateToFavorites = {navController.navigate("FavoritesScreen")},
                mapDataStore = mapDataStore
            )
        }
        composable("MenuScreen") {
            MenuScreen(modifier, navController)
        }
        composable("AboutUsScreen") {
            AboutUsScreen(modifier, navController)
        }
        composable("ElectricitySubsidyScreen") {
            ElectricitySubsidyScreen(modifier, navController)
        }
        composable("SolarPanelInfoScreen") {
            SolarPanelInfoScreen(modifier, navController)
        }
        composable("CalculationInfoScreen") {
            CalculationInfoScreen(modifier, navController)
        }
        composable("FavoritesScreen") {
            FavoritesScreen(modifier, navController, favoritesViewModel)
        }
        composable("EditRoofsScreen") {
            EditRoofsScreen(modifier, navController, favoritesViewModel)
        }
    }
}