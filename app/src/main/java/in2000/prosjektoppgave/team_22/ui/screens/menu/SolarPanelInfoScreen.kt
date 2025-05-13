package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.CustomMediumTopAppBar
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.ExpandableElement

@Composable
fun SolarPanelInfoScreen (modifier: Modifier, navController: NavController) {

    //The list with questions answered - taken from Enova.no
    val questions = listOf(
        stringResource(R.string.cost_title) to stringResource(R.string.cost_body),
        stringResource(R.string.is_it_worth_it_title) to stringResource(R.string.is_it_worth_it_body),
        stringResource(R.string.can_i_sell_power_title) to stringResource(R.string.can_i_sell_power_body),
        stringResource(R.string.solarpanel_in_winter_title) to stringResource(R.string.solarpanel_in_winter_body),
        stringResource(R.string.environment_solar_title) to stringResource(R.string.environment_solar_body),
        stringResource(R.string.solkonto_title) to stringResource(R.string.solkonto_body)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CustomMediumTopAppBar(stringResource(R.string.solar_panel_info_title), navController, "MenuScreen", true)

        Spacer(modifier = Modifier.padding(12.dp))

        // Make only the list scrollable
        LazyColumn(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .weight(1f) // <- this allows it to fill the remaining space and scroll
                .fillMaxWidth()
        ) {
            items(questions) { (question, answer) ->
                ExpandableElement(question, answer)
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

