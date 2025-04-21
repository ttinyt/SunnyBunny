package in2000.prosjektoppgave.team_22.ui.favorites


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

    private val _chosenFavorite = MutableStateFlow(SavedFavorite(savedName = "No Favorites"))
    val chosenFavorite = _chosenFavorite.asStateFlow()

    private val panelliste : List<SavedPanel>  = listOf(
        SavedPanel(id = "1", area = 5.0, angle = 0.0, direction = 24.0),
        SavedPanel(id = "2", area = 3.0, angle = 0.0, direction = 74.0),
    )

    private val address1 : SavedFavorite = SavedFavorite(uid = 1, savedName = "hytte", isResidency = false, address = "skog/fjell", panels = panelliste)
    private val address2 : SavedFavorite = SavedFavorite(uid = 2, savedName = "hjem", isResidency = true, address = "hjemme")


    init {
        viewModelScope.launch {
            getAllAddresses()
        }
    }

    fun selectFavorite(favorite: SavedFavorite) {
        viewModelScope.launch {
            //_chosenFavorite.value = repository.getAddress(name)
            _chosenFavorite.value = favorite

        }
    }

    private fun getAllAddresses() {
        //handle empty
        viewModelScope.launch {
            _allFavorites.value = repository.getAllAddresses()
            addFavorite(address1)
            addFavorite(address2)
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
        }
    }

}