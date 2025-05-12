package in2000.prosjektoppgave.team_22.ui.generic_components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.*
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor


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
            .padding(start = 16.dp, top = 150.dp, end = 16.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.8f)
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = borderColor, shape = RoundedCornerShape(28.dp))
                .padding(start = 50.dp, top = 26.dp, end = 50.dp, bottom = 19.dp),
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