package in2000.prosjektoppgave.team_22.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

//data access object
@Dao
interface FavoriteDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg addresses: SavedFavorite)

    @Delete
    suspend fun delete(address: SavedFavorite)

    //can return the amount of elements changed (: Int)
    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateAddress(vararg addresses: SavedFavorite)

    //return list of saved addresses for favorite screen
    @Query("SELECT * FROM savedfavorites")
    suspend fun getAll() : List<SavedFavorite>

    /*
    @Query("SELECT * FROM savedfavorites WHERE saved_name = :name")
    suspend fun get(name: String) : List<SavedFavorite>
    */
}