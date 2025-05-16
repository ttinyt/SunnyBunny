package in2000.prosjektoppgave.team_22.ui.screens.favorites

import android.annotation.SuppressLint
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.AddCircle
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.generic_components.DeleteDialog
import in2000.prosjektoppgave.team_22.ui.generic_components.GenericAlertDialog
import in2000.prosjektoppgave.team_22.ui.screens.favorites.components.EditableTextField
import in2000.prosjektoppgave.team_22.ui.screens.favorites.components.RoofInfo
import in2000.prosjektoppgave.team_22.viewModel.EnergyCalculationViewModel
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel


@SuppressLint("UnrememberedGetBackStackEntry", "MutableCollectionMutableState")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun EditRoofsScreen(
    modifier: Modifier,
    navController: NavController,
    viewModel: FavoritesViewModel,
    calculationViewModel: EnergyCalculationViewModel = hiltViewModel()
) {

    val chosenFavorite = viewModel.chosenFavorite.collectAsState()
    val openDeleteDialog = remember { mutableStateOf(false) }
    val openConfirmationDialog = remember { mutableStateOf(false) }
    val dialogText = remember {mutableStateOf("")}

    val roofdeletedText = stringResource(R.string.roof_deleted)
    val renamedSuccesText = stringResource(R.string.rename_success)
    val favoriteNameErrorText = stringResource(R.string.rename_error)

    val chosenRoof = viewModel.chosenRoof.collectAsState()
    var savedFavoriteName by remember { mutableStateOf(chosenFavorite.value.savedName) }

    val focusManager = LocalFocusManager.current // Needed for clearing focus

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

            EditableTextField(
                value = savedFavoriteName,
                onDone = { name ->
                    if (name.isNotEmpty()) {
                        savedFavoriteName = name
                        dialogText.value = renamedSuccesText
                        openConfirmationDialog.value = true
                        chosenFavorite.value.savedName = savedFavoriteName
                        viewModel.editFavorite(chosenFavorite.value)
                    } else {
                        dialogText.value = favoriteNameErrorText
                        openConfirmationDialog.value = true
                        savedFavoriteName = chosenFavorite.value.savedName
                    }
                },
                focusManager = focusManager
            )


        }
        item {
            Spacer(Modifier.padding(16.dp))
        }

        item {
            Text(stringResource(R.string.edit_roof), color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Medium, fontSize = 18.sp)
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
                        onEdit = { name ->
                            it.name = name
                            viewModel.editFavorite(chosenFavorite.value)
                        },
                        focusManager = focusManager
                    )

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
                    Text(text = stringResource(R.string.no_roofs),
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
                Text(stringResource(R.string.add_roof),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (openDeleteDialog.value) {
        DeleteDialog(
            onDismissRequest = {openDeleteDialog.value = false},
            onConfirmation = {

                viewModel.setLoadingState(true)
                viewModel.removePanelFromFavorite(chosenRoof.value) { updatedFavorite ->
                    calculationViewModel.updateCalculation(updatedFavorite) { recalculatedFavorite ->
                        viewModel.editFavorite(recalculatedFavorite)
                    }
                }

                openDeleteDialog.value = false
                dialogText.value = roofdeletedText
                openConfirmationDialog.value = true

            },
            dialogTitle = stringResource(R.string.delete)+ " \"${chosenRoof.value.name}\"",
            dialogText = stringResource(R.string.delete_roof_dialog_text),
            confirmButtonText = stringResource(R.string.delete)
        )
    }

    if (openConfirmationDialog.value) {
        GenericAlertDialog(
            titleText = dialogText.value,
            buttonText = stringResource(R.string.ok_upper_case),
            onDismissRequest = {
                openConfirmationDialog.value = false
            }
        )
    }
}