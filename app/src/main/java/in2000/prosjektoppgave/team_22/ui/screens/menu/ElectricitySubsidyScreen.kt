package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.OpenEnovaLink

@Composable
fun ElectricitySubsidyScreen (modifier: Modifier,navController: NavController){

    //The list with questions answered - taken from Enova.no
    val questions = listOf(
        stringResource(R.string.support_question_title) to stringResource(R.string.support_question_body),
        stringResource(R.string.support_amount_title) to stringResource(R.string.support_amount_body),
        stringResource(R.string.support_how_title) to stringResource(R.string.support_how_body)
    )

    //The screen itself
    Column (
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        CustomMediumTopAppBar(stringResource(R.string.about_electricy_subsidy), navController, "MenuScreen", true)

        Spacer(modifier = Modifier.padding(12.dp))

        //Column with the menu
        LazyColumn(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
        ) {

            items(questions) { (question, answer) ->
                ExpandableElement(question, answer)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        OpenEnovaLink()

        Spacer(modifier = Modifier.weight(1f))

    }
}