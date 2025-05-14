package in2000.prosjektoppgave.team_22.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun BottomBar(navController: NavHostController) {
    val items = listOf(
        NavBarItem("Favoritter", Icons.Filled.Favorite, "FavoritesScreen"),
        NavBarItem("Kart", Icons.Filled.Map, "MapScreen"),
        NavBarItem("Info", Icons.Filled.Info, "MenuScreen")
    )

    // Remember the current selected index (optional: use navController.currentBackStackEntry)
    var selectedItemIndex by remember { mutableIntStateOf(3) } // Set to three
    var lastSelectedItemIndex by remember { mutableIntStateOf(-1)} // Last visited

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.shadow(
                elevation = 30.dp,
        ambientColor = Color.Black,
        spotColor = Color.Black,
        shape = MaterialTheme.shapes.medium
        )
    )
        {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItemIndex == index,
                onClick = {
                    if (selectedItemIndex != index) {
                        selectedItemIndex = index
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                        lastSelectedItemIndex = selectedItemIndex // Updates last index.
                    }
                },
                icon = { Icon(imageVector = item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onBackground,
                    unselectedIconColor = MaterialTheme.colorScheme.onBackground,
                    selectedTextColor = MaterialTheme.colorScheme.onBackground,
                    unselectedTextColor = MaterialTheme.colorScheme.onBackground,
                    indicatorColor = MaterialTheme.colorScheme.secondary
                )
            )
        }
    }
}

data class NavBarItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)