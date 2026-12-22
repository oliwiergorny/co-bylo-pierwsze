package pl.merito.gorny.cobylopierwsze.serwis

import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.ApplicationTestBuilder
import io.ktor.server.testing.testApplication
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie
import pl.merito.gorny.cobylopierwsze.domena.ZestawZWydarzeniami

class SerwisTest {

    private fun test(sprawdz: suspend ApplicationTestBuilder.() -> Unit) = testApplication {
        application { serwis() }
        sprawdz()
    }

    @Test
    fun `lista ma szesc zestawow z liczba wydarzen`() = test {
        val odpowiedz = client.get("/zestawy")
        assertEquals(HttpStatusCode.OK, odpowiedz.status)
        val zestawy = Json.decodeFromString<List<ZestawNaLiscie>>(odpowiedz.bodyAsText())
        assertEquals((1L..6L).toList(), zestawy.map { it.id })
        assertEquals(
            listOf(
                "Komputery i internet",
                "Historia Polski",
                "Gry komputerowe",
                "Historia świata",
                "Słynne budowle",
                "Książki i bajki",
            ),
            zestawy.map { it.nazwa },
        )
        assertTrue(zestawy.all { it.liczbaWydarzen in 12..15 })
    }

    @Test
    fun `zestaw o podanym id ma swoje wydarzenia i polskie znaki`() = test {
        val odpowiedz = client.get("/zestawy/2")
        assertEquals(HttpStatusCode.OK, odpowiedz.status)
        val zestaw = Json.decodeFromString<ZestawZWydarzeniami>(odpowiedz.bodyAsText())
        assertEquals("Historia Polski", zestaw.nazwa)
        assertEquals(1791, zestaw.wydarzenia.single { it.nazwa == "Konstytucja 3 maja" }.rok)
        assertTrue(zestaw.wydarzenia.any { it.nazwa == "Wybór Jana Pawła II na papieża" })
    }

    @Test
    fun `nieznane id daje 404`() = test {
        assertEquals(HttpStatusCode.NotFound, client.get("/zestawy/999").status)
    }

    @Test
    fun `id niebedace liczba daje 400`() = test {
        assertEquals(HttpStatusCode.BadRequest, client.get("/zestawy/abc").status)
    }
}
