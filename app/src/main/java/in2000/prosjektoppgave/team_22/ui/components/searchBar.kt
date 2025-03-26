package in2000.prosjektoppgave.team_22.ui.components

import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import androidx.compose.runtime.*

@Composable
fun SearchBar(

    modifier: Modifier = Modifier,
    onPlaceSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val textColor = if (isSystemInDarkTheme()) Color.White else Color.Black
    var searchText by remember { mutableStateOf("") }
    val autocompleteAdapter = remember { ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line) }
    val placesClient = remember { Places.createClient(context) }
    val autocompleteSessionToken = remember { AutocompleteSessionToken.newInstance() }

    Box(
        modifier = modifier
            .padding(start = 28.dp, end = 28.dp)
            .width(360.dp)
            .height(56.dp)
            .background(color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(28.dp)),
        contentAlignment = Alignment.Center
    ) {
        AndroidView(
            factory = { ctx ->
                AutoCompleteTextView(ctx).apply {
                    hint = "Adresse"
                    setTextColor(textColor.toArgb())
                    setHintTextColor(textColor.copy(alpha = 0.6f).toArgb())
                    setPadding(24, 0, 24, 0)
                    setAdapter(autocompleteAdapter)
                    background = null
                    setBackgroundResource(android.R.color.transparent)

                    addTextChangedListener { editable ->
                        searchText = editable?.toString() ?: ""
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

                    setOnItemClickListener { _, _, position, _ ->
                        val selectedPlace = autocompleteAdapter.getItem(position) ?: return@setOnItemClickListener
                        searchText = selectedPlace
                        onPlaceSelected(selectedPlace)
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Search",
            tint = Color.Black,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 24.dp)
        )
    }
}