package in2000.prosjektoppgave.team_22.ui.screens

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.navigation.NavHostController
import in2000.prosjektoppgave.team_22.data.dataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first

@Composable
fun SplashScreen(navController: NavHostController) {

    val context = LocalContext.current

    LaunchedEffect (Unit){
        delay(2000)

        val prefs = context.dataStore.data.first()
        val onboardingSeen = prefs[booleanPreferencesKey("onboarding_completed")] ?: false

        Log.d("SplashScreen", "onbardingSeen = $onboardingSeen")

        navController.navigate( if (onboardingSeen) "MapScreen" else "OnBoardingScreen"){
            popUpTo("Splash") {inclusive = true}
        }
    }
}