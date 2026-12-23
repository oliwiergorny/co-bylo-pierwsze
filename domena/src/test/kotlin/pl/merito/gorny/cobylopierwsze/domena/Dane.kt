package pl.merito.gorny.cobylopierwsze.domena

/** Wydarzenia z podanych lat, z id od 1. */
fun zLat(vararg lata: Int): List<Wydarzenie> =
    lata.mapIndexed { i, rok -> Wydarzenie(id = i + 1L, nazwa = "Wydarzenie ${i + 1}", rok = rok) }

fun poKolei(wydarzenia: List<Wydarzenie>) = wydarzenia.sortedBy { it.rok }

fun najmniejszyOdstep(wydarzenia: List<Wydarzenie>) =
    poKolei(wydarzenia).zipWithNext { a, b -> b.rok - a.rok }.min()

fun naOdwrot(wydarzenia: List<Wydarzenie>) = wydarzenia.sortedByDescending { it.rok }
