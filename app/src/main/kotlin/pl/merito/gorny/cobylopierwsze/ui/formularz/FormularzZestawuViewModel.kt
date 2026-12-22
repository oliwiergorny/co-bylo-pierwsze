package pl.merito.gorny.cobylopierwsze.ui.formularz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.ui.wspolne.jakoStan

/** [zestawId] równe 0 oznacza nowy zestaw. */
class FormularzZestawuViewModel(
    private val repozytorium: Repozytorium,
    private val zestawId: Long,
) : ViewModel() {

    val nazwa = jakoStan(repozytorium.nazwaZestawu(zestawId).map { it.orEmpty() })

    private var zapis: Job? = null

    /** Drugie szybkie dotknięcie przycisku nie zapisuje zestawu drugi raz. */
    fun zapisz(nazwa: String, poZapisie: (Long) -> Unit) {
        if (zapis != null) return
        zapis = viewModelScope.launch { poZapisie(repozytorium.zapiszZestaw(zestawId, nazwa)) }
    }
}
