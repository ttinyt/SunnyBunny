package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Forest
import androidx.compose.material.icons.outlined.House
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun SaveFavourite(address: String, onSaveFavouriteWithPropertyTypeClicked: () -> Unit) {
    var selectedPropertyType by remember { mutableStateOf("None") }

    Box(
        Modifier.fillMaxSize()
            .padding(start = 35.dp, top = 150.dp, end = 35.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.4f)
                .background(color = Color.White, shape = RoundedCornerShape(size = 28.dp))
                .padding(start = 50.dp, top = 26.dp, end = 50.dp, bottom = 19.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(
                    onClick = {},
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack, //back arrow
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
                IconButton(
                    onClick = {},
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = Color.Black
                    )
                }

            }
            Text(
                text = address,
                style = TextStyle(
                    fontSize = 16.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Center,
                    color = Color(0xFF000000),
                )
            )
            Button(
                onClick = { selectedPropertyType = "Bolig" }, //change color and save value
                colors = ButtonDefaults.buttonColors(
                    containerColor = if(selectedPropertyType =="Bolig")
                        MaterialTheme.colorScheme.tertiary else Variables.Primary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(132.dp)
                    .height(35.dp),
                contentPadding = PaddingValues(2.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.House, //house
                    contentDescription = "House Icon",
                    modifier = Modifier.size(20.dp).padding(end = 2.dp),
                    tint = Color.Black,
                )
                Text(
                    text = "Bolig",
                    style = TextStyle(
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight(400),
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                )
            }
            Button(
                onClick = { selectedPropertyType="Fritidsbolig" }, //change color and save value
                colors = ButtonDefaults.buttonColors(
                    containerColor = if(selectedPropertyType =="Fritidsbolig")
                        MaterialTheme.colorScheme.tertiary else Variables.Primary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(132.dp)
                    .height(35.dp),
                contentPadding = PaddingValues(2.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Forest,//secondaryhouse
                    contentDescription = "Trees Icon",
                    modifier = Modifier.size(20.dp).padding(end = 2.dp),
                    tint = Color.Black
                )
                Text(
                    text = "Fritidsbolig",
                    style = TextStyle(
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight(400),
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { onSaveFavouriteWithPropertyTypeClicked() },
                colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .width(60.dp)
                    .height(40.dp) ,
                contentPadding = PaddingValues(2.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder, //heart
                    contentDescription = "Favorite Icon",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Black
                )
            }
            Spacer(modifier = Modifier.weight(1f))

        }
    }
}

@Preview(showBackground = true)
@Composable
fun SaveFavouritePreview() {
    Team_22Theme{
        SaveFavourite(address = "Test Address") {
            // Handle save favourite action
        }
    }
}