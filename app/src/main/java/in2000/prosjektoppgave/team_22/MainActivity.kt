package in2000.prosjektoppgave.team_22

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import in2000.prosjektoppgave.team_22.ui.test.Komponent
import in2000.prosjektoppgave.team_22.ui.test.SkjermMedKomponenter
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Team_22Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SkjermMedKomponenter(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Team_22Theme {
        SkjermMedKomponenter()
    }
}

