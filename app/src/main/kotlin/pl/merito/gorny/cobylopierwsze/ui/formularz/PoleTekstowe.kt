package pl.merito.gorny.cobylopierwsze.ui.formularz

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.BladPola
import pl.merito.gorny.cobylopierwsze.domena.Walidator

/** Pole sprawdzane na żywo. Błąd widać dopiero, gdy użytkownik zacznie pisać. */
@Composable
fun PoleTekstowe(
    wartosc: String,
    onZmiana: (String) -> Unit,
    @StringRes etykieta: Int,
    podpowiedz: String,
    blad: BladPola?,
    modifier: Modifier = Modifier,
    klawiatura: KeyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
    jednaLinia: Boolean = true,
) {
    var zmienione by rememberSaveable { mutableStateOf(false) }
    val widocznyBlad = blad.takeIf { zmienione }
    OutlinedTextField(
        value = wartosc,
        onValueChange = {
            zmienione = true
            onZmiana(it)
        },
        label = { Text(stringResource(etykieta)) },
        supportingText = { Text(widocznyBlad?.opis() ?: podpowiedz, style = MaterialTheme.typography.bodyMedium) },
        isError = widocznyBlad != null,
        singleLine = jednaLinia,
        keyboardOptions = klawiatura,
        shape = MaterialTheme.shapes.medium,
        modifier = modifier.fillMaxWidth(),
    )
}

@Composable
fun licznikZnakow(tekst: String, limit: Int): String =
    stringResource(R.string.licznik_znakow, tekst.trim().length, limit)

@Composable
private fun BladPola.opis(): String = when (this) {
    BladPola.NAZWA_DLUGOSC ->
        stringResource(R.string.blad_nazwa, Walidator.DLUGOSC_NAZWY.first, Walidator.DLUGOSC_NAZWY.last)
    BladPola.ROK_NIE_LICZBA -> stringResource(R.string.blad_rok_liczba)
    BladPola.ROK_ZERO -> stringResource(R.string.blad_rok_zero)
    BladPola.ROK_ZA_WCZESNY -> stringResource(R.string.blad_rok_za_wczesny, -Walidator.NAJWCZESNIEJSZY_ROK)
    BladPola.ROK_Z_PRZYSZLOSCI -> stringResource(R.string.blad_rok_z_przyszlosci)
    BladPola.CIEKAWOSTKA_ZA_DLUGA -> stringResource(R.string.blad_ciekawostka, Walidator.MAKS_CIEKAWOSTKA)
}
