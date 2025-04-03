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
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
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

    private val panelliste : List<SavedPanel>  = listOf(
        SavedPanel(id = "1", area = 5.0, angle = 0.0, direction = 24.0),
        SavedPanel(id = "2", area = 3.0, angle = 0.0, direction = 74.0),
    )

    private val address1 : SavedAddress = SavedAddress(uid = 1, savedName = "hytte", isResidency = false, address = "skog/fjell", panels = panelliste)
    private val address2 : SavedAddress = SavedAddress(uid = 2, savedName = "hjem", isResidency = true, address = "hjemme")



    init {
        viewModelScope.launch {
            repository.insertAddress(address1)
            repository.insertAddress(address2)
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