package pl.merito.gorny.cobylopierwsze.domena

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PunktowanyTest {
    private val punktowany = object : Punktowany {}

    @Test
    fun `liczba dobrze ustawionych par`() {
        assertEquals(10, punktowany.dobrePary(zLat(1, 2, 3, 4, 5)))
        assertEquals(0, punktowany.dobrePary(zLat(5, 4, 3, 2, 1)))
        assertEquals(9, punktowany.dobrePary(zLat(2, 1, 3, 4, 5)))
    }

    @Test
    fun `wydarzenia z tego samego roku pasuja w kazdej kolejnosci`() {
        assertEquals(3, punktowany.dobrePary(zLat(1939, 1939, 1939)))
        assertTrue(punktowany.czyPoKolei(zLat(-10, 1939, 1939)))
    }

    @Test
    fun `jedna zla para psuje kolejnosc`() {
        assertTrue(punktowany.czyPoKolei(zLat(-10, -5, 3)))
        assertFalse(punktowany.czyPoKolei(zLat(-10, 3, -5)))
    }
}
