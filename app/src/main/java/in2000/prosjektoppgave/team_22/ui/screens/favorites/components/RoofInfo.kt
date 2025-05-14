package in2000.prosjektoppgave.team_22.ui.screens.favorites.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.data.room.SavedPanel

@Composable
fun RoofInfo(
    panel: SavedPanel,
    onDelete: () -> Unit,
    onEdit: (String) -> Unit,
    focusManager: FocusManager,
) {
    var isEditable by remember { mutableStateOf(false) }
    val directionInDegrees = panel.direction
    val directionInText = when (directionInDegrees) {
        in 0.0..44.9, in 315.0..359.9 -> stringResource(R.string.north)
        in 45.0..134.9 -> stringResource(R.string.east)
        in 135.0..224.9 -> stringResource(R.string.south)
        in 225.0..314.9 -> stringResource(R.string.west)
        else -> ""
    }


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

        EditableTextField(
            value = panel.name,
            focusManager  = focusManager,
            fontsize = 22.sp,
            hasIcon = false,
            isEditable = isEditable,
            onDone = { name ->
                isEditable = false
                onEdit(name)
            },
            textAlign = TextAlign.Left,
            clickable = false,
            onFocusLoss = {isEditable = false}
        )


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
                description = stringResource(R.string.edit_roof),
                onClick = {
                    isEditable = true

                }
            )
            Spacer(Modifier.width(4.dp))

            //delete button
            SquareButton(
                icon = Icons.Outlined.Delete,
                backgroundColor = MaterialTheme.colorScheme.error,
                description = stringResource(R.string.delete_roof),
                onClick = { onDelete() })
            }
        }
        Spacer(Modifier.padding(8.dp))

        Text(stringResource(R.string.kwh_per_year, panel.yearlyPower.toInt()),
            modifier = Modifier
                .padding(start = 12.dp),
            fontSize = 16.sp
        )
        Spacer(Modifier.padding(2.dp))

        Text(stringResource(R.string.area_m2, panel.area.toInt()),
            modifier = Modifier
                .padding(start = 12.dp),
            fontSize = 16.sp
        )
        Spacer(Modifier.padding(2.dp))
        Text(stringResource(R.string.angle_deg, panel.angle.toInt()),
            modifier = Modifier
                .padding(start = 12.dp),
            fontSize = 16.sp
        )
        Spacer(Modifier.padding(2.dp))
        Text(
            text = "Retning: ${panel.direction.toInt()}° $directionInText",
            modifier = Modifier
                .padding(start = 12.dp),
            fontSize = 16.sp
        )
        Spacer(Modifier.height(2.dp))
    }
}