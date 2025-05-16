package in2000.prosjektoppgave.team_22.ui.screens.favorites.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EditableTextField(
    value: String,
    onDone: (String) -> Unit,
    onFocusLoss: () -> Unit = {},
    focusManager: FocusManager,
    fontsize: TextUnit = 32.sp,
    hasIcon: Boolean = true,
    clickable: Boolean = true,
    isEditable: Boolean = true,
    textAlign: TextAlign = TextAlign.Center
) {
    val keyboardController = LocalSoftwareKeyboardController.current // Needed for hiding keyboard
    val focusRequester = remember { FocusRequester() }
    var currentFavoriteName by remember { mutableStateOf(value) }
    var isDone by remember {mutableStateOf(false)}

    //So Edit Button edits textfield directly
    LaunchedEffect(isEditable ) {
        if (isEditable && !clickable) {
            focusRequester.requestFocus()
            keyboardController?.show()
        }
    }

    Row (
        modifier = Modifier.fillMaxWidth(0.7F),
        horizontalArrangement = Arrangement.Center,

        ){
        BasicTextField(
            value = currentFavoriteName,
            cursorBrush = SolidColor(MaterialTheme.colorScheme.onBackground),
            onValueChange = {
                if (isEditable) currentFavoriteName = it
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = {
                isDone = true
                onDone(currentFavoriteName)
                focusManager.clearFocus()
                keyboardController?.hide()
                isDone = false
            }),
            textStyle = TextStyle(
                lineHeight = 22.sp,
                textAlign = textAlign,
                color = MaterialTheme.colorScheme.tertiary,
                fontWeight = FontWeight.Bold,
                fontSize = fontsize
            ),
            singleLine = true,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(0.9f)
                .focusRequester(focusRequester)
                .onFocusChanged { focusState ->
                    if (!isDone && !focusState.isFocused) {
                        currentFavoriteName = value
                        onFocusLoss()
                    }
                }
                .then(
                    if (!isEditable) Modifier.pointerInput(Unit) {} else Modifier
                ),
            enabled = isEditable,
            )

        if(hasIcon) {
            IconButton(
                onClick = {
                    focusRequester.requestFocus()
                    keyboardController?.show()
                }
            ) {
                Icon(
                    imageVector = Icons.Outlined.Edit,
                    contentDescription = "Edit Icon",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}