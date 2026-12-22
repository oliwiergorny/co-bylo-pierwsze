package pl.merito.gorny.cobylopierwsze.ui.start

import androidx.lifecycle.ViewModel
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.ui.wspolne.jakoStan

class StartViewModel(repozytorium: Repozytorium) : ViewModel() {
    val zestawy = jakoStan(repozytorium.zestawy())
}
