package pl.merito.gorny.cobylopierwsze.domena

import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

/** Pilnuje nazw pól, na które umówiły się serwis i aplikacja. */
class JsonTest {
    @Test
    fun `lista zestawow`() {
        val zestaw = Json.decodeFromString<ZestawNaLiscie>("""{"id":7,"nazwa":"Kosmos","liczbaWydarzen":15}""")

        assertEquals(7L, zestaw.id)
        assertEquals("Kosmos", zestaw.nazwa)
        assertEquals(15, zestaw.liczbaWydarzen)
        assertEquals("""{"id":7,"nazwa":"Kosmos","liczbaWydarzen":15}""", Json.encodeToString(zestaw))
    }

    @Test
    fun `zestaw z wydarzeniami, ciekawostka jest opcjonalna`() {
        val json = """{"id":7,"nazwa":"Kosmos","wydarzenia":[""" +
            """{"id":1,"nazwa":"Sputnik","rok":1957,"ciekawostka":"Ważył 84 kg."},{"id":2,"nazwa":"Almagest","rok":150}]}"""
        val zestaw = Json.decodeFromString<ZestawZWydarzeniami>(json)
        val (sputnik, almagest) = zestaw.wydarzenia

        assertEquals(7L, zestaw.id)
        assertEquals("Kosmos", zestaw.nazwa)
        assertEquals(1L, sputnik.id)
        assertEquals("Sputnik", sputnik.nazwa)
        assertEquals("Ważył 84 kg.", sputnik.ciekawostka)
        assertEquals("", almagest.ciekawostka)
        assertEquals(json, Json.encodeToString(zestaw))
    }
}
