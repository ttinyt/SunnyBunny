package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun BottomBar(navController: NavHostController) {
    val favoriteIcon = Icons.Default.Favorite
    val mapIcon = Icons.Default.Map
    val settingsIcon = Icons.Default.Settings

    val onItemSelected: (String) -> Unit

    BottomAppBar(
        modifier = Modifier
            .height(64.dp),
        containerColor = MaterialTheme.colorScheme.surface,

        content = {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton( // Navigation to FavoritesScreen
                    onClick = { navController.navigate("Favoritter") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(favoriteIcon, contentDescription = "Favorites", tint = MaterialTheme.colorScheme.onBackground)
                }

                IconButton( // Navigation to MapScreen
                    onClick = { navController.navigate("MapScreen") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(mapIcon, contentDescription = "Map", tint = MaterialTheme.colorScheme.onBackground)
                }

                IconButton( // Navigation to MenuScreen (Settings)
                    onClick = { navController.navigate("SettingsScreen") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(settingsIcon, contentDescription = "Settings", tint = MaterialTheme.colorScheme.onBackground)
                }
            }
        }
    )
}