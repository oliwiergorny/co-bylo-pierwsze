package pl.merito.gorny.cobylopierwsze.dane

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie

/** Trzy tabele w pamięci, żeby testować repozytorium i ViewModele bez Androida. */
class FakeBaza {
    private val zestawy = MutableStateFlow(emptyList<ZestawEntity>())
    private val wydarzenia = MutableStateFlow(emptyList<WydarzenieEntity>())
    private val wyniki = MutableStateFlow(emptyList<WynikEntity>())

    val zestawDao = object : ZestawDao {
        override fun aktywne() = lista { it.usunietoO == null }
        override fun wKoszu() = lista { it.usunietoO != null }
        override fun nazwa(id: Long) = zestawy.map { lista -> lista.find { it.id == id }?.nazwa }

        override suspend fun dodaj(zestaw: ZestawEntity): Long {
            val id = zestawy.value.size + 1L
            zestawy.update { it + zestaw.copy(id = id) }
            return id
        }

        override suspend fun dodajWydarzenia(wydarzenia: List<WydarzenieEntity>) =
            wydarzenia.forEach { wydarzenieDao.zapisz(it) }

        override suspend fun zmienNazwe(id: Long, nazwa: String) = zmien(id) { it.copy(nazwa = nazwa) }
        override suspend fun ustawUsunietoO(id: Long, usunietoO: Long?) = zmien(id) { it.copy(usunietoO = usunietoO) }
        override suspend fun usunNaStale(id: Long) =
            zestawy.update { lista -> lista.filterNot { it.id == id && it.usunietoO != null } }

        private fun zmien(id: Long, zmiana: (ZestawEntity) -> ZestawEntity) =
            zestawy.update { lista -> lista.map { if (it.id == id) zmiana(it) else it } }

        private fun lista(warunek: (ZestawEntity) -> Boolean): Flow<List<ZestawNaLiscie>> =
            combine(zestawy, wydarzenia) { z, w ->
                z.filter(warunek).map { ZestawNaLiscie(it.id, it.nazwa, w.count { w -> w.zestawId == it.id }) }
            }
    }

    val wydarzenieDao: WydarzenieDao = object : WydarzenieDao {
        override fun zZestawu(zestawId: Long) = wydarzenia.map { lista ->
            lista.filter { it.zestawId == zestawId }.map { it.jakWydarzenie() }.sortedBy { it.rok }
        }

        override suspend fun znajdz(id: Long) = wydarzenia.value.find { it.id == id }?.jakWydarzenie()

        override suspend fun zapisz(wydarzenie: WydarzenieEntity) = wydarzenia.update { lista ->
            if (wydarzenie.id == 0L) lista + wydarzenie.copy(id = (lista.maxOfOrNull { it.id } ?: 0) + 1)
            else lista.map { if (it.id == wydarzenie.id) wydarzenie else it }
        }

        override suspend fun usun(id: Long) = wydarzenia.update { lista -> lista.filterNot { it.id == id } }

        private fun WydarzenieEntity.jakWydarzenie() = Wydarzenie(id, nazwa, rok, ciekawostka)
    }

    val wynikDao = object : WynikDao {
        override fun historia(zestawId: Long, tryb: RodzajTrybu) = wyniki.map { lista ->
            lista.filter { it.zestawId == zestawId && it.tryb == tryb }.reversed()
        }

        override fun rekordy(zestawId: Long) = wyniki.map { lista ->
            lista.filter { it.zestawId == zestawId }
                .groupBy { it.tryb }
                .map { (tryb, gry) -> Rekord(tryb, gry.maxOf { it.punkty }) }
        }

        override suspend fun dodaj(wynik: WynikEntity): Long {
            val id = wyniki.value.size + 1L
            wyniki.update { it + wynik.copy(id = id) }
            return id
        }
    }
}
