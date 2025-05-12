package in2000.prosjektoppgave.team_22.ui.generic_components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor
import in2000.prosjektoppgave.team_22.ui.theme.CustomPadding

@Composable
fun Animation(
    borderColor: Color = BorderColor
) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.animasjon))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = LottieConstants.IterateForever,
        isPlaying = true
    )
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
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.size(200.dp)
        )
    }
}
}