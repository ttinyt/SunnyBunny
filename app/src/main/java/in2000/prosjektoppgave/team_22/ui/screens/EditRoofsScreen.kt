package in2000.prosjektoppgave.team_22.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.ArrowBackIosNew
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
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
import in2000.prosjektoppgave.team_22.ui.components.ConfirmationDialog
import in2000.prosjektoppgave.team_22.ui.components.DeleteDialog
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
        //verticalArrangement = Arrangement.SpaceBetween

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
                        fontSize = 32.sp
                    ),
                    singleLine = true,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth(0.9f)
                        .focusRequester(focusRequester),

                    )
                //Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = {
                        focusRequester.requestFocus()
                        keyboardController?.show()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit Icon",
                        //modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
        item {
            Spacer(Modifier.padding(12.dp))
        }


        item {
            Text("Rediger Tak", color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold, fontSize = 28.sp)
        }

        item {
            Spacer(Modifier.padding(12.dp))
        }


        if (chosenFavorite.value.panels.isNotEmpty()) {

            item {
                chosenFavorite.value.panels.forEach {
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

                            Text(it.name,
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
                            IconButton(
                                modifier = Modifier
                                    .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 4.dp))
                                    .background(color = MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(4.dp)),
                                onClick = {},
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Edit,
                                    contentDescription = "Edit",
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                                //delete button
                                IconButton(
                                    modifier = Modifier
                                        .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 5.dp))
                                        .background(color = Color(0xFFFF9773), shape = RoundedCornerShape(5.dp)),
                                    onClick = {
                                        viewModel.selectRoof(it)
                                        openDeleteDialog.value = true
                                    },
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Delete,
                                        contentDescription = "Deletion",
                                        tint = Color.Black,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.padding(8.dp))

                        Text("${it.yearlyPower} kWh",
                            modifier = Modifier
                                .padding(start = 12.dp),
                            fontSize = 16.sp
                        )
                        Spacer(Modifier.padding(4.dp))
                    }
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

        //Spacer(Modifier.padding(2.dp))
        item {
            IconButton(
                modifier = Modifier
                    .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 5.dp))
                    .background(color = MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(5.dp)),
                onClick = {
                    viewModel.flipNavFlag()
                    navController.navigate("MapScreen")
                },
            ) {
                Icon(
                    imageVector = Icons.Outlined.AddCircle,
                    contentDescription = "Add New Roof",
                    tint = MaterialTheme.colorScheme.onBackground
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

                chosenFavorite.value.panels.remove(chosenRoof.value)
                viewModel.editFavorite(chosenFavorite.value)
                //for recomposing (fix?)
                viewModel.selectRoof(SavedPanel())

                openDeleteDialog.value = false
                dialogText.value = "Takoverflate slettet."
                openConfirmationDialog.value = true

            },
            dialogTitle = "Slett \"${chosenRoof.value.name}\"",
            dialogText = "Er du sikker på at du vil slette denne takoverflaten?"
        )
    }



    if (openConfirmationDialog.value) {
        ConfirmationDialog(onDismissRequest = { openConfirmationDialog.value = false }, text = dialogText.value)
    }


}


