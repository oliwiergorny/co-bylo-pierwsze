package pl.merito.gorny.cobylopierwsze.domena

object ZasadyPunktacji {
    const val PYTANIA_W_POJEDYNKU = 10
    const val RUNDY_SERII = 3
    const val WYDARZENIA_W_SERII = 5
    const val RUNDY_NA_OSI = 10
    const val ZYCIA = 3
    const val PUNKTY_ZA_TRAFIENIE = 10

    private const val DODATEK_ZA_SERIE = 2
    private const val MAKS_PUNKTY_ZA_TRAFIENIE = 20

    /** [seria] to liczba dobrych odpowiedzi tuż przed tą odpowiedzią. */
    fun punktyZaSerie(seria: Int): Int =
        minOf(PUNKTY_ZA_TRAFIENIE + seria * DODATEK_ZA_SERIE, MAKS_PUNKTY_ZA_TRAFIENIE)
}
