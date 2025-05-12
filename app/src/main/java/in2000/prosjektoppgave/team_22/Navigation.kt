package in2000.prosjektoppgave.team_22

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import in2000.prosjektoppgave.team_22.ui.screens.*
import in2000.prosjektoppgave.team_22.ui.screens.favorites.EditRoofsScreen
import in2000.prosjektoppgave.team_22.ui.screens.favorites.FavoritesScreen
import in2000.prosjektoppgave.team_22.ui.screens.map.MapScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.AboutUsScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.CalculationInfoScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.ElectricitySubsidyScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.MenuScreen
import in2000.prosjektoppgave.team_22.ui.screens.menu.SolarPanelInfoScreen
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel
import in2000.prosjektoppgave.team_22.viewModel.MenuScreenViewModel

@SuppressLint("SuspiciousIndentation")
@Composable
fun Navigation(
    navController: NavHostController,
    modifier: Modifier,
    startDestination: String) {

    //Shared viewmodel
    val sharedViewModel: MenuScreenViewModel = hiltViewModel()
    val favoritesViewModel: FavoritesViewModel = hiltViewModel()

    //to remember state in favoritescreen after navigating
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
    }

        NavHost(
            navController = navController,
            startDestination = startDestination
        ) {
            composable("Splash"){
                SplashScreen(navController)
            }
            composable("OnBoardingScreen"){
                OnBoardingScreen(navController)
            }
            composable("MapScreen") {
                val viewModel: FavoritesViewModel = hiltViewModel(viewModelStoreOwner)
                MapScreen(
                    modifier = modifier,
                    favoritesViewModel = viewModel,
                    navigateToFavorites = {navController.navigate("FavoritesScreen")})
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
                val viewModel: FavoritesViewModel = hiltViewModel(viewModelStoreOwner)
                FavoritesScreen(modifier, navController, viewModel)
            }

            composable("EditRoofsScreen") {
                val viewModel: FavoritesViewModel = hiltViewModel(viewModelStoreOwner)
                EditRoofsScreen(modifier, navController, viewModel)
            }
        }
    }