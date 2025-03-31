package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.theme.customFontFamily

@Composable
fun UserInputForCalculation() {
    Row(
        modifier = Modifier
            .padding(start = 28.dp, end = 28.dp)
            .width(311.dp)
            .height(515.dp)
            .background(color = Color(0xE5FFFFFF), shape = RoundedCornerShape(size = 28.dp))
    ) {
        Text(
            modifier = Modifier
                .padding(top = 26.dp, start = 40.dp, end = 40.dp),
            text = "Arnljot Johnstadsveg 40\n2312, Ottestad, Norge",
            style = TextStyle(
                fontSize = 16.sp,
                fontFamily = customFontFamily,
                fontWeight = FontWeight.Normal,
                color = Color.Black
            )
        )
    }
}