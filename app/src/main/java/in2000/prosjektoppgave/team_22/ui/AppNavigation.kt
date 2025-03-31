package in2000.prosjektoppgave.team_22.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "SettingsScreen"
    ) {
        composable("SettingsScreen"){
            MenuScreen(navController = navController)
        }
        composable("AboutUsScreen"){
            AboutUsScreen(navController)
        }
        composable("ElectricitySubsidyScreen"){
            ElectricitySubsidyScreen(navController)
        }
    }
}