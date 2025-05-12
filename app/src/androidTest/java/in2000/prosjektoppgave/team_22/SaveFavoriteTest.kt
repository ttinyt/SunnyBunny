package in2000.prosjektoppgave.team_22

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.House
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import in2000.prosjektoppgave.team_22.ui.screens.map.components.RadioButtonRow
import in2000.prosjektoppgave.team_22.ui.screens.map.components.SaveFavorite
import org.junit.Rule
import org.junit.Test

class SaveFavoriteTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun savefavoriteTest(){
        composeTestRule.setContent {
            SaveFavorite(
                address = "address",
                onBackClick = TODO(),
                onCloseComponentClick = TODO(),
                onSaveFavouriteWithPropertyTypeClicked = TODO()
            )
        }
        composeTestRule
            .onNodeWithContentDescription("Bolig")
    }

    @Test
    fun radioButtonRowTest(){
        var isResidency = false

        composeTestRule.setContent {
            RadioButtonRow(
                icon = Icons.Outlined.House,
                label = "Bolig",
                isSelected = true,
                onClick = {
                    isResidency = true
                }
            )
        }
        composeTestRule
            .onNodeWithContentDescription("Bolig")
            .assertHasClickAction()
    }
}