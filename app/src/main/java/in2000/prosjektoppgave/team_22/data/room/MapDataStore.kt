package in2000.prosjektoppgave.team_22.data.room

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MapDataStore(context: Context) {
    companion object {
        private val Context.dataStore by preferencesDataStore("mapdatastore")
        val LAST_MAP_POSITION = stringPreferencesKey("last_map_position")
    }

    private val dataStore = context.applicationContext.dataStore

    val getLastMapPosition: Flow<String> = dataStore.data.map { preferences ->
        preferences[LAST_MAP_POSITION] ?: "N/A"
    }

    suspend fun setLastMapPosition(mapPosition: String) {
        dataStore.edit { preferences ->
            preferences[LAST_MAP_POSITION] = mapPosition
        }
    }
}