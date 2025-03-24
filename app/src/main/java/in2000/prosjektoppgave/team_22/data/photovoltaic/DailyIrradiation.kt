package in2000.prosjektoppgave.team_22.data.photovoltaic

import com.google.gson.annotations.SerializedName

data class DailyIrradiation(
    val month: Int, //1-12 for January to December, 0 for the whole year
    val time: String,

    @SerializedName("G(i)")
    val globalIrradiance: Double,

    @SerializedName("Gb(i)")
    val directIrradiance: Double,

    @SerializedName("Gd(i)")
    val diffuseIrradiance: Double,

    @SerializedName("T2m")
    val temperature: Double
)


data class DailyIrradiationResponse(
    val outputs: DailyProfile
)

data class DailyProfile(
    @SerializedName("daily_profile")
    val dailyProfile: List<DailyIrradiation>
)




