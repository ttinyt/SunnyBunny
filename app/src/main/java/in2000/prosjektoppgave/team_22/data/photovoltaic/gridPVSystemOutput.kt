package in2000.prosjektoppgave.team_22.data.photovoltaic

import com.google.gson.annotations.SerializedName


data class PVcalcResponse(
    val outputs: Outputs
)
data class Outputs(
    @SerializedName("monthly")
    val monthly: Monthly,

    @SerializedName("totals")
    val totals: Totals
)

data class Monthly(
    @SerializedName("fixed")
    val fixed: List<MonthlyEnergyOutput>
)
data class Totals(
    @SerializedName("fixed")
    val fixed: TotalEnergyOutput
)


data class MonthlyEnergyOutput(
    val month: Int, //1-12 for January to December, 0 for the whole year

    @SerializedName("E_d")
    val dailyEnergy: Double, //kWh

    @SerializedName("E_m")
    val monthlyEnergyOutputForMonth: Double,

    @SerializedName("H(i)_d")
    val dailySumIrradiationForMonth: Double,

    @SerializedName("H(i)_m")
    val monthlySumIrradiationForMonth: Double, //kWh/m^2

    @SerializedName("SD_m")
    val standardDeviationOfMonthlyEnergyForMonth: Double //kWh
)

data class TotalEnergyOutput(
    @SerializedName("E_d")
    val dailyEnergy: Double, //kWh/d

    @SerializedName("E_m")
    val monthlyEnergyOutput: Double, //kWh/mo

    @SerializedName("E_y")
    val yearlyEnergyOutput: Double, //kWh/yr

    @SerializedName("H(i)_d")
    val dailySumIrradiation: Double, //kWh/m^2

    @SerializedName("H(i)_m")
    val monthlySumIrradiation: Double,

    @SerializedName("H(i)_y")
    val yearlySumIrradiation: Double,

    @SerializedName("SD_m")
    val standardDeviationOfMonthlyEnergy: Double, //kWh

    @SerializedName("SD_y")
    val standardDeviationOfYearlyEnergy: Double,

    @SerializedName("l_aoi")
    val angleOfIncidenceLoss: Double, //%

    @SerializedName("l_spec")
    val spectralLoss: String,

    @SerializedName("l_tg")
    val temperatureAndIrradianceLoss: Double,

    @SerializedName("l_total")
    val totalSystemLoss: Double

)

