package pl.merito.gorny.cobylopierwsze.domena

import kotlin.random.Random

/** Kolejne wydarzenia trzeba wstawić we właściwe miejsce na osi. Trzeci błąd kończy grę. */
class WstawNaOs(
    private val wydarzenia: List<Wydarzenie>,
    override val los: Random,
) : TrybGry(liczbaRund = wydarzenia.size - 1), Losujacy, Punktowany {

    private var os = wylosuj(wydarzenia, 1)
    private var nowe = wylosujNowe()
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
        nowe = wylosujNowe()
    }

    private fun wylosujNowe() = wylosuj(wydarzenia - os.toSet(), 1)
}
