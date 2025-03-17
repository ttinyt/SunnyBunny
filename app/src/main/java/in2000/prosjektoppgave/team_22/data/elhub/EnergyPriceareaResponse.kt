package in2000.prosjektoppgave.team_22.data.elhub

import kotlinx.serialization.Serializable

//The response consist of a lot, but we only need to extract the
//list called productionPerGroupMbaHour which gives us all we need.
@Serializable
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
@Serializable
data class Attributes(
    val productionPerGroupMbaHour: List<EnergyPriceareaResponse>
)

@Serializable
data class DataItem(
    val attributes: Attributes  // Maps to "attributes" in each object inside the "data" array
)

@Serializable
data class ApiResponse(
    val data: List<DataItem>  // Maps to "data" in the JSON
)



