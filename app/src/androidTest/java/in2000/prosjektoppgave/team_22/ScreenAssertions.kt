package in2000.prosjektoppgave.team_22

import androidx.navigation.NavController
import org.junit.Assert

fun NavController.assertCurrentRouteName(expectedRouteName: String){
    Assert.assertEquals(expectedRouteName, currentBackStackEntry?.destination?.route)
}
