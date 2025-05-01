package in2000.prosjektoppgave.team_22.data

import androidx.annotation.RawRes

data class OnBoardingPage(
    @RawRes val animation: Int,
    val header: String,
    val text: String
)