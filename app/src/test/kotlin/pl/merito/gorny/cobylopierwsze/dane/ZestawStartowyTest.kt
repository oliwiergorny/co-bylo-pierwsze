package pl.merito.gorny.cobylopierwsze.dane

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.Walidator

class ZestawStartowyTest {
    private val wydarzenia = DodajZestawStartowy.wydarzenia

    @Test
    fun `ma od 12 do 15 wydarzen z roznych lat`() {
        assertTrue(wydarzenia.size in 12..15)
        assertEquals(wydarzenia.size, wydarzenia.distinctBy { it.rok }.size)
    }

    @Test
    fun `kazde wydarzenie spelnia zasady walidacji i ma ciekawostke`() {
        val walidator = Walidator(biezacyRok = 2026)
        wydarzenia.forEach {
            assertNull(it.nazwa, walidator.sprawdzNazwe(it.nazwa))
            assertNull(it.nazwa, walidator.sprawdzRok(it.rok.toString(), pne = false))
            assertNull(it.nazwa, walidator.sprawdzCiekawostke(it.ciekawostka))
            assertTrue(it.nazwa, it.ciekawostka.isNotEmpty())
        }
    }
}
