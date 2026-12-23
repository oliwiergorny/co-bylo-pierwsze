package pl.merito.gorny.cobylopierwsze.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import pl.merito.gorny.cobylopierwsze.domena.Runda
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.ui.gra.PytanieSerii

@RunWith(AndroidJUnit4::class)
class PytanieSeriiTest {
    @get:Rule
    val ekran = createComposeRule()

    private val powrot = StateRestorationTester(ekran)
    private var runda = rundaZId(1..5)
    private var odpowiedz = emptyList<Long>()

    private fun rundaZId(numery: IntRange) =
        Runda(1, 3, numery.map { Wydarzenie(it.toLong(), "Wydarzenie $it", 1900 + it) })

    private fun pokazEkran() = powrot.setContent {
        PytanieSerii(runda) { kolejnosc -> odpowiedz = kolejnosc.map { it.id } }
    }

    @Test
    fun poObrocieTelefonuKolejnoscZostaje() {
        pokazEkran()
        ekran.onNodeWithContentDescription("Przesuń niżej: Wydarzenie 1").performClick()
        powrot.emulateSavedInstanceStateRestore()
        ekran.onNodeWithText("Sprawdź").performClick()
        assertEquals(listOf(2L, 1L, 3L, 4L, 5L), odpowiedz)
    }

    /** System zamknął aplikację w tle, więc po powrocie gra wylosowała inne wydarzenia. */
    @Test
    fun poPowrocieZTlaMoznaUlozycNoweWydarzenia() {
        pokazEkran()
        runda = rundaZId(6..10)
        powrot.emulateSavedInstanceStateRestore()
        ekran.onNodeWithText("Wydarzenie 6").assertIsDisplayed()
        ekran.onNodeWithContentDescription("Przesuń niżej: Wydarzenie 6").performClick()
        ekran.onNodeWithText("Sprawdź").performClick()
        assertEquals(listOf(7L, 6L, 8L, 9L, 10L), odpowiedz)
    }
}
