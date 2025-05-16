package in2000.prosjektoppgave.team_22.data.kartverket

import in2000.prosjektoppgave.team_22.data.client
import io.ktor.client.call.body
import io.ktor.client.request.get
import timber.log.Timber

// This function takes the latitude and longitude of the user and returns the municipality ID
suspend fun fetchMunicipalityIdFromAPI(latitude: Double, longitude: Double): String {
    val url = "https://api.kartverket.no/kommuneinfo/v1/punkt?nord=${latitude}&ost=${longitude}&koordsys=4326"
    return try {
        val municipalityResult: MunicipalityID = client
            .get(url)
            .body()
        municipalityResult.kommunenummer
    } catch(e: Exception) {
        Timber.e(e,"Error fetching municipality ID for coordinates: Lat=$latitude, Lon=$longitude")
        ""
    }
}

data class MunicipalityID(
    val kommunenummer: String
)