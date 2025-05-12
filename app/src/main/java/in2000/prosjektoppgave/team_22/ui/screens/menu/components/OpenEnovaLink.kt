package in2000.prosjektoppgave.team_22.ui.screens.menu.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration

@Composable
fun OpenEnovaLink(){
    val context = LocalContext.current
    val url = "https://www.enova.no/"

    Text(
        text = "Les mer på Enova",
        color = MaterialTheme.colorScheme.inverseSurface,
        textDecoration = TextDecoration.Underline,
        modifier = Modifier.clickable {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }
    )
}