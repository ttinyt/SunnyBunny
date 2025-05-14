package in2000.prosjektoppgave.team_22.data.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear

@Entity(tableName = "savedfavorites")
@TypeConverters(AppTypeConverters::class)
data class SavedFavorite(
    @PrimaryKey (autoGenerate = true) val uid: Int? = null ,
    @ColumnInfo(name = "saved_name") var savedName: String,
    @ColumnInfo(name = "is_residency") val isResidency: Boolean = true,
    val longitude : Double = 0.0,
    val latitude : Double = 0.0,
    val address: String = "", //or save postnr, city, street etc. separately
    val elevation: Double = 0.0,
    val powerZone: String = "",
    val panels: MutableList<SavedPanel> = mutableListOf(),
    var powerGenerated: Double = 0.0,
    var moneySaved : Double = 0.0,
    var monthlyAvgPrices: MonthlyAvgPerYear = MonthlyAvgPerYear(),
    var yearlyAvgPowerPrice: Double = 0.0
)


