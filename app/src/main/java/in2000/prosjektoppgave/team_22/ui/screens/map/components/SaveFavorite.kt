package in2000.prosjektoppgave.team_22.ui.screens.map.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Forest
import androidx.compose.material.icons.outlined.House
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.generic_components.DeleteDialog
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor


@Composable
fun SaveFavorite(
    address: String,
    onBackClick:() -> Unit,
    onCloseComponentClick:() ->Unit,
    onSaveFavouriteWithPropertyTypeClicked: (Boolean, String) -> Unit) {

    //if true, the user has selected "Bolig" and if false, the user has selected "Fritidsbolig"
    var isResidency by remember { mutableStateOf(true) }

    // Icon used for the heart icon
    var heartIcon by remember { mutableStateOf(Icons.Outlined.FavoriteBorder) }

    // TextFieldValue used for the name of the favorite
    var favoriteName by remember {
        mutableStateOf( TextFieldValue( text = address ) )
    }

    // FocusRequester is used to request focus on the BasicTextField for the name
    val focusManager = LocalFocusManager.current // Needed for clearing focus
    val nameFocusRequester = FocusRequester() // Needed for requesting focus
    val keyboardController = LocalSoftwareKeyboardController.current // Needed for hiding keyboard

    // Font sizes used in this component
    val fontsize = 16.sp
    val smallerFontsize = 14.sp

    // Colors used in this component
    val accentColor = MaterialTheme.colorScheme.onBackground //used for text, borders and icons
    val dialogColor = MaterialTheme.colorScheme.onSecondary

    // A dialog to confirm if the user wants to close the component on close-icon click
    var showCloseConfirmationDialog by remember { mutableStateOf(false) }
    if (showCloseConfirmationDialog) {
        DeleteDialog(
            onDismissRequest = { showCloseConfirmationDialog = false },
            onConfirmation = {
                showCloseConfirmationDialog = false
                onCloseComponentClick()
            },
            dialogTitle = stringResource(R.string.dialog_title_close_without_saving),
            dialogText = stringResource(R.string.dialog_confirm_close_lose_results),
            confirmButtonText = stringResource(R.string.dialog_confirm_close_without_saving),
            containerColor = dialogColor
        )
    }

    Box(
        Modifier.fillMaxSize()
            .padding(start = 16.dp, top = 140.dp, end = 16.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .width(400.dp)
                .fillMaxHeight(0.8f)
                .clickable(
                    onClick = {}, //So clicking on the background does not close the component
                    indication = null, // Removes ripple-effect on click.
                    interactionSource = remember { MutableInteractionSource() }
                )
                .background(
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(size = 28.dp)
                )
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(28.dp))
                .padding(start = 20.dp, top = 16.dp, end = 20.dp, bottom = 25.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {onBackClick()},
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack, //back arrow
                        contentDescription = "Back",
                        tint = accentColor
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = {
                        showCloseConfirmationDialog = true
                    },
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = accentColor
                    )
                }
            }

            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, bottom = 10.dp)
                ,
            ){
                BasicTextField(
                    value = favoriteName,
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.onBackground),
                    onValueChange = { newValue ->
                        favoriteName = newValue
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = {
                        focusManager.clearFocus()
                        keyboardController?.hide()
                    }),
                    textStyle = TextStyle(
                        fontSize = fontsize,
                        lineHeight = fontsize,
                        textAlign = TextAlign.Center ,
                        fontWeight = FontWeight(400),
                        color = accentColor
                    ),
                    singleLine = true,
                    modifier = Modifier
                        .padding(8.dp)
                        .widthIn(0.dp, 320.dp)
                        .fillMaxWidth(0.9f)
                        .align(Alignment.CenterVertically)
                        .focusRequester(nameFocusRequester)
                        .onFocusChanged{ focusState ->
                            favoriteName =
                                favoriteName.copy(
                                selection = if (focusState.isFocused) {
                                    TextRange(favoriteName.text.length) // Move cursor to the end
                                } else {
                                    TextRange(0) // Reset selection when unfocused
                                }
                            )
                        }
                )

                Button(
                    onClick = {
                        if (favoriteName.text == address) {
                            favoriteName = TextFieldValue("") // Clear the field
                        }
                        nameFocusRequester.requestFocus()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .height(30.dp),
                    contentPadding = PaddingValues(0.5.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit Icon",
                        tint = accentColor
                    )
                }
            }

            Text(
                text = stringResource(R.string.residency_type),
                style = TextStyle(
                    fontSize = fontsize,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Center,
                    color = accentColor,
                )
            )

            Box(modifier = Modifier.fillMaxWidth(0.7f), contentAlignment = Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.Start,
                    modifier = Modifier.padding(top = 10.dp, bottom = 10.dp)
                ) {
                    RadioButtonRow(
                        icon = Icons.Outlined.House,
                        contentDescription = "House",
                        label = stringResource(R.string.house),
                        isSelected = isResidency,
                        onClick = { isResidency = true }
                    )

                    RadioButtonRow(
                        icon = Icons.Outlined.Forest,
                        contentDescription = "Trees",
                        label = stringResource(R.string.secondary_home),
                        isSelected = !isResidency,
                        onClick = { isResidency = false }
                    )
                }
            }

            Spacer(Modifier.width(32.dp))

            Button(
                onClick = {
                    heartIcon = Icons.Filled.Favorite
                    onSaveFavouriteWithPropertyTypeClicked(isResidency, favoriteName.text) },
                        colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary),
                        modifier = Modifier
                            .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 100.dp))
                            .padding(0.5.dp)
                            .width(182.dp)
                            .height(40.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = stringResource(R.string.save_favorite),
                                style = TextStyle(
                                    fontSize = smallerFontsize,
                                    lineHeight = 24.sp,
                                    fontWeight = FontWeight(500),
                                    color = MaterialTheme.colorScheme.onBackground,
                                    textAlign = TextAlign.Center,
                                    letterSpacing = 0.15.sp),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Icon(
                                imageVector = Icons.Outlined.FavoriteBorder,
                                contentDescription = "Favorite Icon",
                                modifier = Modifier.size(18.dp),
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }

                    }
        }
    }
}


@Composable
fun RadioButtonRow(
    icon: ImageVector,
    contentDescription: String? = null,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val accentColor = MaterialTheme.colorScheme.onBackground //used for text, borders and icons

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable{ onClick()}
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = MaterialTheme.colorScheme.tertiary,
                unselectedColor = accentColor
            )
        )
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier
                .size(33.dp)
                .padding(end = 8.dp),

            tint = accentColor
        )
        Text(
            text = label,
            style = TextStyle(
                fontSize = 15.sp,
                lineHeight = 22.sp,
                fontWeight = FontWeight(400),
                textAlign = TextAlign.Center,
                color = accentColor
            )
        )
    }
}