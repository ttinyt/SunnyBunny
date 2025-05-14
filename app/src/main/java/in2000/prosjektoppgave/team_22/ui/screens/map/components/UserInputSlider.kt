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

    //val angleFocusRequester = remember { FocusRequester() }
    val focusRequester = remember { FocusRequester() }
    val smallFontsize = 12.sp
    val fontsize = 14.sp

    var direction by remember { mutableStateOf<Float?>(value) }
    var directionText by remember { mutableStateOf(initialText) }

    // Updates directionText based on direction
    directionText?.let {
        val directionForText = direction ?: 0f
        when (directionForText) {
            in 0.0..44.9, in 315.0..359.9 -> directionText = stringResource(R.string.north)
            in 45.0..134.9 -> directionText = stringResource(R.string.east)
            in 135.0..224.9 -> directionText = stringResource(R.string.south)
            in 225.0..314.9 -> directionText = stringResource(R.string.west)
        }
    }

    Text(
        title, // stringResource(R.string.sky_direction),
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
            value = direction ?: 0f,
            modifier = Modifier
                .weight(1f)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = { focusManager.clearFocus() }
                ),
            onValueChange = {
                onValueChange(it)
                direction = it
                focusManager.clearFocus()
                //direction = it
            },
            valueRange = 0f..maxValue,
            colors = SliderDefaults.colors(
                thumbColor = Color.Black,
                activeTrackColor = MaterialTheme.colorScheme.tertiary,
                inactiveTrackColor =  MaterialTheme.colorScheme.secondary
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
                        direction = null
                        focusRequester.requestFocus()
                    },
                contentAlignment = Alignment.Center
            ) {
                BasicTextField(
                    value = direction?.let { "%.0f".format(it) + "°" } ?: "",
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.onBackground),
                    onValueChange = { newDirection ->
                        val cleanedDirection = newDirection.replace("°", "")
                        // Ensures direction can never be more than 360 degrees.
                        direction = cleanedDirection.toFloatOrNull()?.coerceAtMost(360f)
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
                            if (focusState.isFocused && direction != null) {
                                direction = null
                            }
                        }
                )
            }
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