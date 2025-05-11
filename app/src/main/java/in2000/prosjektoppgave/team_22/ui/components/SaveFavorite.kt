package in2000.prosjektoppgave.team_22.ui.components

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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme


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
    val textColor = MaterialTheme.colorScheme.onBackground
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
            dialogTitle = "Er du sikker på at du vil lukke uten å lagre?",
            dialogText = "Resultatene dine vil gå tapt.",
            confirmButtonText = "Lukk uten å lagre",
            containerColor = dialogColor
        )
    }

//    if (showCloseConfirmationDialog) {
//        AlertDialog(
//            onDismissRequest = { showCloseConfirmationDialog = false },
//            // Text shown to user as alert.
//            title = {
//                Text("Er du sikker på at du vil lukke uten å lagre? Resultatene dine vil gå tapt.",
//                style = TextStyle(
//                    fontSize = 16.sp,
//                    fontWeight = FontWeight.Medium
//                )
//            )},
//            confirmButton = {
//                Column(
//                    modifier = Modifier.fillMaxWidth(),
//                    verticalArrangement = Arrangement.Bottom,
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    // Button that can be clicked to exit alert.
//                    Button(
//                        onClick = { showCloseConfirmationDialog = false },
//                        modifier = Modifier
//                            .fillMaxWidth(0.5f),
//                        shape = RoundedCornerShape(100.dp),
//                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground),
//                        colors = ButtonDefaults.buttonColors(containerColor = secondaryColor)
//                    ) {
//                        Text(
//                            "Avbryt",
//                            style = TextStyle(
//                                fontSize = fontsize,
//                                fontWeight = FontWeight(500),
//                                color = MaterialTheme.colorScheme.onBackground
//                            )
//                        )
//
//                    }
//                    Button(
//                        onClick = {
//                            showCloseConfirmationDialog = false
//                                  onCloseComponentClick()
//                        },
//                        modifier = Modifier
//                            .fillMaxWidth(0.5f),
//                        shape = RoundedCornerShape(100.dp),
//                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground),
//                        colors = ButtonDefaults.buttonColors(containerColor = secondaryColor)
//                    ) {
//                        Text(
//                            "Lukk uten å lagre",
//                            style = TextStyle(
//                                fontSize = fontsize,
//                                fontWeight = FontWeight(500),
//                                color = MaterialTheme.colorScheme.onBackground
//                            )
//                        )
//
//                    }
//                }
//            }
//        )
//    }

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
                    onClick = {},
                    indication = null, // Removes ripple-effect on click.
                    interactionSource = remember { MutableInteractionSource() }
                )
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(28.dp))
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
                        modifier = Modifier.size(32.dp),
                        tint = textColor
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
                        modifier = Modifier.size(32.dp),
                        tint = textColor
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, bottom = 10.dp)
                ,
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ){
                BasicTextField(
                    value = favoriteName,
                    onValueChange = { newValue ->
                        favoriteName = newValue
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = {
                        focusManager.clearFocus()
                        keyboardController?.hide()
                    }),
                    textStyle = TextStyle(
                        fontStyle = MaterialTheme.typography.bodyLarge.fontStyle,
                        fontSize = fontsize,
                        lineHeight = fontsize,
                        textAlign = TextAlign.Center ,
                        fontWeight = FontWeight(400),
                        color = textColor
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
                        modifier = Modifier.size(30.dp),
                        tint = textColor
                    )
                }
            }

            Text(
                text = "Type bolig",
                style = TextStyle(
                    fontSize = fontsize,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Center,
                    color = textColor,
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
                        label = "Bolig",
                        isSelected = isResidency,
                        onClick = { isResidency = true }
                    )

                    RadioButtonRow(
                        icon = Icons.Outlined.Forest,
                        contentDescription = "Trees",
                        label = "Fritidsbolig",
                        isSelected = !isResidency,
                        onClick = { isResidency = false }
                    )
                }
            }


            Spacer(Modifier.width(32.dp))


            Button(
                onClick = {
                    heartIcon = Icons.Filled.Favorite
                    onSaveFavouriteWithPropertyTypeClicked(isResidency, favoriteName.text)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary),
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = textColor,
                        shape = RoundedCornerShape(size = 100.dp)
                    )
                    .height(40.dp)
                    .widthIn(0.dp, 320.dp)
                    .fillMaxWidth(0.7f)
                ,
                contentPadding = PaddingValues(4.dp)
            ) {
                Text(
                    text = "Lagre favoritt",
                    style = TextStyle(
                        fontSize = smallerFontsize,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight(400),
                        textAlign = TextAlign.Center,
                        color = textColor,
                    )
                )
                Spacer(modifier = Modifier.width(5.dp))
                Icon(
                    imageVector = heartIcon, //heart
                    contentDescription = "Favorite Icon",
                    modifier = Modifier.size(20.dp),
                    tint = textColor
                )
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
                unselectedColor = MaterialTheme.colorScheme.onBackground
            )
        )
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier
                .size(33.dp)
                .padding(end = 8.dp),

            tint = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = label,
            style = TextStyle(
                fontStyle = MaterialTheme.typography.bodyLarge.fontStyle,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                fontWeight = FontWeight(400),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )
        )
    }
}



@Preview(showBackground = true,
    device = "spec:width=1440px,height=2560px,dpi=565", name = "HTC10"
)
@Composable
fun SaveFavouritePreview() {
    Team_22Theme{
        SaveFavorite(
            address = "Osloveien 63, 0404 Oslo ggggg",
            onBackClick = {},
            onCloseComponentClick ={},
            onSaveFavouriteWithPropertyTypeClicked = {_, _ ->}
        )
    }
}