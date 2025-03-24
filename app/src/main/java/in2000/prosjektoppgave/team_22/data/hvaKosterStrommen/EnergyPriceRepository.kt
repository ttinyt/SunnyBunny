package in2000.prosjektoppgave.team_22.data.hvaKosterStrommen

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat

class EnergyPriceRepository(private val dataSource: EnergyPriceDataSource = EnergyPriceDataSource()) {

    val decimalFormat = DecimalFormat("#.00")
    private val mva: Double = 1.25

    // Threshold is 0.75, 0.9375 with MVA
    private val supportThreshold: Double = 0.75
    private val supportThresholdMVA: Double = 0.9375
    private val supportPercentage: Double = 0.90

    suspend fun energyPrices24Hours(
        priceZone: String,
        day: String,
        month: String,
        year: String):
            DailyEnergyPrices {
        return dataSource.getPriceResponse(priceZone = priceZone, day=day, month=month, year=year)
    }


    suspend fun getEnergyPrices(
        priceZone: String,
        day: String,
        month: String,
        year: String):
            List<EnergyPriceHour> {

        val dayEnergyPrices: DailyEnergyPrices =
            energyPrices24Hours(priceZone=priceZone, day=day, month=month, year=year)

        addMva(dayEnergyPrices.priceZone, dayEnergyPrices.entries)

        //subtractSupport(dayEnergyPrices.priceZone, dayEnergyPrices.entries)

       dayEnergyPrices.entries.forEach {
           it.nokPerKWh = BigDecimal(it.nokPerKWh).setScale(2, RoundingMode.HALF_EVEN).toDouble() }

        return dayEnergyPrices.entries
    }


    fun addMva(priceZone: String, prices: List<EnergyPriceHour>): List<EnergyPriceHour> {
        if (priceZone != "NO4") {
            prices.map {
                it.nokPerKWh *= mva
            }
        }
        return prices
    }

    //Support only subtracted if plot is a residence
    fun subtractSupport(
        priceZone: String,
        prices: List<EnergyPriceHour>) : 
            List<EnergyPriceHour> {

        
        val threshold: Double = if (priceZone == "NO4") supportThreshold else supportThresholdMVA

        prices.map {
            if (it.nokPerKWh > threshold) {
                val powerSupport: Double = (it.nokPerKWh - threshold)*supportPercentage
                it.nokPerKWh -= powerSupport
            }
        }
        return prices
    }

    suspend fun energyPricesDayAvg(priceZone: String, day: String, month: String, year: String): Double {
        val dayEnergyPrices: DailyEnergyPrices = energyPrices24Hours(priceZone=priceZone, day=day, month=month, year=year)
        var avg: Double = 0.0
        dayEnergyPrices.entries.forEach {
            avg += it.nokPerKWh
        }
        return avg/dayEnergyPrices.entries.size
    }
}
