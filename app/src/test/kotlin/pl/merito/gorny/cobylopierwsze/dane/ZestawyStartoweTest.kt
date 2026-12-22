package pl.merito.gorny.cobylopierwsze.dane

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import kotlin.math.abs

class ZestawyStartoweTest {
    private val zestawy = DodajZestawyStartowe.zestawy

    @Test
    fun `na start sa cztery dziedziny`() {
        assertEquals(listOf("Na rozgrzewkę", "Wynalazki", "Film i muzyka", "Sport"), zestawy.keys.toList())
    }

    @Test
    fun `kazdy zestaw ma od 12 do 15 wydarzen oddalonych o co najmniej 3 lata`() {
        zestawy.forEach { (nazwa, wydarzenia) ->
            assertTrue(nazwa, wydarzenia.size in 12..15)
            assertTrue(nazwa, wydarzenia.map { it.rok }.sorted().zipWithNext().all { (a, b) -> b - a >= 3 })
        }
    }

    @Test
    fun `kazde wydarzenie spelnia zasady walidacji i ma ciekawostke`() {
        val walidator = Walidator(biezacyRok = 2026)
        zestawy.values.flatten().forEach {
            assertNull(it.nazwa, walidator.sprawdzNazwe(it.nazwa))
            assertNull(it.nazwa, walidator.sprawdzRok(abs(it.rok).toString(), pne = it.rok < 0))
            assertNull(it.nazwa, walidator.sprawdzCiekawostke(it.ciekawostka))
            assertTrue(it.nazwa, it.ciekawostka.isNotEmpty())
        }
    }
}
