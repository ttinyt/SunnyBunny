package in2000.prosjektoppgave.team_22.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.components.Variables
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme

@Composable
fun MenuScreen (modifier: Modifier) {

    //Viewmodel her?

    //The whole screen itself
    Column(
        modifier
            .fillMaxSize()
            .background(Variables.Primary)
            .padding(top = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ){

        //Top bar - "Innstillinger"
        Row (
            modifier
                .fillMaxWidth(0.85f)
                .fillMaxHeight(0.1f)
                .background(Variables.Secondary, shape = RoundedCornerShape(size = 16.dp)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ){

            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = "Settings Icon"
            )

            Text(
                text = "Innstillinger",
                style = TextStyle(
                    fontSize = 20.sp
                )
            )
        }

        //The main box with the settings
        //Each setting is a row.
        Column (
            modifier
                .fillMaxWidth(0.85f)
                .fillMaxHeight(0.8f)
                .background(Variables.Secondary, shape = RoundedCornerShape(size = 16.dp))
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Row {

                //Implement the switch here

                Text(
                    text = "Dark mode",
                    style = TextStyle(
                        fontSize = 20.sp
                    )
                )
            }

            Row {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "Info Icon"
                )

                Text(
                    text = "Om oss",
                    style = TextStyle(
                        fontSize = 20.sp
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Team_22Theme {
        MenuScreen(modifier = Modifier)
    }
}