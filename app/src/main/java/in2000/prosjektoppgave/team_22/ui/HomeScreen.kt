package in2000.prosjektoppgave.team_22.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme

@Composable
fun HomeScreen(modifier: Modifier) {

    Column (
        modifier.fillMaxSize()
        .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier.padding(top = 140.dp))

        Text(
            text = "Velkommen!",
            style = TextStyle(
                fontSize = 32.sp,
                fontWeight = FontWeight(500),
                color = MaterialTheme.colorScheme.tertiary,
            )
        )

        Spacer(modifier.weight(1f))

        //remove if app functionality is unecessary
        AppFunctionality(modifier)
        Spacer(modifier.padding(8.dp))

        Text(
            text = "1. Søk opp adressen din i kartet\n2. Beregn strømproduksjon\n3. Lagre favoritter\n4. Se informasjon om strømstøtte",
            style = TextStyle(
            fontSize = 16.sp,
            fontWeight = FontWeight(500),
            ),
        )

        Spacer(modifier.weight(1f))



        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
            shape = RoundedCornerShape(size = 100.dp),
            modifier = modifier
                .border(width = 1.dp, color = Color.Black, shape = RoundedCornerShape(size = 100.dp))
                .padding(0.5.dp)
                .width(261.dp)
                .height(65.dp)

        ) {
            Text("Gå til kart", color = Color.Black, fontSize = 24.sp)
        }

        Spacer(modifier.padding(bottom = 150.dp))




    }
}

@Composable
fun AppFunctionality(modifier: Modifier) {

    Column(
        modifier.fillMaxWidth(0.9f)
            .background(color = MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(size = 28.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            text = "Apps Funksjonalitet",
            textAlign = TextAlign.Center,
                    style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,

            )
        )
        Spacer(modifier.padding(16.dp))

        Text(
            text = "I appen skal man finne kartkoordinater for adressen og bekrefte adressen.\nDeretter skal man taste inn: Areal takoverflate, Takvinkel, og Retningen.\n\nTil slutt får man resultater på hvor mye størm man kan produsere i året på den adressen.\n",
            textAlign = TextAlign.Center,
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight(500),
            )
        )
    }

}

@Preview(showBackground = true)
@Composable
fun HomeScreenpreview() {
    Team_22Theme {
        HomeScreen(modifier = Modifier)
    }

}