package in2000.prosjektoppgave.team_22

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import in2000.prosjektoppgave.team_22.data.room.FavoriteDAO
import in2000.prosjektoppgave.team_22.data.room.AppDatabase
import in2000.prosjektoppgave.team_22.data.room.AppTypeConverters
import in2000.prosjektoppgave.team_22.data.room.SavedFavorite
import in2000.prosjektoppgave.team_22.data.room.SavedPanel
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class TestRoomDatabase {

    private val converter = AppTypeConverters()

    private val panelList : MutableList<SavedPanel>  = mutableListOf(
        SavedPanel(id = "1", area = 5.0, angle = 0.0, direction = 24.0),
        SavedPanel(id = "2", area = 3.0, angle = 0.0, direction = 74.0),
    )

    private val address1 : SavedFavorite = SavedFavorite(uid = 1, savedName = "hytte", isResidency = false, address = "skog/fjell", panels = panelList)
    private val address2 : SavedFavorite = SavedFavorite(uid = 2, savedName = "hjem", isResidency = true, address = "hjemme")

    //Converter tests
    @Test
    fun `test panel converters`() = runBlocking {
        val list = mutableListOf(SavedPanel(id="1", area=3.0, angle= 35.0, direction = 90.0))
        val stringResult = converter.fromSavedPanelList(list)
        val newList = converter.toSavedPanelList(stringResult)
        assertEquals(list, newList)

        // 2

        val stringResult2 = converter.fromSavedPanelList(panelList)
        val newPanelList = converter.toSavedPanelList(stringResult2)

        assertEquals(panelList, newPanelList)
    }


    private lateinit var db: AppDatabase
    private lateinit var dao: FavoriteDAO

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = db.addressDao()
    }

    @After
    fun tearDown() {
        db.close()
    }


    //repository tests
    @Test
    fun `test write to Room Database`() = runBlocking {


        //insert 1
        dao.insertAll(address1)
        assertTrue(dao.getAll().isNotEmpty())
        //println(dao.getAll().toString())

        //insert 2
        dao.insertAll(address2)
        assertEquals(dao.getAll().size, 2)

        //delete
        dao.delete(address1)
        assertEquals(dao.getAll().size, 1)

        //insert error (should replace)
        assertEquals(dao.getAll()[0].savedName, "hjem")
        val address3 = SavedFavorite(uid = 2, savedName = "ny", isResidency = true, address = "hjemme")
        dao.insertAll((address3)) // uses same uid and should overwrite
        assertEquals(dao.getAll()[0].savedName, "ny")

        }
}