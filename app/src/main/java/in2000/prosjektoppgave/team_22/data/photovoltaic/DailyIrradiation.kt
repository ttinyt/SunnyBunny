package in2000.prosjektoppgave.team_22.data.photovoltaic

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class DailyIrradiation(
    val month: Int, //1-12 for January to December, 0 for the whole year
    val time: String,

    @SerialName("G(i)")
    val globalIrradiance: Double,

    @SerialName("Gb(i)")
    val directIrradiance: Double,

    @SerialName("Gd(i)")
    val diffuseIrradiance: Double,

    @SerialName("T2m")
    val temperature: Double
)


@Serializable
data class DailyIrradiationResponse(
    val outputs: DailyProfile
)

@Serializable
data class DailyProfile(
    @SerialName("daily_profile")
    val dailyProfile: List<DailyIrradiation>
)




