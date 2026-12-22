package pl.merito.gorny.cobylopierwsze.ui.gra

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.domena.Ocena
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Runda
import pl.merito.gorny.cobylopierwsze.domena.TrybGry
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import kotlin.random.Random

/** [ocena] pojawia się po odpowiedzi, a [wynikId] po zapisaniu skończonej gry. */
data class StanGry(
    val runda: Runda,
    val punkty: Int,
    val ostatniaRunda: Boolean,
    val ocena: Ocena? = null,
    val wynikId: Long? = null,
)

/** Zna tylko wspólny typ [TrybGry], więc obsługuje każdy tryb tak samo. */
class GraViewModel(
    private val repozytorium: Repozytorium,
    private val zestawId: Long,
    private val rodzaj: RodzajTrybu,
    los: Random = Random.Default,
) : ViewModel() {

    private lateinit var gra: TrybGry
    private var zapisWyniku: Job? = null

    private val _stan = MutableStateFlow<StanGry?>(null)
    val stan = _stan.asStateFlow()

    init {
        viewModelScope.launch {
            gra = rodzaj.utworz(repozytorium.wydarzenia(zestawId).first(), los)
            pokaz(ocena = null)
        }
    }

    fun odpowiedz(kolejnosc: List<Wydarzenie>) {
        if (czekaNaOdpowiedz()) pokaz(gra.odpowiedz(kolejnosc))
    }

    fun dalej() {
        when {
            czekaNaOdpowiedz() -> return
            gra.ostatniaRunda -> zapiszWynik()
            else -> {
                gra.nastepnaRunda()
                pokaz(ocena = null)
            }
        }
    }

    private fun czekaNaOdpowiedz() = stan.value?.ocena == null

    private fun pokaz(ocena: Ocena?) {
        _stan.value = StanGry(gra.runda, gra.punkty, gra.ostatniaRunda, ocena)
    }

    private fun zapiszWynik() {
        if (zapisWyniku != null) return
        zapisWyniku = viewModelScope.launch {
            val wynikId = repozytorium.zapiszWynik(zestawId, rodzaj, gra.punkty)
            _stan.update { it?.copy(wynikId = wynikId) }
        }
    }
}
