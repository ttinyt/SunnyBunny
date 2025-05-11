package in2000.prosjektoppgave.team_22.ui.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
import com.google.maps.android.compose.CameraPositionState
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor
import in2000.prosjektoppgave.team_22.utils.ManifestUtils.getApiKeyFromManifest
import in2000.prosjektoppgave.team_22.viewModel.MapViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import timber.log.Timber

@Composable
fun SearchFunction(
    modifier: Modifier = Modifier,
    mapViewModel: MapViewModel,
    cameraPositionState: CameraPositionState,
    onSearchCompleted: () -> Unit = {},
) {
    val context = LocalContext.current
    val selectedLocation by mapViewModel.selectedLocation
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val coroutineScope = rememberCoroutineScope()
    val focusRequester = remember { FocusRequester() }

    val apiKey = getApiKeyFromManifest(context).toString()

    // State for search text and suggestions
    var searchText by remember { mutableStateOf("") }
    var previousSearchText by remember { mutableStateOf("") }
    var isSearchFocused by remember { mutableStateOf(false) }
    val suggestions = remember { mutableStateListOf<String>() }
    var searchJob by remember { mutableStateOf<Job?>(null) }

    // Initialize Places API client
    val placesClient = remember { Places.createClient(context) }
    val autocompleteSessionToken = remember { AutocompleteSessionToken.newInstance() }

    // Update search text when selected location changes (Such as clicking map).
    LaunchedEffect(selectedLocation) {
        selectedLocation?.address?.let {
            searchText = it
            previousSearchText = it
        }
    }

    // Function to update suggestions
    fun updateSuggestions() {
        searchJob?.cancel()
        searchJob = coroutineScope.launch {
            delay(100) // Time to check for updates search suggestion
            if (searchText.isNotEmpty() && isSearchFocused) {
                try {
                    Timber.d("Searching for: $searchText")
                    val request = FindAutocompletePredictionsRequest.builder()
                        .setSessionToken(autocompleteSessionToken)
                        .setQuery(searchText)
                        .build()

                    placesClient.findAutocompletePredictions(request)
                        .addOnSuccessListener { response ->
                            suggestions.clear()
                            response.autocompletePredictions.forEach { prediction ->
                                suggestions.add(prediction.getFullText(null).toString())
                            }
                            Timber.d("Found ${suggestions.size} suggestions")
                        }
                        .addOnFailureListener { exception ->
                            Timber.e("Prediction failed: ${exception.message}")
                            suggestions.clear()
                        }
                } catch (e: Exception) {
                    Timber.e("Exception in autocomplete: ${e.message}")
                    suggestions.clear()
                }
            } else {
                suggestions.clear()
            }
        }
    }

    // React to search text changes
    LaunchedEffect(searchText) {
        if (isSearchFocused) {
            updateSuggestions()
        }
    }

    // Column for search field and suggestions
    Column(
        modifier = modifier
            .padding(horizontal = 15.dp) // Margins left and right side of searchbar
            .widthIn(min = 200.dp, max = 500.dp) // Min and max width.
            .zIndex(1f)
    ) {
        // Custom search field med kontrollert høyde
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(
                    RoundedCornerShape( // Corners for esthetic
                        topStart = 28.dp,
                        topEnd = 28.dp,
                        bottomStart = if (suggestions.isNotEmpty()) 0.dp else 28.dp,
                        bottomEnd = if (suggestions.isNotEmpty()) 0.dp else 28.dp
                    )
                )
                .border( // Border along column.
                    width = 1.dp,
                    color = BorderColor,
                    shape = RoundedCornerShape(
                        topStart = 28.dp,
                        topEnd = 28.dp,
                        // Changes bottom corners when suggestions are ready.
                        bottomStart = if (suggestions.isNotEmpty()) 0.dp else 28.dp,
                        bottomEnd = if (suggestions.isNotEmpty()) 0.dp else 28.dp
                    )
                ),
            color = MaterialTheme.colorScheme.background,
            shadowElevation = 2.dp
        ) {
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier.padding(PaddingValues(start = 24.dp, end = 10.dp, top = 16.dp, bottom = 16.dp))
            ) {
                // Shows placeholder if text is empty and not focused.
                if (searchText.isEmpty() && !isSearchFocused) {
                    Text(
                        stringResource(R.string.search_placeholder_text),
                        style = TextStyle(
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onBackground
                        ),
                        modifier = Modifier.padding(start = 12.dp)
                    )
                }

                // Text field itself
                BasicTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    textStyle = TextStyle(
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    singleLine = true,
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.onBackground),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 48.dp, start = 0.dp) // Padding for no overflow of icon.
                        .focusRequester(focusRequester)
                        .onFocusChanged { focusState ->
                            val wasPreviouslyFocused = isSearchFocused
                            isSearchFocused = focusState.isFocused

                            // Code that runs when searchField is focused.
                            if (!wasPreviouslyFocused && focusState.isFocused) {
                                // Saves text before emptying.
                                previousSearchText = searchText
                                // Empties search text.
                                searchText = ""
                            }

                            // Code that runs when serachfield loses focus.
                            if (wasPreviouslyFocused && !focusState.isFocused && searchText.isBlank()) {
                                // Recovers old search text.
                                searchText = previousSearchText
                            }

                            // Updates suggestions when field has focus.
                            if (focusState.isFocused && searchText.isNotEmpty()) {
                                updateSuggestions()
                            }
                        },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            if (searchText.isNotEmpty()) {
                                mapViewModel.selectLocation(searchText)
                                mapViewModel.zoomToRememberedLocation(cameraPositionState)
                                previousSearchText = searchText
                                onSearchCompleted()
                                keyboardController?.hide()
                                focusManager.clearFocus()

                                // Launch coroutine to fetch elevation
                                coroutineScope.launch {
                                    val elevationSearch = mapViewModel.fetchElevation(apiKey)
                                    Log.d("MapScreenElevation", "Elevation: $elevationSearch meters")
                                }

                                suggestions.clear()
                            }
                        }
                    )
                )

                // Searchicon.
                IconButton(
                    onClick = {
                        if (searchText.isNotEmpty()) {
                            mapViewModel.selectLocation(searchText)
                            mapViewModel.zoomToRememberedLocation(cameraPositionState)
                            previousSearchText = searchText
                            onSearchCompleted()
                            keyboardController?.hide()
                            focusManager.clearFocus()
                            suggestions.clear()

                            // Launch coroutine to fetch elevation
                            coroutineScope.launch {
                                val elevationSearch = mapViewModel.fetchElevation(apiKey)
                                Log.d("MapScreenElevation", "Elevation: $elevationSearch meters")
                            }
                        }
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

        // Suggestions dropdown
        if (isSearchFocused && suggestions.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 300.dp),
                shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                LazyColumn(
                    modifier = Modifier.heightIn(max = 300.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(suggestions) { suggestion ->
                        Text(
                            text = suggestion,
                            style = TextStyle(fontSize = 16.sp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    searchText = suggestion
                                    previousSearchText = suggestion
                                    mapViewModel.selectLocation(suggestion)
                                    mapViewModel.zoomToRememberedLocation(cameraPositionState)
                                    onSearchCompleted()
                                    keyboardController?.hide()
                                    focusManager.clearFocus()
                                    suggestions.clear()

                                    coroutineScope.launch {
                                        val elevationSearch = mapViewModel.fetchElevation(apiKey)
                                        Log.d("MapScreenElevation", "Elevation: $elevationSearch meters")
                                    }
                                }
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        }
    }

    // Cleanup
    DisposableEffect(Unit) {
        onDispose {
            searchJob?.cancel()
        }
    }
}