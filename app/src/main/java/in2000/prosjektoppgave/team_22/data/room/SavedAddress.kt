package in2000.prosjektoppgave.team_22.data.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters


@Entity(tableName = "savedaddresses")
@TypeConverters(ConvertSavedPanel::class)
data class SavedAddress(
    @PrimaryKey val uid: Int,
    @ColumnInfo(name = "saved_name") val savedName: String,
    @ColumnInfo(name = "is_residency") val isResidency: Boolean = true,
    val address: String, //or save postnr, city, street etc. separately
    val panels: List<SavedPanel> = emptyList()
)


