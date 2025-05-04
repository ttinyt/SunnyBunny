package in2000.prosjektoppgave.team_22

import androidx.activity.ComponentActivity
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class NavigationTest {


    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get: Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<HiltTestActivity>()




    private lateinit var navController: TestNavHostController

    @Before
    fun setupNavHost() {
        hiltRule.inject()
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current)
            navController.navigatorProvider.addNavigator(ComposeNavigator())
            Navigation(navController = navController, modifier = Modifier)
        }

    }

    @Test
    fun navigationAppStartTest (){
        val route = navController.currentDestination?.route
        assert(route == "MapScreen" || route == "FavoritesScreen")
    }


    @Test
    fun testBackButtonMenuScreen() {
        composeTestRule.onNodeWithContentDescription("MenuScreen").performClick()
        navController.assertCurrentRouteName("MenuScreen")
        composeTestRule.onNodeWithText("Om strømstøtten").performClick()
        navController.assertCurrentRouteName("ElectricitySubsidyScreen")
        composeTestRule.onNodeWithContentDescription("Arrow Back").performClick()
        navController.assertCurrentRouteName("MenuScreen")
    }

}
