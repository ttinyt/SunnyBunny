package in2000.prosjektoppgave.team_22.data.frost

import android.util.Log
import com.google.gson.JsonParser
import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import kotlinx.coroutines.runBlocking
import java.text.DecimalFormat
import java.util.Calendar
import java.util.Locale

// Credentials needed for API calls.
const val encodedCredentials = "ZDRhMjAwNmMtYWQ3Ni00MWFlLTlmNzAtMmZiOWJiNjExOGJiOmNhOTAxYThhLTA4ZmItNDZmOC1hZWQ5LWJjYjU1MTU1MDI3MA=="

// List of all stations in Norway that report for a given elementID.
var meanAirTemperatureStations = listOf<String>()
var meanCloudAreaFractionStations = listOf<String>()
var meanSurfaceSnowThicknessStations = listOf<String>()

// Formatter to get two decimal points on all doubles.
val formatter = DecimalFormat("#.##")

/* Initializer. This fetches all stations in Norway that have data for our specific
element ids the last 10 years. This only has to run once when opening app, then never again.
Placed into an init block so the function is only called once during lifetime of app.
*/
object ApiInitializer {
    init {
        runBlocking {
            runOnceFunction()
        }
    }

    private suspend fun runOnceFunction() {
        meanAirTemperatureStations = fetchAllStationIds("mean(air_temperature%20P1M)")
        meanCloudAreaFractionStations = fetchAllStationIds("mean(cloud_area_fraction%20P1M)")
        meanSurfaceSnowThicknessStations = fetchAllStationIds("mean(surface_snow_thickness%20P1M)")
    }
}

/* Returns all stations that report observations for a given elementID,
regardless of station owner.
 */
suspend fun fetchAllStationIds(elementID: String): List<String> {
    val interval = getYearInterval(1)
    val url = "https://frost.met.no/observations/availableTimeSeries/v0.jsonld?" +
            "referencetime=${interval}&elements=${elementID}&fields=sourceId"
    val response: String = client.get(url) {
        headers {
            append("Authorization", "Basic $encodedCredentials")
        }
    }.body()

    val jsonResponse = JsonParser.parseString(response).asJsonObject
    val dataArray = jsonResponse.getAsJsonArray("data")

    val uniqueIds = dataArray.map {
        // Suffix is removed as API has this for some strange reason.
        it.asJsonObject["sourceId"].asString.removeSuffix(":0")
    }.toSet()  // Removes duplicates

    return uniqueIds.toList()
}

/* Fetches all MET-stations within a certain radius from a given point.
This radius is initially set to 50km, but can be changed if needed.
 */
suspend fun fetchMetStations(latitude: Double, longitude: Double): List<String> {
    val maxDistance = 50
    val url = "https://frost.met.no/sources/v0.jsonld?geometry="+
            "nearest(POINT(${longitude}%20${latitude}))"+
            "&nearestmaxcount=1000&stationholder=met.no"

    val response: String = client.get(url) {
        headers {
            append("Authorization", "Basic $encodedCredentials")
        }
    }.body()

    val jsonResponse = JsonParser.parseString(response).asJsonObject
    val dataArray = jsonResponse.getAsJsonArray("data")

    val uniqueIds = dataArray.filter {it.asJsonObject["distance"].asDouble < maxDistance}
        .map{ it.asJsonObject["id"].asString }
        .toSet() // Removes duplicates.

    return uniqueIds.toList()
}

// Generic function that creates monthlyData object.
suspend fun <T> fetchMonthlyData(
    relevantStationIds: List<String>,
    interval: String,
    element: String,
    constructor: (Map<String, Double>) -> T
): T {
    // Creates correct URL for GET-call.
    val url = "https://frost.met.no/observations/v0.jsonld?" +
            "sources=${relevantStationIds.joinToString(",")}&" +
            "referencetime=$interval&elements=$element"

    val response: String = client.get(url) {
        headers {
            append("Authorization", "Basic $encodedCredentials") // Uses login credentials.
        }
    }.body()

    val dataArray = JsonParser.parseString(response).asJsonObject.getAsJsonArray("data")
    val monthlyValues = mutableMapOf<String, MutableList<Double>>()

    for (dataElement in dataArray.map { it.asJsonObject }) {
        val month = dataElement["referenceTime"].asString.substring(5, 7) // Gets month of observation.
        for (value in dataElement.getAsJsonArray("observations").map { it.asJsonObject["value"].asDouble }) {
            monthlyValues.computeIfAbsent(month) { mutableListOf() }.add(value)
        }
    }

    val averages = monthlyValues.mapValues { it.value.average() }
        .mapValues { formatter.format(it.value).toDouble() }

    return constructor(averages)
}

// Bruk eksempler
suspend fun fetchMeanAirTemperatureMonthly(
    relevantStationIds: List<String>,
    interval: String
): MeanAirTemperatureMonthly {
    return fetchMonthlyData(relevantStationIds, interval, "mean(air_temperature%20P1M)") {
        MeanAirTemperatureMonthly(
            january = it["01"],
            february = it["02"],
            march = it["03"],
            april = it["04"],
            may = it["05"],
            june = it["06"],
            july = it["07"],
            august = it["08"],
            september = it["09"],
            october = it["10"],
            november = it["11"],
            december = it["12"],
            average = it.values.average().let { formatter.format(it).toDouble() }
        )
    }
}

suspend fun fetchMeanCloudAreaFractionMonthly(
    relevantStationIds: List<String>,
    interval: String
): MeanCloudAreaFractionMonthly {
    return fetchMonthlyData(relevantStationIds, interval, "mean(cloud_area_fraction%20P1M)") {
        MeanCloudAreaFractionMonthly(
            january = it["01"],
            february = it["02"],
            march = it["03"],
            april = it["04"],
            may = it["05"],
            june = it["06"],
            july = it["07"],
            august = it["08"],
            september = it["09"],
            october = it["10"],
            november = it["11"],
            december = it["12"],
            average = it.values.average().let { formatter.format(it).toDouble() }
        )
    }
}

suspend fun fetchMeanSnowThicknessMonthly(
    relevantStationIds: List<String>,
    interval: String
): MeanSurfaceSnowThicknessMonthly {
    return fetchMonthlyData(relevantStationIds, interval, "mean(surface_snow_thickness%20P1M)") {
        MeanSurfaceSnowThicknessMonthly(
            january = it["01"],
            february = it["02"],
            march = it["03"],
            april = it["04"],
            may = it["05"],
            june = it["06"],
            july = it["07"],
            august = it["08"],
            september = it["09"],
            october = it["10"],
            november = it["11"],
            december = it["12"],
            average = it.values.average().let { formatter.format(it).toDouble() }
        )
    }
}

// Function that sets the correct meanAirTemperatureMonthly object.
private suspend fun setWeatherData(
    nearbyStations: List<String>,
    globalStations: List<String>,
    interval: String,
    fetchFunction: suspend (List<String>, String) -> Any?,
    setter: (Any?) -> Unit,
    typeName: String
) {
    val relevantStations = nearbyStations.intersect(globalStations).toList()
    if (relevantStations.isEmpty()) {
        println("No stations found for $typeName. Sets value to null")
        return
    }

    setter(fetchFunction(relevantStations, interval))
}

/* Main-function for fetching data from Frost API.
This is the only function that should be called from repository.
*/
suspend fun fetchClimateDataFromFrostAPI(
    latitude: Double,
    longitude: Double
): WeatherDataFrost {
    val weatherDataFrost = WeatherDataFrost()
    val interval = getYearInterval(1) // Interval for last 365 days.
    var nearbyMetStations = listOf<String>() // All stations within 50km of coordinates.

    // Find nearby stations owned by MET.
    try {
        nearbyMetStations = fetchMetStations(latitude, longitude)
    } catch (e: Exception) {
        println("Error with Frost (1): ${e.message}")
    }

    // Updates the weatherDataFrost object with the correct data.
    setWeatherData(
        nearbyMetStations, meanAirTemperatureStations, interval,
        ::fetchMeanAirTemperatureMonthly,
        { weatherDataFrost.meanAirTemperatureMonthly = it as MeanAirTemperatureMonthly? },
        "mean(air_temperature P1M)"
    )

    setWeatherData(
        nearbyMetStations, meanCloudAreaFractionStations, interval,
        ::fetchMeanCloudAreaFractionMonthly,
        { weatherDataFrost.meanCloudAreaFractionMonthly = it as MeanCloudAreaFractionMonthly? },
        "mean(cloud_area_fraction P1M)"
    )

    setWeatherData(
        nearbyMetStations, meanSurfaceSnowThicknessStations, interval,
        ::fetchMeanSnowThicknessMonthly,
        { weatherDataFrost.meanSurfaceSnowThicknessMonthly = it as MeanSurfaceSnowThicknessMonthly? },
        "mean(surface_snow_thickness P1M)"
    )

    // DEBUG prints that can be removes before release.
    println(weatherDataFrost.meanAirTemperatureMonthly)
    println(weatherDataFrost.meanCloudAreaFractionMonthly)
    println(weatherDataFrost.meanSurfaceSnowThicknessMonthly)

    return weatherDataFrost
}

/* This function takes one parameter; how many years back you want the interval
to go. If you give it "1", it gives the last year. If "10", it gives the last decade.
Returns in this format: 2020-01-01T00:00:00Z/2023-01-01T23:59:59Z
*/
fun getYearInterval(amountOfYears: Int): String {
    val calendar = Calendar.getInstance()
    val endYear = calendar.get(Calendar.YEAR)
    val endMonth = calendar.get(Calendar.MONTH) + 1
    val endDay = calendar.get(Calendar.DAY_OF_MONTH)

    calendar.add(Calendar.YEAR, -amountOfYears)
    val startYear = calendar.get(Calendar.YEAR)
    val startMonth = calendar.get(Calendar.MONTH) + 1
    val startDay = calendar.get(Calendar.DAY_OF_MONTH)

    return String.format(Locale.US, "%04d-%02d-%02dT00:00:00Z/%04d-%02d-%02dT23:59:59Z",
        startYear, startMonth, startDay, endYear, endMonth, endDay)
}