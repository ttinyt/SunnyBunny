package in2000.prosjektoppgave.team_22.data.room

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FavoriteRepository @Inject constructor(
    @ApplicationContext private val appcontext: Context
) {

    private val dao = AppDatabase.getDataBase(appcontext).addressDao()
    private var allAddresses : List<SavedFavorite> = emptyList()

    suspend fun getAllAddresses() : List<SavedFavorite> = withContext(Dispatchers.IO) {
        if (allAddresses.isNotEmpty()) {
            return@withContext allAddresses
        } else {
            allAddresses = dao.getAll()
            return@withContext allAddresses
        }
    }

    suspend fun insertAddress(address: SavedFavorite) = withContext(Dispatchers.IO) {
        dao.insertAll(address)
        allAddresses = dao.getAll()
    }

    suspend fun deleteAddress(address: SavedFavorite) = withContext(Dispatchers.IO) {
        dao.delete(address)
        allAddresses = dao.getAll()
    }

    suspend fun updateAddress(address: SavedFavorite) {
        dao.updateAddress(address)
        allAddresses = dao.getAll()
    }

}