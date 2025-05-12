package in2000.prosjektoppgave.team_22.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

object PreferenceKeys{
    val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_completed")
}

object UserPreferences {

//    fun readOnboardingCompleted(context: Context): Flow<Boolean> {
//        return context.dataStore.data.map { prefs ->
//            prefs[PreferenceKeys.ONBOARDING_COMPLETE] ?: false
//        }
//    }

    suspend fun setOnboardingCompleted(context: Context, completed: Boolean){
        context.dataStore.edit { prefs ->
            prefs[PreferenceKeys.ONBOARDING_COMPLETE] = completed
        }
    }
}

