package in2000.prosjektoppgave.team_22

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import in2000.prosjektoppgave.team_22.ui.screens.AboutUsScreen
import in2000.prosjektoppgave.team_22.ui.screens.CalculationInfoScreen
import in2000.prosjektoppgave.team_22.ui.screens.ElectricitySubsidyScreen
import in2000.prosjektoppgave.team_22.ui.screens.MenuScreen
import in2000.prosjektoppgave.team_22.ui.screens.MapScreen
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import in2000.prosjektoppgave.team_22.viewModel.SettingsScreenViewModel

@Composable
fun Navigation(navController: NavHostController, modifier: Modifier) {
    /* Checks if there are any favorites saved in database.
    If so, opens up "FavoriteScreen" when launching the app instead
    of the mapscreen.
     */
    var numberOfFavoritesSaved: Int = 0 // HARDCODED VALUE UNTIL NUMBER EXISTS FROM DATABASE.
    var homeScreenString: String // String for deciding HomeScreen

    if (numberOfFavoritesSaved == 0) {
        homeScreenString = "MapScreen"
    } else {
        homeScreenString = "AboutUsScreen" // PLACEHOLDER FOR FAVORITESCREEN
    }

    // Navigation routes
    NavHost(
        navController = navController,
        startDestination = homeScreenString
    ) {
        composable("MapScreen") {
            val viewModel: MapViewModel = hiltViewModel()
            MapScreen(viewModel, modifier)
        }
        composable("MenuScreen"){
            MenuScreen(navController = navController)
        }
        composable("AboutUsScreen"){
            AboutUsScreen(navController)
        }
        composable("ElectricitySubsidyScreen"){
            ElectricitySubsidyScreen(navController)
        }
        composable("CalculationInfoScreen"){
            CalculationInfoScreen(navController)
        }
    }
}