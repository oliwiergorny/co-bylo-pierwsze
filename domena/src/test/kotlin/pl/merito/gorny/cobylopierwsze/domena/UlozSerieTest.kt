package pl.merito.gorny.cobylopierwsze.domena

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class UlozSerieTest {
    private fun gra(wydarzenia: List<Wydarzenie> = zLat(-753, 966, 1410, 1791, 1918, 1969), ziarno: Int = 1) =
        UlozSerie(wydarzenia, Random(ziarno))

    @Test
    fun `gra ma 3 rundy po 5 roznych wydarzen`() {
        val gra = gra()
        assertEquals(1, gra.runda.numer)
        assertEquals(3, gra.runda.liczbaRund)
        repeat(3) {
            assertEquals(5, gra.runda.wydarzenia.distinct().size)
            assertEquals(it == 2, gra.ostatniaRunda)
            gra.nastepnaRunda()
        }
    }

    @Test
    fun `bezbledna gra daje 30 punktow`() {
        val gra = gra()
        repeat(3) {
            val ocena = gra.odpowiedz(poKolei(gra.runda.wydarzenia))
            assertTrue(ocena.dobrze)
            assertEquals(10, ocena.punkty)
            gra.nastepnaRunda()
        }
        assertEquals(30, gra.punkty)
    }

    @Test
    fun `odwrotna kolejnosc daje zero punktow`() {
        val gra = gra()
        val ocena = gra.odpowiedz(naOdwrot(gra.runda.wydarzenia))
        assertFalse(ocena.dobrze)
        assertEquals(0, ocena.punkty)
        assertEquals(poKolei(gra.runda.wydarzenia), ocena.poprawnaKolejnosc)
    }

    @Test
    fun `jedna zamiana sasiadow zabiera jeden punkt`() {
        val gra = gra()
        val (a, b, c, d, e) = poKolei(gra.runda.wydarzenia)
        val ocena = gra.odpowiedz(listOf(b, a, c, d, e))
        assertFalse(ocena.dobrze)
        assertEquals(9, ocena.punkty)
    }

    @Test
    fun `wydarzenia z tego samego roku mozna ustawic dowolnie`() {
        val gra = gra(zLat(1939, 1939, 1939, 1939, 1939))
        assertEquals(10, gra.odpowiedz(gra.runda.wydarzenia.reversed()).punkty)
    }

    @Test
    fun `w duzym zestawie wydarzenia w serii dzieli co najmniej 10 lat`() {
        repeat(20) { ziarno ->
            val gra = gra(zLat(*IntArray(60) { 1000 + it * 5 }), ziarno)
            repeat(3) {
                assertTrue(najmniejszyOdstep(gra.runda.wydarzenia) >= 10)
                gra.nastepnaRunda()
            }
        }
    }

    @Test
    fun `gdy lata sa blisko siebie, w serii nie ma dwoch sasiednich lat`() {
        repeat(20) { ziarno ->
            val seria = gra(zLat(2000, 2001, 2004, 2008, 2012, 2016), ziarno).runda.wydarzenia
            assertTrue(najmniejszyOdstep(seria) >= 3)
        }
    }

    @Test
    fun `w zestawie z 15 wydarzeniami nic sie nie powtarza`() {
        repeat(20) { ziarno ->
            val gra = gra(zLat(*IntArray(15) { 1900 + it }), ziarno)
            val pokazane = List(3) { gra.runda.wydarzenia.also { gra.nastepnaRunda() } }.flatten()
            assertEquals(15, pokazane.distinct().size)
        }
    }

    @Test
    fun `w malym zestawie gra pokazuje wszystkie wydarzenia, zanim cos powtorzy`() {
        repeat(20) { ziarno ->
            val gra = gra(zLat(*IntArray(12) { 1900 + it }), ziarno)
            val pokazane = List(3) { gra.runda.wydarzenia.also { gra.nastepnaRunda() } }.flatten()
            assertEquals(12, pokazane.distinct().size)
        }
    }
}
