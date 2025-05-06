package in2000.prosjektoppgave.team_22.data

import android.graphics.PointF
import android.util.Log

// Class for finding powerzone of a given lat/long coordinate.
class PowerZoneLocator {
    // Defines all possible powerzones. (N01, N02, N03, N04)
    // If a point is not in an of these, it is in zone 05 (Or not in Norway).
    private val zones = listOf(
        PowerZone("N01", convertCoordinatesToPoints(ZoneN01Polygon)),
        PowerZone("N02", convertCoordinatesToPoints(ZoneN02Polygon)),
        PowerZone("N03", convertCoordinatesToPoints(ZoneN03Polygon)),
        PowerZone("N04", convertCoordinatesToPoints(ZoneN04Polygon))
    )

    // Finds PowerZone of a given location.
    fun findZone(latitude: Double, longitude: Double): String {
        val point = PointF(longitude.toFloat(), latitude.toFloat())

        // Iterates through all zones and checks if the point is in any of them
        for (zone in zones) {
            if (isPointInPolygon(point, zone.points)) {
                Log.d("PowerZoneLocator", "PowerZoneLocator.kt: Point is in zone ${zone.id}")
                return zone.id
            }
        }

        // If point is not in any zone, return default zone N05
        Log.d("PowerZoneLocator", "PowerZoneLocator.kt: Point is in zone N05")
        return "N05"
    }

    /* Checks if a point is within a polygon using Ray-casting algorithm. Note that
    we did not come up with this algorithm ourselves. This was found online. */
    private fun isPointInPolygon(point: PointF, polygon: List<PointF>): Boolean {
        var inside = false
        var j = polygon.size - 1

        for (i in polygon.indices) {
            val pi = polygon[i]
            val pj = polygon[j]

            // Checks if polygon crosses the edge of the polygon.
            if (((pi.y > point.y) != (pj.y > point.y)) &&
                (point.x < (pj.x - pi.x) * (point.y - pi.y) / (pj.y - pi.y) + pi.x)
            ) {
                inside = !inside
            }

            j = i
        }

        return inside
    }

    // Function that converts coordinates to points.
    private fun convertCoordinatesToPoints(coordinates: Array<Array<Double>>): List<PointF> {
        return coordinates.map { coordinate ->
            PointF(
                coordinate[0].toFloat(),
                coordinate[1].toFloat()
            )
        }
    }
}

// Dataclass for holding PowerZone objects
data class PowerZone(val id: String, val points: List<PointF>)

val ZoneN01Polygon = arrayOf(
    arrayOf(10.621273211783318, 58.97804339173928),
    arrayOf(14.823459438735199, 58.036558727768124),
    arrayOf(12.239843315731974, 62.63589814904063),
    arrayOf(11.148901523350474, 62.656954914290594),
    arrayOf(10.434881798844202, 62.41014619923439),
    arrayOf(9.815872426436329, 61.88606436089921),
    arrayOf(8.316222106781822, 61.463987533754306),
    arrayOf(8.018747590555193, 61.22322222692591),
    arrayOf(9.750944967278542, 60.46848908069609),
    arrayOf(9.717205422612864, 60.387436695172426),
    arrayOf(9.643367461319144, 60.29483007519576),
    arrayOf(9.186575379302099, 60.31911273654899),
    arrayOf(9.19666278118055, 60.167836902305964),
    arrayOf(8.957832423836663, 60.096789320445254),
    arrayOf(9.476573119606172, 59.485597695558994),
    arrayOf(9.65531255144748, 59.407773747992934),
    arrayOf(9.774217880155561, 59.41336458964531),
    arrayOf(10.0002537098066, 59.66440840973465),
    arrayOf(10.035769063616272, 59.640129423125416),
    arrayOf(10.117119272897241, 59.67028202846322),
    arrayOf(10.279525162466314, 59.67135296379951),
    arrayOf(10.273084784797106, 59.7291760888246),
    arrayOf(10.3600753745975, 59.70397014802873),
    arrayOf(10.426781068343871, 59.61511821631453),
    arrayOf(10.399766342891553, 59.52508505460514),
    arrayOf(10.536466602231087, 59.46792126429327),
    arrayOf(10.621273211783318, 58.97804339173928)
)

val ZoneN02Polygon = arrayOf(
    arrayOf(5.656537761571116, 60.342723306248615),
    arrayOf(5.514513646254528, 60.10510007561754),
    arrayOf(5.338604325443697, 60.109970552463096),
    arrayOf(5.214004086462637, 60.178081766522325),
    arrayOf(4.486771840682707, 60.0375514912171),
    arrayOf(5.058001325516528, 57.70380893220448),
    arrayOf(10.55520969316143, 58.17969434993404),
    arrayOf(10.621153080656256, 58.977930442689285),
    arrayOf(10.536270641829589, 59.467927324049185),
    arrayOf(10.399612511761944, 59.52506681261761),
    arrayOf(10.426649457104503, 59.615114967363354),
    arrayOf(10.359818255100151, 59.703906618798186),
    arrayOf(10.27325655564644, 59.72906803181888),
    arrayOf(10.279703896692098, 59.67122485038129),
    arrayOf(10.117209928505588, 59.670190092401185),
    arrayOf(10.035597733365591, 59.63994838053557),
    arrayOf(10.00026271790631, 59.664230264639286),
    arrayOf(9.774340954119907, 59.413227460018476),
    arrayOf(9.655305455123425, 59.40767986777391),
    arrayOf(9.476269425011736, 59.4853795366125),
    arrayOf(8.955514594050442, 60.09888042745084),
    arrayOf(8.724411514539042, 60.18308795194281),
    arrayOf(8.134354124413449, 60.18298790144087),
    arrayOf(7.493979108136244, 60.10209528035699),
    arrayOf(7.32793931307404, 59.984928318749894),
    arrayOf(6.910186206694334, 60.131155663258056),
    arrayOf(6.715989683096069, 60.21048400933782),
    arrayOf(6.521209232902123, 60.11618631742971),
    arrayOf(5.9294020287626665, 60.19511570411797),
    arrayOf(5.9059563392633265, 60.34671707874716),
    arrayOf(5.656537761571116, 60.342723306248615)
)

val ZoneN03Polygon = arrayOf(
    arrayOf(8.01854379406467, 61.22325987972965),
    arrayOf(8.315870905185449, 61.46430324982302),
    arrayOf(9.814859964981252, 61.885995917233004),
    arrayOf(10.43452340233597, 62.41039552524981),
    arrayOf(11.148472805540365, 62.65742980295303),
    arrayOf(12.239407149186576, 62.636291157154346),
    arrayOf(13.924524484114272, 62.61238336292138),
    arrayOf(13.20528154241029, 64.33657896452289),
    arrayOf(12.61270370767565, 64.63539338435746),
    arrayOf(12.577617653385289, 64.98694388377612),
    arrayOf(12.280895471918285, 64.96152430429112),
    arrayOf(11.894453804623595, 65.06813316030696),
    arrayOf(11.940054313377914, 65.14599261358975),
    arrayOf(11.184395864944833, 65.34561483053457),
    arrayOf(4.096097101506047, 62.2311159024824),
    arrayOf(4.666430053072503, 60.93727250987578),
    arrayOf(5.094147284067674, 61.099075639899354),
    arrayOf(5.411046963345882, 61.052412342143754),
    arrayOf(5.967317545142549, 61.14860237091085),
    arrayOf(6.176069337416152, 61.34161559387198),
    arrayOf(6.81065872094473, 61.8055486613155),
    arrayOf(8.01854379406467, 61.22325987972965)
)

val ZoneN04Polygon = arrayOf(
    arrayOf(13.31257763876809, 64.08600873340478),
    arrayOf(14.83426760188027, 63.49669957146429),
    arrayOf(33.05601936645104, 70.26238635060983),
    arrayOf(23.279500658624414, 72.19519340087362),
    arrayOf(8.934877732600285, 67.35341239495199),
    arrayOf(11.18522110558942, 65.34605012440994),
    arrayOf(11.940134401745723, 65.14601342365563),
    arrayOf(11.894584430383901, 65.06815211091649),
    arrayOf(12.28089796693257, 64.96153292430716),
    arrayOf(12.577618058794684, 64.98694409704115),
    arrayOf(12.61270395338994, 64.63539354436196),
    arrayOf(13.20528178509872, 64.33657915383145),
    arrayOf(13.31257763876809, 64.08600873340478)
)

/* Notes to my team on we should use this. This works well :)
1. val locator = PowerZoneLocator()
2. val zone = locator.findZone(59.9, 10.7) // Oslo
3. println("Punktet er i strømsone: $zone")
 */