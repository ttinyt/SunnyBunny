package in2000.prosjektoppgave.team_22.ui.screens.menu.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp


@Composable
fun BulletPoint(text: AnnotatedString) {
    Row (
        modifier = Modifier
            .padding(vertical = 4.dp)
    ){
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(start = 6.dp)
        )
        SectionText(text)
    }
}