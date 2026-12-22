package pl.merito.gorny.cobylopierwsze.domena

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.abs
import kotlin.random.Random

class PojedynekTest {
    private fun gra(wydarzenia: List<Wydarzenie> = zLat(-753, 966, 1410, 1791, 1969), ziarno: Int = 1) =
        Pojedynek(wydarzenia, Random(ziarno))

    private fun TrybGry.dobrze() = odpowiedz(poKolei(runda.wydarzenia))
    private fun TrybGry.zle() = odpowiedz(naOdwrot(runda.wydarzenia))

    @Test
    fun `gra zaczyna sie od pierwszego z dziesieciu pytan i zera punktow`() {
        val gra = gra()
        assertEquals(1, gra.runda.numer)
        assertEquals(10, gra.runda.liczbaRund)
        assertEquals(0, gra.runda.seria)
        assertEquals(0, gra.punkty)
    }

    @Test
    fun `trzy dobre odpowiedzi z rzedu daja 36 punktow`() {
        val gra = gra()
        val punkty = List(3) { gra.dobrze().punkty.also { gra.nastepnaRunda() } }
        assertEquals(listOf(10, 12, 14), punkty)
        assertEquals(36, gra.punkty)
        assertEquals(3, gra.runda.seria)
    }

    @Test
    fun `bezbledna gra daje 170 punktow`() {
        val gra = gra()
        repeat(9) {
            gra.dobrze()
            assertFalse(gra.ostatniaRunda)
            gra.nastepnaRunda()
        }
        gra.dobrze()
        assertTrue(gra.ostatniaRunda)
        assertEquals(170, gra.punkty)
    }

    @Test
    fun `blad daje zero punktow i zeruje serie`() {
        val gra = gra()
        gra.dobrze()
        gra.nastepnaRunda()
        val ocena = gra.zle()
        assertFalse(ocena.dobrze)
        assertEquals(0, ocena.punkty)
        assertEquals(0, gra.runda.seria)
        gra.nastepnaRunda()
        assertEquals(10, gra.dobrze().punkty)
        assertEquals(20, gra.punkty)
    }

    @Test
    fun `rok p n e jest wczesniejszy niz naszej ery`() {
        val gra = gra(zLat(100, -200))
        val ocena = gra.dobrze()
        assertTrue(ocena.dobrze)
        assertEquals(listOf(-200, 100), ocena.poprawnaKolejnosc.map { it.rok })
    }

    @Test
    fun `po bledzie ocena podaje wlasciwa kolejnosc`() {
        repeat(10) { ziarno ->
            val gra = gra(zLat(1410, 966), ziarno)
            assertEquals(listOf(966, 1410), gra.zle().poprawnaKolejnosc.map { it.rok })
        }
    }

    @Test
    fun `w pytaniu sa zawsze dwa wydarzenia z roznych lat`() {
        repeat(50) { ziarno ->
            val gra = gra(zLat(1969, 1969, 1969, 1970), ziarno)
            repeat(10) {
                val (a, b) = gra.runda.wydarzenia
                assertEquals(2, gra.runda.wydarzenia.size)
                assertNotEquals(a.rok, b.rok)
                gra.nastepnaRunda()
            }
        }
    }

    @Test
    fun `wydarzenia w pytaniu dzieli co najmniej 20 lat`() {
        repeat(50) { ziarno ->
            val gra = gra(zLat(1900, 1910, 1920, 1930, 1940), ziarno)
            repeat(10) {
                val (a, b) = gra.runda.wydarzenia
                assertTrue(abs(a.rok - b.rok) >= 20)
                gra.nastepnaRunda()
            }
        }
    }

    @Test
    fun `to samo pytanie nie pada dwa razy w jednej grze`() {
        repeat(50) { ziarno ->
            val gra = gra(zLat(1972, 1980, 1985, 1989, 1994, 1997, 2000, 2007, 2011, 2016, 2020, 2023), ziarno)
            val pytania = List(10) { gra.runda.wydarzenia.toSet().also { gra.nastepnaRunda() } }
            assertEquals(10, pytania.distinct().size)
        }
    }

    @Test
    fun `wydarzenia powtarzaja sie dopiero gdy pula sie skonczy`() {
        repeat(20) { ziarno ->
            val gra = gra(zLat(*IntArray(20) { 1900 + it }), ziarno)
            val pokazane = List(10) { gra.runda.wydarzenia.also { gra.nastepnaRunda() } }.flatten()
            assertEquals(20, pokazane.distinct().size)
        }
    }

    @Test
    fun `to samo ziarno losuje te same pytania, a inne ziarno inne`() {
        fun pytania(ziarno: Int) = gra(zLat(*IntArray(15) { 1900 + it }), ziarno).let { gra ->
            List(10) { gra.runda.wydarzenia.also { gra.nastepnaRunda() } }
        }
        assertEquals(pytania(7), pytania(7))
        assertNotEquals(pytania(7), pytania(8))
    }
}
