package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun BottomBar(onItemSelected: (String) -> Unit) {
    val favoriteIcon = Icons.Default.Favorite
    val mapIcon = Icons.Default.Map
    val settingsIcon = Icons.Default.Settings

    BottomAppBar(
        containerColor = Color(0xFFFDF3D0),
        modifier = Modifier.height(60.dp),
        content = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onItemSelected("Favorites") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(favoriteIcon, contentDescription = "Favorites")
                }

                IconButton(
                    onClick = { onItemSelected("Map") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(mapIcon, contentDescription = "Map")
                }

                IconButton(
                    onClick = { onItemSelected("Settings") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(settingsIcon, contentDescription = "Settings")
                }
            }
        }
    )
}