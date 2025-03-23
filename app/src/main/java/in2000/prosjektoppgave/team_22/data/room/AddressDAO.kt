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

    //kan returnere int for hvor mange rader som er endret
    @Update
    fun updateUsers(vararg addresses: SavedAddress)

    //return list of saved addresses for favorite screen
    @Query("SELECT * FROM savedaddress")
    fun getAll() : List<SavedAddress>




}