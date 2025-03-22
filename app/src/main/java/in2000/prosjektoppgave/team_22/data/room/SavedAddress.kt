package in2000.prosjektoppgave.team_22.data.room

import androidx.room.Entity
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Entity
@TypeConverters(ConvertSavedPanel::class)
data class SavedAddress(
    val savedName: String,
    val address: String, //or save postnr, city, street etc. separately?
    val isResidency: Boolean = true,
    val panels: List<SavedPanel>
)

data class SavedPanel(
    val id: String,
    val area: Double,
    val angle: Int,
    val direction: Int // degrees?

)

class ConvertSavedPanel {

    @TypeConverter
    fun fromSavedList(value: List<SavedPanel>?): String? {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toSavedPanelList(value: String?): List<SavedPanel>? {
        val listType = object : TypeToken<List<SavedPanel>>() {}.type
        return Gson().fromJson(value, listType)
    }
}
