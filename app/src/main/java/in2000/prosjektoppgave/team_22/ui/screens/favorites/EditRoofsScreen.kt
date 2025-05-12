package in2000.prosjektoppgave.team_22.ui.screens.favorites

import android.annotation.SuppressLint
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import in2000.prosjektoppgave.team_22.ui.generic_components.ConfirmationDialog
import in2000.prosjektoppgave.team_22.ui.generic_components.DeleteDialog
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel


@SuppressLint("UnrememberedGetBackStackEntry", "MutableCollectionMutableState")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun EditRoofsScreen(
    modifier: Modifier,
    navController: NavController,
    viewModel: FavoritesViewModel
) {

    val chosenFavorite = viewModel.chosenFavorite.collectAsState()
    val openDeleteDialog = remember { mutableStateOf(false) }
    val openConfirmationDialog = remember { mutableStateOf(false) }
    val dialogText = remember {mutableStateOf("")}

    val chosenRoof = viewModel.chosenRoof.collectAsState()
    var savedFavoriteName by remember { mutableStateOf(chosenFavorite.value.savedName) }

    val focusManager = LocalFocusManager.current // Needed for clearing focus
    val keyboardController = LocalSoftwareKeyboardController.current // Needed for hiding keyboard
    val focusRequester = remember { FocusRequester() }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) {
                focusManager.clearFocus()
                savedFavoriteName = chosenFavorite.value.savedName
            },
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {

        stickyHeader {
            TopAppBar(
                title = {Text("")},
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("FavoritesScreen") }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Arrow Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }

        item  {
            Row (
                modifier = Modifier.fillMaxWidth(0.7F)
                    .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) {
                    focusManager.clearFocus()
                    savedFavoriteName = chosenFavorite.value.savedName
                },
                horizontalArrangement = Arrangement.Center,

            ){
                BasicTextField(
                    value = savedFavoriteName,
                    onValueChange = { savedFavoriteName = it },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = {

                        if (savedFavoriteName.isNotEmpty()) {
                            dialogText.value = "Byttet navn på favoritt."
                            openConfirmationDialog.value = true
                            chosenFavorite.value.savedName = savedFavoriteName
                            viewModel.editFavorite(chosenFavorite.value)
                        } else {
                            dialogText.value = "Favoritt må ha et navn."
                            openConfirmationDialog.value = true
                            savedFavoriteName = chosenFavorite.value.savedName
                        }
                        focusManager.clearFocus()
                        keyboardController?.hide()}
                    ),
                    textStyle = TextStyle(
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp
                    ),
                    singleLine = true,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth(0.9f)
                        .focusRequester(focusRequester),

                    )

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
        item {
            Spacer(Modifier.padding(16.dp))
        }

        item {
            Text("Rediger Tak", color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Medium, fontSize = 18.sp)
        }

        item {
            Spacer(Modifier.padding(8.dp))
        }

        if (chosenFavorite.value.panels.isNotEmpty()) {
            item {
                chosenFavorite.value.panels.forEach {
                    RoofInfo(
                        panel = it,
                        onDelete = {
                            viewModel.selectRoof(it)
                            openDeleteDialog.value = true},
                        onEdit = {})

                    Spacer(Modifier.padding(8.dp))
                }
            }

        } else {
            item {
                Spacer(Modifier.padding(24.dp))
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = "Denne favoritten har ingen lagrede tak. ",
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

        }

        item {
            Spacer(Modifier.padding(12.dp))
        }

        item {
            Button(
                onClick = {
                    viewModel.setNavFlag(true)
                    navController.navigate("MapScreen")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Icon(
                    imageVector = Icons.Outlined.AddCircle,
                    contentDescription = "Legg til takflate",
                    tint = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Takflate",
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        item {
            Spacer(Modifier.padding(20.dp))
        }
    }

    if (openDeleteDialog.value) {
        DeleteDialog(
            onDismissRequest = {openDeleteDialog.value = false},
            onConfirmation = {
                viewModel.removePanelFromFavorite(chosenRoof.value)
                openDeleteDialog.value = false
                dialogText.value = "Takoverflate slettet."
                openConfirmationDialog.value = true

            },
            dialogTitle = "Slett \"${chosenRoof.value.name}\"",
            dialogText = "Er du sikker på at du vil slette denne takoverflaten?",
            confirmButtonText = "Slett"
        )
    }

    if (openConfirmationDialog.value) {
        ConfirmationDialog(onDismissRequest = { openConfirmationDialog.value = false }, text = dialogText.value)
    }
}

@Composable
fun RoofInfo(panel: SavedPanel, onDelete: () -> Unit, onEdit: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth(0.9F)
            .border(width = 2.dp, color = MaterialTheme.colorScheme.tertiary, shape = RoundedCornerShape(size = 10.dp))
            .background(color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(size = 10.dp))
            .padding(10.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(panel.name,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp),
                fontSize = 22.sp)

            //Buttons
            Row (
                modifier = Modifier.padding(3.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically

            ) {
                //edit button
                SquareButton(
                    icon = Icons.Outlined.Edit,
                    backgroundColor = MaterialTheme.colorScheme.secondary,
                    description = "Rediger Tak",
                    onClick = {})


                //delete button
                SquareButton(
                    icon = Icons.Outlined.Delete,
                    backgroundColor = Color(0xFFFF9773),
                    description = "Slett Tak",
                    onClick = { onDelete() })
            }
        }
        Spacer(Modifier.padding(8.dp))

        Text("${panel.yearlyPower.toInt()} kWh",
            modifier = Modifier
                .padding(start = 12.dp),
            fontSize = 16.sp
        )
        Spacer(Modifier.padding(4.dp))
    }
}

@Composable
fun SquareButton(
    icon: ImageVector,
    backgroundColor: Color,
    description: String,
    onClick: () -> Unit
) {
    IconButton(
        modifier = Modifier
            .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 4.dp))
            .background(color = backgroundColor, shape = RoundedCornerShape(4.dp)),
        onClick = { onClick() },
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(32.dp)
        )
    }
}
