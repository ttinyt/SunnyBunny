package in2000.prosjektoppgave.team_22

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import in2000.prosjektoppgave.team_22.ui.screens.AboutUsScreen
import in2000.prosjektoppgave.team_22.ui.screens.CalculationInfoScreen
import in2000.prosjektoppgave.team_22.ui.screens.ElectricitySubsidyScreen
import in2000.prosjektoppgave.team_22.ui.screens.Favoritter
import in2000.prosjektoppgave.team_22.ui.screens.SettingsScreen
import in2000.prosjektoppgave.team_22.ui.screens.MapScreen
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme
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
        homeScreenString = "Favoritter" // PLACEHOLDER FOR FAVORITESCREEN
    }

    //Shared viewmodel
    val sharedViewModel: SettingsScreenViewModel = hiltViewModel()
    //val isDarkMode by sharedViewModel.isDarkTheme.collectAsState()

    // Navigation routes
    //Team_22Theme (darkTheme = isDarkMode) {

        NavHost(
            navController = navController,
            startDestination = homeScreenString
        ) {
            composable("MapScreen") {
                val viewModel: MapViewModel = hiltViewModel()
                MapScreen(viewModel, sharedViewModel, modifier)
            }
            composable("SettingsScreen") {
                //val settingsViewModel: SettingsScreenViewModel = hiltViewModel()
                SettingsScreen(navController, sharedViewModel)
            }
            composable("AboutUsScreen") {
                AboutUsScreen(navController)
            }
            composable("ElectricitySubsidyScreen") {
                ElectricitySubsidyScreen(navController)
            }
            composable("CalculationInfoScreen") {
                CalculationInfoScreen(navController)
            }
            composable("Favoritter") {
                Favoritter(navController)
            }
        }
    }
