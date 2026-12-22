package pl.merito.gorny.cobylopierwsze.domena

import kotlin.random.Random

interface Losujacy {
    val los: Random

    /** Losuje [ile] różnych wydarzeń. Najpierw bierze te, które najrzadziej są na liście [uzyte]. */
    fun wylosuj(pula: List<Wydarzenie>, ile: Int, uzyte: List<Wydarzenie> = emptyList()): List<Wydarzenie> =
        pula.shuffled(los)
            .sortedBy { wydarzenie -> uzyte.count { it == wydarzenie } }
            .take(ile)
}
