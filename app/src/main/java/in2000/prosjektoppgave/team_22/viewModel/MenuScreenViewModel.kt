package in2000.prosjektoppgave.team_22.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import in2000.prosjektoppgave.team_22.data.MenuScreenRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MenuScreenViewModel @Inject constructor(
    private val settingsScreenRepository: MenuScreenRepository,
): ViewModel() {

    val isDarkTheme: StateFlow<Boolean> = settingsScreenRepository.isDarkTheme
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun toggleDarkMode(){
        viewModelScope.launch {
            settingsScreenRepository.setDarkTheme(!isDarkTheme.value)
        }
    }
}