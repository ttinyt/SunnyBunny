package in2000.prosjektoppgave.team_22.ui.test

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mapbox.geojson.Point
import com.mapbox.maps.Style
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.style.MapStyle
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme
import in2000.prosjektoppgave.team_22.ui.components.Variables
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme
import in2000.prosjektoppgave.team_22.ui.theme.Tertiary
import in2000.prosjektoppgave.team_22.ui.theme.customFontFamily


@Composable
fun SkjermMedKomponenter(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Mapbox som bakgrunn
        MapboxMap(
            modifier = Modifier.fillMaxSize(),
            style = {MapStyle (style = Style.SATELLITE_STREETS)},
            mapViewportState = rememberMapViewportState {
                setCameraOptions {
                    zoom(10.0)
                    center(Point.fromLngLat(10.75, 59.9)) // Sett ønsket startposisjon
                    pitch(0.0)
                    bearing(0.0)
                }
            }
        )

    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp), // Avstand mellom komponentene
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(52.dp))
        // 52.dp mellom top og søkefelt
        SearchBar()

        Spacer(modifier = Modifier.height(84.dp))
        InputBeregn()

        Spacer(modifier = Modifier.weight(1f))

        IkonRad()
    }
}
}
@Composable
fun SearchBar() {
    Row(
        modifier = Modifier
            .padding(start = 28.dp, end = 28.dp)
            .width(360.dp)
            .height(56.dp)
            .background(color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(size = 28.dp)),
        horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.Start),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "Adresse",
            color = Color.Black,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 24.dp)
        )
        Spacer(modifier = Modifier.weight(1f))

        Icon(
            imageVector = Icons.Default.Search, // Søk-ikon
            contentDescription = "Search",
            tint = Color.Black,
            modifier = Modifier.padding(end = 24.dp)
        )

    }
}

@Composable
fun InputBeregn() {
    Row(
        modifier = Modifier
            .padding(start = 28.dp, end = 28.dp)
            .width(311.dp)
            .height(515.dp)
            .background(color = Color(0xE5FFFFFF), shape = RoundedCornerShape(size = 28.dp))
    ) {
        Text(
            modifier = Modifier
                .padding(top = 26.dp, start = 40.dp, end = 40.dp),
            text = "Arnljot Johnstadsveg 40\n2312, Ottestad, Norge",
            style = TextStyle(
                fontSize = 16.sp,
                fontFamily = customFontFamily,
                fontWeight = FontWeight.Normal,
                color = Color.Black
            )
        )
    }
}

@Composable
fun IkonRad() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(color = Color(0xFFFFF9E7))
            .padding(start = 48.dp, top = 20.dp, end = 48.dp, bottom = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(80.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.Bottom
    ) {
        Icon(
            painter = painterResource(id = R.drawable.info_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
            contentDescription = "Info Icon",
            modifier = Modifier.size(32.dp),
            tint = Color.Black
        )
        Icon(
            imageVector = Icons.Default.FavoriteBorder,
            contentDescription = "Favorite Icon",
            tint = Color.Black,
            modifier = Modifier.size(32.dp)
        )
        Icon(
            painter = painterResource(id = R.drawable.settings_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
            contentDescription = "Settings Icon",
            modifier = Modifier.size(32.dp), // Setter størrelsen på ikonet
            tint = Color.Black // Setter fargen på ikonet
        )
    }
}

@Preview(showBackground = true)
@Composable
fun KomponentPreview() {
    Team_22Theme {
        SkjermMedKomponenter()
    }
}
