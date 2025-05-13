package in2000.prosjektoppgave.team_22.ui.screens.favorites.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.generic_components.AlertOKButton

// Data class to hold animation details
data class AnimationItem(
    val resourceId: Int,
    val text: (Double) -> String,
    val animationOnLeft: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhatCanPowerBeUsedForAlert(powerGenerated: Double, onDismissRequest: () -> Unit) {

    val textToasterPower = stringResource(R.string.toaster_power, (powerGenerated / 0.1).toInt())
    val textLaundryPower = stringResource(R.string.washing_machine_power, (powerGenerated / 1).toInt())
    val textTVpower = stringResource(R.string.watch_tv_power, (powerGenerated / 0.3).toInt())

    // List of animation items
    val animationItems = listOf(
        AnimationItem(
            resourceId = R.raw.toaster,
            text = { power -> textToasterPower },
            animationOnLeft = true
        ),
        AnimationItem(
            resourceId = R.raw.washing_machine,
            text = { power -> textLaundryPower },
            animationOnLeft = false
        ),
        AnimationItem(
            resourceId = R.raw.watch_tv,
            text = { power -> textTVpower },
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
                AlertOKButton(onDismissRequest = onDismissRequest)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewWhatCanPowerBeUsedForAlert() {
    WhatCanPowerBeUsedForAlert(powerGenerated = 5000.0, onDismissRequest = {})
}