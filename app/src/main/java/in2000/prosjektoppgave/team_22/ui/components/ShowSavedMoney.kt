package in2000.prosjektoppgave.team_22.ui.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor

@Composable
fun ShowSavedMoney(address: String, latitude: Double, longitude: Double, estimatedPowerProduction: Int, estimatedSavedMoney: Int) {
    Log.d("ShowSavedMoney", "Address: $address")
    Log.d("ShowSavedMoney", "Latitude: $latitude")
    Log.d("ShowSavedMoney", "Longitude: $longitude")
    Log.d("ShowSavedMoney", "Estimated Power Production: $estimatedPowerProduction")
    Log.d("ShowSavedMoney", "Estimated Saved Money: $estimatedSavedMoney")

    Box(
        Modifier.fillMaxSize()
            .padding(start = 35.dp, top = 150.dp, end = 35.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.8f)
                .clickable(
                    onClick = {},
                    indication = null, // Fjerner ripple-effekten
                    interactionSource = remember { MutableInteractionSource() } // Kreves når indication settes til null
                )
                .background(color = Color(0xFFFFFFFF), shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(28.dp))
                .padding(start = 50.dp, top = 26.dp, end = 50.dp, bottom = 19.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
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
            Icon(
                imageVector = Icons.Outlined.Bolt,
                contentDescription = "Bolt Icon",
                modifier = Modifier.size(32.dp),
                tint = Color(0xFFFFA000)
            )
            Text(
                text = "Du kan forvente å produsere $estimatedPowerProduction kWh i året ved denne adressen.",
                style = TextStyle(
                    fontSize = 17.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Center,
                    color = Color(0xFF000000),
                )
            )
            Icon(
                imageVector = Icons.Outlined.WbSunny,
                contentDescription = "Bolt Icon",
                modifier = Modifier.size(32.dp),
                tint = Color(0xFFFFA000)
            )
            Text(
                text = "Basert på våre utregninger kan du spare ca. $estimatedSavedMoney kr i året ved å installere solcellepaneler ved denne adressen.",
                style = TextStyle(
                    fontSize = 17.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Center,
                    color = Color(0xFF000000),
                )
            )
            Icon(
                painter = painterResource(id = R.drawable.info_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                contentDescription = "Info Icon",
                modifier = Modifier.size(32.dp),
                tint = Color.Black
            )

            Button(
                onClick = { /* TODO */ },
                colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(160.dp)
                    .height(40.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Lagre favoritt  ",
                        style = TextStyle(
                            fontSize = Variables.LabelLargeSize,
                            lineHeight = Variables.LabelLargeLineHeight,
                            fontWeight = FontWeight(500),
                            color = Color(0xFF000000),
                            textAlign = TextAlign.Center,
                            letterSpacing = Variables.LabelLargeTracking,
                        )
                    )
                    Icon(
                        imageVector = Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite Icon",
                        modifier = Modifier.size(18.dp),
                        tint = Color.Black
                    )
                }
            }

        }
    }
}