package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.selection.selectableGroup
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme


@Composable
fun SaveFavourite(
    address: String,
    onBackClick:() -> Unit,
    onCloseComponentClick:() ->Unit,
    onSaveFavouriteWithPropertyTypeClicked: (Boolean, String) -> Unit) {

    var isResidency by remember { mutableStateOf(true) }
    var heartIcon by remember { mutableStateOf(Icons.Outlined.FavoriteBorder) }
    var favoriteName by remember { mutableStateOf(address) }

    // Radio buttons
    //val radioOptions = listOf("Bolig", "Fritidsbolig")
    //var selectedOption by remember { mutableStateOf(radioOptions[0]) }


    // FocusRequester is used to request focus on the BasicTextField for the name
    val focusManager = LocalFocusManager.current // Needed for clearing focus
    val keyboardController = LocalSoftwareKeyboardController.current // Needed for hiding keyboard
    val nameFocusRequester = FocusRequester() // Needed for requesting focus



    Box(
        Modifier.fillMaxSize()
            .padding(start = 35.dp, top = 150.dp, end = 35.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.7f)
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(size = 28.dp))
                .padding(start = 19.dp, end = 19.dp, bottom = 19.dp)
                .selectableGroup()
            ,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),

            ) {
                IconButton(
                    onClick = {onBackClick()},
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack, //back arrow
                        contentDescription = "Back",
                        modifier = Modifier.size(30.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = {onCloseComponentClick()},
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        modifier = Modifier.size(30.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

            }
            Row (
                modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
                horizontalArrangement = Arrangement.Center,
            ){
                BasicTextField(
                    value = favoriteName,
                    onValueChange = { favoriteName = it },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = {
                        focusManager.clearFocus()
                        keyboardController?.hide()
                    }),
                    textStyle = TextStyle(
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    singleLine = true,
                    modifier = Modifier
                        .padding(8.dp)
                        //.width(IntrinsicSize.Min)
                        .fillMaxWidth(0.9f)
                        .height(30.dp)
                        .focusRequester(nameFocusRequester)
                )
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        nameFocusRequester.requestFocus()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .padding(start = 2.dp)
                        .height(30.dp),
                    contentPadding = PaddingValues(2.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit Icon",
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Text(
                text = "Type bolig",
                style = TextStyle(
                    fontSize = 16.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight(400),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Outlined.House, //house
                    contentDescription = "House Icon",
                    modifier = Modifier.size(20.dp).padding(end = 2.dp),
                    tint = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Bolig",
                    style = TextStyle(
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight(400),
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                )
                RadioButton(
                    selected = isResidency,
                    onClick = { isResidency = true }, //change color and save value
                    colors = RadioButtonDefaults.colors(
                        selectedColor = MaterialTheme.colorScheme.tertiary,
                        unselectedColor = MaterialTheme.colorScheme.onBackground
                    ),
                    modifier = Modifier
                        //.border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(size = 100.dp))
                        .padding(0.5.dp)
                        .width(132.dp)
                        .height(35.dp),
                )
            }

             Row(
                 modifier = Modifier.fillMaxWidth(),
                 horizontalArrangement = Arrangement.SpaceEvenly,
                 verticalAlignment = Alignment.CenterVertically
             ) {
                 Icon(
                     imageVector = Icons.Outlined.Forest,//secondaryhouse
                     contentDescription = "Trees Icon",
                     modifier = Modifier.size(20.dp).padding(end = 2.dp),
                     tint = MaterialTheme.colorScheme.onBackground
                 )
                 Text(
                     text = "Fritidsbolig",
                     style = TextStyle(
                         fontSize = 15.sp,
                         lineHeight = 22.sp,
                         fontWeight = FontWeight(400),
                         textAlign = TextAlign.Center,
                         color = MaterialTheme.colorScheme.onBackground,
                     )
                 )
                 RadioButton(
                     selected = !isResidency,
                     onClick = { isResidency = false }, //change color and save value
                     colors = RadioButtonDefaults.colors(
                         selectedColor = MaterialTheme.colorScheme.tertiary,
                         unselectedColor = MaterialTheme.colorScheme.onBackground
                     ),
                     modifier = Modifier
                         //.border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(size = 100.dp))
                         .padding(0.5.dp)
                         .width(132.dp)
                         .height(35.dp),
                 )
             }

            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    heartIcon = Icons.Filled.Favorite
                    onSaveFavouriteWithPropertyTypeClicked(isResidency, favoriteName)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(size = 100.dp))
                    .height(40.dp) ,
                contentPadding = PaddingValues(2.dp)
            ) {
                Text(
                    text = "Lagre favoritt",
                    style = TextStyle(
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight(400),
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                )
                Icon(
                    imageVector = heartIcon, //heart
                    contentDescription = "Favorite Icon",
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun SaveFavouritePreview() {
    Team_22Theme{
        SaveFavourite(
            address = "Osloveien 63, 0404 Oslo ggggg",
            onBackClick = {},
            onCloseComponentClick ={},
            onSaveFavouriteWithPropertyTypeClicked = {_, _ ->}
        )
    }
}