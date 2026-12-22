package pl.merito.gorny.cobylopierwsze.ui.szczegoly

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.ui.wspolne.jakoStan

data class KartaTrybu(val rodzaj: RodzajTrybu, val ileBrakuje: Int, val rekord: Int?)

data class StanSzczegolow(val nazwa: String, val wydarzenia: List<Wydarzenie>, val tryby: List<KartaTrybu>)

class SzczegolyViewModel(
    private val repozytorium: Repozytorium,
    private val zestawId: Long,
) : ViewModel() {

    val stan = jakoStan(
        combine(
            repozytorium.nazwaZestawu(zestawId),
            repozytorium.wydarzenia(zestawId),
            repozytorium.rekordy(zestawId),
        ) { nazwa, wydarzenia, rekordy ->
            StanSzczegolow(
                nazwa = nazwa.orEmpty(),
                wydarzenia = wydarzenia,
                tryby = RodzajTrybu.entries.map { rodzaj ->
                    KartaTrybu(rodzaj, rodzaj.ileBrakuje(wydarzenia), rekordy.find { it.tryb == rodzaj }?.punkty)
                },
            )
        },
    )

    fun przeniesDoKosza(poPrzeniesieniu: () -> Unit) {
        viewModelScope.launch {
            repozytorium.przeniesDoKosza(zestawId)
            poPrzeniesieniu()
        }
    }
}
