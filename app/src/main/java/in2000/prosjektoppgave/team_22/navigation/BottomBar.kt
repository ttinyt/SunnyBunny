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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomBar(navController: NavHostController) {
    val items = listOf(
        NavBarItem("Favoritter", Icons.Filled.Favorite, "FavoritesScreen"),
        NavBarItem("Kart", Icons.Filled.Map, "MapScreen"),
        NavBarItem("Info", Icons.Filled.Info, "MenuScreen")
    )

    // Get current back stack entry as a State
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Get current route, handling null case
    val currentRoute = backStackEntry?.destination?.route

    // Compute selected item index based on current route
    val selectedItemIndex = items.indexOfFirst { it.route == currentRoute }.coerceAtLeast(0)

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary,
        modifier = Modifier.shadow(
            elevation = 30.dp,
            ambientColor = Color.Black,
            spotColor = Color.Black,
            shape = MaterialTheme.shapes.medium
        )
    ) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItemIndex == index,
                onClick = {
                    // Only navigate if not already on the target route
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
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