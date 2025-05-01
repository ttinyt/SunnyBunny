package in2000.prosjektoppgave.team_22.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.data.OnBoardingPage
import kotlinx.coroutines.launch

@Composable
fun OnBoardingScreen (navController: NavController){

    //List with all the onBoardingPage objects used in the HorizontalPager
    //in the screen
    val onBoardingPages = listOf(
        OnBoardingPage(
            animation = R.raw.onboarding1,
            header = "Velg din adresse",
            text = "Jeg er skjerm 1"
        ),
        OnBoardingPage(
            animation = R.raw.onboarding2,
            header = "Tast inn de rikitge parametrene!",
            text = "Jeg er skjerm 2"
        ),
        OnBoardingPage(
            animation = R.raw.onboarding3,
            header = "Tada! Dette er så mye du kan spare!",
            text = "Jeg er skjerm 3"
        )
    )

    val pagerState = rememberPagerState (initialPage = 0, pageCount = { onBoardingPages.size })

    //The screen itself using a HorixontalPager which is a list of pages perfect for onBoarding Screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
            .background(MaterialTheme.colorScheme.primary)) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()) {
            page -> OnBoardingItem(onBoardingPages[page])
        }

        //Row with skip, the icon showing which page and next
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ){

            //If the user wants to skip the onboarding the user is taken
            //directly to mapscreen.
            Text(
                text = "Hopp over",
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable { navController.navigate("MapScreen"){
                        popUpTo("OnBoardingScreen"){inclusive = true}
                    } }
            )

            Row(
            ){
                repeat(onBoardingPages.size){ index ->
                    val selected = pagerState.currentPage == index

                    Box(
                        modifier = Modifier
                            .padding(5.dp)
                            .height(if (selected) 8.dp else 8.dp)
                            .width( if (selected) 18.dp else 8.dp)
                            .background(
                                color = if (selected) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary,
                                shape = CircleShape
                            )
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.tertiary,
                                shape = RoundedCornerShape(10.dp)
                            )
                    )
                }
            }

            val coroutineScope = rememberCoroutineScope()
            Text(
                text = if (pagerState.currentPage == pagerState.pageCount -1) "Ferdig" else "Neste",
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    if (pagerState.currentPage == pagerState.pageCount -1){
                        navController.navigate("MapScreen"){
                            popUpTo("OnVoardingScreen") {inclusive = true}
                        }
                    } else {
                        coroutineScope.launch {
                            val nextPage = pagerState.currentPage + 1
                            pagerState.animateScrollToPage(nextPage)
                        }
                    }
                }
            )
        }
    }
}

//Composable for each page on the onBoarding screen
@Composable
fun OnBoardingItem(page: OnBoardingPage){

    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

    ){
        Text(
            text = page.header,
            style = MaterialTheme.typography.bodyLarge
        )

        val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(page.animation))
        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = 1,
            isPlaying = true
        )

        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.size(200.dp)
        )

        Text(
            text = page.text,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}