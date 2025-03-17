package in2000.prosjektoppgave.team_22

import in2000.prosjektoppgave.team_22.data.kartverket.getMunicipalityId
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.Assert.*

class MunicipalityTest {
    @Test
    fun testGetMunicipalityIDShouldReturnTrue() = runBlocking {
        // Arrange
        val latitude = 59.91
        val longitude = 10.75
        // Act
        val result = getMunicipalityId(latitude, longitude)
        // Assert
        assertEquals("0301", result)
    }

    @Test
    fun testGetMunicipalityIDShouldReturnTrue2() = runBlocking  {
        // Arrange
        val latitude = 61.59
        val longitude = 5.03
        // Act
        val result = getMunicipalityId(latitude, longitude)
        // Assert
        assertEquals("4602", result)
    }

    @Test
    fun testGetMunicipalityIDShouldReturnFalse() = runBlocking  {
        // Arrange
        val latitude = 59.91
        val longitude = 10.75
        // Act
        val result = getMunicipalityId(latitude, longitude)
        // Assert
        assertNotEquals("0502", result)
    }
}