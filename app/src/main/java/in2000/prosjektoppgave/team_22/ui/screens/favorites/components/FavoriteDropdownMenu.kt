package in2000.prosjektoppgave.team_22.ui.screens.favorites.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.data.room.SavedFavorite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteDropdownMenu(
    value: String,
    onClick: (SavedFavorite) -> Unit,
    itemList: List<SavedFavorite>
) {

    var isExpanded by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(if (isExpanded) 180f else 0f)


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
                    state = TextFieldState(value),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.onBackground),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(end = 2.dp)
                        .background(Color.Transparent)
                        .menuAnchor(
                            type = MenuAnchorType.PrimaryNotEditable,
                            enabled = true
                        ),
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
                        imageVector = Icons.Outlined.ArrowDropDown, // Icons.Outlined.ArrowDropDownCircle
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

                itemList.forEach {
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
                            onClick(it)
                            isExpanded = false },

                        modifier = Modifier.background(MaterialTheme.colorScheme.secondary)
                    )
                }
            }
        }
    }
}