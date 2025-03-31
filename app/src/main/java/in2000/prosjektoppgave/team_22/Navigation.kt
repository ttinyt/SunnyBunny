package in2000.prosjektoppgave.team_22

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import in2000.prosjektoppgave.team_22.ui.screens.MapScreen
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel

@Composable
fun Navigation(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "HomeScreen"
    ) {
        composable("HomeScreen") {
            val viewModel: MapViewModel = hiltViewModel()
            MapScreen(viewModel, modifier)
        }
    }
}

fun popBackStackFunction() {

}