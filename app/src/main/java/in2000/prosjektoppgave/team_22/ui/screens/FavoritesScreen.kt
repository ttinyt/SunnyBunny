package in2000.prosjektoppgave.team_22.ui.screens

import android.annotation.SuppressLint
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.ArrowDropDownCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.ui.components.ConfirmationDialog
import in2000.prosjektoppgave.team_22.ui.components.DeleteDialog
import in2000.prosjektoppgave.team_22.viewModel.FavoritesViewModel

@SuppressLint("UnrememberedGetBackStackEntry")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun FavoritesScreen(
    modifier: Modifier,
    navController: NavController,
    roomViewModel: FavoritesViewModel = hiltViewModel()
) {

    roomViewModel.getAllAddresses()

    var isExpanded by remember { mutableStateOf(false) }
    val openDeleteDialog = remember { mutableStateOf(false) }
    val openConfirmationDialog = remember { mutableStateOf(false) }

    val chosenFavorite = roomViewModel.chosenFavorite.collectAsState()
    val allFavorites = roomViewModel.allFavorites.collectAsState()
    val rotation by animateFloatAsState(if (isExpanded) 180f else 0f)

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
    if (allFavorites.value.isNotEmpty()) {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primary),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {


            stickyHeader {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .background(color = MaterialTheme.colorScheme.primary)
                        .padding(top = 72.dp),

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ExposedDropdownMenuBox(
                        expanded = isExpanded,
                        onExpandedChange = { isExpanded = it },
                        modifier = Modifier.fillMaxWidth(0.6F)

                    ) {
                        Row(

                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            BasicTextField(
                                state = TextFieldState(chosenFavorite.value.savedName),
                                modifier = Modifier
                                    .fillMaxWidth(0.9f)
                                    .padding(end = 2.dp)
                                    .menuAnchor(
                                    type = MenuAnchorType.PrimaryNotEditable,
                                    enabled = true
                                )
                                    .background(Color.Transparent),

                                textStyle = TextStyle(
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    textAlign = TextAlign.Center
                                ),
                                enabled = false,
                                lineLimits = TextFieldLineLimits.SingleLine,

                            )


                            IconButton(
                                onClick = {
                                    isExpanded = !isExpanded
                                },

                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ArrowDropDown,
                                    contentDescription = "Drop-down arrow",
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.rotate(rotation)
                                )
                            }

                        }


                        ExposedDropdownMenu(
                            expanded = isExpanded,
                            onDismissRequest = { isExpanded = false },
                            modifier = Modifier.background(color = MaterialTheme.colorScheme.secondary)

                        ) {

                            if (allFavorites.value.isEmpty()) {
                                DropdownMenuItem(
                                    text = {
                                        Box(
                                            modifier = Modifier.fillMaxWidth(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Du har ingen favoritter", textAlign = TextAlign.Center)
                                        }

                                    },
                                    onClick = {},
                                    enabled = false,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color.Transparent)
                                )
                            } else {
                                allFavorites.value.forEach {
                                    DropdownMenuItem(
                                        text = {
                                            Box(
                                                modifier = Modifier.fillMaxWidth(),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(it.savedName, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onBackground,modifier = Modifier.padding(bottom = 2.dp))
                                            }
                                        },

                                        onClick = {
                                            roomViewModel.selectFavorite(it)
                                            isExpanded = false
                                        },
                                        modifier = Modifier.background(MaterialTheme.colorScheme.secondary)
                                    )
                                }
                            }
                        }
                    }
                }

            }

            item {
                Text(
                    "${chosenFavorite.value.address}\n${chosenFavorite.value.postcode}, ${chosenFavorite.value.city}",
                    color = Color.Gray
                )
            }


            item {
                Spacer(Modifier.padding(24.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(0.90F)
                            .border(width = 2.dp, color = MaterialTheme.colorScheme.tertiary, shape = RoundedCornerShape(size = 16.dp))
                            .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(size = 16.dp))
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,

                        ) {
                        Text(
                            "Forventet årlig strøm",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.padding(8.dp))
                        Text(
                            "${chosenFavorite.value.powerGenerated} kWh",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            lineHeight = 30.sp,
                        )
                    }

                    Spacer(Modifier.padding(8.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth(0.90F)
                            .border(width = 2.dp, color = MaterialTheme.colorScheme.tertiary, shape = RoundedCornerShape(size = 16.dp))
                            .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(size = 16.dp))
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            "Forventet årlig sparing",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            lineHeight = 24.sp,
                        )
                        Spacer(Modifier.padding(8.dp))
                        Text(
                            "${chosenFavorite.value.moneySaved} KR",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,

                        )
                    }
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
                    Button(
                        onClick = { navController.navigate("EditRoofsScreen") },
                        modifier = Modifier
                            .fillMaxWidth(0.64f)
                            .padding(vertical = 10.dp),
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Rediger",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 18.sp,
                                //fontWeight = FontWeight.Normal,
                                textAlign = TextAlign.Center
                            )

                            Icon(
                                imageVector = Icons.Outlined.Edit,
                                contentDescription = "Edit Icon",
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.align(Alignment.CenterEnd)
                            )
                        }
                    }


                    /*Button(
                        onClick = {},
                        modifier = Modifier
                            .fillMaxWidth(0.9F)
                            //.background(color = Tertiary)
                            .padding(vertical = 10.dp),
                        shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp),
                    ) {
                        Text(
                            text = "Mer Informasjon",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center
                        )
                    }*/
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp)
                        .fillMaxWidth(0.90F),
                        thickness = 0.5.dp,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Button(
                        onClick = {},
                        modifier = Modifier
                            .fillMaxWidth(0.64f)
                            .padding(vertical = 10.dp),
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Sparing",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 18.sp,
                                textAlign = TextAlign.Center
                            )

                            Icon(
                                imageVector = Icons.Outlined.Savings,
                                contentDescription = "Edit Icon",
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.align(Alignment.CenterEnd)
                            )
                        }
                    }

                    // !! MAY REMOVE UNDER
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp)
                            .fillMaxWidth(0.90F),
                        thickness = 0.5.dp,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Button(
                        onClick = { showPowerDialog = true},
                        modifier = Modifier
                            .fillMaxWidth(0.64f)
                            .padding(vertical = 10.dp),
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Kan brukes til",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 18.sp,
                                textAlign = TextAlign.Center
                            )

                            Icon(
                                imageVector = Icons.Outlined.Savings,
                                contentDescription = "Edit Icon",
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.align(Alignment.CenterEnd)
                            )
                        }
                    }

                    // !! MAY REMOVE ABOVE
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp)
                            .fillMaxWidth(0.90F),
                        thickness = 0.5.dp,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Button(
                        onClick = {
                            openDeleteDialog.value = true
                        },
                        modifier = Modifier
                            .fillMaxWidth(0.64f)
                            .padding(vertical = 10.dp),
                        shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp),
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Slett",
                                color = Color.Red,
                                fontSize = 18.sp,
                                textAlign = TextAlign.Center
                            )

                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Slett ikon",
                                tint = Color.Red,
                                modifier = Modifier.align(Alignment.CenterEnd)
                            )
                        }
                    }
                }
            }
            item {
                Spacer(Modifier.padding(12.dp))
            }

        }

    } else {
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
                    text = "Du har ingen lagrede favoritter.",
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
            dialogTitle = "Slett \"${chosenFavorite.value.savedName}\"",
            dialogText = "Er du sikker på at du vil slette denne favoritten?",
            confirmButtonText = "Slett"
        )
    }

    if (openConfirmationDialog.value) {
        ConfirmationDialog(onDismissRequest = { openConfirmationDialog.value = false }, text = "Favoritt slettet.")
    }
}
