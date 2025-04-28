package in2000.prosjektoppgave.team_22

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import in2000.prosjektoppgave.team_22.ui.screens.AboutUsScreen
import in2000.prosjektoppgave.team_22.ui.screens.CalculationInfoScreen
import in2000.prosjektoppgave.team_22.ui.screens.ElectricitySubsidyScreen
import in2000.prosjektoppgave.team_22.ui.screens.FavoritesScreen
import in2000.prosjektoppgave.team_22.ui.screens.SettingsScreen
import in2000.prosjektoppgave.team_22.ui.screens.MapScreen
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import in2000.prosjektoppgave.team_22.viewModel.SettingsScreenViewModel
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel

@SuppressLint("SuspiciousIndentation")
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
        homeScreenString = "FavoritesScreen"
    }


    //Shared viewmodel
    val sharedViewModel: SettingsScreenViewModel = hiltViewModel()
    val favoritesViewModel: FavoritesViewModel = hiltViewModel()

        NavHost(
            navController = navController,
            startDestination = homeScreenString
        ) {
            composable("MapScreen") {
                val viewModel: MapViewModel = hiltViewModel()
                MapScreen(viewModel, sharedViewModel, favoritesViewModel, modifier)
            }
            composable("SettingsScreen") {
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
            composable("FavoritesScreen"){
                FavoritesScreen(modifier, navController)
            }
        }
    }
