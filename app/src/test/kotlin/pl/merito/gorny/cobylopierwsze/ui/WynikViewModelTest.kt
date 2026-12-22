package pl.merito.gorny.cobylopierwsze.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu.POJEDYNEK
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu.ULOZ_SERIE
import pl.merito.gorny.cobylopierwsze.ui.wynik.WynikViewModel

class WynikViewModelTest : ViewModelTest() {

    /** Zapisuje kolejne gry i zwraca stan ekranu ostatniej z nich. */
    private suspend fun poGrach(vararg punkty: Int) = dodajZestaw().let { zestawId ->
        val wynikId = punkty.map { repozytorium.zapiszWynik(zestawId, POJEDYNEK, it) }.last()
        WynikViewModel(repozytorium, zestawId, POJEDYNEK, wynikId).stan.wczytany()
    }

    @Test
    fun `pierwszy wynik jest rekordem`() = runTest {
        val stan = poGrach(36)
        assertEquals(36, stan.punkty)
        assertTrue(stan.nowyRekord)
        assertTrue(stan.poprzednie.isEmpty())
    }

    @Test
    fun `zero punktow nie jest rekordem`() = runTest {
        assertFalse(poGrach(0).nowyRekord)
    }

    @Test
    fun `rekord trzeba pobic, a nie wyrownac`() = runTest {
        assertFalse(poGrach(36, 36).nowyRekord)
        assertTrue(poGrach(36, 38).nowyRekord)
        assertFalse(poGrach(92, 36).nowyRekord)
        assertEquals(92, poGrach(92, 36).rekord)
    }

    @Test
    fun `historia ma tylko poprzednie gry w tym trybie, od najnowszej`() = runTest {
        val zestawId = dodajZestaw()
        repozytorium.zapiszWynik(zestawId, ULOZ_SERIE, 30)
        val wynikId = listOf(10, 20, 15).map { repozytorium.zapiszWynik(zestawId, POJEDYNEK, it) }.last()
        val stan = WynikViewModel(repozytorium, zestawId, POJEDYNEK, wynikId).stan.wczytany()
        assertEquals(listOf(20, 10), stan.poprzednie.map { it.punkty })
    }
}
