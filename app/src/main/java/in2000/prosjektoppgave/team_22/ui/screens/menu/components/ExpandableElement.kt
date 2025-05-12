package in2000.prosjektoppgave.team_22.ui.screens.menu.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ExpandableElement(question: String, answer: String){

    var isExpaned by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {

        Row (
            modifier = Modifier
                .clickable { isExpaned = !isExpaned }
        ){
            //The question itself
            Text(
                text = question,
                fontSize = 20.sp,
                modifier = Modifier.weight(1f)
            )

            //The toggle icon
            Icon(
                imageVector = if (isExpaned) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                contentDescription = "Expanded or not Icon"
            )
        }

        //Line under the question
        HorizontalDivider(
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
            thickness = 0.5.dp, MaterialTheme.colorScheme.onBackground
        )

        //If expanded show answer under the row
        if (isExpaned) {
            Text(
                fontSize = 16.sp,
                fontFamily = FontFamily.Default,
                text = answer,
                lineHeight = 32.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}