package in2000.prosjektoppgave.team_22.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

//data access object
@Dao
interface AddressDAO {

    //TODO: check Insert Strategies
    @Insert(onConflict = OnConflictStrategy.REPLACE) //ignore?
    suspend fun insertAll(vararg addresses: SavedAddress)

    @Delete
    suspend fun delete(address: SavedAddress)

    //can return the amount of elements changed (: Int)
    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateAddress(vararg addresses: SavedAddress)

    //return list of saved addresses for favorite screen
    @Query("SELECT * FROM savedaddresses")
    suspend fun getAll() : List<SavedAddress>

}