package pl.merito.gorny.cobylopierwsze.domena

/** To, co widzi gracz: [wydarzenia] do ułożenia oraz [os] z wydarzeniami, które już mają swoje miejsce. */
data class Runda(
    val numer: Int,
    val liczbaRund: Int,
    val wydarzenia: List<Wydarzenie>,
    val os: List<Wydarzenie> = emptyList(),
    val seria: Int? = null,
    val zycia: Int? = null,
)

data class Ocena(
    val dobrze: Boolean,
    val punkty: Int,
    val poprawnaKolejnosc: List<Wydarzenie>,
)

/** Wspólny typ wszystkich gier. W każdym trybie odpowiedzią jest proponowana kolejność wydarzeń. */
abstract class TrybGry(private val liczbaRund: Int) {
    private var numerRundy = 1

    var punkty = 0
        private set

    open val ostatniaRunda: Boolean
        get() = numerRundy == liczbaRund

    val runda: Runda
        get() = opiszRunde(numerRundy, liczbaRund)

    fun odpowiedz(kolejnosc: List<Wydarzenie>): Ocena =
        ocen(kolejnosc).also { punkty += it.punkty }

    fun nastepnaRunda() {
        numerRundy++
        wylosujRunde()
    }

    protected abstract fun opiszRunde(numer: Int, liczbaRund: Int): Runda

    protected abstract fun ocen(kolejnosc: List<Wydarzenie>): Ocena

    protected abstract fun wylosujRunde()
}
