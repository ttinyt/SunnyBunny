package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.CustomMediumTopAppBar

@Composable
fun AboutUsScreen(modifier: Modifier, navController: NavController) {

    //The whole screen
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //The headline
        CustomMediumTopAppBar(stringResource(R.string.about_us), navController, "MenuScreen", true)

        //The Info itself
        Column(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .background(
                    MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(size = 16.dp)
                )
                .padding(20.dp)
        ) {
            Text(
                text = stringResource(R.string.about_us_text),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}