package pl.merito.gorny.cobylopierwsze.domena

import kotlin.random.Random

/** Kolejne wydarzenia trzeba wstawić we właściwe miejsce na osi. Trzeci błąd kończy grę. */
class WstawNaOs(
    wydarzenia: List<Wydarzenie>,
    override val los: Random,
) : TrybGry(liczbaRund = minOf(wydarzenia.size - 1, ZasadyPunktacji.RUNDY_NA_OSI)), Losujacy, Punktowany {

    private val talia = wylosujOdlegle(wydarzenia, minOf(wydarzenia.size, ZasadyPunktacji.RUNDY_NA_OSI + 1))
    private var os = talia.take(1)
    private var nowe = nastepne()
    private var zycia = ZasadyPunktacji.ZYCIA

    override val ostatniaRunda: Boolean
        get() = zycia == 0 || super.ostatniaRunda

    override fun opiszRunde(numer: Int, liczbaRund: Int) = Runda(numer, liczbaRund, nowe, os, zycia = zycia)

    override fun ocen(kolejnosc: List<Wydarzenie>): Ocena {
        val dobrze = czyPoKolei(kolejnosc)
        if (!dobrze) zycia--
        os = if (dobrze) kolejnosc else kolejnosc.sortedBy { it.rok }
        return Ocena(dobrze, if (dobrze) ZasadyPunktacji.PUNKTY_ZA_TRAFIENIE else 0, os)
    }

    override fun wylosujRunde() {
        nowe = nastepne()
    }

    private fun nastepne() = (talia - os.toSet()).take(1)
}
