package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import com.google.gson.annotations.SerializedName

data class MonthlyAvgPerYear (
    val jan: Double = 0.0,
    val feb: Double = 0.0,
    val mar: Double = 0.0,
    val apr: Double = 0.0,
    val may: Double = 0.0,
    val jun: Double = 0.0,
    val jul: Double = 0.0,
    val aug: Double = 0.0,
    val sep: Double = 0.0,
    val oct: Double = 0.0,
    val nov: Double = 0.0,
    val dec: Double = 0.0
) {
    fun toList(): List<Double> {
        return listOf(jan, feb, mar, apr, may, jun, jul, aug, sep, oct, nov, dec)
    }
}