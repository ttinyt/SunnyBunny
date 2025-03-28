package in2000.prosjektoppgave.team_22

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import in2000.prosjektoppgave.team_22.ui.AppNavigation
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Team_22Theme {
                AppNavigation()
            }
        }
    }
}