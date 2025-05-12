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
import androidx.compose.foundation.layout.height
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
fun SolarPanelInfoScreen (navController: NavController) {

    //The list with questions answered - taken from Enova.no
    val questions = listOf(
        "Hva koster det?" to "Solcellerpaneler koster typisk mellom 2000 og 4000 kroner per kvadratmeter. I tillegg kommer installasjon. " +
                "For nøyaktige pristilbud lønner det seg å kontakte flere ulike tilbydere.",

        "Lønner det seg?" to "Det er vanskelig å si om et solcelleanlegg til lønne seg eller ikke." +
                "Typisk ser man at man kan tjene inn det man har brukt på anlegget i løpet av 15-20 år.",

        "Kan jeg selg strøm?" to "Ja, du kan selge overskuddsstrøm. " +
                "Typisk vil strømmen som er til overs automatisk selges til din strømleverandør " +
                "og dette trekkes fra på neste strømregning. Dette kan avtales med din strømleverandør.",

        "Solceller om vinteren" to "Solceller vil ikke nødvendigvis fungere like godt om vinteren som om sommeren.",

        "Solceller og miljø" to "Solceller er en ren energikilde som ikke produserer noen utslipp.",

        "Solkonto" to "Opprett solkonto hos din strømleverandør"
    )

    Column(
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
                ) {
                    Text(
                        text = "Om solceller",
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

        Spacer(modifier = Modifier.padding(16.dp))

        // 🔽 Make only the list scrollable
        LazyColumn(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .weight(1f) // <- this allows it to fill the remaining space and scroll
                .fillMaxWidth()
        ) {
            items(questions) { (question, answer) ->
                ExpandableElements(question, answer)
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ExpandableElements(question: String, answer: String){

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
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp), thickness = 0.5.dp, color = Color.Black)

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