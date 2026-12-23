package pl.merito.gorny.cobylopierwsze.domena

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class WstawNaOsTest {
    private fun gra(wydarzenia: List<Wydarzenie> = zLat(-753, 966, 1410, 1791, 1969), ziarno: Int = 1) =
        WstawNaOs(wydarzenia, Random(ziarno))

    private fun TrybGry.dobrze() = odpowiedz(poKolei(runda.os + runda.wydarzenia))
    private fun TrybGry.zle() = odpowiedz(naOdwrot(runda.os + runda.wydarzenia))

    @Test
    fun `na poczatku jedno wydarzenie jest na osi, jedno czeka i sa 3 zycia`() {
        val runda = gra().runda
        assertEquals(1, runda.os.size)
        assertEquals(1, runda.wydarzenia.size)
        assertEquals(3, runda.zycia)
        assertEquals(1, runda.numer)
        assertEquals(4, runda.liczbaRund)
    }

    @Test
    fun `trafienie daje 10 punktow i zostawia zycia`() {
        val gra = gra()
        val ocena = gra.dobrze()
        assertTrue(ocena.dobrze)
        assertEquals(10, ocena.punkty)
        assertEquals(3, gra.runda.zycia)
        assertEquals(2, gra.runda.os.size)
        assertEquals(ocena.poprawnaKolejnosc, gra.runda.os)
    }

    @Test
    fun `gra konczy sie gdy zabraknie wydarzen`() {
        val gra = gra()
        val pokazane = mutableListOf<Wydarzenie>()
        while (true) {
            pokazane += gra.runda.wydarzenia
            gra.dobrze()
            if (gra.ostatniaRunda) break
            gra.nastepnaRunda()
        }
        assertEquals(40, gra.punkty)
        assertEquals(5, gra.runda.os.size)
        assertEquals(4, pokazane.distinct().size)
    }

    @Test
    fun `w duzym zestawie gra ma 10 rund`() {
        val gra = gra(zLat(*IntArray(30) { 1900 + it }))
        assertEquals(10, gra.runda.liczbaRund)
        repeat(9) {
            gra.dobrze()
            assertFalse(gra.ostatniaRunda)
            gra.nastepnaRunda()
        }
        gra.dobrze()
        assertTrue(gra.ostatniaRunda)
        assertEquals(11, gra.runda.os.size)
    }

    @Test
    fun `w duzym zestawie wydarzenia na osi dzieli co najmniej 10 lat`() {
        repeat(20) { ziarno ->
            val gra = gra(zLat(*IntArray(60) { 1000 + it * 5 }), ziarno)
            repeat(10) {
                gra.dobrze()
                gra.nastepnaRunda()
            }
            assertTrue(najmniejszyOdstep(gra.runda.os) >= 10)
        }
    }

    @Test
    fun `po bledzie wydarzenie trafia na wlasciwe miejsce`() {
        val gra = gra()
        val nowe = gra.runda.wydarzenia.single()
        val ocena = gra.zle()
        assertFalse(ocena.dobrze)
        assertEquals(0, ocena.punkty)
        assertEquals(2, gra.runda.zycia)
        assertTrue(nowe in gra.runda.os)
        assertEquals(poKolei(gra.runda.os), gra.runda.os)
        assertEquals(gra.runda.os, ocena.poprawnaKolejnosc)
    }

    @Test
    fun `trzeci blad konczy gre`() {
        val gra = gra(zLat(*IntArray(12) { 1900 + it }))
        repeat(2) {
            gra.zle()
            assertFalse(gra.ostatniaRunda)
            gra.nastepnaRunda()
        }
        gra.zle()
        assertEquals(0, gra.runda.zycia)
        assertTrue(gra.ostatniaRunda)
    }

    @Test
    fun `ten sam rok pasuje przed i po wydarzeniu na osi`() {
        val lata = zLat(1939, 1939, 1939, 1939, 1939)
        assertTrue(gra(lata).run { odpowiedz(runda.os + runda.wydarzenia) }.dobrze)
        assertTrue(gra(lata).run { odpowiedz(runda.wydarzenia + runda.os) }.dobrze)
    }
}
