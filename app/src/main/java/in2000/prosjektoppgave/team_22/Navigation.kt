package in2000.prosjektoppgave.team_22

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import in2000.prosjektoppgave.team_22.ui.screens.*
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel
import in2000.prosjektoppgave.team_22.viewModel.MenuScreenViewModel

@SuppressLint("SuspiciousIndentation")
@Composable
fun Navigation(
    navController: NavHostController,
    modifier: Modifier,
    startDestination: String) {
    /* Checks if there are any favorites saved in database.
    If so, opens up "FavoriteScreen" when launching the app instead
    of the mapscreen.
     */
    var numberOfFavoritesSaved: Int = 0 // HARDCODED VALUE UNTIL NUMBER EXISTS FROM DATABASE.
    var homeScreenString: String // String for deciding HomeScreen

    if (numberOfFavoritesSaved == 0) {
        homeScreenString = "MapScreen"
    } else {
        homeScreenString = "FavoritesScreen"
    }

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
                MapScreen(modifier, viewModel)
            }
            composable("MenuScreen") {
                MenuScreen(navController)
            }
            composable("AboutUsScreen") {
                AboutUsScreen(navController)
            }
            composable("ElectricitySubsidyScreen") {
                ElectricitySubsidyScreen(navController)
            }
            composable("SolarPanelInfoScreen") {
                SolarPanelInfoScreen(navController)
            }
            composable("CalculationInfoScreen") {
                CalculationInfoScreen(navController)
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