package in2000.prosjektoppgave.team_22.ui.favorites

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import in2000.prosjektoppgave.team_22.data.room.AddressRepository
import in2000.prosjektoppgave.team_22.data.room.SavedAddress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor (
    private val repository: AddressRepository,
) : ViewModel() {


    private val _allFavorites = MutableStateFlow<List<SavedAddress>>(emptyList())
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

    private fun addFavorite(favorite: SavedAddress) {
        viewModelScope.launch {
            repository.insertAddress(favorite)
        }
    }

    private fun deleteFavorite(favorite: SavedAddress) {
        viewModelScope.launch {
            repository.deleteAddress(favorite)
        }
    }

    //makes new one?
    private fun editFavorite(favorite: SavedAddress) {
        viewModelScope.launch {
            repository.updateAddress(favorite)
        }
    }



}