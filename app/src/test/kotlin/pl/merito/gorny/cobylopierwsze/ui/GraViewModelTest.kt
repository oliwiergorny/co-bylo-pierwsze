package pl.merito.gorny.cobylopierwsze.ui

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.ui.gra.GraViewModel
import kotlin.random.Random

class GraViewModelTest : ViewModelTest() {

    private suspend fun gra(rodzaj: RodzajTrybu, vararg lata: Int = intArrayOf(-753, 966, 1410, 1791, 1969)) =
        GraViewModel(repozytorium, dodajZestaw(*lata), rodzaj, Random(1))

    private suspend fun GraViewModel.odpowiedzDobrze() {
        val runda = stan.wczytany().runda
        odpowiedz((runda.os + runda.wydarzenia).sortedBy { it.rok })
    }

    @Test
    fun `gra zaczyna sie bez oceny i punktow`() = runTest {
        val stan = gra(RodzajTrybu.POJEDYNEK).stan.wczytany()
        assertEquals(1, stan.runda.numer)
        assertEquals(0, stan.punkty)
        assertNull(stan.ocena)
    }

    @Test
    fun `po odpowiedzi widac ocene, a dalej pokazuje nastepna runde`() = runTest {
        val gra = gra(RodzajTrybu.POJEDYNEK)
        gra.odpowiedzDobrze()
        assertEquals(10, gra.stan.wczytany().ocena?.punkty)
        assertEquals(1, gra.stan.wczytany().runda.numer)
        gra.dalej()
        assertNull(gra.stan.wczytany().ocena)
        assertEquals(2, gra.stan.wczytany().runda.numer)
    }

    @Test
    fun `druga odpowiedz w tej samej rundzie jest ignorowana`() = runTest {
        val gra = gra(RodzajTrybu.POJEDYNEK)
        repeat(2) { gra.odpowiedzDobrze() }
        assertEquals(10, gra.stan.wczytany().punkty)
    }

    @Test
    fun `dalej bez odpowiedzi nic nie robi`() = runTest {
        val gra = gra(RodzajTrybu.POJEDYNEK)
        gra.dalej()
        assertEquals(1, gra.stan.wczytany().runda.numer)
    }

    @Test
    fun `kazdy tryb da sie rozegrac do konca i zapisac jeden wynik`() = runTest {
        val punkty = mapOf(RodzajTrybu.POJEDYNEK to 170, RodzajTrybu.ULOZ_SERIE to 30, RodzajTrybu.WSTAW_NA_OS to 40)
        RodzajTrybu.entries.forEach { rodzaj ->
            val zestawId = dodajZestaw(-753, 966, 1410, 1791, 1969)
            val gra = GraViewModel(repozytorium, zestawId, rodzaj, Random(1))
            while (gra.stan.wczytany().wynikId == null) {
                gra.odpowiedzDobrze()
                gra.dalej()
            }
            gra.dalej()
            val wynik = repozytorium.wyniki(zestawId, rodzaj).first().single()
            assertNotNull(gra.stan.wczytany().wynikId)
            assertEquals(punkty[rodzaj], wynik.punkty)
        }
    }
}
