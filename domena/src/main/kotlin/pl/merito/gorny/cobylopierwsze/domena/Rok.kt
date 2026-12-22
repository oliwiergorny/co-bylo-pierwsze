package pl.merito.gorny.cobylopierwsze.domena

/** Lata p.n.e. są zapisane jako liczby ujemne. */
fun formatujRok(rok: Int): String = if (rok < 0) "${-rok} p.n.e." else rok.toString()
