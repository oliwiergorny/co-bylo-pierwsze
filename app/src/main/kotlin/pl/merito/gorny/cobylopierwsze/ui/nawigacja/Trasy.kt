package pl.merito.gorny.cobylopierwsze.ui.nawigacja

import kotlinx.serialization.Serializable
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu

/** Ekrany aplikacji. Pola klas to argumenty nawigacji, a id równe 0 oznacza nowy element. */
@Serializable
data object Start

@Serializable
data class Szczegoly(val zestawId: Long)

@Serializable
data class FormularzZestawu(val zestawId: Long = 0)

@Serializable
data class FormularzWydarzenia(val zestawId: Long, val wydarzenieId: Long = 0)

@Serializable
data class Gra(val zestawId: Long, val tryb: RodzajTrybu)

@Serializable
data class Wynik(val zestawId: Long, val tryb: RodzajTrybu, val wynikId: Long)

@Serializable
data object Kosz

@Serializable
data object Pobieranie
