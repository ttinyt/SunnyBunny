package in2000.prosjektoppgave.team_22.ui.components

import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.runtime.getValue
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
    onSearchCompleted: () -> Unit = {}
) {
    val context = LocalContext.current
    var searchText by remember { mutableStateOf("") }
    val selectedLocation by mapViewModel.selectedLocation
    val autocompleteAdapter = remember { ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line) }
    val placesClient = remember { Places.createClient(context) }
    val autocompleteSessionToken = remember { AutocompleteSessionToken.newInstance() }
    val keyboardController = LocalSoftwareKeyboardController.current

    // Updates searchText whenever state changes (Such as clicking map).
    LaunchedEffect(selectedLocation) {
        searchText = selectedLocation?.address ?: ""
    }

    // Remember a reference to the AutoCompleteTextView so we can dismiss its dropdown and update text.
    val autoCompleteTextViewRef = remember { mutableStateOf<AutoCompleteTextView?>(null) }

    Box(
        modifier = modifier
            .padding(horizontal = 20.dp)
            .widthIn(min = 200.dp, max = 1000.dp)
            .wrapContentWidth()
            .background(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(28.dp))
            .padding(horizontal = 16.dp, vertical = 18.dp)
    ) {
        val onBackgroundColor = MaterialTheme.colorScheme.onBackground.toArgb()
        val hintColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f).toArgb()

        AndroidView(
            factory = { ctx ->
                AutoCompleteTextView(ctx).apply {
                    autoCompleteTextViewRef.value = this // Save reference.
                    hint = "Adresse..."
                    setTextColor(Color.Black.toArgb())
                    setHintTextColor(Color.Black.copy(alpha = 0.6f).toArgb())

                    //Makes the text from the Search function not go over the Search Icon
                    val density = ctx.resources.displayMetrics.density
                    val startPadding = (16 * density).toInt()
                    val endPadding = (48 * density).toInt()
                    setPadding(startPadding, 0, endPadding, 0)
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
                            // If there are suggestions, fill in the top answer.
                            if (autocompleteAdapter.count > 0) {
                                val topAnswer = autocompleteAdapter.getItem(0) ?: searchText
                                setText(topAnswer)
                                searchText = topAnswer
                            }
                            if (searchText.isNotEmpty()) {
                                mapViewModel.selectLocation(searchText) // Move to selected location
                                mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                                onSearchCompleted()
                            }
                            dismissDropDown() // Hide autocomplete dropdown.
                            keyboardController?.hide()
                            true
                        } else false
                    }

                    setOnItemClickListener { _, _, position, _ ->
                        val selectedPlace = autocompleteAdapter.getItem(position) ?: return@setOnItemClickListener
                        setText(selectedPlace)
                        searchText = selectedPlace
                        mapViewModel.selectLocation(searchText, context) // Move to selected location
                        mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                        onSearchCompleted()
                        dismissDropDown()
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        IconButton(
            onClick = {
                // If suggestions exist, fill in the top answer.
                if (autocompleteAdapter.count > 0) {
                    val topAnswer = autocompleteAdapter.getItem(0) ?: searchText
                    autoCompleteTextViewRef.value?.setText(topAnswer)
                    searchText = topAnswer
                }
                if (searchText.isNotEmpty()) {
                    mapViewModel.selectLocation(searchText, context)
                    mapViewModel.zoomToRememberedLocation(cameraPositionState) // Zoom into remembered location
                    onSearchCompleted()
                    autoCompleteTextViewRef.value?.dismissDropDown()
                }
                keyboardController?.hide()
            },
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 8.dp)
                .width(48.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}