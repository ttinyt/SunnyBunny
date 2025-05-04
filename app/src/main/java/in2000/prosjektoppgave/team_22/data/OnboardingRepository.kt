package in2000.prosjektoppgave.team_22.data

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OnboardingRepository @Inject constructor(
    @ApplicationContext private val context: Context) {

    // Value to check if the onboarding screen is already viewed
    val isOnboardingCompleted: Flow<Boolean> = UserPreferences.readOnboardingCompleted(context)

    // Function to set onboarding as completed
    suspend fun setOnboardingCompleted(completed: Boolean){
        UserPreferences.setOnboardingCompleted(context, completed)
    }
}