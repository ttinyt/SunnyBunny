package in2000.prosjektoppgave.team_22.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

//data access object
@Dao
interface AddressDAO {
    @Insert
    fun insertAll(vararg addresses: SavedAddress)

    @Delete
    fun delete(address: SavedAddress)

    //can return the amount of elements changed (int)
    @Update
    fun updateUsers(vararg addresses: SavedAddress)

    //return list of saved addresses for favorite screen
    @Query("SELECT * FROM savedaddresses")
    fun getAll() : List<SavedAddress>

}