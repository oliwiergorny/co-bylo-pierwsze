package pl.merito.gorny.cobylopierwsze.domena

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WalidatorTest {
    private val walidator = Walidator(biezacyRok = 2026)

    @Test
    fun `nazwa ma od 2 do 60 znakow`() {
        assertEquals(BladPola.NAZWA_DLUGOSC, walidator.sprawdzNazwe("A"))
        assertNull(walidator.sprawdzNazwe("Ab"))
        assertNull(walidator.sprawdzNazwe("a".repeat(60)))
        assertEquals(BladPola.NAZWA_DLUGOSC, walidator.sprawdzNazwe("a".repeat(61)))
    }

    @Test
    fun `spacje na brzegach nazwy sie nie licza`() {
        assertEquals(BladPola.NAZWA_DLUGOSC, walidator.sprawdzNazwe("  A  "))
        assertNull(walidator.sprawdzNazwe(" " + "a".repeat(60) + " "))
    }

    @Test
    fun `rok musi byc liczba calkowita bez znaku`() {
        listOf("", "abc", "19.5", "-5").forEach {
            assertEquals(BladPola.ROK_NIE_LICZBA, walidator.sprawdzRok(it, pne = false))
        }
        assertNull(walidator.sprawdzRok(" 1969 ", pne = false))
    }

    @Test
    fun `rok zero nie istnieje`() {
        assertEquals(BladPola.ROK_ZERO, walidator.sprawdzRok("0", pne = false))
        assertEquals(BladPola.ROK_ZERO, walidator.sprawdzRok("0", pne = true))
        assertNull(walidator.sprawdzRok("1", pne = false))
        assertNull(walidator.sprawdzRok("1", pne = true))
    }

    @Test
    fun `rok naszej ery nie moze byc z przyszlosci`() {
        assertNull(walidator.sprawdzRok("2026", pne = false))
        assertEquals(BladPola.ROK_Z_PRZYSZLOSCI, walidator.sprawdzRok("2027", pne = false))
        assertNull(walidator.sprawdzRok("2027", pne = true))
    }

    @Test
    fun `najwczesniejszy rok to 3000 p n e`() {
        assertNull(walidator.sprawdzRok("3000", pne = true))
        assertEquals(BladPola.ROK_ZA_WCZESNY, walidator.sprawdzRok("3001", pne = true))
    }

    @Test
    fun `ciekawostka moze byc pusta i ma do 200 znakow`() {
        assertNull(walidator.sprawdzCiekawostke(""))
        assertNull(walidator.sprawdzCiekawostke("a".repeat(200)))
        assertEquals(BladPola.CIEKAWOSTKA_ZA_DLUGA, walidator.sprawdzCiekawostke("a".repeat(201)))
    }

    @Test
    fun `rok p n e zamienia sie na liczbe ujemna`() {
        assertEquals(-753, odczytajRok("753", pne = true))
        assertEquals(1410, odczytajRok("1410", pne = false))
        assertEquals(0, odczytajRok("0", pne = true))
        assertNull(odczytajRok("-753", pne = true))
    }
}
