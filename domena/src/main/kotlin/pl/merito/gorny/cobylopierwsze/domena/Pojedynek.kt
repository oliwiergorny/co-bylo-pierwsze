package pl.merito.gorny.cobylopierwsze.domena

import kotlin.math.abs
import kotlin.random.Random

/** Przy tak odległych datach odpowie też ktoś, kto nie zna dokładnych lat. */
private const val LATWA_ROZNICA_LAT = 20

/** Dwa wydarzenia, gracz wskazuje wcześniejsze. */
class Pojedynek(
    private val wydarzenia: List<Wydarzenie>,
    override val los: Random,
) : TrybGry(ZasadyPunktacji.PYTANIA_W_POJEDYNKU), Losujacy, Punktowany {

    private var seria = 0
    private var uzyte = emptyList<Wydarzenie>()
    private var para = wylosujPare()

    override fun opiszRunde(numer: Int, liczbaRund: Int) = Runda(numer, liczbaRund, para, seria = seria)

    override fun ocen(kolejnosc: List<Wydarzenie>): Ocena {
        val dobrze = czyPoKolei(kolejnosc)
        val punkty = if (dobrze) ZasadyPunktacji.punktyZaSerie(seria) else 0
        seria = if (dobrze) seria + 1 else 0
        return Ocena(dobrze, punkty, para.sortedBy { it.rok })
    }

    override fun wylosujRunde() {
        para = wylosujPare()
    }

    private fun wylosujPare(): List<Wydarzenie> {
        val pierwsze = wylosuj(wydarzenia, 1, uzyte)
        val rok = pierwsze.single().rok
        val odlegle = wydarzenia.filter { abs(it.rok - rok) >= LATWA_ROZNICA_LAT }
        val rywale = odlegle.ifEmpty { wydarzenia.filter { it.rok != rok } }
        val bylyRazem = uzyte.chunked(2).filter { pierwsze.single() in it }.flatten()
        val nowi = (rywale - bylyRazem.toSet()).ifEmpty { rywale }
        return (pierwsze + wylosuj(nowi, 1, uzyte)).also { uzyte = uzyte + it }
    }
}
