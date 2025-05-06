package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun BottomBar(navController: NavHostController) {

    val favoriteIcon = remember { mutableStateOf(Icons.Outlined.FavoriteBorder) }
    val mapIcon = remember { mutableStateOf(Icons.Outlined.Map) }
    val settingsIcon = remember { mutableStateOf(Icons.Outlined.Info) }

    // Colors - Should add more in the future.
    val secondaryColor = MaterialTheme.colorScheme.primary

    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .height(56.dp)
            .graphicsLayer {
                shadowElevation = 40f // Tilsvarer blur i Figma
                clip = false
            }
            .shadow(
                elevation = 30.dp,
                ambientColor = Color(0xFF000000),
                spotColor = Color(0xFF000000)
            ),
        content = {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton( // Navigation to FavoritesScreen
                    onClick = { navController.navigate("FavoritesScreen")
                        favoriteIcon.value = Icons.Default.Favorite
                        mapIcon.value = Icons.Outlined.Map
                        settingsIcon.value = Icons.Outlined.Info
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(favoriteIcon.value,
                        contentDescription = "Favorites",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(32.dp)
                        )
                }

                IconButton( // Navigation to MapScreen
                    onClick = { navController.navigate("MapScreen")
                        favoriteIcon.value = Icons.Outlined.FavoriteBorder
                        mapIcon.value = Icons.Default.Map
                        settingsIcon.value = Icons.Outlined.Info},
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(mapIcon.value,
                        contentDescription = "Map",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(32.dp)
                        )
                }

                IconButton( // Navigation to MenuScreen
                    onClick = { navController.navigate("MenuScreen")
                        favoriteIcon.value = Icons.Outlined.FavoriteBorder
                        mapIcon.value = Icons.Outlined.Map
                        settingsIcon.value = Icons.Default.Info},
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(settingsIcon.value,
                        contentDescription = "MenuScreen",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    )
}