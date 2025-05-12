package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined._360
import androidx.compose.material.icons.outlined.AcUnit
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.Thermostat
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculationInfoScreen(navController: NavController) {

    //The whole screen
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LargeTopAppBar(
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                )
                {
                    Text(
                        text = stringResource(R.string.how_we_calculate_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = { navController.navigate("MenuScreen") }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back Arrow",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .background(
                    MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(size = 16.dp)
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    SectionTitle(
                        title = stringResource(R.string.how_we_calculate_solarpower_info_title)
                    )
                    SectionText(
                        text = AnnotatedString.fromHtml(stringResource(R.string.calculate_intro))
                    )
                    SectionTitle(
                        title = stringResource(R.string.sunrays_info_title)
                    )
                    SectionText(
                        text = AnnotatedString.fromHtml(stringResource(R.string.sunrays_info))
                    )
                    SectionTitle(
                        title = stringResource(R.string.weather_and_environment_adjustments_info_title)
                    )
                    SectionText(
                        text = AnnotatedString.fromHtml(stringResource(R.string.adjustment_intro))
                    )
                    SectionTextRow(
                        text = AnnotatedString.fromHtml(stringResource(R.string.cloud_cover_info)),
                        icon = Icons.Outlined.Cloud,
                        contentDescription = "cloud"
                    )
                    SectionTextRow(
                        text = AnnotatedString.fromHtml(stringResource(R.string.snow_depth_info)),
                        icon = Icons.Outlined.AcUnit,
                        contentDescription ="snow"
                    )
                    SectionTextRow(
                        text = AnnotatedString.fromHtml(stringResource(R.string.temperature_info)),
                        icon = Icons.Outlined.Thermostat,
                        contentDescription ="thermostat"
                    )
                    SectionTextRow(
                        text = AnnotatedString.fromHtml(stringResource(R.string.sky_direction_info)),
                        icon = Icons.AutoMirrored.Outlined._360,
                        contentDescription ="direction 360 arrow"
                    )
                    SectionTitle(
                        title = stringResource(R.string.loss_and_effectivity_info_title)
                    )
                    SectionText(
                        text = AnnotatedString.fromHtml(stringResource(R.string.solar_energy_loss_efficiency_info))
                    )
                    SectionTitle(
                        title = stringResource(R.string.electricity_production_info_title)
                    )
                    SectionText(
                        text = AnnotatedString.fromHtml(stringResource(R.string.electricity_production_info_body))
                    )
                    SectionTitle(
                        title = stringResource(R.string.money_saved_info_title)
                    )
                    SectionText(
                        text = AnnotatedString.fromHtml(stringResource(R.string.money_saved_info_body))
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String){
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.secondary
    )
}

@Composable
private fun SectionText(text: AnnotatedString) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onBackground
    )
}
@Composable
private fun SectionTextRow(text: AnnotatedString, icon: ImageVector, contentDescription: String){
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier
                .size(20.dp)
                .padding(end = 8.dp),
            tint = MaterialTheme.colorScheme.onBackground
        )
        SectionText(text)
    }
}

@Preview
@Composable
fun CalculationInfoScreenPreview(){
    Team_22Theme{
        val navController = rememberNavController()
        CalculationInfoScreen(navController = navController)
    }
}
