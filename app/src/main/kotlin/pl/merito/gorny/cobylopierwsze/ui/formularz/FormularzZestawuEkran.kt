package pl.merito.gorny.cobylopierwsze.ui.formularz

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import pl.merito.gorny.cobylopierwsze.ui.wspolne.EkranZTytulem
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk

@Composable
fun FormularzZestawuEkran(
    viewModel: FormularzZestawuViewModel,
    walidator: Walidator,
    onWstecz: () -> Unit,
    onZapisano: (Long) -> Unit,
) {
    val nazwa by viewModel.nazwa.collectAsStateWithLifecycle()
    nazwa?.let { Formularz(it, walidator, onWstecz, onZapisz = { nowa -> viewModel.zapisz(nowa, onZapisano) }) }
}

@Composable
private fun Formularz(
    poczatkowa: String,
    walidator: Walidator,
    onWstecz: () -> Unit,
    onZapisz: (String) -> Unit,
) {
    var nazwa by rememberSaveable { mutableStateOf(poczatkowa) }
    val blad = walidator.sprawdzNazwe(nazwa)

    EkranZTytulem(
        tytul = stringResource(if (poczatkowa.isEmpty()) R.string.nowy_zestaw else R.string.zmien_zestaw),
        onWstecz = onWstecz,
        dol = { GlownyPrzycisk(R.string.zapisz, onClick = { onZapisz(nazwa) }, enabled = blad == null) },
    ) { marginesy ->
        PoleTekstowe(
            wartosc = nazwa,
            onZmiana = { nazwa = it },
            etykieta = R.string.nazwa_zestawu,
            podpowiedz = licznikZnakow(nazwa, Walidator.DLUGOSC_NAZWY.last),
            blad = blad,
            modifier = Modifier
                .padding(marginesy)
                .padding(20.dp),
        )
    }
}
