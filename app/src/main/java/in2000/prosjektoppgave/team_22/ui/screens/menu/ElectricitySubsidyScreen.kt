package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.ExpandableElement
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.OpenEnovaLink

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElectricitySubsidyScreen (navController: NavController){

    //The list with questions answered - taken from Enova.no
    val questions = listOf(
        "Kan jeg få støtte?" to "Enovatilskuddet gir støtte til private" +
                " husholdninger som gjennomfører klimatiltak. Dette gjelder både hjemmet ditt og fritidsboligen din. Målet" +
                " med ordningen er å gi privatpersoner et intivativ til å gjennomføre smarte klimatiltak.\n" +
                "\nDu kan få penger tilbake for installasjon av solcelleanlegg, vindmøller eller" +
                "vannkraftverk i Norge, innen 12 måneder. Arbeidet må utføres av et registrert firma, med" +
                " riktig dokumentasjon. Støtte er også tilgjengelig for el-produksjon ved nybygging som tilvalg",
        "Hva får jeg i støtte?" to "Du kan få inntil 32.500 kroner i støtte når du begynner å produsere din egen" +
                " elektrisitet. Selve installasjonen av anlegget gir deg 7.500 kroner i støtte. Resten av støtten" +
                " avhenger av hvor stor kapasitet anlegget har. Du får 1250 kroner per kWp installert effekt," +
                " opptil 20 kW. ",
        "Hvordan får jeg støtte" to "Når solcelle-anlegget er installert og betalt, registrerer du kostnadene hos Enova. " +
                "Legg ved alle relevante fakturaer som dokumantasjon. Dette må gjøres innen 12 måneder etter anlegget er innkjøpt" +
                " og montert. "
    )

    //The screen itself
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        LargeTopAppBar(
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                )
                {
                    Text(
                        text = "Om strømstøtte",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            },
            navigationIcon = {
                IconButton( onClick = {navController.navigate("MenuScreen")} ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back Arrow",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
        )


        Spacer(modifier = Modifier.padding(16.dp))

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

        //URL to Enova - correct?
        OpenEnovaLink()

        Spacer(modifier = Modifier.weight(1f))

    }
}


/*
@Preview
@Composable
fun PreviewScreen(){
    Team_22Theme {
        ElectricitySubsidyScreen()
    }
}
 */