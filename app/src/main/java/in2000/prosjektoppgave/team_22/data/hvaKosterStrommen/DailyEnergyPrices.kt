package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

data class DailyEnergyPrices(
    val priceZone: String = "",
    val entries: List<EnergyPriceHour> = emptyList()
)