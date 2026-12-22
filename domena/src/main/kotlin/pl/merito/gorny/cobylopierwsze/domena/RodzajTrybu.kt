package pl.merito.gorny.cobylopierwsze.domena

import kotlin.random.Random

/** Lista trybów gry. Nowy tryb to nowa klasa i jeden wpis tutaj. */
enum class RodzajTrybu(val utworz: (List<Wydarzenie>, Random) -> TrybGry) {
    POJEDYNEK(::Pojedynek) {
        override fun ileBrakuje(wydarzenia: List<Wydarzenie>) =
            (2 - wydarzenia.distinctBy { it.rok }.size).coerceAtLeast(0)
    },
    ULOZ_SERIE(::UlozSerie),
    WSTAW_NA_OS(::WstawNaOs);

    /** Ile wydarzeń trzeba dodać, żeby dało się zagrać. Zero oznacza, że tryb jest dostępny. */
    open fun ileBrakuje(wydarzenia: List<Wydarzenie>): Int =
        (ZasadyPunktacji.WYDARZENIA_W_SERII - wydarzenia.size).coerceAtLeast(0)
}
