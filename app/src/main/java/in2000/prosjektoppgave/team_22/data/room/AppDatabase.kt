package in2000.prosjektoppgave.team_22.data.room
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters


@Database(entities = [SavedFavorite::class], version = 2)
@TypeConverters(ConvertSavedPanel::class)
abstract class AppDatabase : RoomDatabase() {

    // one abstract method per DAO class
    abstract fun addressDao() : FavoriteDAO


    // Thread safe singleton pattern
    //TODO: Change to match Hilt
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDataBase (context: Context) : AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder (
                    context.applicationContext,
                    AppDatabase::class.java,
                    "address_database"
                ).fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}