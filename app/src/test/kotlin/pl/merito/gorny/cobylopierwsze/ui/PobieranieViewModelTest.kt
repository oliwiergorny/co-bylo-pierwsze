package pl.merito.gorny.cobylopierwsze.ui

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.ui.pobieranie.PobieranieViewModel
import pl.merito.gorny.cobylopierwsze.ui.pobieranie.StanPobierania

class PobieranieViewModelTest : ViewModelTest() {

    private suspend fun PobieranieViewModel.lista() =
        (stan.first { it is StanPobierania.Lista } as StanPobierania.Lista).zestawy

    @Test
    fun `pokazuje zestawy z serwisu`() = runTest {
        val zestaw = PobieranieViewModel(repozytorium).lista().single()
        assertEquals("Starożytność", zestaw.zestaw.nazwa)
        assertFalse(zestaw.pobrany)
    }

    @Test
    fun `pobrany zestaw jest w bazie tylko raz i ma swoje wydarzenia`() = runTest {
        val viewModel = PobieranieViewModel(repozytorium)
        viewModel.lista()
        repeat(2) { viewModel.pobierz(7) }
        val zapisany = repozytorium.zestawy().first().single()
        assertEquals("Starożytność", zapisany.nazwa)
        assertEquals(-753, repozytorium.wydarzenia(zapisany.id).first().single().rok)
        assertTrue(viewModel.lista().single().pobrany)
    }

    @Test
    fun `bez polaczenia jest komunikat, a ponowienie dziala`() = runTest {
        api.dziala = false
        val viewModel = PobieranieViewModel(repozytorium)
        viewModel.stan.first { it is StanPobierania.BrakPolaczenia }
        api.dziala = true
        viewModel.wczytaj()
        assertEquals(1, viewModel.lista().size)
    }

    @Test
    fun `gdy serwis padnie w trakcie pobierania, nic sie nie zapisuje`() = runTest {
        val viewModel = PobieranieViewModel(repozytorium)
        viewModel.lista()
        api.dziala = false
        viewModel.pobierz(7)
        viewModel.stan.first { it is StanPobierania.BrakPolaczenia }
        assertTrue(repozytorium.zestawy().first().isEmpty())
    }
}
