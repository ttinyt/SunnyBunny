package in2000.prosjektoppgave.team_22.data.frost

import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get
import java.util.Calendar
import java.util.Locale
import io.ktor.client.request.*
import com.google.gson.JsonParser
import android.util.Base64

// List of important element-ID's that are to be used for API fetching.
val elementIDList = listOf(
    "mean(air_temperature%P1M)",
    "mean(cloud_area_fraction%P1M)",
    "mean(surface_snow_thickness%P1M)"
)

// Username and password for Frost API
val username = "d4a2006c-ad76-41ae-9f70-2fb9bb6118bb"
val password = "ca901a8a-08fb-46f8-aed9-bcb551550270"


// Function that returns all stationsIDs from
suspend fun fetchStationIds(url: String): List<String> {
    val credentials = "${username}:${password}"
    val encodedCredentials = Base64.encodeToString(credentials.toByteArray(), Base64.NO_WRAP)
    val response: String = client.get(url) {
        headers {
            append("Authorization", "Basic $encodedCredentials")
        }
    }.body()

    val jsonResponse = JsonParser.parseString(response).asJsonObject
    val dataArray = jsonResponse.getAsJsonArray("data")

    // Maps over dataArray and removes suffix.
    return dataArray.map {it.asJsonObject["sourceId"].asString.removeSuffix(":0")}
}

/* This functions takes
*/
suspend fun fetchClimateDataFromFrostAPI(
    latitude: Double,
    longitude: Double
): String {
    // Gets the time interval for the last year.
    val interval = getLastYearInterval()

    // Gets the element for searches
    val elementID = "mean(air_temperature%P1M)"

    // (1) Finds all stations in Norway that reports timeseries for this elementID.
    val url = "https://frost.met.no/observations/availableTimeSeries/v0.jsonld?" +
            "referencetime=${interval}&elements=${elementID}&fields=sourceId"
    try {
        val allStationIds = fetchStationIds(url)
        println(allStationIds)

    } catch (e: Exception) {
        println("Error with Frost (1): ${e.message}")
    }

    // (2) Uses stationID's from (1) to find the closest 5 stations that are owned by MET.

    // (3) Retrieves data from the five stations gotten from (2).
    return "test"
}

// This function returns the last year as an interval formatted to fit with Frost API.
// Example: 2020-01-01T00:00:00Z/2023-01-01T23:59:59Z
fun getLastYearInterval(): String {
    val calendar = Calendar.getInstance()
    val endYear = calendar.get(Calendar.YEAR)
    val endMonth = calendar.get(Calendar.MONTH) + 1
    val endDay = calendar.get(Calendar.DAY_OF_MONTH)

    calendar.add(Calendar.YEAR, -1)
    val startYear = calendar.get(Calendar.YEAR)
    val startMonth = calendar.get(Calendar.MONTH) + 1
    val startDay = calendar.get(Calendar.DAY_OF_MONTH)

    return String.format(Locale.US,"%04d-%02d-%02dT00:00:00Z/%04d-%02d-%02dT23:59:59Z",
        startYear, startMonth, startDay, endYear, endMonth, endDay)
}

// Data classes for the API response
data class WeatherDataFrost(
    val meanAirTemperatureMonthly: MeanAirTemperatureMonthly? = null,
    val meanCloudAreaFractionMonthly: MeanCloudAreaFractionMonthly? = null,
    val meanSurfaceSnowThicknessMonthly: MeanSurfaceSnowThicknessMonthly? = null,
)

data class MeanAirTemperatureMonthly(
    val january: Double? = null,
    val february: Double? = null,
    val march: Double? = null,
    val april: Double? = null,
    val may: Double? = null,
    val june: Double? = null,
    val july: Double? = null,
    val august: Double? = null,
    val september: Double? = null,
    val october: Double? = null,
    val november: Double? = null,
    val december: Double? = null,
    val average: Double? = null
)

data class MeanCloudAreaFractionMonthly(
    val january: Double? = null,
    val february: Double? = null,
    val march: Double? = null,
    val april: Double? = null,
    val may: Double? = null,
    val june: Double? = null,
    val july: Double? = null,
    val august: Double? = null,
    val september: Double? = null,
    val october: Double? = null,
    val november: Double? = null,
    val december: Double? = null,
    val average: Double? = null
)

data class MeanSurfaceSnowThicknessMonthly(
    val january: Double? = null,
    val february: Double? = null,
    val march: Double? = null,
    val april: Double? = null,
    val may: Double? = null,
    val june: Double? = null,
    val july: Double? = null,
    val august: Double? = null,
    val september: Double? = null,
    val october: Double? = null,
    val november: Double? = null,
    val december: Double? = null,
    val average: Double? = null
)