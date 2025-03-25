package in2000.prosjektoppgave.team_22.data.room

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AddressRepository(
    private val context: Context,
    private val dao : AddressDAO
    ) {

    private var allAddresses : List<SavedAddress> = emptyList()
    private val repoContext: Context = context

    // suspend fun fetchAndInsertAll() = withContext(Dispatchers.IO) {}

    suspend fun getAllAddresses() : List<SavedAddress> = withContext(Dispatchers.IO) {
        if (allAddresses.isNotEmpty()) {
            return@withContext allAddresses
        } else {
            allAddresses = dao.getAll()
            return@withContext allAddresses
        }
    }

    suspend fun insertAddress(address: SavedAddress) = withContext(Dispatchers.IO) {
        dao.insertAll(address)
        allAddresses = dao.getAll()
    }

    suspend fun deleteAddress(address: SavedAddress) = withContext(Dispatchers.IO) {
        dao.delete(address)
        allAddresses = dao.getAll()
    }

    suspend fun updateAddress(address: SavedAddress) {
        dao.updateAddress(address)
        allAddresses = dao.getAll()
    }

}