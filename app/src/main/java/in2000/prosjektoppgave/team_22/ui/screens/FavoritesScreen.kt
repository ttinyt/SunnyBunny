package in2000.prosjektoppgave.team_22.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuAnchorType.Companion.PrimaryNotEditable
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import in2000.prosjektoppgave.team_22.ui.favorites.FavoritesViewModel
import in2000.prosjektoppgave.team_22.ui.theme.Primary
import in2000.prosjektoppgave.team_22.ui.theme.Tertiary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    modifier: Modifier,
    roomViewModel: FavoritesViewModel = hiltViewModel()
) {

    /*
    val buttons : Map<String, String> = buildMap {
        put("Rediger", "")
        put("Mer Informasjon", "")
        put("Sparing", "")
        put("Slett", "roomViewModel.delete(chosenFavorite)")
    }
    */

    var isExpanded by remember { mutableStateOf(false) }
    val chosenFavorite = roomViewModel.chosenFavorite.collectAsState()
    val allFavorites = roomViewModel.allFavorites.collectAsState()
    val rotation by animateFloatAsState(if (isExpanded) 180f else 0f)

    //Screen
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Primary),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {


        ExposedDropdownMenuBox(
            expanded = isExpanded,
            onExpandedChange = { isExpanded = it },
            modifier = Modifier.fillMaxWidth(0.5F)

        ) {
            BasicTextField (
                value = chosenFavorite.value.savedName,
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true)
                    .background(Color.Transparent),

                textStyle = TextStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Tertiary
                ),

                decorationBox = { innerTextField: () -> Unit ->
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        innerTextField()

                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Dropdown",
                            modifier = Modifier.rotate(rotation)
                                .align(Alignment.CenterEnd)
                                .padding(end = 12.dp),
                            tint = Color.Black
                        )
                    }
                }
            )
            ExposedDropdownMenu(
                expanded = isExpanded,
                onDismissRequest = {isExpanded = false}
            ) {

                if (allFavorites.value.isEmpty()) {
                    DropdownMenuItem(
                        text = {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("No favorites found", textAlign = TextAlign.Center)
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
                                    Text(it.savedName)
                                }
                            },

                            onClick = {
                                roomViewModel.selectFavorite(it)
                                isExpanded = false
                            }
                        )
                    }
                }
            }
        }

        if (allFavorites.value.isNotEmpty()) {
            Text("${chosenFavorite.value.address}\n${chosenFavorite.value.postcode}, ${chosenFavorite.value.city}")

            Spacer(Modifier.padding(20.dp))
            Column (
                modifier = modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = modifier
                        .fillMaxWidth(0.75F)
                        .background(Tertiary, shape = RoundedCornerShape(size = 20.dp))
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,

                    ) {
                    Text("Forventet årlig strøm:", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(Modifier.padding(4.dp))
                    Text(" kWh", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                }

                //Spacer(Modifier.padding(10.dp))

                Column(
                    modifier = modifier
                        .fillMaxWidth(0.75F)
                        .background(Tertiary, shape = RoundedCornerShape(size = 20.dp))
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Forventet årlig sparing:",  fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(Modifier.padding(4.dp))
                    Text("KR", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                }
            }

        }

        Spacer(Modifier.padding(20.dp))

        // andre knapper


        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth(0.9F)
                .padding(vertical = 2.dp)
                .height(80.dp),
            shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp),

            ) {
            Text("Rediger")
        }
    }
}

@Preview
@Composable
fun FavoriteScreenPreview() {
    FavoritesScreen(modifier = Modifier)
}