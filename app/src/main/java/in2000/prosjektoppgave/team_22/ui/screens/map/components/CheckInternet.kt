package in2000.prosjektoppgave.team_22.ui.screens.map.components

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import in2000.prosjektoppgave.team_22.R
import kotlinx.coroutines.delay

@Composable
fun checkInternet(context: Context): State<Boolean> {
    val isConnected = remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        while (true) {
            val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            val network = connectivityManager?.activeNetwork
            val capabilities = connectivityManager?.getNetworkCapabilities(network)

            isConnected.value = capabilities?.run {
                hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                        hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
            } ?: false

            delay(2000) // check every 2 seconds
        }
    }
    return isConnected
}

@Composable
fun NoInternetBanner() {
    Box(
        Modifier
            .fillMaxWidth()
            .background(Color.Red)
            .padding(8.dp)
    ) {
        Text(
            text = stringResource(R.string.no_internet_connection),
            color = Color.White
        )
    }
}