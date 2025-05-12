package in2000.prosjektoppgave.team_22.data.photovoltaic

import com.google.gson.annotations.SerializedName

data class MonthlyIrradiation(
    val year: Int,
    val month: Int,

    @SerializedName("H(i_opt)_m")
    val optimallyInclinedIrradiation: Double, //kWh/m2/mo

    @SerializedName("H(i)_m")
    val planeIrradiationOnAngle: Double, //Irradiation on plane at angle

    @SerializedName("Kd") //radiation arriving at the ground not directly from the sun but
    val diffuseRatioToGlobalIrradiation: Double //as a result of scattering from the air clouds and haze
    //This is known as diffuse radiation. This number gives the fraction of the total radiation arriving at the ground which is due to diffuse radiation.
)

data class MonthlyIrradiationResponse (
    val outputs: MonthlyOutput
)

data class MonthlyOutput(
    @SerializedName("monthly")
    val monthly: List<MonthlyIrradiation>
)