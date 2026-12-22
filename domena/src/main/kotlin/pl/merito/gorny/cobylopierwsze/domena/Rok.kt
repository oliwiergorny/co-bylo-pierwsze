package pl.merito.gorny.cobylopierwsze.domena

/** Lata p.n.e. są zapisane jako liczby ujemne. */
fun formatujRok(rok: Int): String = if (rok < 0) "${-rok} p.n.e." else rok.toString()

/** Użytkownik wpisuje rok bez znaku, a erę wybiera przełącznikiem. */
fun odczytajRok(tekst: String, pne: Boolean): Int? {
    val rok = tekst.trim().toIntOrNull()?.takeIf { it >= 0 } ?: return null
    return if (pne) -rok else rok
}
