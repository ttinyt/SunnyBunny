package in2000.prosjektoppgave.team_22.ui.screens.favorites.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun FavoriteButton(
    onClick: () -> Unit,
    buttonText: String,
    color: Color,
    icon: ImageVector,
    description: String
) {
    Button(
        onClick = {
            onClick()
        },
        modifier = Modifier
            .fillMaxWidth(0.64f)
            .padding(vertical = 10.dp),
        shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = buttonText,
                color = color,
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )

            Icon(
                imageVector = icon,
                contentDescription = description,
                tint = color,
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }
    }
}