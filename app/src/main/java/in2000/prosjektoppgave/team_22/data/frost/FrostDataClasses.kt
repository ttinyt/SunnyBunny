package in2000.prosjektoppgave.team_22.data.frost

// Data classes for the API response
data class WeatherDataFrost(
    var meanAirTemperatureMonthly: MeanAirTemperatureMonthly? = null,
    var meanCloudAreaFractionMonthly: MeanCloudAreaFractionMonthly? = null,
    var meanSurfaceSnowThicknessMonthly: MeanSurfaceSnowThicknessMonthly? = null,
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