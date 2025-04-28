package in2000.prosjektoppgave.team_22.ui.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import in2000.prosjektoppgave.team_22.data.room.SavedAddress
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel

@Composable
fun FavoritesScreen (modifier: Modifier) {

    val favoriteViewModel : FavoritesViewModel = hiltViewModel()

    val allFavorites by favoriteViewModel.allFavorites.collectAsState()

    Column(
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Favoritter",
            style = TextStyle(
                fontSize = 32.sp,
                fontWeight = FontWeight(500),
                color = MaterialTheme.colorScheme.tertiary,
            )
        )

        Spacer(modifier.weight(1f))

        LazyColumn {
            items(allFavorites) { address ->
                FavoriteCard(
                    addressInfo = address,
                    onClick = {})
            }
        }
    }
}

@Composable
fun FavoriteCard(
    modifier : Modifier = Modifier,
    addressInfo: SavedAddress,
    onClick: () -> Unit
    ) {

    Column(
        modifier.fillMaxWidth(0.9f)
            .background(
                color = MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(size = 28.dp))
            .padding(16.dp)
            .clickable {onClick()}
    ) {
        Text(addressInfo.savedName)
        Text("${addressInfo.address}, ${addressInfo.postcode} ${addressInfo.city})")
    }
}


@Preview
@Composable
fun FavoritesScreenPreview() {
    Team_22Theme {
        FavoritesScreen(modifier = Modifier)
    }
}