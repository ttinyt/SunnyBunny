package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import com.google.gson.annotations.SerializedName
import java.time.LocalDateTime

data class EnergyPriceHour(
    @SerializedName("NOK_per_kWh") var nokPerKWh: Double = 0.0,
    @SerializedName("EXR") val exr: Double = 0.0, //necessary?
    @SerializedName("time_start") val timeStart: String = "",
    @SerializedName("time_end") val timeEnd: String = ""
)
