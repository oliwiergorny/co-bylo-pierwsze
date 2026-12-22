package pl.merito.gorny.cobylopierwsze.serwis

import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import kotlin.math.abs

class KatalogZestawowTest {
    private val walidator = Walidator(biezacyRok = 2026)

    @Test
    fun `kazdy zestaw ma od 12 do 15 wydarzen oddalonych o co najmniej 3 lata`() {
        KatalogZestawow.zestawy.forEach { zestaw ->
            assertTrue(zestaw.nazwa, zestaw.wydarzenia.size in 12..15)
            val lata = zestaw.wydarzenia.map { it.rok }.sorted()
            assertTrue(zestaw.nazwa, lata.zipWithNext().all { (a, b) -> b - a >= 3 })
        }
    }

    @Test
    fun `kazde wydarzenie spelnia zasady walidacji i ma ciekawostke`() {
        KatalogZestawow.zestawy.flatMap { it.wydarzenia }.forEach {
            assertNull(it.nazwa, walidator.sprawdzNazwe(it.nazwa))
            assertNull(it.nazwa, walidator.sprawdzRok(abs(it.rok).toString(), pne = it.rok < 0))
            assertNull(it.nazwa, walidator.sprawdzCiekawostke(it.ciekawostka))
            assertTrue(it.nazwa, it.ciekawostka.isNotEmpty())
        }
    }
}
