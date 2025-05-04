package in2000.prosjektoppgave.team_22.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import in2000.prosjektoppgave.team_22.data.OnboardingRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val onboardingRepository: OnboardingRepository
) : ViewModel() {

    //
    //val isOnboardingCompleted: StateFlow<Boolean> = onboardingRepository.isOnboardingCompleted
    //    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun setOnboardingCompleted(){
        viewModelScope.launch {
            onboardingRepository.setOnboardingCompleted(true)
        }
    }
}