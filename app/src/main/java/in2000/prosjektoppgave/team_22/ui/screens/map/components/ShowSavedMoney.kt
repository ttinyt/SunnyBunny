package in2000.prosjektoppgave.team_22.ui.screens.map.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.generic_components.DeleteDialog
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor
import in2000.prosjektoppgave.team_22.ui.theme.CustomPadding

@Composable
fun ShowSavedMoney(
    address: String,
    estimatedPowerProduction: Int,
    estimatedSavedMoney: Int,
    onBackClick: () -> Unit,
    onCloseComponentClick: () -> Unit,
    onSaveFavoriteClicked: () -> Unit
) {
    var showCloseConfirmationDialog by remember { mutableStateOf(false) }
    if (showCloseConfirmationDialog) {
        DeleteDialog(
            onDismissRequest = { showCloseConfirmationDialog = false },
            onConfirmation = {
                showCloseConfirmationDialog = false
                onCloseComponentClick()
            },
            dialogTitle = stringResource(R.string.dialog_title_close_without_saving),
            dialogText = stringResource(R.string.dialog_confirm_close_lose_results),
            confirmButtonText = stringResource(R.string.dialog_confirm_close_without_saving),
            containerColor = MaterialTheme.colorScheme.onSecondary
        )
    }

    Box(
        Modifier.fillMaxSize()
            .padding(start = 16.dp, top = 140.dp, end = 16.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .width(400.dp)
                .fillMaxHeight(0.8f)
                .clickable(
                    onClick = {},
                    indication = null, // Removes ripple-effect on click.
                    interactionSource = remember { MutableInteractionSource() }
                )
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(28.dp))
                .padding(
                    start = CustomPadding.paddings.start,
                    top = CustomPadding.paddings.top,
                    end = CustomPadding.paddings.end,
                    bottom = CustomPadding.paddings.bottom),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),

                ) {
                IconButton(
                    onClick = {onBackClick()},
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack, //back arrow
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = {showCloseConfirmationDialog = true},
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

            }
            Text(
                text = address,
                style = TextStyle(
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            )
            Icon(
                imageVector = Icons.Outlined.Bolt,
                contentDescription = "Bolt Icon",
                modifier = Modifier.size(32.dp),
                tint = Color(0xFFFFA000)
            )
            Text(
                text = stringResource(R.string.expected_annual_production)+":",
                style = TextStyle(
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,

                )
            )
            Text(
                text = "$estimatedPowerProduction kWh",
                style = TextStyle(
                    fontSize = 18.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            )
            Icon(
                imageVector = Icons.Outlined.WbSunny,
                contentDescription = "Bolt Icon",
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = stringResource(R.string.expected_annual_savings)+":",
                style = TextStyle(
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            )
            Text(
                text = "$estimatedSavedMoney KR",
                style = TextStyle(
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            )

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {onSaveFavoriteClicked() },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary),
                modifier = Modifier
                    .border(width = 1.dp, color = MaterialTheme.colorScheme.onBackground, shape = RoundedCornerShape(size = 100.dp))
                    .padding(0.5.dp)
                    .width(182.dp)
                    .height(40.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.save_favorite),
                        style = TextStyle(
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            fontWeight = FontWeight(500),
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            letterSpacing = 0.15.sp),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Icon(
                        imageVector = Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite Icon",
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

            }
        }
    }
}

//@Preview
////@Preview(showBackground = true, widthDp = 400, heightDp = 800)
//@Composable
//fun ShowInfoPreview() {
//    ShowSavedMoney(
//        address = "Osloveien 63",
//        estimatedSavedMoney = 4454,
//        estimatedPowerProduction = 13930,
//        {},
//        {},
//        onSaveFavoriteClicked={}
//    )
//}
