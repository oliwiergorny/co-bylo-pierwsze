package pl.merito.gorny.cobylopierwsze.domena

import kotlin.random.Random

/** Pięć wydarzeń do ustawienia po kolei, punkt za każdą dobrze ustawioną parę. */
class UlozSerie(
    private val wydarzenia: List<Wydarzenie>,
    override val los: Random,
) : TrybGry(ZasadyPunktacji.RUNDY_SERII), Losujacy, Punktowany {

    private var seria = wylosujOdlegle(wydarzenia, ZasadyPunktacji.WYDARZENIA_W_SERII)
    private var uzyte = seria

    override fun opiszRunde(numer: Int, liczbaRund: Int) = Runda(numer, liczbaRund, seria)

    override fun ocen(kolejnosc: List<Wydarzenie>) =
        Ocena(czyPoKolei(kolejnosc), dobrePary(kolejnosc), seria.sortedBy { it.rok })

    override fun wylosujRunde() {
        val nieuzyte = wydarzenia - uzyte.toSet()
        seria = if (nieuzyte.size >= ZasadyPunktacji.WYDARZENIA_W_SERII) {
            wylosujOdlegle(nieuzyte, ZasadyPunktacji.WYDARZENIA_W_SERII)
        } else {
            wylosuj(wydarzenia, ZasadyPunktacji.WYDARZENIA_W_SERII, uzyte)
        }
        uzyte = uzyte + seria
    }
}
