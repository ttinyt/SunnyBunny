package in2000.prosjektoppgave.team_22.data.elhub

import android.util.Log

class HouseholdEnergyRepository {

    private val _householdEnergyDataSource = HouseholdEnergyDataSource()

    //Gets solar energydata hour by hour, about a price area within a date.
    //Returns APIresponse object
    suspend fun getEnergyPerPricearea(priceArea: String, startDate: String, endDate: String) : ApiResponse?{

        return try {
            _householdEnergyDataSource.fetchEnergyPerPricearea(priceArea, startDate, endDate)
        }
        catch (e: Exception){
            Log.e("API_ERROR", "Error fetching data: ${e.message}")
            null
        }
    }
}