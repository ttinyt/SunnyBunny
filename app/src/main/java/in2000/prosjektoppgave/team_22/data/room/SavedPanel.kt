package in2000.prosjektoppgave.team_22.data.room

data class SavedPanel(
    val id: String = "",
    var name: String = "",
    val area: Double = 0.0,
    val angle: Double = 0.0,
    val direction: Double = 0.0,
    var yearlyPower: Double = 0.0,
    var monthlyProduction: Map<Int, Double> = emptyMap()
)