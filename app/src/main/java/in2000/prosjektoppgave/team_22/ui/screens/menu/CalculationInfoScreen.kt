package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.CustomMediumTopAppBar

@Composable
fun CalculationInfoScreen(modifier: Modifier, navController: NavController) {

    Column (
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        CustomMediumTopAppBar("Hvordan vi regner ut", navController, "MenuScreen", true)
    }
}