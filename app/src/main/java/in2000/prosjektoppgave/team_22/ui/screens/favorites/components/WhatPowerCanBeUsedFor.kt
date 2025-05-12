package in2000.prosjektoppgave.team_22.ui.screens.favorites.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import in2000.prosjektoppgave.team_22.R

// Data class to hold animation details
data class AnimationItem(
    val resourceId: Int,
    val text: (Double) -> String,
    val animationOnLeft: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhatCanPowerBeUsedForAlert(powerGenerated: Double, onDismissRequest: () -> Unit) {
    // List of animation items
    val animationItems = listOf(
        AnimationItem(
            resourceId = R.raw.toaster,
            text = { power -> "Du kan riste ${(power / 0.1).toInt()} skiver med brød. \n (0.1 kWh/skive)" },
            animationOnLeft = true
        ),
        AnimationItem(
            resourceId = R.raw.washing_machine,
            text = { power -> "Du kan utføre ${(power / 1).toInt()} klesvasker på 60C. \n (1 kWh/vask)" },
            animationOnLeft = false
        ),
        AnimationItem(
            resourceId = R.raw.watch_tv,
            text = { power -> "Du kan se på ${(power / 0.3).toInt()} timer tv. \n (0.3 kWh/time)" },
            animationOnLeft = true
        )
    )

    BasicAlertDialog(
        onDismissRequest = onDismissRequest
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Dynamically generate rows for each animation item
                animationItems.forEach { item ->
                    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(item.resourceId))
                    val progress by animateLottieCompositionAsState(
                        composition = composition,
                        iterations = LottieConstants.IterateForever,
                        isPlaying = true
                    )

                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (item.animationOnLeft) {
                            LottieAnimation(
                                composition = composition,
                                progress = { progress },
                                modifier = Modifier.size(150.dp)
                            )
                            Text(
                                text = item.text(powerGenerated),
                                modifier = Modifier.weight(1f).padding(start = 8.dp),
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center
                            )
                        } else {
                            Text(
                                text = item.text(powerGenerated),
                                modifier = Modifier.weight(1f).padding(end = 8.dp),
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center
                            )
                            LottieAnimation(
                                composition = composition,
                                progress = { progress },
                                modifier = Modifier.size(150.dp)
                            )
                        }
                    }
                }

                // OK button
                TextButton(
                    onClick = { onDismissRequest() },
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .background(
                            MaterialTheme.colorScheme.secondary,
                            shape = RoundedCornerShape(100.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.onBackground,
                            shape = RoundedCornerShape(100.dp)
                        ),
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.onBackground
                    )
                ) {
                    Text(
                        text = "OK",
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = androidx.compose.ui.text.font.FontWeight(500),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewWhatCanPowerBeUsedForAlert() {
    WhatCanPowerBeUsedForAlert(powerGenerated = 5000.0, onDismissRequest = {})
}