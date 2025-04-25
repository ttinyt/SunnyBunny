package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun BottomBar(navController: NavHostController) {
    val favoriteIcon = Icons.Default.Favorite
    val mapIcon = Icons.Default.Map
    val settingsIcon = Icons.Default.Settings

    // Colors - Should add more in the future.
    val secondaryColor = MaterialTheme.colorScheme.primary

    BottomAppBar(
        containerColor = Color(0xFFFDF3D0),
        modifier = Modifier.height(56.dp),

        content = {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton( // Navigation to FavoritesScreen
                    onClick = { navController.navigate("AboutUsScreen") }, // PLACEHOLDER
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(favoriteIcon, contentDescription = "Favorites")
                }

                IconButton( // Navigation to MapScreen
                    onClick = { navController.navigate("MapScreen") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(mapIcon, contentDescription = "Map")
                }

                IconButton( // Navigation to MenuScreen (Settings)
                    onClick = { navController.navigate("MenuScreen") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(settingsIcon, contentDescription = "Menu")
                }
            }
        }
    )
}