package in2000.prosjektoppgave.team_22.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBackIosNew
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.ui.test.IkonRad

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutUsScreen(navController: NavController) {

    //The whole screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        //The headline
        LargeTopAppBar(
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                )
                {
                    Text(
                        text = "Om oss",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = { "TODO" }) {
                    Icon(
                        imageVector = Icons.Outlined.ArrowBackIosNew,
                        contentDescription = "Arrow Back"
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
        )

        Spacer(modifier = Modifier.padding(20.dp))

        //The Info itself
        Column(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .fillMaxHeight(0.8f)
                .background(
                    MaterialTheme.colorScheme.secondary,
                    shape = RoundedCornerShape(size = 16.dp)
                )
                .padding(20.dp)
        ) {
            Text(
                text = "Vi er en gruppe studenter ved Insitutt for informatikk ved universitetet i oslo." +
                        "Denne appen er laget i forbindelse med kurset IN2000 - Software Engineering. Denne appen" +
                        " lar brukeren regne ut hvor mye energi og penger man sparer ved å " +
                        "installere solcellepaneler på hjem eller fritidsbolig. Appen " +
                        "er laget i samråd med erfarne brukere av solcellepaneler. "
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        //Bottom app bar
        IkonRad()
    }
}


/*
@Preview(showBackground = true)
@Composable
fun PreviewAboutUsScreen(){
    Team_22Theme {
        AboutUsScreen()
    }
}
 */