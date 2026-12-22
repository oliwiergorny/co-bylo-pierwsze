package pl.merito.gorny.cobylopierwsze.ui.wynik

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.map
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.dane.WynikEntity
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.ui.wspolne.jakoStan

data class StanWyniku(
    val punkty: Int,
    val rekord: Int,
    val nowyRekord: Boolean,
    val poprzednie: List<WynikEntity>,
)

class WynikViewModel(
    repozytorium: Repozytorium,
    zestawId: Long,
    tryb: RodzajTrybu,
    private val wynikId: Long,
) : ViewModel() {

    val stan = jakoStan(repozytorium.wyniki(zestawId, tryb).map(::podsumuj))

    private fun podsumuj(gry: List<WynikEntity>): StanWyniku {
        val punkty = gry.first { it.id == wynikId }.punkty
        val poprzednie = gry.filter { it.id < wynikId }
        val dawnyRekord = poprzednie.maxOfOrNull { it.punkty } ?: 0
        return StanWyniku(punkty, maxOf(punkty, dawnyRekord), punkty > dawnyRekord, poprzednie)
    }
}
