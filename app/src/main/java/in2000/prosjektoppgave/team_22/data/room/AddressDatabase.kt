package in2000.prosjektoppgave.team_22.data.room
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.runBlocking


@Database(entities = [SavedAddress::class], version = 1)
abstract class AddressDatabase : RoomDatabase() {

    //one abstract method per DAO class
    abstract fun addressDao() : AddressDAO

}


fun main () {

    runBlocking {
        val db = Room.databaseBuilder(
            //applicationContext hentes fra aktivitet (requireContext().applicationContext i fragments)
            applicationContext,
            AddressDatabase::class.java, "addressdatabase"
        ).build()

        val addressDao = db.addressDao()

        val addresses: List<SavedAddress> = addressDao.getAll()
    }



}