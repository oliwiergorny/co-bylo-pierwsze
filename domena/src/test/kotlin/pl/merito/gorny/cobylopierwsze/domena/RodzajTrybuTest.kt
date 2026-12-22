package pl.merito.gorny.cobylopierwsze.domena

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class RodzajTrybuTest {
    private fun brakuje(rodzaj: RodzajTrybu, vararg lata: Int) = rodzaj.ileBrakuje(zLat(*lata))

    @Test
    fun `pojedynek wymaga dwoch wydarzen z roznych lat`() {
        assertEquals(2, brakuje(RodzajTrybu.POJEDYNEK))
        assertEquals(1, brakuje(RodzajTrybu.POJEDYNEK, 1939))
        assertEquals(1, brakuje(RodzajTrybu.POJEDYNEK, 1939, 1939, 1939))
        assertEquals(0, brakuje(RodzajTrybu.POJEDYNEK, 1939, 1945))
        assertEquals(0, brakuje(RodzajTrybu.POJEDYNEK, 1939, 1945, 1969))
    }

    @Test
    fun `pozostale tryby wymagaja pieciu wydarzen`() {
        listOf(RodzajTrybu.ULOZ_SERIE, RodzajTrybu.WSTAW_NA_OS).forEach {
            assertEquals(5, brakuje(it))
            assertEquals(1, brakuje(it, 1, 2, 3, 4))
            assertEquals(0, brakuje(it, 1939, 1939, 1939, 1939, 1939))
            assertEquals(0, brakuje(it, 1, 2, 3, 4, 5, 6))
        }
    }

    @Test
    fun `kazdy rodzaj tworzy swoja klase gry`() {
        val gry = RodzajTrybu.entries.map { it.utworz(zLat(1, 2, 3, 4, 5), Random(1)) }
        assertTrue(gry[0] is Pojedynek)
        assertTrue(gry[1] is UlozSerie)
        assertTrue(gry[2] is WstawNaOs)
    }
}
