package in2000.prosjektoppgave.team_22.data.kartverket

// Returns the municipality ID for the given latitude and longitude.
suspend fun getMunicipalityId(latitude: Double, longitude: Double): String {
    return fetchMunicipalityIdFromAPI(latitude, longitude)
}