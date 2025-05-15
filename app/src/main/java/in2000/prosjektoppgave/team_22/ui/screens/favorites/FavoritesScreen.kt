package in2000.prosjektoppgave.team_22.ui.screens.favorites

import android.annotation.SuppressLint
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Power
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.generic_components.Animation
import in2000.prosjektoppgave.team_22.ui.generic_components.DeleteDialog
import in2000.prosjektoppgave.team_22.ui.generic_components.GenericAlertDialog
import in2000.prosjektoppgave.team_22.ui.screens.favorites.components.FavoriteButton
import in2000.prosjektoppgave.team_22.ui.screens.favorites.components.FavoriteDropdownMenu
import in2000.prosjektoppgave.team_22.ui.screens.favorites.components.FavoriteInfo
import in2000.prosjektoppgave.team_22.ui.screens.favorites.components.WhatCanPowerBeUsedForAlert
import in2000.prosjektoppgave.team_22.viewModel.EnergyCalculationViewModel
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel

@OptIn(ExperimentalFoundationApi::class)
@SuppressLint("UnrememberedGetBackStackEntry")
@Composable
fun FavoritesScreen(
    modifier: Modifier,
    navController: NavController,
    roomViewModel: FavoritesViewModel = hiltViewModel(),
    calculationViewModel: EnergyCalculationViewModel = hiltViewModel()
) {
    roomViewModel.getAllAddresses()


    val openDeleteDialog = remember { mutableStateOf(false) }
    val openConfirmationDialog = remember { mutableStateOf(false) }

    val chosenFavorite = roomViewModel.chosenFavorite.collectAsState()
    val allFavorites = roomViewModel.allFavorites.collectAsState()

    val waitingForRecalculation = calculationViewModel.waitingForRecalculation.collectAsState()
    val isLoadingValues = roomViewModel.isLoadingValues.collectAsState()



    // Logic for showing "What can power be used for" alert
    var showPowerDialog by remember { mutableStateOf(false)}

    if (allFavorites.value.isNotEmpty() && chosenFavorite.value.savedName.isBlank()) {
        roomViewModel.selectFavorite(allFavorites.value[0])
    }

    // Show "What can power be used for" alert to user.
    if (showPowerDialog) {
        WhatCanPowerBeUsedForAlert(
            powerGenerated = chosenFavorite.value.powerGenerated,
            onDismissRequest = { showPowerDialog = false }
        )
    }

    //Screen
    if (allFavorites.value.isNotEmpty() && !isLoadingValues.value ) { // !waitingForRecalculation.value
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primary),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            stickyHeader {
                FavoriteDropdownMenu(
                    value = chosenFavorite.value.savedName,
                    itemList = allFavorites.value,
                    onClick = { value ->
                        roomViewModel.selectFavorite(value)
                    }
                )
            }

            item {
                Text(
                    "${chosenFavorite.value.address}",
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }


            item {
                Spacer(Modifier.padding(16.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    FavoriteInfo(topText = stringResource(R.string.expected_annual_power), bottomText = "${chosenFavorite.value.powerGenerated.toInt()} kWh")
                    Spacer(Modifier.padding(8.dp))
                    FavoriteInfo(topText = stringResource(R.string.expected_annual_savings),  bottomText = "${chosenFavorite.value.moneySaved.toInt()} KR")

                }

            }


            item {
                // andre knapper

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Spacer(Modifier.padding(16.dp))

                    FavoriteButton(
                        onClick = { navController.navigate("EditRoofsScreen") },
                        buttonText = stringResource(R.string.edit),
                        color = MaterialTheme.colorScheme.onBackground,
                        icon = Icons.Outlined.Edit,
                        description = "Rediger-Ikon"
                    )

                    FavoriteDivider()


                    FavoriteButton(
                        onClick = { showPowerDialog = true },
                        buttonText = stringResource(R.string.used_for),
                        color = MaterialTheme.colorScheme.onBackground,
                        icon = Icons.Outlined.Power,
                        description = "Hva kan strøm brukes til "
                    )

                    FavoriteDivider()

                    FavoriteButton(
                        onClick = { openDeleteDialog.value = true },
                        buttonText = stringResource(R.string.delete),
                        color = Color.Red,
                        icon = Icons.Default.Delete,
                        description = "Slett-Ikon"
                    )
                }
            }
            item {
                Spacer(Modifier.padding(12.dp))
            }

        }

    } else if (isLoadingValues.value) { // waitingForRecalculation.value
            Animation(borderColor = MaterialTheme.colorScheme.background)
    } else{
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primary),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.no_favorites_message),
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center)

            }
        }
    }


    if (openDeleteDialog.value) {
        DeleteDialog(
            onDismissRequest = {openDeleteDialog.value = false},
            onConfirmation = {
                roomViewModel.deleteFavorite(chosenFavorite.value)
                openDeleteDialog.value = false
                val rest = allFavorites.value.filterNot{it.uid == chosenFavorite.value.uid }
                if (rest.isNotEmpty()) {
                    roomViewModel.selectFavorite(rest[0])
                }
                openConfirmationDialog.value = true

            },
            dialogTitle = stringResource(R.string.delete)+" \"${chosenFavorite.value.savedName}\"",
            dialogText = stringResource(R.string.delete_favorite_message),
            confirmButtonText = stringResource(R.string.delete)

        )
    }

    if (openConfirmationDialog.value) {
        GenericAlertDialog(
            titleText = stringResource(R.string.favorite_deleted),
            buttonText = stringResource(R.string.ok_upper_case),
            onDismissRequest = {
                openConfirmationDialog.value = false
            }
        )
    }
}

@Composable
fun FavoriteDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 4.dp)
            .fillMaxWidth(0.90F),
        thickness = 0.5.dp,
        color = MaterialTheme.colorScheme.onBackground
    )
}





