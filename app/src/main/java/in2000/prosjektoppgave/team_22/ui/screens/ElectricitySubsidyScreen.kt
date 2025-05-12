package in2000.prosjektoppgave.team_22.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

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

@Composable
fun ExpandableElement(question: String, answer: String){

    var isExpaned by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {

        Row (
            modifier = Modifier
                .clickable { isExpaned = !isExpaned }
        ){
            //The question itself
            Text(
                text = question,
                fontSize = 20.sp,
                modifier = Modifier.weight(1f)
            )

            //The toggle icon
            Icon(
                imageVector = if (isExpaned) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                contentDescription = "Expanded or not Icon"
            )
        }

        //Line under the question
        HorizontalDivider(
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.onBackground)

        //If expanded show answer under the row
        if (isExpaned) {
            Text(
                fontSize = 16.sp,
                fontFamily = FontFamily.Default,
                text = answer,
                lineHeight = 32.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
fun OpenEnovaLink(){
    val context = LocalContext.current
    val url = "https://www.enova.no/"

    Text(
        text = "Les mer på Enova",
        color = MaterialTheme.colorScheme.inverseSurface,
        textDecoration = TextDecoration.Underline,
        modifier = Modifier.clickable {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }
    )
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