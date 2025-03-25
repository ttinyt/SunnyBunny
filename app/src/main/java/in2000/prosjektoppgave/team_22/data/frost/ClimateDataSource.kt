package in2000.prosjektoppgave.team_22.data.frost

import com.google.gson.JsonParser
import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.util.Calendar
import java.util.Locale

// List of important element-ID's that are to be used for API fetching.
val elementIDList = listOf(
    "mean(air_temperature%P1M)",
    "mean(cloud_area_fraction%P1M)",
    "mean(surface_snow_thickness%P1M)"
)

const val encodedCredentials = "ZDRhMjAwNmMtYWQ3Ni00MWFlLTlmNzAtMmZiOWJiNjExOGJiOmNhOTAxYThhLTA4ZmItNDZmOC1hZWQ5LWJjYjU1MTU1MDI3MA=="

// Returns all stations that report for a given elementID. Returns String compatible
// with further Frost API call.
suspend fun fetchAllStationIds(url: String): String {
    val response: String = client.get(url) {
        headers {
            append("Authorization", "Basic $encodedCredentials")
        }
    }.body()

    val jsonResponse = JsonParser.parseString(response).asJsonObject
    val dataArray = jsonResponse.getAsJsonArray("data")

    // Sets max limit of response to 100 Station IDs.
    return dataArray
//        .take(10)  // Sets how many IDs to use.
        .joinToString(",") {
            it.asJsonObject["sourceId"].asString.removeSuffix(":0")
        }
}

// Function to fetch closest relevant stations based on IDs
suspend fun fetchClosestRelevantStations(allStationIds: String, latitude: Double, longitude: Double): String {
    val url = "https://frost.met.no/sources/v0.jsonld"

    val response: HttpResponse = client.post(url) {
        headers {
            append("Authorization", "Basic $encodedCredentials")
            append("Content-Type", "application/json")
        }
        setBody(
            buildJsonObject {
                put("geometry", "nearest(POINT($longitude $latitude))")
                put("nearestmaxcount", 5)
                put("ids", JsonArray(allStationIds.split(",").map { JsonPrimitive(it) }))
                put("stationholder", "met.no")
            }.toString()
        )
    }

    // Håndter feil (f.eks. 400 Bad Request)
    if (!response.status.isSuccess()) {
        throw Exception("HTTP error: ${response.status} - ${response.bodyAsText()}")
    }

    val jsonResponse = JsonParser.parseString(response.bodyAsText()).asJsonObject
    return jsonResponse.getAsJsonArray("data").joinToString(",") {
        it.asJsonObject["id"].asString
    }
}
//suspend fun fetchClosestRelevantStations(url: String): String {
//    val response: String = client.get(url) {
//        headers {
//            append("Authorization", "Basic $encodedCredentials")
//        }
//    }.body()
//
//    // Debug: Print response for å se hva du faktisk får
//    println("Raw response: $response")
//
//    val jsonResponse = JsonParser.parseString(response).asJsonObject
//    val dataArray = jsonResponse.getAsJsonArray("data")
//
//    return dataArray.joinToString(",") {
//        it.asJsonObject["id"].asString
//    }
//}

/* This functions takes
*/
suspend fun fetchClimateDataFromFrostAPI(
    latitude: Double,
    longitude: Double
): String {
    // Declarations for StationId variables.
    var allStationIds: String = ""
    var relevantStationIds: String = ""

    // Gets the time interval for the last year.
    val interval = getLastYearInterval()

    // Gets the element for searches
    val elementID = "mean(air_temperature%20P1M)"

    // (1) Finds all stations in Norway that reports timeseries for this elementID.
    var url = "https://frost.met.no/observations/availableTimeSeries/v0.jsonld?" +
            "referencetime=${interval}&elements=${elementID}&fields=sourceId"
    try {
        allStationIds = fetchAllStationIds(url)
        println("Alle stasjoner er: $allStationIds") // MÅ FJERNE SENERE
    } catch (e: Exception) {
        println("Error with Frost (1): ${e.message}")
    }

    // (2) Uses allStationIds from (1) to find the closest 5 stations that are owned by MET.
    url = "https://frost.met.no/sources/v0.jsonld?geometry="+
            "nearest(POINT(${longitude} ${latitude}))&nearestmaxcount=5&ids="+
            "${allStationIds}&stationholder=met.no"
    println("Url er følgende $url") // MÅ FJERNE
    try {
        relevantStationIds = fetchClosestRelevantStations(allStationIds, latitude, longitude)
        println("Relevante stasjoner er: $relevantStationIds") // MÅ FJERNE SENERE
    } catch(e: Exception) {
        println("Error with Frost (2): ${e.message}")
        println(relevantStationIds)
    }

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