package pl.merito.gorny.cobylopierwsze.ui

import androidx.compose.ui.test.DeviceConfigurationOverride
import androidx.compose.ui.test.Locales
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.doubleClick
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.text.intl.LocaleList
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import pl.merito.gorny.cobylopierwsze.dane.Baza
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.dane.utworzZestawyApi
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.ui.motyw.Motyw
import pl.merito.gorny.cobylopierwsze.ui.nawigacja.Nawigacja

/** Prawdziwa nawigacja między ekranami, z bazą w pamięci. */
@RunWith(AndroidJUnit4::class)
class CalaGraTest {
    @get:Rule
    val ekran = createComposeRule()

    private lateinit var baza: Baza

    @Before
    fun uruchomAplikacje() {
        val kontekst = InstrumentationRegistry.getInstrumentation().targetContext
        baza = Room.inMemoryDatabaseBuilder(kontekst, Baza::class.java).build()
        val repozytorium = Repozytorium(baza.zestawDao(), baza.wydarzenieDao(), baza.wynikDao(), utworzZestawyApi())
        runBlocking {
            val id = repozytorium.zapiszZestaw(0, "Dwa wydarzenia")
            repozytorium.zapiszWydarzenie(id, Wydarzenie(0, "Założenie miasta", -753))
            repozytorium.zapiszWydarzenie(id, Wydarzenie(0, "Lot na Księżyc", 1969))
        }
        ekran.setContent {
            // Test ma własną aktywność, a polską odmianę liczebników ustawia MainActivity.
            DeviceConfigurationOverride(DeviceConfigurationOverride.Locales(LocaleList("pl"))) {
                Motyw { Nawigacja(repozytorium, Walidator(biezacyRok = 2026)) }
            }
        }
    }

    @After
    fun zamknijBaze() = baza.close()

    @Test
    fun bezblednaGraKonczySieEkranemWynikuZRekordem() {
        kliknij("Dwa wydarzenia")
        kliknij("Pojedynek")
        repeat(10) { numer ->
            kliknij("Założenie miasta")
            poczekajNa("753 p.n.e.")
            kliknij(if (numer < 9) "Dalej" else "Zobacz wynik")
        }
        poczekajNa("170 punktów")
        ekran.onNodeWithText("Brawo, nowy rekord!").assertIsDisplayed()
        ekran.onNodeWithText("Zagraj jeszcze raz").assertIsDisplayed()
    }

    @Test
    fun dwaSzybkieDotknieciaStrzalkiCofajaTylkoOJedenEkran() {
        kliknij("Dwa wydarzenia")
        kliknij("Dodaj wydarzenie")
        poczekajNa("Nowe wydarzenie")
        ekran.onNodeWithContentDescription("Wstecz").performTouchInput { doubleClick() }
        poczekajNa("Wybierz grę")
        ekran.onNodeWithText("W co dziś zagramy?").assertDoesNotExist()
    }

    private fun kliknij(tekst: String) {
        poczekajNa(tekst)
        ekran.onNodeWithText(tekst).performClick()
        ekran.waitForIdle()
    }

    private fun poczekajNa(tekst: String) = ekran.waitUntil(timeoutMillis = 5_000) {
        runCatching { ekran.onNodeWithText(tekst).assertIsDisplayed() }.isSuccess
    }
}
