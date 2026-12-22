package pl.merito.gorny.cobylopierwsze.domena

enum class BladPola {
    NAZWA_DLUGOSC,
    ROK_NIE_LICZBA,
    ROK_ZERO,
    ROK_ZA_WCZESNY,
    ROK_Z_PRZYSZLOSCI,
    CIEKAWOSTKA_ZA_DLUGA,
}

/** Każda metoda zwraca błąd albo null, gdy pole jest poprawne. */
class Walidator(private val biezacyRok: Int) {

    fun sprawdzNazwe(nazwa: String): BladPola? =
        if (nazwa.trim().length in DLUGOSC_NAZWY) null else BladPola.NAZWA_DLUGOSC

    fun sprawdzRok(tekst: String, pne: Boolean): BladPola? {
        val rok = odczytajRok(tekst, pne) ?: return BladPola.ROK_NIE_LICZBA
        return when {
            rok == 0 -> BladPola.ROK_ZERO
            rok < NAJWCZESNIEJSZY_ROK -> BladPola.ROK_ZA_WCZESNY
            rok > biezacyRok -> BladPola.ROK_Z_PRZYSZLOSCI
            else -> null
        }
    }

    fun sprawdzCiekawostke(ciekawostka: String): BladPola? =
        if (ciekawostka.trim().length <= MAKS_CIEKAWOSTKA) null else BladPola.CIEKAWOSTKA_ZA_DLUGA

    companion object {
        val DLUGOSC_NAZWY = 2..60
        const val MAKS_CIEKAWOSTKA = 200
        const val NAJWCZESNIEJSZY_ROK = -3000
    }
}
