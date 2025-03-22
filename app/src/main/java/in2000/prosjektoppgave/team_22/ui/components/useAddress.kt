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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Hardcoded variables that needs to be changed to use UIState.
var address = "Arnljot Johnstadsveg 40\n2312, Ottestad, Norge"

@Preview
@Composable
fun UseAddress() {
    Box(
        Modifier.fillMaxSize()
            .padding(start = 35.dp, top = 150.dp, end = 35.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.3f)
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
                onClick = { /*TODO - Funksjon som tar oss til neste side.*/ },
                colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = Color(0xFF000000), shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(132.dp)
                    .height(40.dp)
            ) {
                Text(
                    text = "Bruk adresse",
                    style = TextStyle(
                        fontSize = Variables.LabelLargeSize,
                        lineHeight = Variables.LabelLargeLineHeight,
                        fontWeight = FontWeight(500),
                        color = Color(0xFF000000),
                        textAlign = TextAlign.Center,
                        letterSpacing = Variables.LabelLargeTracking,
                    )
                )
            }
        }
    }
}

object Variables {
    val Secondary: Color = Color(0xFFFFECB3)
    val LabelLargeSize: TextUnit = 14.sp
    val LabelLargeLineHeight: TextUnit = 20.sp
    val LabelLargeTracking: TextUnit = 0.1.sp
}