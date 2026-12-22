package pl.merito.gorny.cobylopierwsze.ui.formularz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.ui.wspolne.jakoStan

/** [wydarzenieId] równe 0 oznacza nowe wydarzenie. */
class FormularzWydarzeniaViewModel(
    private val repozytorium: Repozytorium,
    private val zestawId: Long,
    private val wydarzenieId: Long,
) : ViewModel() {

    /** Dane, od których zaczyna formularz. Nowe wydarzenie ma pustą nazwę i rok 0. */
    val wydarzenie = jakoStan(
        flow { emit(repozytorium.wydarzenie(wydarzenieId) ?: Wydarzenie(id = 0, nazwa = "", rok = 0)) },
    )

    private var zapis: Job? = null

    fun zapisz(wydarzenie: Wydarzenie, poZapisie: () -> Unit) =
        wykonajRaz(poZapisie) { repozytorium.zapiszWydarzenie(zestawId, wydarzenie) }

    fun usun(poUsunieciu: () -> Unit) =
        wykonajRaz(poUsunieciu) { repozytorium.usunWydarzenie(wydarzenieId) }

    /** Drugie szybkie dotknięcie przycisku jest ignorowane. */
    private fun wykonajRaz(poWykonaniu: () -> Unit, czynnosc: suspend () -> Unit) {
        if (zapis != null) return
        zapis = viewModelScope.launch {
            czynnosc()
            poWykonaniu()
        }
    }
}
