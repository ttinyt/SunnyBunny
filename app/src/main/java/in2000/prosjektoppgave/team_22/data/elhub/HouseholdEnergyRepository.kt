package in2000.prosjektoppgave.team_22.data.elhub

import timber.log.Timber

class HouseholdEnergyRepository {

    private val _householdEnergyDataSource = HouseholdEnergyDataSource()

    //Gets solar energydata hour by hour, about a price area within a date.
    //Returns APIresponse object
    suspend fun getEnergyPerPricearea(priceArea: String, startDate: String, endDate: String) : ApiResponse?{

        return try {
            _householdEnergyDataSource.fetchEnergyPerPricearea(priceArea, startDate, endDate)
        }
        catch (e: Exception){
            Timber.tag("API_ERROR").e("Error fetching data: ${e.message}")
            null
        }
    }
}