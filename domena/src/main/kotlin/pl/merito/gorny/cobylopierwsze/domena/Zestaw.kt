package pl.merito.gorny.cobylopierwsze.domena

import kotlinx.serialization.Serializable

@Serializable
data class ZestawNaLiscie(
    val id: Long,
    val nazwa: String,
    val liczbaWydarzen: Int,
)

/** Pełny zestaw, który serwis wysyła do aplikacji. */
@Serializable
data class ZestawZWydarzeniami(
    val id: Long,
    val nazwa: String,
    val wydarzenia: List<Wydarzenie>,
)
