package pl.merito.gorny.cobylopierwsze.dane

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

private const val PLIK = "test-startowy.db"

@RunWith(AndroidJUnit4::class)
class ZestawStartowyBazaTest {
    private val kontekst = InstrumentationRegistry.getInstrumentation().targetContext

    private fun otworz() =
        Room.databaseBuilder(kontekst, Baza::class.java, PLIK).addCallback(DodajZestawStartowy).build()

    @After
    fun posprzataj() {
        kontekst.deleteDatabase(PLIK)
    }

    @Test
    fun nowaBazaMaWynalazkiAleUsunieteNieWracajaPoPonownymOtwarciu() = runBlocking {
        val pierwszeOtwarcie = otworz()
        val zestaw = pierwszeOtwarcie.zestawDao().aktywne().first().single()
        assertEquals("Wynalazki", zestaw.nazwa)
        assertEquals(DodajZestawStartowy.wydarzenia.size, zestaw.liczbaWydarzen)
        pierwszeOtwarcie.zestawDao().ustawUsunietoO(zestaw.id, 1_000L)
        pierwszeOtwarcie.zestawDao().usunNaStale(zestaw.id)
        pierwszeOtwarcie.close()

        val drugieOtwarcie = otworz()
        assertTrue(drugieOtwarcie.zestawDao().aktywne().first().isEmpty())
        drugieOtwarcie.close()
    }
}
