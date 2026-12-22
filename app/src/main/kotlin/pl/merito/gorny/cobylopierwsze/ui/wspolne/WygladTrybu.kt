package pl.merito.gorny.cobylopierwsze.ui.wspolne

import androidx.annotation.DrawableRes
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.ui.motyw.Koralowy
import pl.merito.gorny.cobylopierwsze.ui.motyw.Mietowy
import pl.merito.gorny.cobylopierwsze.ui.motyw.Zolty

data class WygladTrybu(
    @param:StringRes val nazwa: Int,
    @param:StringRes val opis: Int,
    @param:StringRes val postep: Int,
    @param:DrawableRes val ikona: Int,
    val kolor: Color,
    @param:PluralsRes val brakuje: Int = R.plurals.brakuje_wydarzen,
)

val RodzajTrybu.wyglad: WygladTrybu
    get() = when (this) {
        RodzajTrybu.POJEDYNEK -> WygladTrybu(
            nazwa = R.string.pojedynek,
            opis = R.string.pojedynek_opis,
            postep = R.string.pytanie_z,
            ikona = R.drawable.ikona_pojedynek,
            kolor = Zolty,
            brakuje = R.plurals.brakuje_z_innego_roku,
        )
        RodzajTrybu.ULOZ_SERIE -> WygladTrybu(
            nazwa = R.string.uloz_serie,
            opis = R.string.uloz_serie_opis,
            postep = R.string.runda_z,
            ikona = R.drawable.ikona_seria,
            kolor = Mietowy,
        )
        RodzajTrybu.WSTAW_NA_OS -> WygladTrybu(
            nazwa = R.string.wstaw_na_os,
            opis = R.string.wstaw_na_os_opis,
            postep = R.string.wydarzenie_z,
            ikona = R.drawable.ikona_os,
            kolor = Koralowy,
        )
    }
