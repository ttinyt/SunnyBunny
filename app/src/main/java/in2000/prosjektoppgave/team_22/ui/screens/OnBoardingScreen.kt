package in2000.prosjektoppgave.team_22.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.data.OnBoardingPage
import in2000.prosjektoppgave.team_22.viewModel.OnboardingViewModel
import kotlinx.coroutines.launch

@Composable
fun OnBoardingScreen (navController: NavController){
    val onboardingViewModel: OnboardingViewModel = hiltViewModel()
    //List with all the onBoardingPage objects used in the HorizontalPager
    //in the screen
    val onBoardingPages = listOf(
        OnBoardingPage(
            animation = R.raw.onboarding1,
            header = stringResource(R.string.onboarding_choose_address),
            text = stringResource(R.string.onboarding_choose_address_text)
        ),
        OnBoardingPage(
            animation = R.raw.onboarding2,
            header = stringResource(R.string.onboarding_put_in_information),
            text = stringResource(R.string.onboarding_information_we_need)
        ),
        OnBoardingPage(
            animation = R.raw.onboarding3,
            header = stringResource(R.string.onboarding_you_save_this_much),
            text = stringResource(R.string.onboarding_then_we_calculate)
        )
    )

    val pagerState = rememberPagerState (initialPage = 0, pageCount = { onBoardingPages.size })

    //The screen itself using a HorixontalPager which is a list of pages perfect for onBoarding Screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary)) {

        Spacer(modifier = Modifier.height(32.dp))

        //The skip-icon
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(30.dp),
            horizontalArrangement = Arrangement.End
        ){
            //If the user wants to skip the onboarding the user is taken
            //directly to mapscreen.
            Text(
                text = stringResource(R.string.skip_onboarding),
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 18.sp,
                ),
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable {
                        //Sets the onboarding as completed. DataStore makes sure the
                        //onboarding screen doesnt show up again when restarting the app.
                        onboardingViewModel.setOnboardingCompleted()
                        navController.navigate("MapScreen"){
                            popUpTo("OnBoardingScreen"){inclusive = true}
                    } }
            )
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()) {
            page -> OnBoardingItem(onBoardingPages[page])
        }

        //Row with the icon showing which page and next
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(30.dp),
            contentAlignment = Alignment.Center
        ){

            Row(
                modifier = Modifier.padding(bottom = 32.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,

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
                text = if (pagerState.currentPage == pagerState.pageCount -1)
                    stringResource(R.string.done) else stringResource(R.string.next),
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 20.sp
                ),
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(bottom = 32.dp)
                    .clickable {
                    if (pagerState.currentPage == pagerState.pageCount -1){

                        //Set onboarding as completed - DataStore makes sure this is always stored
                        //when the app is restarted etc.
                        onboardingViewModel.setOnboardingCompleted()
                        navController.navigate("MapScreen"){
                            popUpTo("OnBoardingScreen") {inclusive = true}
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
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

    ){

        val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(page.animation))
        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = 1,
            isPlaying = true
        )

        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.size(300.dp)
        )

        Text(
            text = page.header,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = page.text,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}