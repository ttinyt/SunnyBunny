package in2000.prosjektoppgave.team_22.ui.screens.map.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Help
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.generic_components.GenericAlertDialog
import in2000.prosjektoppgave.team_22.ui.generic_components.HowToUseAlert
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor
import in2000.prosjektoppgave.team_22.ui.theme.CustomPadding
import in2000.prosjektoppgave.team_22.ui.theme.Tertiary

@Composable
fun UserInputForCalculation(
    initialArea: String = "",
    onBackClick: () -> Unit,
    onCloseComponentClick: () -> Unit,
    onDrawOnMapClicked: () -> Unit,
    addRoofButtonClicked: (Double, Double, Double, String) -> Unit,
    updateBooleanValues: () -> Unit,
    onCalculateClicked: () -> Unit,
    panelListCount: Int = 0,
    navFromFavorites: Boolean = false
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    // Roof name
    val initialRoofName = stringResource(R.string.name_of_roof_text)
    var roofName by remember { mutableStateOf(initialRoofName) }

    // Roof area
    val initialAreaText = stringResource(R.string.area)
    var area by remember { mutableStateOf(initialArea.ifEmpty { initialAreaText }) }

    // Roof angle
    var angle by remember { mutableStateOf<Float?>(45f) }

    // Roof direction
    var direction by remember { mutableStateOf<Float?>(180f) }
    val initialDirectionText = stringResource(R.string.south)
    var directionText by remember { mutableStateOf(initialDirectionText) }


    // Variables used on-screen altert to user.
    var showErrorDialog by remember { mutableStateOf(false) } // When user attempts to continue without setting areaValue.
    var showHelpDialog by remember { mutableStateOf(false) }

    // Font sizes used in this component
    val fontsize = 14.sp

    // Defines focusrequesters for fields.
    val focusManager = LocalFocusManager.current
    val roofNameFocusRequester = remember { FocusRequester() }
    val areaFocusRequester = remember { FocusRequester() }



    val tertiaryColor = MaterialTheme.colorScheme.tertiary
    val secondaryColor = MaterialTheme.colorScheme.secondary

    // Show error dialog when user attempts to continue without setting areaValue
    if (showErrorDialog) {
        GenericAlertDialog(
            titleText = "Du må skrive inn areal på tak før du kan gå videre",
            onDismissRequest = { showErrorDialog = false })

    }

    // Show "How to use" alert to user.
    if (showHelpDialog) {
        HowToUseAlert(onDismissRequest = { showHelpDialog = false })
    }

    // Box for all content of component
    Box(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(top = 100.dp, bottom = 10.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .heightIn(min = 450.dp, max = 650.dp)
                .widthIn(max = 400.dp)
                .fillMaxHeight(0.9f)
                .clickable(
                    onClick = {},
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                )
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(28.dp))
                .padding(
                    start = CustomPadding.paddings.start,
                    top = CustomPadding.paddings.top,
                    end = CustomPadding.paddings.end,
                    bottom = CustomPadding.paddings.bottom),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Row for back-icon, help-icon and close-icon
            Row {
                IconButton(onClick = { onBackClick() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "BackArrow",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { showHelpDialog = true }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Help,
                        contentDescription = "Help",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { onCloseComponentClick() }) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Row for editing roof name
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.height(15.dp),
                    contentAlignment = Alignment.Center
                ) {
                    BasicTextField(
                        value = roofName,
                        onValueChange = { roofName = it },
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(onDone = {
                            focusManager.clearFocus()
                            keyboardController?.hide()
                        }),
                        textStyle = TextStyle(
                            fontSize = fontsize,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onBackground
                        ),
                        modifier = Modifier
                            .focusRequester(roofNameFocusRequester)
                            .onFocusChanged { newName ->
                                if (newName.isFocused && roofName != "") {
                                    roofName = ""
                                }
                            }
                    )
                }
                IconButton(onClick = {
                    roofName = ""
                    roofNameFocusRequester.requestFocus()
                }) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Text(
                stringResource(R.string.area),
                fontSize = fontsize,
                lineHeight = 12.sp,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )

            // Row for area of roof
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .border(BorderStroke(1.dp, Tertiary), shape = RoundedCornerShape(4.dp))
                        .clickable {
                            area = ""
                            areaFocusRequester.requestFocus()
                        },
                    contentAlignment = Alignment.Center
                )
                {
                    BasicTextField(
                        value = if (area != "") "$area m²" else "",
                        onValueChange = { newArea ->
                            val cleanedArea = newArea.replace("m²", "")
                            area = cleanedArea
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
                            fontSize = fontsize,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onBackground
                        ),
                        modifier = Modifier
                            .focusRequester(areaFocusRequester)
                            .onFocusChanged { newArea ->
                                if (newArea.isFocused && area != "") {
                                    area = ""
                                }
                            }
                    )
                }

                Spacer(Modifier.weight(0.2f))

                // Button for drawing polygon on map
                Button(
                    onClick = {
                        keyboardController?.hide()
                        focusManager.clearFocus()
                        onDrawOnMapClicked()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    modifier = Modifier
                        .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 4.dp))
                        .height(50.dp)
                        .background(color = secondaryColor, shape = RoundedCornerShape(size = 4.dp))
                        .weight(1f)
                ) {
                    Text(
                        text = stringResource(R.string.draw_on_map),
                        style = TextStyle(
                            fontSize = fontsize,
                            fontWeight = FontWeight(500),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    )
                }
            }

            UserInputSlider(
                value = direction,
                title = "Takvinkel",
                onValueChange = { newValue ->
                    direction = newValue
                },
                keyboardController = keyboardController,
                focusManager = focusManager,
                initialText = initialDirectionText,


            )

            UserInputSlider(
                value = angle,
                title = "Takretning",
                onValueChange = { newValue ->
                    angle = newValue
                },
                keyboardController = keyboardController,
                focusManager = focusManager,
                //initialText = initialDirectionText,


                )
            /*Text(
                stringResource(R.string.roof_angle),
                fontSize = fontsize,
                lineHeight = 12.sp,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 20.dp, bottom = 8.dp)
            )

            // Slider for roof angle
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Slider(
                    value = angle ?: 0f,
                    modifier = Modifier.weight(1f),
                    onValueChange = {
                        focusManager.clearFocus()
                        angle = it
                    },
                    valueRange = 0f..90f,
                    colors = SliderDefaults.colors(
                        thumbColor = Color.Black,
                        activeTrackColor = tertiaryColor,
                        inactiveTrackColor = secondaryColor
                    )
                )
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(30.dp)
                        .border(BorderStroke(1.dp, Tertiary), shape = RoundedCornerShape(4.dp))
                        .clickable {
                            angle = null
                            angleFocusRequester.requestFocus()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    BasicTextField(
                        value = angle?.let { "%.0f".format(it) + "°" } ?: "",
                        onValueChange = { newAngle ->
                            val cleanedAngle = newAngle.replace("°", "")
                            // Ensures angle can at max be 90 degrees.
                            angle = cleanedAngle.toFloatOrNull()?.coerceAtMost(90f)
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
                            .focusRequester(angleFocusRequester)
                            .onFocusChanged { focusState ->
                                if (focusState.isFocused && angle != null) {
                                    angle = null
                                }
                            }
                    )
                }
            }*/
            /*
            Text(
                stringResource(R.string.sky_direction),
                fontSize = fontsize,
                color = MaterialTheme.colorScheme.onBackground,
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
                        focusManager.clearFocus()
                        direction = it
                    },
                    valueRange = 0f..360f,
                    colors = SliderDefaults.colors(
                        thumbColor = Color.Black,
                        activeTrackColor = tertiaryColor,
                        inactiveTrackColor = secondaryColor
                    )
                )
                Column(
                    modifier = Modifier.height(60.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .width(40.dp)
                            .border(BorderStroke(1.dp, Tertiary), shape = RoundedCornerShape(4.dp))
                            .clickable {
                                direction = null
                                directionFocusRequester.requestFocus()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        BasicTextField(
                            value = direction?.let { "%.0f".format(it) + "°" } ?: "",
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
                                .focusRequester(directionFocusRequester)
                                .onFocusChanged { focusState ->
                                    if (focusState.isFocused && direction != null) {
                                        direction = null
                                    }
                                }
                        )
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .width(40.dp)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = directionText,
                            fontSize = smallFontsize,
                            lineHeight = 12.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
            */

            // Row for bottom buttons
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                // Button for adding panel
                Button(
                    onClick = {
                        val areaValue = area.toDoubleOrNull() ?: 0.0
                        if (areaValue == 0.0) {
                            // areaValue has not been changed. Shows warning to user.
                            showErrorDialog = true
                        } else {
                            //updateBooleanValues()
                            val angleValue = angle?.toDouble() ?: 0.0
                            val azimuthValue = direction?.toDouble() ?: 0.0
                            //!!EDIT
                            if(roofName == initialRoofName || roofName.isBlank()) roofName = "Tak ${panelListCount+1}"
                            addRoofButtonClicked(areaValue, angleValue, azimuthValue, roofName)

                            roofName = initialRoofName
                            area = initialArea.ifEmpty { initialAreaText }
                            angle = 45f
                            direction = 180f
                            directionText = initialDirectionText

                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = secondaryColor),
                    modifier = Modifier
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.onBackground,
                            shape = RoundedCornerShape(size = 100.dp)
                        )
                        .height(40.dp)
                ) {
                    Text(
                        text = stringResource(R.string.add_roof),
                        style = TextStyle(
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            fontWeight = FontWeight(500),
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            letterSpacing = 0.15.sp
                        )
                    )
                }

                if (panelListCount > 0 && !navFromFavorites) {
                    // Button for calculating results
                    Button(
                        onClick = {
                            // Checks if there are any roofs added
                            updateBooleanValues()
                            onCalculateClicked()

                        },
                        colors = ButtonDefaults.buttonColors(containerColor = secondaryColor),
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.onBackground,
                                shape = RoundedCornerShape(size = 100.dp)
                            )
                            .height(40.dp)
                            .width(182.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.calculate),
                            style = TextStyle(
                                fontSize = 16.sp,
                                lineHeight = 24.sp,
                                fontWeight = FontWeight(500),
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center,
                                letterSpacing = 0.15.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UserInputSlider(
    value: Float?,
    title: String,
    focusManager: FocusManager,
    keyboardController: SoftwareKeyboardController?,
    onValueChange: (Float) -> Unit,
    initialText: String? = null,
    ) {

    //val angleFocusRequester = remember { FocusRequester() }
    val focusRequester = remember { FocusRequester() }
    val smallFontsize = 12.sp
    val fontsize = 14.sp

    var direction by remember { mutableStateOf<Float?>(value) }
    var directionText by remember { mutableStateOf(initialText) }

    // Updates directionText based on direction
    val directionForText = direction ?: 0f
    when (directionForText) {
        in 0.0..44.9, in 315.0..359.9 -> directionText = stringResource(R.string.north)
        in 45.0..134.9 -> directionText = stringResource(R.string.east)
        in 135.0..224.9 -> directionText = stringResource(R.string.south)
        in 225.0..314.9 -> directionText = stringResource(R.string.west)
    }

    Text(
        title, // stringResource(R.string.sky_direction),
        fontSize = fontsize,
        color = MaterialTheme.colorScheme.onBackground,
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
            valueRange = 0f..360f,
            colors = SliderDefaults.colors(
                thumbColor = Color.Black,
                activeTrackColor = MaterialTheme.colorScheme.tertiary,
                inactiveTrackColor =  MaterialTheme.colorScheme.secondary
            )
        )
        Column(
            modifier = Modifier.height(60.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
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
                        .weight(1f)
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



@Preview
@Composable
fun UserInputForCalculationPreview() {
    UserInputForCalculation(
        initialArea = "",
        onBackClick = {},
        onCloseComponentClick = {},
        onDrawOnMapClicked = {},
        updateBooleanValues = {},
        onCalculateClicked = {},
        addRoofButtonClicked = {_, _, _, _ ->}
    )
}