package in2000.prosjektoppgave.team_22.data.photovoltaic

class PVcalcDataSource {

    suspend fun getOutputFromPVsystem(
        latitude: Double,
        longitude: Double,
        elevation: Double,
        peakpower: Double,
        mountingplace: String,
        loss: Double,
        angle: Double,
        aspect: Double, //azimuth
        //optimalinclination: Double,
        //optimalangles: Double,
    ):{
        val url = "https://re.jrc.ec.europa.eu/api/v5_3/PVcalc?"+
                "lat=$latitude&lon=$longitude&elevation=$elevation&peakpower=$peakpower&mountingplace=$mountingplace&loss=$loss&outputformat=json"

    }
}