package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculationInfoScreen(navController: NavController) {

    //Text
    val textColor = MaterialTheme.colorScheme.onBackground
    val textStyle = MaterialTheme.typography.bodyLarge
    val textSize = MaterialTheme.typography.bodyLarge.fontSize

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
                        text = "Om utregningen",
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
                        tint = textColor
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

                    Text(
                        text = "For å gi et realistisk estimat på hvor mye strøm solcellepanelene dine kan produsere," +
                                " henter vi inn værforholdene på adressen din.",
                        style = textStyle,
                        color = textColor,
                        //modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Text(
                        text = "Vi bruker værdata fra Frost -\nsom temperatur, skydekke og snødybde. " +
                                "For å justere hvor mye solenergi som faktisk når panelene dine. " +
                                "For eksempel kan snø dekke til panelene, skyer redusere sollyset, " +
                                "og høy temperatur påvirke effektiviteten.",
                        style = textStyle,
                        color = textColor,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Text(
                        text = "Dette kombineres med solinnstrålingsdata fra PVGIS," +
                                "som gir et utgangspunkt for hvor mye solenergi som treffer taket ditt" +
                                "basert på beliggenhet, vinkel og himmelretning." +
                                "PVGIS henter solstrålingsdata fra hele Europa og tilbyr en solid historisk database.",
                        style = textStyle,
                        color = textColor,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Text(
                        text = "Basert på det justerte sollyset og hvor stor del av taket som dekkes av paneler," +
                                "regner appen ut hvor mye strøm du kan forvente å produsere i løpet av et år.",
                        style = textStyle,
                        color = textColor,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Text(
                        text = "Til slutt bruker vi strømprisdata fra Hvakosterstrømmen for å beregne " +
                                "hvor mye du potensielt kunne spart. Ved å multiplisere" +
                                "strømproduksjonen med gjennomsnittlig strømpris i din region.",
                        style = textStyle,
                        color = textColor,
                        modifier = Modifier.padding(vertical = 16.dp)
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
        color = MaterialTheme.colorScheme.onBackground
    )
}

@Composable
private fun SectionText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onBackground
    )
}




@Preview
@Composable
fun CalculationInfoScreenPreview(){
    Team_22Theme{
        val navController = rememberNavController()
        CalculationInfoScreen(navController = navController)

    }
}
