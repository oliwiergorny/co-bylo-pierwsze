package pl.merito.gorny.cobylopierwsze.domena

data class Wydarzenie(
    val id: Long,
    val nazwa: String,
    val rok: Int,
    val ciekawostka: String = "",
)
