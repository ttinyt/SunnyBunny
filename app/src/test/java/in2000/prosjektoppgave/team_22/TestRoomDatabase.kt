package in2000.prosjektoppgave.team_22
import android.annotation.SuppressLint
import android.content.Context
import androidx.media3.test.utils.TestUtil
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import in2000.prosjektoppgave.team_22.data.room.AddressDAO
import in2000.prosjektoppgave.team_22.data.room.AddressDatabase
import in2000.prosjektoppgave.team_22.data.room.SavedAddress
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import kotlinx.io.IOException
import org.junit.After
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class TestRoomDatabase {
    private lateinit var addressDao: AddressDAO
    private lateinit var db: AddressDatabase

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, AddressDatabase::class.java).build()
        addressDao = db.addressDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @SuppressLint("CheckResult")
    @Test
    @Throws(Exception::class)
    fun writeUserAndReadInList() {
        val panelliste : List<SavedPanel>  = listOf(
            SavedPanel(id = "1", area = 5.0, angle = 0, direction = 24),
            SavedPanel(id = "2", area = 3.0, angle = 0, direction = 74),
        )

        val address : SavedAddress = SavedAddress(uid = 1, savedName = "hytte", isResidency = false, address = "skog/fjell", panels = panelliste)
        val address2 : SavedAddress = SavedAddress(uid = 2, savedName = "hjem", isResidency = true, address = "hjemme")

        addressDao.insertAll(address, address2)
        val addresser : List<SavedAddress> = addressDao.getAll()
        assertThat(addresser.size == 2)
        assertThat(!addresser[0].isResidency && addresser[1].isResidency)
    }



}