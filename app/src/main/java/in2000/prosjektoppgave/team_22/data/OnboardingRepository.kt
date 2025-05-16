package in2000.prosjektoppgave.team_22.data

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OnboardingRepository @Inject constructor(
    @ApplicationContext private val context: Context) {

    // Function to set onboarding as completed
    suspend fun setOnboardingCompleted(completed: Boolean){
        UserPreferences.setOnboardingCompleted(context, completed)
    }
}