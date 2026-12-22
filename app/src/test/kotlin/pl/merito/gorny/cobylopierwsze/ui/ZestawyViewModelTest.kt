package pl.merito.gorny.cobylopierwsze.ui

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.ui.formularz.FormularzWydarzeniaViewModel
import pl.merito.gorny.cobylopierwsze.ui.formularz.FormularzZestawuViewModel
import pl.merito.gorny.cobylopierwsze.ui.kosz.KoszViewModel
import pl.merito.gorny.cobylopierwsze.ui.start.StartViewModel
import pl.merito.gorny.cobylopierwsze.ui.szczegoly.SzczegolyViewModel

class ZestawyViewModelTest : ViewModelTest() {

    @Test
    fun `szczegoly pokazuja nazwe, wydarzenia, rekordy i braki`() = runTest {
        val id = dodajZestaw(1957, 1969)
        repozytorium.zapiszWynik(id, RodzajTrybu.POJEDYNEK, 36)
        val stan = SzczegolyViewModel(repozytorium, id).stan.wczytany()
        assertEquals("Kosmos", stan.nazwa)
        assertEquals(listOf(1957, 1969), stan.wydarzenia.map { it.rok })
        assertEquals(RodzajTrybu.entries, stan.tryby.map { it.rodzaj })
        assertEquals(listOf(0, 3, 3), stan.tryby.map { it.ileBrakuje })
        assertEquals(listOf(36, null, null), stan.tryby.map { it.rekord })
    }

    @Test
    fun `usuniety zestaw znika ze startu i pojawia sie w koszu`() = runTest {
        val id = dodajZestaw(1957)
        SzczegolyViewModel(repozytorium, id).przeniesDoKosza {}
        assertTrue(StartViewModel(repozytorium).zestawy.wczytany().isEmpty())

        val kosz = KoszViewModel(repozytorium)
        assertEquals(id, kosz.zestawy.wczytany().single().id)
        kosz.przywroc(id)
        assertEquals(id, StartViewModel(repozytorium).zestawy.wczytany().single().id)
    }

    @Test
    fun `usuniecie na stale czysci kosz`() = runTest {
        val id = dodajZestaw(1957)
        repozytorium.przeniesDoKosza(id)
        KoszViewModel(repozytorium).usunNaStale(id)
        assertTrue(repozytorium.kosz().first().isEmpty())
    }

    @Test
    fun `formularz nowego zestawu jest pusty i zapisuje sie raz`() = runTest {
        val formularz = FormularzZestawuViewModel(repozytorium, zestawId = 0)
        assertEquals("", formularz.nazwa.wczytany())
        var noweId = 0L
        repeat(2) { formularz.zapisz("Kosmos") { noweId = it } }
        assertEquals(noweId, repozytorium.zestawy().first().single().id)
    }

    @Test
    fun `formularz istniejacego zestawu ma jego nazwe`() = runTest {
        val id = dodajZestaw()
        assertEquals("Kosmos", FormularzZestawuViewModel(repozytorium, id).nazwa.wczytany())
    }

    @Test
    fun `wydarzenie mozna dodac, zmienic i usunac`() = runTest {
        val id = dodajZestaw()
        val nowe = FormularzWydarzeniaViewModel(repozytorium, id, wydarzenieId = 0)
        assertEquals(Wydarzenie(0, "", 0), nowe.wydarzenie.wczytany())
        repeat(2) { nowe.zapisz(Wydarzenie(0, "Sputnik 1", 1957)) {} }
        val dodane = repozytorium.wydarzenia(id).first().single()

        val edycja = FormularzWydarzeniaViewModel(repozytorium, id, dodane.id)
        assertEquals(dodane, edycja.wydarzenie.wczytany())
        edycja.zapisz(dodane.copy(rok = 1958)) {}
        assertEquals(1958, repozytorium.wydarzenie(dodane.id)?.rok)

        FormularzWydarzeniaViewModel(repozytorium, id, dodane.id).usun {}
        assertNull(repozytorium.wydarzenie(dodane.id))
    }
}
