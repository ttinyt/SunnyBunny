package in2000.prosjektoppgave.team_22.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.test.IkonRad
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme


@Composable
fun AboutUsScreen(modifier: Modifier){

    //The whole screen
    Column (
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        //The headline
        Column (
            modifier
                .padding(top = 80.dp)
        )
        {
            Text(
                text = "Om oss",
                fontWeight = FontWeight.Bold,
                style = TextStyle(
                    fontSize = 20.sp),
                color = MaterialTheme.colorScheme.tertiary
            )
        }

        Spacer(modifier.padding(20.dp))

        //The Info itself
        Column (
            modifier
                .fillMaxWidth(0.8f)
                .fillMaxHeight(0.8f)
                .background(MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(size = 16.dp))
                .padding(20.dp)
        ){
            Text(
                text = "Vi er en gruppe studenter ved Insitutt for informatikk ved universitetet i oslo." +
                        "Denne appen er laget i forbindelse med kurset IN2000 - Software Engineering. Denne appen" +
                        " lar brukeren regne ut hvor mye energi og penger man sparer ved å " +
                        "installere solcellepaneler på hjem eller fritidsbolig. Appen " +
                        "er laget i samråd med erfarne brukere av solcellepaneler. "
            )
        }

        Spacer(modifier.weight(1f))

        //Bottom app bar
        IkonRad()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAboutUsScreen(){
    Team_22Theme {
        AboutUsScreen(modifier = Modifier)
    }
}