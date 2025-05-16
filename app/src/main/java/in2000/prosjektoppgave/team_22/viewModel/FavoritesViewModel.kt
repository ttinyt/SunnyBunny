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


    private val _allFavorites = MutableStateFlow<MutableList<SavedFavorite>>(mutableListOf())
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

    //sets if
    fun setLoadingState(bool: Boolean) {
        _isLoadingValues.value = bool
    }

    //switches navigation flag
    fun setNavFlag(bool: Boolean) {
        _navigatedFromFavorites.value = bool
    }

    //adds new panel to a favorite
    fun addPanelToFavorite(panel: SavedPanel) {
        _savedPanelList.value.add(panel)

        if (_navigatedFromFavorites.value) {
            _chosenFavorite.value.panels.add(panel)
        }
    }

    //removes a panel saved in a favorite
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

    //selects a current active roof for editing
    fun selectRoof(panel: SavedPanel) {
        viewModelScope.launch {
            _chosenRoof.value = panel
        }
    }

    //selects a current active favorite (for favoriteScreen and for editing)
    fun selectFavorite(favorite: SavedFavorite) {
        viewModelScope.launch {
            _chosenFavorite.value = favorite

        }
    }

    //recollects favorites from database to update state
    fun getAllAddresses() {
        //handle empty
        viewModelScope.launch {
            _allFavorites.value = repository.getAllAddresses().toMutableList()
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
            _allFavorites.value.remove(_chosenFavorite.value)
            //val rest = allFavorites.value.filterNot{it.uid == chosenFavorite.value.uid }
            if (_allFavorites.value.isNotEmpty()) {
                selectFavorite(_allFavorites.value[0])
            } else {
                _chosenFavorite.value = SavedFavorite(savedName = "")
            }

            getAllAddresses()
        }
    }

    //edits existing favorite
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