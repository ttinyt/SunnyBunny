package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.IconButton
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.widget.addTextChangedListener
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
import androidx.compose.material3.BottomAppBar
import com.google.maps.android.compose.CameraPositionState
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel

@Composable
fun SearchFunction(
    modifier: Modifier = Modifier,
    mapViewModel: MapViewModel,
    cameraPositionState: CameraPositionState
) {
    val context = LocalContext.current
    var searchText by remember { mutableStateOf("") }
    val autocompleteAdapter = remember { ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line) }
    val placesClient = remember { Places.createClient(context) }
    val autocompleteSessionToken = remember { AutocompleteSessionToken.newInstance() }

    Box(
        modifier = modifier
            .padding(horizontal = 20.dp)
            .widthIn(min = 200.dp, max = 380.dp) // Dynamic width
            .wrapContentWidth()
            .background(color = Color(0xFFFDF3D0), shape = RoundedCornerShape(28.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        AndroidView(
            factory = { ctx ->
                AutoCompleteTextView(ctx).apply {
                    hint = "Adresse..."
                    setTextColor(Color.Black.toArgb())
                    setHintTextColor(Color.Black.copy(alpha = 0.6f).toArgb())
                    setPadding(24, 0, 24, 0)
                    setAdapter(autocompleteAdapter)
                    background = null
                    isSingleLine = true
                    imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE // Done button action

                    // Moves the dropdown lower
                    dropDownVerticalOffset = 20

                    addTextChangedListener { editable ->
                        searchText = editable?.toString() ?: ""
                        layoutParams = layoutParams.apply {
                            width = (200 + (searchText.length * 10)).coerceAtMost(380) // Expand width dynamically
                        }
                        if (searchText.isNotEmpty()) {
                            val request = FindAutocompletePredictionsRequest.builder()
                                .setSessionToken(autocompleteSessionToken)
                                .setQuery(searchText)
                                .build()

                            placesClient.findAutocompletePredictions(request)
                                .addOnSuccessListener { response ->
                                    autocompleteAdapter.clear()
                                    response.autocompletePredictions.forEach { prediction ->
                                        autocompleteAdapter.add(prediction.getFullText(null).toString())
                                    }
                                    autocompleteAdapter.notifyDataSetChanged()
                                }
                        }
                    }

                    setOnEditorActionListener { _, actionId, _ ->
                        if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                            if (searchText.isNotEmpty()) {
                                mapViewModel.selectLocation(searchText, context) // Move to selected location
                                mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                            }
                            true
                        } else false
                    }

                    setOnItemClickListener { _, _, position, _ ->
                        val selectedPlace = autocompleteAdapter.getItem(position) ?: return@setOnItemClickListener
                        searchText = selectedPlace
                        mapViewModel.selectLocation(searchText, context) // Move to selected location
                        mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        IconButton(
            onClick = {
                // Check if searchText is not empty before performing any action
                if (searchText.isNotEmpty()) {
                    mapViewModel.selectLocation(searchText, context)
                    mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                }
            },
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Black
            )
        }
    }
}

@Composable
fun BottomBar(onItemSelected: (String) -> Unit) {
    val favoriteIcon = Icons.Default.Favorite
    val mapIcon = Icons.Default.Map
    val settingsIcon = Icons.Default.Settings

    BottomAppBar(
        containerColor = Color(0xFFFDF3D0),
        modifier = Modifier.height(60.dp),
        content = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = { onItemSelected("Favorites") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(favoriteIcon, contentDescription = "Favorites")
                }

                IconButton(
                    onClick = { onItemSelected("Map") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(mapIcon, contentDescription = "Map")
                }

                IconButton(
                    onClick = { onItemSelected("Home") },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(settingsIcon, contentDescription = "Home")
                }
            }
        }
    )
}
