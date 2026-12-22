package pl.merito.gorny.cobylopierwsze.ui.kosz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.ui.wspolne.jakoStan

class KoszViewModel(private val repozytorium: Repozytorium) : ViewModel() {
    val zestawy = jakoStan(repozytorium.kosz())

    fun przywroc(id: Long) {
        viewModelScope.launch { repozytorium.przywroc(id) }
    }

    fun usunNaStale(id: Long) {
        viewModelScope.launch { repozytorium.usunNaStale(id) }
    }
}
