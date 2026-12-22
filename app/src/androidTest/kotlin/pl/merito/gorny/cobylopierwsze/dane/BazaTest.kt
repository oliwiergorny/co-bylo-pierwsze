package pl.merito.gorny.cobylopierwsze.dane

import android.database.sqlite.SQLiteConstraintException
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie

@RunWith(AndroidJUnit4::class)
class BazaTest {
    private lateinit var baza: Baza
    private val zestawy get() = baza.zestawDao()
    private val wydarzenia get() = baza.wydarzenieDao()
    private val wyniki get() = baza.wynikDao()

    @Before
    fun otworz() {
        val kontekst = InstrumentationRegistry.getInstrumentation().targetContext
        baza = Room.inMemoryDatabaseBuilder(kontekst, Baza::class.java).build()
    }

    @After
    fun zamknij() = baza.close()

    @Test
    fun zestawMoznaDodacZmienicIOdczytac() = runBlocking {
        val id = zestawy.dodaj(ZestawEntity(nazwa = "Kosmos"))
        assertEquals("Kosmos", zestawy.nazwa(id).first())
        zestawy.zmienNazwe(id, "Loty w kosmos")
        assertEquals(listOf(ZestawNaLiscie(id, "Loty w kosmos", 0)), zestawy.aktywne().first())
    }

    @Test
    fun wydarzenieMoznaDodacZmienicIUsunac() = runBlocking {
        val zestawId = zestawy.dodaj(ZestawEntity(nazwa = "Kosmos"))
        wydarzenia.zapisz(WydarzenieEntity(zestawId = zestawId, nazwa = "Sputnik", rok = 1958, ciekawostka = ""))
        val dodane = wydarzenia.zZestawu(zestawId).first().single()

        wydarzenia.zapisz(WydarzenieEntity(dodane.id, zestawId, "Sputnik 1", 1957, "Ważył 84 kg"))
        assertEquals(Wydarzenie(dodane.id, "Sputnik 1", 1957, "Ważył 84 kg"), wydarzenia.znajdz(dodane.id))
        assertEquals(1, zestawy.aktywne().first().single().liczbaWydarzen)

        wydarzenia.usun(dodane.id)
        assertNull(wydarzenia.znajdz(dodane.id))
    }

    @Test
    fun wydarzeniaSaPosortowaneOdNajwczesniejszego() = runBlocking {
        val zestawId = zestawy.dodajZWydarzeniami(
            "Starożytność",
            listOf(Wydarzenie(0, "Upadek Rzymu", 476), Wydarzenie(0, "Założenie Rzymu", -753)),
        )
        assertEquals(listOf(-753, 476), wydarzenia.zZestawu(zestawId).first().map { it.rok })
    }

    @Test
    fun zestawWKoszuZachowujeDaneIMoznaGoPrzywrocic() = runBlocking {
        val id = zestawZWydarzeniemIWynikiem()
        zestawy.ustawUsunietoO(id, 1_000L)
        assertTrue(zestawy.aktywne().first().isEmpty())
        assertEquals(id, zestawy.wKoszu().first().single().id)
        assertEquals(1, wydarzenia.zZestawu(id).first().size)
        assertEquals(1, wyniki.historia(id, RodzajTrybu.POJEDYNEK).first().size)

        zestawy.ustawUsunietoO(id, null)
        assertEquals(id, zestawy.aktywne().first().single().id)
        assertTrue(zestawy.wKoszu().first().isEmpty())
    }

    @Test
    fun usuniecieNaStaleUsuwaWydarzeniaIWyniki() = runBlocking {
        val id = zestawZWydarzeniemIWynikiem()
        zestawy.ustawUsunietoO(id, 1_000L)
        zestawy.usunNaStale(id)
        assertTrue(zestawy.wKoszu().first().isEmpty())
        assertTrue(wydarzenia.zZestawu(id).first().isEmpty())
        assertTrue(wyniki.historia(id, RodzajTrybu.POJEDYNEK).first().isEmpty())
    }

    @Test
    fun naStaleUsuwaSieTylkoZestawZKosza() = runBlocking {
        val id = zestawy.dodaj(ZestawEntity(nazwa = "Kosmos"))
        zestawy.usunNaStale(id)
        assertEquals("Kosmos", zestawy.nazwa(id).first())
    }

    @Test
    fun rekordJestOsobnyDlaKazdegoTrybuIZestawu() = runBlocking {
        val id = zestawy.dodaj(ZestawEntity(nazwa = "Kosmos"))
        val inny = zestawy.dodaj(ZestawEntity(nazwa = "Polska"))
        wyniki.dodaj(WynikEntity(zestawId = id, tryb = RodzajTrybu.POJEDYNEK, punkty = 36, zagranoO = 1))
        wyniki.dodaj(WynikEntity(zestawId = id, tryb = RodzajTrybu.POJEDYNEK, punkty = 92, zagranoO = 2))
        wyniki.dodaj(WynikEntity(zestawId = id, tryb = RodzajTrybu.ULOZ_SERIE, punkty = 24, zagranoO = 3))
        wyniki.dodaj(WynikEntity(zestawId = inny, tryb = RodzajTrybu.POJEDYNEK, punkty = 170, zagranoO = 4))
        assertEquals(
            setOf(Rekord(RodzajTrybu.POJEDYNEK, 92), Rekord(RodzajTrybu.ULOZ_SERIE, 24)),
            wyniki.rekordy(id).first().toSet(),
        )
        assertEquals(listOf(92, 36), wyniki.historia(id, RodzajTrybu.POJEDYNEK).first().map { it.punkty })
    }

    @Test
    fun wydarzenieBezZestawuJestOdrzucane() {
        assertThrows(SQLiteConstraintException::class.java) {
            runBlocking { wydarzenia.zapisz(WydarzenieEntity(zestawId = 99, nazwa = "Sierota", rok = 1, ciekawostka = "")) }
        }
    }

    private suspend fun zestawZWydarzeniemIWynikiem(): Long {
        val id = zestawy.dodajZWydarzeniami("Kosmos", listOf(Wydarzenie(0, "Sputnik 1", 1957)))
        wyniki.dodaj(WynikEntity(zestawId = id, tryb = RodzajTrybu.POJEDYNEK, punkty = 36, zagranoO = 1))
        return id
    }
}
