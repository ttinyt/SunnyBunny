package in2000.prosjektoppgave.team_22.data.room
import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities = [SavedAddress::class], version = 1)
abstract class AddressDatabase : RoomDatabase() {

    //one abstract method per DAO class
    abstract fun addressDao() : AddressDAO

}

/*

How to use ROOM database:

   Create database
    val db = Room.databaseBuilder(
        //applicationContext from activity (requireContext().applicationContext in fragments)
        applicationContext,
        AddressDatabase::class.java, "addressdatabase"
    ).build()

    //Gives DAO used to interact with database
    val addressDao = db.addressDao()

    //Use DAO to get data
    val addresses: List<SavedAddress> = addressDao.getAll()

*/
