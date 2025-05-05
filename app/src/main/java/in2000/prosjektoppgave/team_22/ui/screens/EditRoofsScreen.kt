package in2000.prosjektoppgave.team_22.ui.screens

import android.annotation.SuppressLint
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DeleteForever
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.RestoreFromTrash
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.LargeTopAppBar
import in2000.prosjektoppgave.team_22.ui.components.ConfirmationDialog
import in2000.prosjektoppgave.team_22.ui.components.DeleteDialog
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel


@SuppressLint("UnrememberedGetBackStackEntry")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditRoofsScreen(
    modifier: Modifier,
    navController: NavController,
    viewModel: FavoritesViewModel
) {
    //maybe forandre dette? kan hende det er slow?
    // https://stackoverflow.com/questions/72303701/shared-view-model-in-android-compose-project-while-using-hilt-for-dependency-inj

    /*
    val parentEntry = remember { navController.getBackStackEntry("FavoritesScreen") }
    val viewModel: FavoritesViewModel = hiltViewModel(parentEntry)
*/

    val chosenFavorite = viewModel.chosenFavorite.collectAsState()
    val openDeleteDialog = remember { mutableStateOf(false) }
    val openConfirmationDialog = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        //The headline
        LargeTopAppBar(
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                )
                {
                    Text(
                        text = "Mine tak",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = { navController.navigate("MenuScreen") }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back Arrow",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
        )

        Spacer(Modifier.padding(16.dp))

        if (chosenFavorite.value.panels.isNotEmpty()) {

            val chosenRoof = remember { mutableStateOf(chosenFavorite.value.panels[0])}

            chosenFavorite.value.panels.forEach {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(0.80F)
                        .border(width = 2.dp, color = MaterialTheme.colorScheme.tertiary, shape = RoundedCornerShape(size = 16.dp))
                        .background(color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(size = 16.dp))
                        .padding(16.dp),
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
                                    .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 4.dp))
                                    .background(color = Color(0xFFFF897F), shape = RoundedCornerShape(4.dp)),
                                onClick = {
                                    chosenRoof.value = it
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
                    Spacer(Modifier.padding(5.dp))

                    Text("${it.yearlyPower} kWh",
                        modifier = Modifier
                            .padding(start = 12.dp),
                        fontSize = 16.sp
                    )
                    Spacer(Modifier.padding(5.dp))
                }

                Spacer(Modifier.padding(10.dp))
            }

            if (openDeleteDialog.value) {
                DeleteDialog(
                    onDismissRequest = {openDeleteDialog.value = false},
                    onConfirmation = {

                        chosenFavorite.value.panels.remove(chosenRoof.value)
                        viewModel.editFavorite(chosenFavorite.value)

                        openDeleteDialog.value = false
                        openConfirmationDialog.value = true

                    },
                    dialogTitle = "Slett \"${chosenRoof.value.id}\"",
                    dialogText = "Er du sikker på at du vil slette denne takoverflaten?",
                )
            }

            if (openConfirmationDialog.value) {
                ConfirmationDialog(onDismissRequest = { openConfirmationDialog.value = false }, text = "Takoverflate slettet.")
            }

        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                Text(text = "Denne favoritten har ingen lagrede tak. ", color = MaterialTheme.colorScheme.onBackground, fontSize = 20.sp)

            }

        }


    }

}


