package in2000.prosjektoppgave.team_22.ui.favorites

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import in2000.prosjektoppgave.team_22.data.room.SavedAddress

@Composable
fun FavoritesScreen (modifier: Modifier) {

    val favoriteViewModel : FavoritesViewModel = hiltViewModel()

     val allFavorites by favoriteViewModel.allFavorites.collectAsState()


    LazyColumn {
        items(allFavorites) { address ->
            FavoriteCard(
                addressInfo = address,
                onClick = {})
        }
    }


}

@Composable
fun FavoriteCard(
    modifier : Modifier = Modifier,
    addressInfo: SavedAddress,
    onClick: () -> Unit
    ) {

}