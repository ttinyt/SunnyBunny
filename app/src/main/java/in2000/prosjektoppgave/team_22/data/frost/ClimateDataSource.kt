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

// List of important element-ID's that are to be used for API fetching.
val elementIDList = listOf(
    "mean(air_temperature%P1M)",
    "mean(cloud_area_fraction%P1M)",
    "mean(surface_snow_thickness%P1M)"
)

// Credentials needed for API calls.
const val encodedCredentials = "ZDRhMjAwNmMtYWQ3Ni00MWFlLTlmNzAtMmZiOWJiNjExOGJiOmNhOTAxYThhLTA4ZmItNDZmOC1hZWQ5LWJjYjU1MTU1MDI3MA=="

// List of all stations in Norway that report for a given elementID.
var meanAirTemperatureStations = listOf<String>()
var meanCloudAreaFractionStations = listOf<String>()
var meanSurfaceSnowThicknessStations = listOf<String>()

/* Initializer. This fetches all stations in Norway that have data for our specific
element ids the last 10 years. This only has to run once in the whole project, then never again.
Placed into an init block so the function is only called once.
*/
object ApiInitializer {
    init {
        runBlocking {
            runOnceFunction()
        }
    }

    private suspend fun runOnceFunction() {
//        Log.d("ApiInitializer", "Running once function")
        println("Finner alle stasjoner! Kjører én gang.") // REMOVE LATER
        meanAirTemperatureStations = fetchAllStationIds("mean(air_temperature%20P1M)")
        meanCloudAreaFractionStations = fetchAllStationIds("mean(cloud_area_fraction%20P1M)")
        meanSurfaceSnowThicknessStations = fetchAllStationIds("mean(surface_snow_thickness%20P1M)")
    }
}

// Returns all stations that report for a given elementID as a list of Strings.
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
        it.asJsonObject["sourceId"].asString.removeSuffix(":0")
    }.toSet()  // Removes duplicates

    return uniqueIds.toList()
}


// Fetches all MET-stations within 50km.
suspend fun fetchMetStations(latitude: Double, longitude: Double): List<String> {
    val maxDistance = 50 // Max distance allowed for stations.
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

    // Starts by filtering all stations that are within 50km.
    val uniqueIds = dataArray.filter {it.asJsonObject["distance"].asDouble < maxDistance}
        .map{ it.asJsonObject["id"].asString }
        .toSet() // Removes duplicates.

    return uniqueIds.toList()
}

// Functions that finds intersection between two StationID-lists.
fun findIntersection(list1: List<String>, list2: List<String>): List<String> {
    return list1.intersect(list2).toList()
}

// Functions that creates MeanAirTemperatureMonthly object
suspend fun fetchMeanAirTemperatureMonthly(
    relevantStationIds: List<String>, intervalLength: Int
): MeanAirTemperatureMonthly {
    val interval = getYearInterval(intervalLength)
    val url = "https://frost.met.no/observations/v0.jsonld?" +
            "sources=${relevantStationIds.joinToString(",")}&" +
            "referencetime=${interval}" +
            "&elements=mean(air_temperature%20P1M)"

    val response: String = client.get(url) {
        headers {
            append("Authorization", "Basic $encodedCredentials")
        }
    }.body()

    val dataArray = JsonParser.parseString(response).asJsonObject.getAsJsonArray("data")

    val monthlyValues = mutableMapOf<String, MutableList<Double>>()

    for (dataElement in dataArray.map { it.asJsonObject }) {
        val month = dataElement["referenceTime"].asString.substring(5, 7)
        for (value in dataElement.getAsJsonArray("observations").map { it.asJsonObject["value"].asDouble }) {
            monthlyValues.computeIfAbsent(month) { mutableListOf() }.add(value)
        }
    }

    val formatter = DecimalFormat("#.##")

    return monthlyValues.mapValues { it.value.average() }.let { averages ->
        MeanAirTemperatureMonthly(
            january = averages["01"]?.let { formatter.format(it).toDouble() },
            february = averages["02"]?.let { formatter.format(it).toDouble() },
            march = averages["03"]?.let { formatter.format(it).toDouble() },
            april = averages["04"]?.let { formatter.format(it).toDouble() },
            may = averages["05"]?.let { formatter.format(it).toDouble() },
            june = averages["06"]?.let { formatter.format(it).toDouble() },
            july = averages["07"]?.let { formatter.format(it).toDouble() },
            august = averages["08"]?.let { formatter.format(it).toDouble() },
            september = averages["09"]?.let { formatter.format(it).toDouble() },
            october = averages["10"]?.let { formatter.format(it).toDouble() },
            november = averages["11"]?.let { formatter.format(it).toDouble() },
            december = averages["12"]?.let { formatter.format(it).toDouble() },
            average = averages.values.average().let { formatter.format(it).toDouble() }
        )
    }
}

/* Main-function for fetching data from Frost API.
*/
suspend fun fetchClimateDataFromFrostAPI(
    latitude: Double,
    longitude: Double
): String {
    // Declaring WeatherDataFrost object.
    var weatherDataFrost = WeatherDataFrost()

    // Declarations for StationId variables.
    var nearbyMetStations = listOf<String>()
    var relevantStationIds = listOf<String>()

    // Gets the time interval for the last year.
    val interval = getYearInterval(1)

    // (1) Finds all MET-stations within 50km of coordinates.
    try {
        nearbyMetStations = fetchMetStations(latitude, longitude)
    } catch (e: Exception) {
        println("Error with Frost (1): ${e.message}")
    }

    // (2)Finds the intersection between the stations reporting observations and all MET-stations
    for (element in elementIDList) {
        val allStations = when (element) {
            "mean(air_temperature%P1M)" -> meanAirTemperatureStations
            "mean(cloud_area_fraction%P1M)" -> meanCloudAreaFractionStations
            else -> meanSurfaceSnowThicknessStations
        }
        relevantStationIds = findIntersection(nearbyMetStations, allStations)

        // Kan fjerne dette senere.
        println("Element er: $element")
        println("Alle stasjoner er: $allStations")
        println("Nære MET-stasjoner er: $nearbyMetStations") // MÅ FJERNE SENERE
        println("Intersect-stasjoner er: $relevantStationIds")
        println("")

        // Calls the correct function for each elementID.
        when (element) {
            "mean(air_temperature%P1M)" -> {
                weatherDataFrost.meanAirTemperatureMonthly = fetchMeanAirTemperatureMonthly(relevantStationIds, 1)
            }
            else -> println("Noe annet!")
        }

        println(weatherDataFrost)
    }
    // (3) Retrieves data from the relevant stations and creates

    // (3) Retrieves data from the five stations gotten from (2).
    return "test"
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

// Data classes for the API response
data class WeatherDataFrost(
    var meanAirTemperatureMonthly: MeanAirTemperatureMonthly? = null,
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