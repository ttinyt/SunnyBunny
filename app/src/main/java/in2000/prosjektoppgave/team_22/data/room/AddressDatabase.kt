package in2000.prosjektoppgave.team_22.data.room
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters


@Database(entities = [SavedAddress::class], version = 1)
@TypeConverters(ConvertSavedPanel::class)
abstract class AddressDatabase : RoomDatabase() {

    // one abstract method per DAO class
    abstract fun addressDao() : AddressDAO


    // Thread safe singleton pattern
    //TODO: Change to match Hilt
    companion object {
        //ensure threads don't crash
        @Volatile
        private var INSTANCE: AddressDatabase? = null

        fun getDataBase (context: Context) : AddressDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder (
                    context.applicationContext,
                    AddressDatabase::class.java,
                    "address_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}