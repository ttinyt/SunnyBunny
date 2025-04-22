package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SaveFavourite(address: String, latitude: Double, longitude: Double, onSaveFavouriteClicked: () -> Unit) {
    Box(
        Modifier.fillMaxSize()
            .padding(start = 35.dp, top = 150.dp, end = 35.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.4f)
                .background(color = Color(0xE5FFFFFF), shape = RoundedCornerShape(size = 28.dp))
                .padding(start = 50.dp, top = 26.dp, end = 50.dp, bottom = 19.dp),
            verticalArrangement = Arrangement.spacedBy(45.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = address,
                style = TextStyle(
                    fontSize = 17.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Center,
                    color = Color(0xFF000000),
                )
            )
            Button(
                onClick = { TODO() },
                colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(132.dp)
                    .height(40.dp)
            ) {
                Icon(
                    imageVector = TODO(), //bolig
                    contentDescription = "House Icon",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Black
                )
            }
            Button(
                onClick = { TODO() },
                colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(132.dp)
                    .height(40.dp)
            ) {
                Icon(
                    imageVector = TODO(),//hytte
                    contentDescription = "Trees Icon",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Black
                )
            }

            Button(
                onClick = { onSaveFavouriteClicked() },
                colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(132.dp)
                    .height(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder, //hjerte
                    contentDescription = "Favorite Icon",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Black
                )
            }
        }
    }
}