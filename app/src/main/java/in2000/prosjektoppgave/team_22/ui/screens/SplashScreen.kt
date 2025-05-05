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
import androidx.navigation.NavHostController
import in2000.prosjektoppgave.team_22.data.dataStore
import kotlinx.coroutines.Delay
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first

@Composable
fun SplashScreen(navController: NavHostController) {

    val context = LocalContext.current

    LaunchedEffect (Unit){

        delay(2000)

        val prefs = context.dataStore.data.first()
        val onboardingSeen = prefs[booleanPreferencesKey("onboarding_completed")] ?: false

        Log.d("SplashScreen", "onboardingSeen = $onboardingSeen")

        navController.navigate( if (onboardingSeen) "MapScreen" else "OnBoardingScreen"){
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