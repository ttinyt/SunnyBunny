package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor
import in2000.prosjektoppgave.team_22.ui.theme.CustomPadding

@Composable
fun UseAddress(
    address: String,
    onCloseComponentClick: () -> Unit,
    onUseAddressClicked: () -> Unit
) {
    val secondaryColor = MaterialTheme.colorScheme.secondary

    // Box for all content of component
    Box(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp) // Horizontal padding.
            .padding(top = 140.dp), // Vertical padding.
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .widthIn(max = 400.dp)
                .heightIn(min = 200.dp)
                .clickable(
                    onClick = {},
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                )
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(28.dp))
                .padding(
                    start = CustomPadding.paddings.start,
                    top = CustomPadding.paddings.top,
                    end = CustomPadding.paddings.end,
                    bottom = CustomPadding.paddings.bottom),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Row for Close-icon
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = { onCloseComponentClick() }) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close",
                        tint = MaterialTheme.colorScheme.onBackground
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
                    color = MaterialTheme.colorScheme.onBackground,
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Button for confirming address.
            Button(
                onClick = { onUseAddressClicked() },
                colors = ButtonDefaults.buttonColors(containerColor = secondaryColor),
                modifier = Modifier
                    .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 100.dp))
                    .width(182.dp)
                    .height(40.dp)
            ) {
                Text(
                    text = stringResource(R.string.use_address),
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight(500),
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center,
                        letterSpacing = 0.15.sp
                    )
                )
            }
        }
    }
}