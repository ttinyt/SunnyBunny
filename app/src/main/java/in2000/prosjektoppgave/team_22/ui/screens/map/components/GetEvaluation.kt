package in2000.prosjektoppgave.team_22.ui.screens.map.components

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL

suspend fun getElevation(latitude: Double, longitude: Double, apiKey: String): Double? {
    return withContext(Dispatchers.IO) {
        try {
            val url = "https://maps.googleapis.com/maps/api/elevation/json?locations=$latitude,$longitude&key=$apiKey"
            val response = URL(url).readText()
            val jsonObject = JSONObject(response)
            val results = jsonObject.getJSONArray("results")
            if (results.length() > 0) {
                val elevation = results.getJSONObject(0).getDouble("elevation")
                elevation
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}