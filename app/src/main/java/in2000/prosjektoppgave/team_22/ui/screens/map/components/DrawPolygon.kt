package in2000.prosjektoppgave.team_22.ui.screens.map.components

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.rememberCameraPositionState
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor
import kotlin.math.abs
import kotlin.math.sin

@SuppressLint("DefaultLocale")
@Composable
fun DrawPolygon(
    initialPosition: LatLng,
    onBackClick: () -> Unit,
    onAreaSelected: (Double) -> Unit
) {
    // State for polygon points
    var polygonPoints by remember { mutableStateOf<List<LatLng>>(emptyList()) }

    // Calculate area of the polygon
    val areaInSquareMeters = calculatePolygonArea(polygonPoints)

    // Format area with 0 decimal places
    val areaText = if (areaInSquareMeters > 0) String.format("%.0f m²", areaInSquareMeters) else "0 m²"

    // Camera position state centered on initial position
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(initialPosition, 20f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Map
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = MapProperties(
                mapType = MapType.SATELLITE, // Match MapScreen's default
                isMyLocationEnabled = false
            ),
            uiSettings = MapUiSettings(
                zoomControlsEnabled = true,
                compassEnabled = true,
                mapToolbarEnabled = false
            ),
            onMapClick = { latLng ->
                polygonPoints = polygonPoints + latLng
            }
        ) {
            // Draw polygon if we have at least 3 points
            if (polygonPoints.size >= 3) {
                Polygon(
                    points = polygonPoints,
                    fillColor = Color(0x66FF5722),
                    strokeColor = Color(0xFFFF5722),
                    strokeWidth = 3f
                )
            }

            // Draw markers for each polygon point
            polygonPoints.forEachIndexed { index, point ->
                Marker(
                    state = MarkerState(position = point),
                    title = "Point ${index + 1}",
                    snippet = "Click to edit",
                    onClick = {
                        // Remove the clicked marker's point
                        val updatedPoints = polygonPoints.toMutableList()
                        updatedPoints.removeAt(index)
                        polygonPoints = updatedPoints
                        true // Consume the click event
                    }
                )
            }
        }

        // Instructions card at the top
        Card(
            modifier = Modifier
                .widthIn(min = 100.dp, max = 400.dp)
                .fillMaxWidth(0.9f) // Sets width of card
                .padding(start = 16.dp, end = 16.dp, top = 70.dp)
                .border(BorderStroke(1.dp, BorderColor), shape = RoundedCornerShape(8.dp))
                .align(Alignment.TopCenter),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.Black
            )
        ) {
            Row(
                modifier = Modifier
                    .padding(top = 8.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.click_corners_of_roof),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Icon(
                    modifier = Modifier.padding(end = 15.dp),
                    imageVector = Icons.Outlined.TouchApp,
                    contentDescription = "TouchApp",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // Control panel at the bottom
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(12.dp) // Reduced padding
                .background(
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(28.dp)
                )
                .border(
                    width = 1.dp,
                    color = BorderColor,
                    shape = RoundedCornerShape(28.dp)
                )
                .padding(12.dp) // Reduced padding
        ) {
            // Column for keeping all content, with scrolling
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                // Row for back-icon, area display and close-icon
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = { onBackClick() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "BackArrow",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    // Area display
                    Text(
                        text = stringResource(R.string.area_with_semicolon) + " " + areaText,
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    IconButton(onClick = {}, enabled = false) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack, // Any icon
                            contentDescription = null,
                            tint = Color.Transparent
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp)) // Reduced spacer height

                // Row for deleting points
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Button that deletes the last point added
                    Button(
                        onClick = {
                            if (polygonPoints.isNotEmpty()) {
                                polygonPoints = polygonPoints.dropLast(1)
                            }
                        },
                        enabled = polygonPoints.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        ),
                        modifier = Modifier.wrapContentSize()
                            .padding(horizontal = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Fjern siste punkt",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                        Text(stringResource(R.string.remove_last_point),
                            color = MaterialTheme.colorScheme.onBackground)
                    }

                    Spacer(modifier = Modifier.width(8.dp)) // Reduced spacer width

                    // Button that deletes all points
                    Button(
                        onClick = {
                            if (polygonPoints.isNotEmpty()) {
                                polygonPoints = emptyList()
                            }
                        },
                        enabled = polygonPoints.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        ),
                        modifier = Modifier.wrapContentSize()
                            .padding(horizontal = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Slett alle punkter",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                        Text(stringResource(R.string.remove_all_points),
                        color = MaterialTheme.colorScheme.onBackground)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp)) // Reduced spacer height

                // Confirm area button
                Button(
                    onClick = { onAreaSelected(areaInSquareMeters) },
                    enabled = polygonPoints.size >= 3,
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .border(BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground), shape = RoundedCornerShape(100.dp))
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (polygonPoints.size >= 3)
                            Color(0xFFCEFF7F)// Light green
                        else
                            MaterialTheme.colorScheme.secondary
                    )
                ) {
                    Text(
                        text = stringResource(R.string.use_area),
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    )
                }
            }
        }
    }
}

// Calculate the area of a polygon in square meters
// Formula found online. Don't ask me how it works ¯\_(ツ)_/¯.
fun calculatePolygonArea(points: List<LatLng>): Double {
    if (points.size < 3) return 0.0

    val earthRadius = 6371000.0 // Earth radius in meters

    // Convert to radians
    val pointsInRadians = points.map {
        Pair(
            Math.toRadians(it.latitude),
            Math.toRadians(it.longitude)
        )
    }

    // Calculate the area using the spherical excess formula
    var area = 0.0
    for (i in pointsInRadians.indices) {
        val j = (i + 1) % pointsInRadians.size
        val lat1 = pointsInRadians[i].first
        val lon1 = pointsInRadians[i].second
        val lat2 = pointsInRadians[j].first
        val lon2 = pointsInRadians[j].second

        area += (lon2 - lon1) * (2 + sin(lat1) + sin(lat2))
    }

    area = abs(area * earthRadius * earthRadius / 2.0)

    return area
}