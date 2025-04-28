package in2000.prosjektoppgave.team_22.ui.components

import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.widget.addTextChangedListener
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
import com.google.maps.android.compose.CameraPositionState
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel

@Composable
fun SearchFunction(
    modifier: Modifier = Modifier,
    mapViewModel: MapViewModel,
    cameraPositionState: CameraPositionState,
    onSearchCompleted: () -> Unit = {},
) {
    val context = LocalContext.current
    var searchText by remember { mutableStateOf("") }
    val selectedLocation by mapViewModel.selectedLocation
    val autocompleteAdapter =
        remember { ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line) }
    val placesClient = remember { Places.createClient(context) }
    val autocompleteSessionToken = remember { AutocompleteSessionToken.newInstance() }
    val keyboardController = LocalSoftwareKeyboardController.current

    // Updates searchText whenever state changes (Such as clicking map).
    LaunchedEffect(selectedLocation) {
        searchText = selectedLocation?.address ?: ""
    }

    Box(
        modifier = modifier
            .padding(horizontal = 20.dp)
            .widthIn(min = 200.dp, max = 500.dp) // Dynamic width
            .wrapContentWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(28.dp)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        val onBackgroundColor = MaterialTheme.colorScheme.onBackground.toArgb()
        val hintColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f).toArgb()

        AndroidView(
            factory = { ctx ->
                AutoCompleteTextView(ctx).apply {
                    hint = "Adresse..."
                    //setTextColor(Color.Black.toArgb())
                    //setHintTextColor(Color.Black.copy(alpha = 0.6f).toArgb())
                    setPadding(24, 0, 24, 0)
                    setAdapter(autocompleteAdapter)
                    background = null
                    isSingleLine = true
                    imeOptions =
                        android.view.inputmethod.EditorInfo.IME_ACTION_DONE // Done button action

                    // Moves the dropdown lower
                    dropDownVerticalOffset = 20

                    addTextChangedListener { editable ->
                        searchText = editable?.toString() ?: ""
                        layoutParams = layoutParams.apply {
                            width =
                                (200 + (searchText.length * 10)).coerceAtMost(380) // Expand width dynamically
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
                                        autocompleteAdapter.add(
                                            prediction.getFullText(null).toString()
                                        )
                                    }
                                    autocompleteAdapter.notifyDataSetChanged()
                                }
                        }
                    }

                    setOnEditorActionListener { _, actionId, _ ->
                        if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                            if (searchText.isNotEmpty()) {
                                mapViewModel.selectLocation(searchText) // Move to selected location
                                mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                                onSearchCompleted()
                            }
                            keyboardController?.hide()
                            true
                        } else false
                    }

                    setOnItemClickListener { _, _, position, _ ->
                        val selectedPlace =
                            autocompleteAdapter.getItem(position) ?: return@setOnItemClickListener
                        searchText = selectedPlace
                        mapViewModel.selectLocation(searchText) // Move to selected location
                        mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                    }
                }
            },
            // Updates the text shown to user.
            update = { view ->
                view.setTextColor(onBackgroundColor)
                view.setHintTextColor(hintColor)
                if (view.text.toString() != searchText) {
                    view.setText(searchText)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        IconButton(
            onClick = {
                // Check if searchText is not empty before performing any action
                if (searchText.isNotEmpty()) {
                    mapViewModel.selectLocation(searchText)
                    mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                }
                keyboardController?.hide()
            },
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}