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

    //for EditRoofScreen
    private val _chosenRoof = MutableStateFlow(SavedPanel())
    val chosenRoof = _chosenRoof.asStateFlow()

    //for å legge til tak
    private val _navigatedFromFavorites = MutableStateFlow(false)
    val navFromFavorites = _navigatedFromFavorites.asStateFlow()

//Testing purposes
    private val panelliste : List<SavedPanel>  = listOf(
        SavedPanel(id = "1", area = 5.0, angle = 0.0, direction = 24.0, yearlyPower = 2393.0),
        SavedPanel(id = "2", area = 3.0, angle = 0.0, direction = 74.0, yearlyPower = 432.0),
    )

    private val address1 : SavedFavorite = SavedFavorite(uid = 1, savedName = "hytta", city= "Alvdal", postcode = "2560", isResidency = false, address = "Hytteveien 43", panels = mutableListOf(panelliste[0], panelliste[1]), powerGenerated = 11832.9, moneySaved = 3450.9)
    private val address2 : SavedFavorite = SavedFavorite(uid = 2, savedName = "hjem", city = "Oslo", postcode = "0152", isResidency = true, address = "Storbygata 33", powerGenerated = 14832.9, moneySaved = 4420.2)


    init {
        viewModelScope.launch {

            //!Remove these later
            addFavorite(address1)
            addFavorite(address2)
            getAllAddresses()
        }
    }

    fun flipNavFlag() {
        _navigatedFromFavorites.value = !_navigatedFromFavorites.value
    }

    fun addPanelToFavorite(panel: SavedPanel) {
        _savedPanelList.value.add(panel)

        if (_navigatedFromFavorites.value) {
            _chosenFavorite.value.panels.add(panel)
            editFavorite(chosenFavorite.value)
        }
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
        }
    }

    //Function to return size of allFavorties
    suspend fun getFavoritesCount() : Int{
        return repository.getAllAddresses().size
    }
}