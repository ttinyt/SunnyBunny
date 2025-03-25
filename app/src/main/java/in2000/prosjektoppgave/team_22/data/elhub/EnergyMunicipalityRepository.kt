package in2000.prosjektoppgave.team_22.data.elhub

import android.util.Log

class EnergyMunicipalityRepository {

    private val _energyMunicipalityDataSource = EnergyMunicipalityDataSource()

    //Gets solar energydata hour by hour, about a price area within a date.
    //Returns APIresponse object
    suspend fun getEnergyPerMunicipality(latitude: Double, longitude: Double, startDate: String, endDate: String) : String?{

        return try {
            _energyMunicipalityDataSource.fetchEnergyMunicipality(latitude, longitude, startDate, endDate)
        }
        catch (e: Exception){
            Log.e("API_ERROR", "Error fetching data: ${e.message}")
            null
        }
    }
}