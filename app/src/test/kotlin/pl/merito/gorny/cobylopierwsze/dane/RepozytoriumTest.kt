package pl.merito.gorny.cobylopierwsze.dane

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

class RepozytoriumTest {
    private val baza = FakeBaza()
    private val repozytorium =
        Repozytorium(baza.zestawDao, baza.wydarzenieDao, baza.wynikDao, FakeApi(), zegar = { 5_000L })

    @Test
    fun `nowy zestaw dostaje id, a zapis z id zmienia nazwe`() = runTest {
        val id = repozytorium.zapiszZestaw(0, " Kosmos ")
        assertEquals("Kosmos", repozytorium.nazwaZestawu(id).first())
        assertEquals(id, repozytorium.zapiszZestaw(id, "Loty"))
        assertEquals(listOf("Loty"), repozytorium.zestawy().first().map { it.nazwa })
    }

    @Test
    fun `wydarzenie jest zapisywane bez zbednych spacji`() = runTest {
        val id = repozytorium.zapiszZestaw(0, "Kosmos")
        repozytorium.zapiszWydarzenie(id, Wydarzenie(0, " Sputnik 1 ", 1957, " Pierwszy satelita "))
        val zapisane = repozytorium.wydarzenia(id).first().single()
        assertEquals("Sputnik 1", zapisane.nazwa)
        assertEquals("Pierwszy satelita", zapisane.ciekawostka)
    }

    @Test
    fun `zestaw wedruje do kosza, z powrotem i na stale`() = runTest {
        val id = repozytorium.zapiszZestaw(0, "Kosmos")
        repozytorium.przeniesDoKosza(id)
        assertTrue(repozytorium.zestawy().first().isEmpty())
        repozytorium.przywroc(id)
        assertEquals(1, repozytorium.zestawy().first().size)
        repozytorium.przeniesDoKosza(id)
        repozytorium.usunNaStale(id)
        assertTrue(repozytorium.kosz().first().isEmpty())
    }

    @Test
    fun `wynik zapisuje sie z czasem gry`() = runTest {
        val id = repozytorium.zapiszZestaw(0, "Kosmos")
        repozytorium.zapiszWynik(id, RodzajTrybu.POJEDYNEK, 36)
        assertEquals(5_000L, repozytorium.wyniki(id, RodzajTrybu.POJEDYNEK).first().single().zagranoO)
        assertEquals(listOf(Rekord(RodzajTrybu.POJEDYNEK, 36)), repozytorium.rekordy(id).first())
    }
}
