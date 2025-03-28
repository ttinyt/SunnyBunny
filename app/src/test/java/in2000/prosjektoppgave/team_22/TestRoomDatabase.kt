package in2000.prosjektoppgave.team_22

import android.content.Context
import android.location.Address
import androidx.room.Room.inMemoryDatabaseBuilder
import androidx.test.core.app.ApplicationProvider
import in2000.prosjektoppgave.team_22.data.room.AddressDAO
import in2000.prosjektoppgave.team_22.data.room.AddressDatabase
import in2000.prosjektoppgave.team_22.data.room.AddressRepository
import in2000.prosjektoppgave.team_22.data.room.ConvertSavedPanel
import in2000.prosjektoppgave.team_22.data.room.SavedAddress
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

    private val converter = ConvertSavedPanel()

    private val panelliste : List<SavedPanel>  = listOf(
        SavedPanel(id = "1", area = 5.0, angle = 0.0, direction = 24.0),
        SavedPanel(id = "2", area = 3.0, angle = 0.0, direction = 74.0),
    )

    private val address1 : SavedAddress = SavedAddress(uid = 1, savedName = "hytte", isResidency = false, address = "skog/fjell", panels = panelliste)
    private val address2 : SavedAddress = SavedAddress(uid = 2, savedName = "hjem", isResidency = true, address = "hjemme")

    //Converter tests
    @Test
    fun `test converter toString`() = runBlocking {
        val list = listOf(SavedPanel(id="1", area=3.0, angle= 35.0, direction = 90.0))
        val expectedString = "[{\"id\":\"1\",\"area\":3.0,\"angle\":35.0,\"direction\":90.0}]"
        val stringResult = converter.fromSavedPanelList(list)
        println(stringResult)
        assertEquals(expectedString, stringResult)

        // 2
        val stringResult2 = converter.fromSavedPanelList(panelliste)
        val expectedString2 = "[{\"id\":\"1\",\"area\":5.0,\"angle\":0.0,\"direction\":24.0},{\"id\":\"2\",\"area\":3.0,\"angle\":0.0,\"direction\":74.0}]"
        assertEquals(stringResult2, expectedString2)
    }

    @Test
    fun `test converter toPanel`() = runBlocking {
        val string = "[{\"id\":\"1\",\"area\":3.0,\"angle\":35.0,\"direction\":90.0}]"

        val panelResult : List<SavedPanel>? = converter.toSavedPanelList(string)

        if (panelResult != null) {
            assertEquals(panelResult.size, 1 )
            assertEquals(panelResult[0].id, "1")
        }

        val string2 = "[{\"id\":\"1\",\"area\":5.0,\"angle\":0.0,\"direction\":24.0},{\"id\":\"2\",\"area\":3.0,\"angle\":0.0,\"direction\":74.0}]"
        val panelResult2 = converter.toSavedPanelList(string2)
        if (panelResult2 != null) {
            assertEquals(panelResult2.size, 2 )
            assertEquals(panelResult2[0].id, "1")
            assertEquals(panelResult2[1].id, "2")
        }
    }


    private lateinit var db: AddressDatabase
    private lateinit var dao: AddressDAO

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        //db = inMemoryDatabaseBuilder(context, AddressDatabase::class.java).build()
        db = AddressDatabase.getDataBase(context)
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
        val address3 = SavedAddress(uid = 2, savedName = "ny", isResidency = true, address = "hjemme")
        dao.insertAll((address3)) // uses same uid and should overwrite
        assertEquals(dao.getAll()[0].savedName, "ny")

        //update

    }
}