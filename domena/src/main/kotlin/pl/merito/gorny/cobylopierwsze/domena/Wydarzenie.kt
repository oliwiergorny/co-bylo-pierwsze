package pl.merito.gorny.cobylopierwsze.domena

import kotlinx.serialization.Serializable

@Serializable
data class Wydarzenie(
    val id: Long,
    val nazwa: String,
    val rok: Int,
    val ciekawostka: String = "",
)
