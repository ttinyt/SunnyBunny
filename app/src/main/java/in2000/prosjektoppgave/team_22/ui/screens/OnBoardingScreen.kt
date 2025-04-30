package in2000.prosjektoppgave.team_22.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import in2000.prosjektoppgave.team_22.R
import in2000.prosjektoppgave.team_22.data.OnBoardingPage
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme

@Composable
fun OnBoardingScreen (){

    //List with all the onBoardingPage objects used in the HorizontalPager
    //in the screen
    val onBoardingPages = listOf(
        OnBoardingPage(
            //image = ,
            header = "Choose your adress",
            text = "Jeg er skjerm 1"
        ),
        OnBoardingPage(
            //image =,
            header = "Input the right parameters",
            text = "Jeg er skjerm 2"
        ),
        OnBoardingPage(
            //image =,
            header = "Tada! This is how much you can save!",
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
            Text(
                text = "Skip",
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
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

            Text(
                text = "Next",
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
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

        Image(
            painter = painterResource(id = R.drawable.getimage),
            contentDescription = "Onboarding Image"
        )

        Text(
            text = page.text,
            style = MaterialTheme.typography.bodyLarge,
            //color = MaterialTheme.colorScheme.onBackgroun - trenger ikke dette da den er
            //default lightmode?
        )
    }
}

@Composable
@Preview
fun onBoardingScreenPreview(){
    Team_22Theme {
        OnBoardingScreen()
    }
}