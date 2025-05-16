package in2000.prosjektoppgave.team_22.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import in2000.prosjektoppgave.team_22.data.MasterRepository
import in2000.prosjektoppgave.team_22.data.OnboardingRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val masterRepository: MasterRepository
) : ViewModel() {

    fun setOnboardingCompleted(){
        viewModelScope.launch {
            masterRepository.setOnboardingCompleted(true)
        }
    }
}