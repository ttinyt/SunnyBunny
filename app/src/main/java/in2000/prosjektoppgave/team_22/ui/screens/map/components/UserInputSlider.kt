package in2000.prosjektoppgave.team_22.ui.screens.map.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.Tertiary

@Composable
fun UserInputSlider(
    value: Float?,
    title: String,
    focusManager: FocusManager,
    keyboardController: SoftwareKeyboardController?,
    onValueChange: (Float) -> Unit,
    initialText: String? = null,
    maxValue: Float
) {
    val focusRequester = remember { FocusRequester() }
    val smallFontsize = 12.sp
    val fontsize = 14.sp

    // State for tracking if the field is focused
    var isFieldFocused by remember { mutableStateOf(false) }

    // Text to display in the field
    var fieldText by remember(value) {
        mutableStateOf(value?.let { "%.0f".format(it) + "°" } ?: "")
    }

    var directionText by remember { mutableStateOf(initialText) }

    // String for direction
    val northString = stringResource(R.string.north)
    val southString = stringResource(R.string.south)
    val eastString = stringResource(R.string.east)
    val westString = stringResource(R.string.west)

    LaunchedEffect(value) {
        val directionForText = value ?: 0f
        directionText = when (directionForText) {
            in 0.0..44.9, in 315.0..359.9 -> northString
            in 45.0..134.9 -> eastString
            in 135.0..224.9 -> southString
            in 225.0..314.9 -> westString
            else -> southString
        }

        // Update the field text when the value changes (but not when focused)
        if (!isFieldFocused) {
            fieldText = value?.let { "%.0f".format(it) + "°" } ?: ""
        }
    }

    Text(
        title,
        fontSize = fontsize,
        color = MaterialTheme.colorScheme.onBackground,
        fontWeight = FontWeight.Medium,
        lineHeight = 12.sp,
        modifier = Modifier.padding(top = 20.dp, bottom = 8.dp)
    )

    // Slider for sky direction
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Slider(
            value = value ?: 0f,
            modifier = Modifier
                .weight(1f)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = { focusManager.clearFocus() }
                ),
            onValueChange = {
                onValueChange(it)
                focusManager.clearFocus()
            },
            valueRange = 0f..maxValue,
            colors = SliderDefaults.colors(
                thumbColor = Color.Black,
                activeTrackColor = MaterialTheme.colorScheme.tertiary,
                inactiveTrackColor = MaterialTheme.colorScheme.secondary
            )
        )
        Column(
            modifier = Modifier.height(60.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .height(30.dp)
                    .width(40.dp)
                    .border(BorderStroke(1.dp, Tertiary), shape = RoundedCornerShape(4.dp))
                    .clickable {
                        focusRequester.requestFocus()
                    },
                contentAlignment = Alignment.Center
            ) {
                BasicTextField(
                    value = fieldText,
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.onBackground),
                    onValueChange = { newDirection ->
                        // Only allow digits to be entered
                        val filteredInput = newDirection.filter { it.isDigit() || it == '.' || it == '°' }

                        // Only update the field if the filtered input matches the original input
                        // This effectively rejects any non-numeric characters
                        if (filteredInput == newDirection) {
                            val cleanedDirection = newDirection.replace("°", "").trim()
                            var newValue = cleanedDirection.toFloatOrNull()

                            // Ensure value doesn't exceed maxValue
                            if (newValue != null) {
                                if (newValue > maxValue) {
                                    newValue = maxValue
                                    // Update fieldText to reflect the capped value
                                    fieldText = "%.0f".format(newValue) + "°"
                                } else {
                                    // Only update fieldText if we don't need to cap the value
                                    fieldText = newDirection
                                }

                                onValueChange(newValue)
                            } else {
                                // If not a valid number, just update the field text
                                fieldText = newDirection
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(onDone = {
                        focusManager.clearFocus()
                        keyboardController?.hide()
                    }),
                    textStyle = TextStyle(
                        fontSize = smallFontsize,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        .onFocusChanged { focusState ->
                            isFieldFocused = focusState.isFocused
                            if (focusState.isFocused) {
                                // When the field gets focus, clear the text
                                fieldText = ""
                            } else if (fieldText.isEmpty() || fieldText.toFloatOrNull() == null) {
                                // When losing focus with invalid input, restore the previous value
                                fieldText = value?.let { "%.0f".format(it) + "°" } ?: ""
                            }
                        }
                )
            }
            if (maxValue == 360f) { // Makes sure text is only available for sky direction
                directionText?.let {
                    Box(
                        modifier = Modifier
                            .height(30.dp)
                            .width(40.dp)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = it,
                            fontSize = smallFontsize,
                            lineHeight = 12.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}