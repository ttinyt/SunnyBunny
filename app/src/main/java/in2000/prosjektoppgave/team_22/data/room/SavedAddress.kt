package in2000.prosjektoppgave.team_22.data.room

import androidx.room.Entity
import androidx.room.TypeConverters


@Entity
@TypeConverters(ConvertSavedPanel::class)
data class SavedAddress(
    val savedName: String,
    val address: String, //or save postnr, city, street etc. separately?
    val isResidency: Boolean = true,
    val panels: List<SavedPanel>
)



