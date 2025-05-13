package in2000.prosjektoppgave.team_22.data.photovoltaic

import com.google.gson.annotations.SerializedName

data class MonthlyIrradiation(
    val year: Int,
    val month: Int,

    @SerializedName("H(i)_m")
    val planeIrradiationOnAngle: Double, //Irradiation on plane at angle
)

data class MonthlyIrradiationResponse (
    val outputs: MonthlyOutput
)

data class MonthlyOutput(
    @SerializedName("monthly")
    val monthly: List<MonthlyIrradiation>
)