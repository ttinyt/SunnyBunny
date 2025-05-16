package in2000.prosjektoppgave.team_22.ui.screens.map.components

import android.content.Context
import android.content.pm.PackageManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL

suspend fun getElevation(context: Context, latitude: Double, longitude: Double): Double {
    return withContext(Dispatchers.IO) {
        try {
            // Get API key from manifest
            val appInfo = context.packageManager.getApplicationInfo(
                context.packageName,
                PackageManager.GET_META_DATA
            )
            val apiKey = appInfo.metaData?.getString("com.google.android.geo.API_KEY")

            val url = "https://maps.googleapis.com/maps/api/elevation/json?locations=$latitude,$longitude&key=$apiKey"
            val response = URL(url).readText()
            val jsonObject = JSONObject(response)
            val results = jsonObject.getJSONArray("results")
            if (results.length() > 0) {
                results.getJSONObject(0).getDouble("elevation")
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }!!
    }
}