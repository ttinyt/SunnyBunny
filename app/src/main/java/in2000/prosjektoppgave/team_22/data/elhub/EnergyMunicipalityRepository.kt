package in2000.prosjektoppgave.team_22.data.elhub

import timber.log.Timber

// This code is working, but commented out as it is never used. Kept as stated in the report.


//class EnergyMunicipalityRepository {
//
//    private val _energyMunicipalityDataSource = EnergyMunicipalityDataSource()
//
//    //Gets solar energydata hour by hour, about a price area within a date.
//    //Returns APIresponse object
//    suspend fun getEnergyPerMunicipality(latitude: Double, longitude: Double, startDate: String, endDate: String) : String?{
//
//        return try {
//            _energyMunicipalityDataSource.fetchEnergyMunicipality(latitude, longitude, startDate, endDate)
//        }
//        catch (e: Exception){
//            Timber.tag("API_ERROR").e("Error fetching data: ${e.message}")
//            null
//        }
//    }
//}