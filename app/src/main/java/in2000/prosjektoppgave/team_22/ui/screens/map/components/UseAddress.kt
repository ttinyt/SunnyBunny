package in2000.prosjektoppgave.team_22.ui.screens.map.components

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Forest
import androidx.compose.material.icons.outlined.House
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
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
    onUseAddressClicked: (Boolean) -> Unit
) {
    val secondaryColor = MaterialTheme.colorScheme.secondary

    //if true, the user has selected "Bolig" and if false, the user has selected "Fritidsbolig"
    var isResidency by remember { mutableStateOf(true) }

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
            verticalArrangement = Arrangement.SpaceEvenly,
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

            Spacer(modifier = Modifier.padding(8.dp))

            // Row for radio buttons
            Box(modifier = Modifier.fillMaxWidth(0.7f), contentAlignment = Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.Start,
                    modifier = Modifier.padding(start = 35.dp, top = 10.dp, bottom = 10.dp)
                ) {
                    RadioButtonRow(
                        icon = Icons.Outlined.House,
                        contentDescription = "House",
                        label = stringResource(R.string.house),
                        isSelected = isResidency,
                        onClick = { isResidency = true }
                    )
                    RadioButtonRow(
                        icon = Icons.Outlined.Forest,
                        contentDescription = "Trees",
                        label = stringResource(R.string.secondary_home),
                        isSelected = !isResidency,
                        onClick = { isResidency = false }
                    )
                }
            }
            Spacer(modifier = Modifier.padding(8.dp))

            // Button for confirming address.
            Button(
                onClick = { onUseAddressClicked(isResidency) },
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


@Composable
fun RadioButtonRow(
    icon: ImageVector,
    contentDescription: String? = null,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val accentColor = MaterialTheme.colorScheme.onBackground //used for text, borders and icons

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable{ onClick()}
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = MaterialTheme.colorScheme.tertiary,
                unselectedColor = accentColor
            )
        )
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier
                .size(33.dp)
                .padding(end = 8.dp),

            tint = accentColor
        )
        Text(
            text = label,
            style = TextStyle(
                fontSize = 15.sp,
                lineHeight = 22.sp,
                fontWeight = FontWeight(400),
                textAlign = TextAlign.Center,
                color = accentColor
            )
        )
    }
}