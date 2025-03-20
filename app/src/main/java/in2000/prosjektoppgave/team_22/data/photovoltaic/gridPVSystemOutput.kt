package in2000.prosjektoppgave.team_22.data.photovoltaic

import com.google.gson.annotations.SerializedName

data class monthlyEnergyOutput(
    val month: Int, //1-12 for January to December, 0 for the whole year

    @SerializedName("E_d")
    val dailyEnergy: Double,

    @SerializedName("E_m")
    val monthlyEnergyOutput: Double,

    @SerializedName("H(i)_d")
    val dailySumIrradiation: Double,

    @SerializedName("H(i)_d")
    val monthlySumIrradiation: Double,

    @SerializedName("SD_m")
    val standardDeviationOfMonthlyEnergy: Double
)

data class totalEnergyOutput(
    @SerializedName("E_d")
    val dailyEnergy: Double,

    @SerializedName("E_m")
    val monthlyEnergyOutput: Double,

    @SerializedName("E_y")
    val yearlyEnergyOutput: Double,

    @SerializedName("H(i)_d")
    val dailySumIrradiation: Double,

    @SerializedName("H(i)_d")
    val monthlySumIrradiation: Double,

    @SerializedName("SD_m")
    val standardDeviationOfMonthlyEnergy: Double
)
