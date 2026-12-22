package pl.merito.gorny.cobylopierwsze.ui.pobieranie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie
import pl.merito.gorny.cobylopierwsze.ui.wspolne.jakoStan
import retrofit2.HttpException
import java.io.IOException

data class ZestawDoPobrania(val zestaw: ZestawNaLiscie, val pobrany: Boolean, val wToku: Boolean)

sealed interface StanPobierania {
    data object Wczytywanie : StanPobierania
    data object BrakPolaczenia : StanPobierania
    data class Lista(val zestawy: List<ZestawDoPobrania>) : StanPobierania
}

class PobieranieViewModel(private val repozytorium: Repozytorium) : ViewModel() {

    /** To, co wiadomo z sieci. Null w [zestawy] oznacza, że lista się jeszcze wczytuje. */
    private data class ZSerwisu(
        val zestawy: List<ZestawNaLiscie>? = null,
        val wToku: Set<Long> = emptySet(),
        val blad: Boolean = false,
    )

    private val zSerwisu = MutableStateFlow(ZSerwisu())

    val stan = jakoStan(
        combine(zSerwisu, repozytorium.zestawy()) { siec, moje ->
            when {
                siec.blad -> StanPobierania.BrakPolaczenia
                siec.zestawy == null -> StanPobierania.Wczytywanie
                else -> StanPobierania.Lista(
                    siec.zestawy.map { zestaw ->
                        ZestawDoPobrania(zestaw, moje.any { it.nazwa == zestaw.nazwa }, zestaw.id in siec.wToku)
                    },
                )
            }
        },
    )

    init {
        wczytaj()
    }

    fun wczytaj() {
        zSerwisu.value = ZSerwisu()
        polacz { zSerwisu.value = ZSerwisu(repozytorium.zestawyZSerwisu()) }
    }

    fun pobierz(id: Long) {
        if (id in zSerwisu.value.wToku) return
        zSerwisu.update { it.copy(wToku = it.wToku + id) }
        polacz { repozytorium.pobierzZestaw(id) }
    }

    private fun polacz(czynnosc: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                czynnosc()
            } catch (_: IOException) {
                pokazBlad()
            } catch (_: HttpException) {
                pokazBlad()
            } catch (_: SerializationException) {
                pokazBlad()
            }
        }
    }

    private fun pokazBlad() {
        zSerwisu.value = ZSerwisu(blad = true)
    }
}
