package in2000.prosjektoppgave.team_22

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import in2000.prosjektoppgave.team_22.ui.screens.AboutUsScreen
import in2000.prosjektoppgave.team_22.ui.screens.CalculationInfoScreen
import in2000.prosjektoppgave.team_22.ui.screens.EditRoofsScreen
import in2000.prosjektoppgave.team_22.ui.screens.ElectricitySubsidyScreen
import in2000.prosjektoppgave.team_22.ui.screens.FavoritesScreen
import in2000.prosjektoppgave.team_22.ui.screens.SettingsScreen
import in2000.prosjektoppgave.team_22.ui.screens.MapScreen
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import in2000.prosjektoppgave.team_22.viewModel.SettingsScreenViewModel

@Composable
fun Navigation(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = "HomeScreen"
    ) {
        composable("HomeScreen") { backstackentry ->
            val viewModel: MapViewModel = hiltViewModel(backstackentry)
            MapScreen(viewModel, modifier)
        }
        composable("SettingsScreen"){
            val viewModel: SettingsScreenViewModel = hiltViewModel()
            SettingsScreen(navController = navController, viewModel)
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

        composable("FavoritesScreen") { backstackentry ->
            val viewModel: FavoritesViewModel = hiltViewModel(backstackentry)
            FavoritesScreen(modifier, navController, viewModel)
        }

        composable("EditRoofsScreen") { backstackentry ->
            val parentEntry = remember(backstackentry) {
                navController.getBackStackEntry("FavoritesScreen")
            }
            val viewModel: FavoritesViewModel = hiltViewModel(parentEntry)
            EditRoofsScreen(modifier, navController, viewModel)
        }
    }
}