package in2000.prosjektoppgave.team_22.data.elhub

//The response consist of a lot, but we only need to extract the
//list called productionPerGroupMbaHour which gives us all we need.
data class EnergyPriceareaResponse(
    val endTime: String,
    val lastUpdatedTime: String,
    val priceArea: String,
    val productionGroup: String,
    val quantityKwh: Double,
    val startTime: String
)

//Serializable - can extract what you want.
//We only want the list from attributes

data class Attributes(
    val productionPerGroupMbaHour: List<EnergyPriceareaResponse>
)

data class DataItem(
    val attributes: Attributes  // Maps to "attributes" in each object inside the "data" array
)

data class ApiResponse(
    val data: List<DataItem>  // Maps to "data" in the JSON
)



