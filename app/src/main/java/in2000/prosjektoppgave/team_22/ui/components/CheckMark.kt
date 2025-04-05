package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun CheckMark(
    address: String,
    latitude: Double,
    longitude: Double,
    onUseAddressClicked: () -> Unit,
    onExitClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showUseAddressScreen by remember { mutableStateOf(false) }

    if (showUseAddressScreen) {
        UseAddress(
            address = address,
            latitude = latitude,
            longitude = longitude,
            onUseAddressClicked = {
                showUseAddressScreen = false
                onUseAddressClicked()
            }
        )
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (showUseAddressScreen) {
            IconButton(
                onClick = {
                    showUseAddressScreen = false
                    onExitClicked()
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Avbryt"
                )
            }
        }

        IconButton(
            onClick = { showUseAddressScreen = true }
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Vis adressevalg"
            )
        }
    }
}
