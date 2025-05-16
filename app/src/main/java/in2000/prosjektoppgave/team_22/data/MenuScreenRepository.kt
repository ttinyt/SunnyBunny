package in2000.prosjektoppgave.team_22.data

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.*
import javax.inject.Singleton

@Singleton
class MenuScreenRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val darkThemeKey = booleanPreferencesKey("dark_theme")

    val isDarkTheme: Flow<Boolean> = context.dataStore.data
        .map { prefs -> prefs[darkThemeKey] ?: false}


    suspend fun setDarkTheme(enabled: Boolean){
        context.dataStore.edit { prefs ->
            prefs[darkThemeKey] = enabled
        }
    }
}