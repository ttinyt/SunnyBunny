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
import in2000.prosjektoppgave.team_22.ui.screens.Favoritter
import in2000.prosjektoppgave.team_22.ui.screens.SettingsScreen
import in2000.prosjektoppgave.team_22.ui.screens.MapScreen
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import in2000.prosjektoppgave.team_22.viewModel.SettingsScreenViewModel

@Composable
fun Navigation(navController: NavHostController, modifier: Modifier, screenViewModel: SettingsScreenViewModel) {
    NavHost(
        navController = navController,
        startDestination = "HomeScreen"
    ) {
        composable("HomeScreen") {
            val viewModel: MapViewModel = hiltViewModel()
            MapScreen(viewModel, modifier)
        }
        composable("SettingsScreen"){
            SettingsScreen(navController = navController, screenViewModel)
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
        composable("Favoritter"){
            Favoritter(navController)
        }
    }
}