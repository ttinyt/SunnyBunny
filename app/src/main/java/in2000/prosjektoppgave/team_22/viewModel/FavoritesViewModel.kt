package in2000.prosjektoppgave.team_22.viewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import in2000.prosjektoppgave.team_22.data.room.FavoriteRepository
import in2000.prosjektoppgave.team_22.data.room.SavedFavorite
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor (
    private val repository: FavoriteRepository,
) : ViewModel() {


    private val _allFavorites = MutableStateFlow<List<SavedFavorite>>(emptyList())
    val allFavorites = _allFavorites.asStateFlow()

    private val _chosenFavorite = MutableStateFlow(SavedFavorite(savedName = ""))
    val chosenFavorite = _chosenFavorite.asStateFlow()

    private val _savedPanelList = MutableStateFlow<MutableList<SavedPanel>>(mutableListOf())
    val savedPanelList = _savedPanelList.asStateFlow()

    private val _isLoadingValues = MutableStateFlow(false)
    val isLoadingValues = _isLoadingValues.asStateFlow()

    //for EditRoofScreen
    private val _chosenRoof = MutableStateFlow(SavedPanel())
    val chosenRoof = _chosenRoof.asStateFlow()

    //to add another roof
    private val _navigatedFromFavorites = MutableStateFlow(false)
    val navFromFavorites = _navigatedFromFavorites.asStateFlow()


    init {
        viewModelScope.launch {
            getAllAddresses()
        }
    }

    fun setLoadingState(bool: Boolean) {
        _isLoadingValues.value = bool
    }

    fun setNavFlag(bool: Boolean) {
        _navigatedFromFavorites.value = bool
    }


    /*
    fun recalculateYearlyPower(favorite: SavedFavorite) {
        _waitingForRecalculation.value = true
        viewModelScope.launch {
            //favorite.powerGenerated = favorite.panels.sumOf {it.yearlyPower}
            //favorite.moneySaved = favorite.powerGenerated*favorite.yearlyAvgPowerPrice


            editFavorite(favorite)
            _waitingForRecalculation.value = false
        }
    }
    */

    fun addPanelToFavorite(panel: SavedPanel) {
        _savedPanelList.value.add(panel)

        if (_navigatedFromFavorites.value) {
            _chosenFavorite.value.panels.add(panel)
        }
    }

    fun removePanelFromFavorite(panel: SavedPanel, onResult: (SavedFavorite) -> Unit) {
        val updatedPanels = _chosenFavorite.value.panels.toMutableList().apply {
            remove(panel)
        }
        _chosenFavorite.value = _chosenFavorite.value.copy(panels = updatedPanels)
        getAllAddresses()
        onResult(_chosenFavorite.value)
    }

    //for new address
    fun resetPanelList() {
        _savedPanelList.value = mutableListOf()
    }


    fun selectRoof(panel: SavedPanel) {
        viewModelScope.launch {
            _chosenRoof.value = panel
        }
    }

    fun selectFavorite(favorite: SavedFavorite) {
        viewModelScope.launch {
            //_chosenFavorite.value = repository.getAddress(name)
            _chosenFavorite.value = favorite

        }
    }

    fun getAllAddresses() {
        //handle empty
        viewModelScope.launch {
            _allFavorites.value = repository.getAllAddresses()
        }

    }

    fun addFavorite(favorite: SavedFavorite) {
        viewModelScope.launch {
            repository.insertAddress(favorite)
            getAllAddresses()
        }
    }

    fun deleteFavorite(favorite: SavedFavorite) {
        viewModelScope.launch {
            repository.deleteAddress(favorite)
            getAllAddresses()
        }
    }

    //makes new one?
    fun editFavorite(favorite: SavedFavorite) {
        viewModelScope.launch {
            repository.updateAddress(favorite)
            getAllAddresses()
            _isLoadingValues.value = false
        }
    }

    //Function to return size of allFavorties
    suspend fun getFavoritesCount() : Int{
        return repository.getAllAddresses().size
    }
}