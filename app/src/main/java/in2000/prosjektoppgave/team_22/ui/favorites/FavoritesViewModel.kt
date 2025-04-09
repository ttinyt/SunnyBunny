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

    init {
        viewModelScope.launch {
            getAllAddresses()
        }
    }

    private fun getAllAddresses() {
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
        }
    }

}