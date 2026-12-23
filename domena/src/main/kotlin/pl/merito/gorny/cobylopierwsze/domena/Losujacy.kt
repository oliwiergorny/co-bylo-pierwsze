package pl.merito.gorny.cobylopierwsze.domena

import kotlin.math.abs
import kotlin.random.Random

/** Kto zna wydarzenia tylko z grubsza, przy takim odstępie nadal ma szansę ustawić je dobrze. */
private const val WYGODNY_ODSTEP_LAT = 10

interface Losujacy {
    val los: Random

    /** Losuje [ile] różnych wydarzeń. Najpierw bierze te, które najrzadziej są na liście [uzyte]. */
    fun wylosuj(pula: List<Wydarzenie>, ile: Int, uzyte: List<Wydarzenie>): List<Wydarzenie> =
        pula.shuffled(los)
            .sortedBy { wydarzenie -> uzyte.count { it == wydarzenie } }
            .take(ile)

    /** Losuje [ile] różnych wydarzeń. Stara się, żeby lata dzieliło [WYGODNY_ODSTEP_LAT], ale może być mniej. */
    fun wylosujOdlegle(pula: List<Wydarzenie>, ile: Int): List<Wydarzenie> {
        val potasowane = pula.shuffled(los)
        return (WYGODNY_ODSTEP_LAT downTo 0).firstNotNullOf { odstep ->
            potasowane.fold(emptyList<Wydarzenie>()) { wybrane, nowe ->
                if (wybrane.all { abs(it.rok - nowe.rok) >= odstep }) wybrane + nowe else wybrane
            }.take(ile).takeIf { it.size == ile }
        }
    }
}
