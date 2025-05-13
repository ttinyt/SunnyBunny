package in2000.prosjektoppgave.team_22.data.room

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import in2000.prosjektoppgave.team_22.data.hvaKosterStrommen.MonthlyAvgPerYear

//converts the saved panel to JSON format
class AppTypeConverters {

    @TypeConverter
    fun fromSavedPanelList(value: MutableList<SavedPanel>?): String? {
        return Gson().toJson(value)
    }

    // Reads list to data class objects from JSON
    @TypeConverter
    fun toSavedPanelList(value: String?): MutableList<SavedPanel>? {
        val listType = object : TypeToken<MutableList<SavedPanel>>() {}.type
        return Gson().fromJson(value, listType)
    }

    @TypeConverter
    fun fromMonthlyAvgPerYear(value: MonthlyAvgPerYear?): String? {
        return Gson().toJson(value)
    }

    // Reads list to data class objects from JSON
    @TypeConverter
    fun toMonthlyAvgPerYear(value: String?): MonthlyAvgPerYear? {
        val listType = object : TypeToken<MonthlyAvgPerYear>() {}.type
        return Gson().fromJson(value, listType)
    }


}
