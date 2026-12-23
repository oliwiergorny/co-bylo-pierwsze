package pl.merito.gorny.cobylopierwsze.serwis

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import kotlin.math.abs

class KatalogZestawowTest {
    private val walidator = Walidator(biezacyRok = 2026)

    @Test
    fun `kazdy zestaw ma co najmniej 30 wydarzen, kazde z innego roku`() {
        KatalogZestawow.zestawy.forEach { zestaw ->
            assertTrue(zestaw.nazwa, zestaw.wydarzenia.size >= 30)
            assertEquals(zestaw.nazwa, zestaw.wydarzenia.size, zestaw.wydarzenia.distinctBy { it.rok }.size)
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
