package in2000.prosjektoppgave.team_22.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.google.android.gms.maps.MapsInitializer
import in2000.prosjektoppgave.team_22.data.dataStore
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first

@Composable
fun SplashScreen(navController: NavHostController) {

    val context = LocalContext.current

    val favoritesViewModel: FavoritesViewModel = hiltViewModel()

    LaunchedEffect (Unit){

        //Preload the Map
        MapsInitializer.initialize(context)

        delay(2000)

        val prefs = context.dataStore.data.first()
        val onboardingSeen = prefs[booleanPreferencesKey("onboarding_completed")] ?: false

        //Favorites count
        val numberOfFavoritesSaved = favoritesViewModel.getFavoritesCount()
        Log.d("FavoritesViewModel", "numberOfFavoritesSaved = $numberOfFavoritesSaved")

        Log.d("SplashScreen", "onboardingSeen = $onboardingSeen")

        //Next screen is onboarding if it is not seen, FavoriteScreen if favorites > 0
        //else MenuScreen
        val nextScreen = when {
            !onboardingSeen -> "OnBoardingScreen"
            //numberOfFavoritesSaved > 0 -> "FavoritesScreen"
            else -> "MapScreen"
        }

        navController.navigate( nextScreen){
            popUpTo("Splash") {inclusive = true}
        }
    }
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF9E7)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "App navn",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}