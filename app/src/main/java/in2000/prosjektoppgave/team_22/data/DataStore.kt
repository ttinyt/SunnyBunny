package in2000.prosjektoppgave.team_22.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

object PreferenceKeys{
    val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_completed")
}

object UserPreferences {

    suspend fun setOnboardingCompleted(context: Context, completed: Boolean){
        context.dataStore.edit { prefs ->
            prefs[PreferenceKeys.ONBOARDING_COMPLETE] = completed
        }
    }
}

