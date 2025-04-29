package in2000.prosjektoppgave.team_22

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.google.android.libraries.places.api.Places
import dagger.hilt.android.AndroidEntryPoint
import in2000.prosjektoppgave.team_22.data.dataStore
import in2000.prosjektoppgave.team_22.ui.components.BottomBar
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme
import in2000.prosjektoppgave.team_22.utils.ManifestUtils
import in2000.prosjektoppgave.team_22.viewModel.MenuScreenViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Read the dark mode value before setContent() starts drawing the UI.
        val intialIsDarkMode = runBlocking{
            applicationContext.dataStore.data
                .map { it[booleanPreferencesKey("dark_theme")] ?: false }
                .first()
        }

        // Retrieve the API key from the manifest file
        val apiKey = ManifestUtils.getApiKeyFromManifest(this)
        // Initialize the Places API with the retrieved API key
        if (!Places.isInitialized() && apiKey != null) {
            Places.initialize(applicationContext, apiKey)
        }
        enableEdgeToEdge()

        setContent {
            val sharedViewModel: MenuScreenViewModel = hiltViewModel()
            val isDarkMode by sharedViewModel.isDarkTheme.collectAsState(initial = intialIsDarkMode)

            Team_22Theme (darkTheme = isDarkMode) { // VUrder å endre til Team22
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = { BottomBar(navController) }
                ) { innerPadding ->

                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        Navigation(navController, Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }
}