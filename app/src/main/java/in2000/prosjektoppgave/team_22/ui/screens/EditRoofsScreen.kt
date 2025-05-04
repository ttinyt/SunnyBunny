package in2000.prosjektoppgave.team_22.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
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

    //FORANDRE HER?
    val chosenRoof = viewModel.chosenRoof.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally,
        //verticalArrangement = Arrangement.SpaceBetween

    ) {

        stickyHeader {
            TopAppBar(
                title = {Text("")},
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("FavoritesScreen") }) {
                        Icon(
                            imageVector = Icons.Outlined.ArrowBackIosNew,
                            contentDescription = "Arrow Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }


        //Spacer(Modifier.padding(20.dp))
        item {
            Text("Rediger Tak", color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold, fontSize = 32.sp)
        }

        item {
            Spacer(Modifier.padding(12.dp))
        }

        //Spacer(Modifier.padding(20.dp))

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

                            Text(it.id,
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
                                        .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 5.dp))
                                        .background(color = MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(5.dp)),
                                    onClick = {},
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Edit,
                                        contentDescription = "Edit",
                                        tint = Color.Black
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
                                        tint = Color.Black
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.padding(5.dp))

                        Text("${it.yearlyPower} kWh",
                            modifier = Modifier
                                .padding(start = 12.dp),
                            fontSize = 16.sp
                        )
                        Spacer(Modifier.padding(5.dp))
                    }
                    Spacer(Modifier.padding(5.dp))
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
                onClick = {},
            ) {
                Icon(
                    imageVector = Icons.Outlined.AddCircle,
                    contentDescription = "Edit",
                    tint = Color.Black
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
                openConfirmationDialog.value = true

            },
            dialogTitle = "Slett \"${chosenRoof.value.id}\"",
            dialogText = "Er du sikker på at du vil slette denne takoverflaten?"
        )
    }

    if (openConfirmationDialog.value) {
        ConfirmationDialog(onDismissRequest = { openConfirmationDialog.value = false }, text = "Takoverflate slettet.")
    }

}


