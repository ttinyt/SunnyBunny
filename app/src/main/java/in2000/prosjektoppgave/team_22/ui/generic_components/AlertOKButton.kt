package in2000.prosjektoppgave.team_22.ui.generic_components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.R

@Composable
fun AlertOKButton(
    onDismissRequest: () -> Unit,
    buttonText: String = stringResource(R.string.ok_upper_case)
) {
    TextButton(
        onClick = { onDismissRequest() },
        modifier = Modifier
            .fillMaxWidth(0.5f)
            .background(
                MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(100.dp)
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onBackground,
                shape = RoundedCornerShape(100.dp)
            ),
        colors = ButtonDefaults.textButtonColors(
            contentColor = MaterialTheme.colorScheme.onBackground
        )
    ) {
        Text(
            text = buttonText,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight(500),
                color = MaterialTheme.colorScheme.onBackground
            )
        )
    }
}