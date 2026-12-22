package pl.merito.gorny.cobylopierwsze.ui.formularz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.odczytajRok
import pl.merito.gorny.cobylopierwsze.ui.wspolne.DodatkowyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.EkranZTytulem
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.OknoPotwierdzenia
import kotlin.math.abs

@Composable
fun FormularzWydarzeniaEkran(viewModel: FormularzWydarzeniaViewModel, walidator: Walidator, onWstecz: () -> Unit) {
    val wydarzenie by viewModel.wydarzenie.collectAsStateWithLifecycle()
    wydarzenie?.let { poczatkowe ->
        Formularz(
            poczatkowe = poczatkowe,
            walidator = walidator,
            onWstecz = onWstecz,
            onZapisz = { viewModel.zapisz(it, onWstecz) },
            onUsun = { viewModel.usun(onWstecz) },
        )
    }
}

@Composable
private fun Formularz(
    poczatkowe: Wydarzenie,
    walidator: Walidator,
    onWstecz: () -> Unit,
    onZapisz: (Wydarzenie) -> Unit,
    onUsun: () -> Unit,
) {
    val nowe = poczatkowe.id == 0L
    var nazwa by rememberSaveable { mutableStateOf(poczatkowe.nazwa) }
    var rok by rememberSaveable { mutableStateOf(if (nowe) "" else abs(poczatkowe.rok).toString()) }
    var pne by rememberSaveable { mutableStateOf(poczatkowe.rok < 0) }
    var ciekawostka by rememberSaveable { mutableStateOf(poczatkowe.ciekawostka) }

    val bladNazwy = walidator.sprawdzNazwe(nazwa)
    val bladRoku = walidator.sprawdzRok(rok, pne)
    val bladCiekawostki = walidator.sprawdzCiekawostke(ciekawostka)
    val poprawny = listOfNotNull(bladNazwy, bladRoku, bladCiekawostki).isEmpty()

    EkranZTytulem(
        tytul = stringResource(if (nowe) R.string.nowe_wydarzenie else R.string.zmien_wydarzenie),
        onWstecz = onWstecz,
        dol = {
            GlownyPrzycisk(
                tekst = R.string.zapisz,
                onClick = {
                    odczytajRok(rok, pne)?.let { onZapisz(Wydarzenie(poczatkowe.id, nazwa, it, ciekawostka)) }
                },
                enabled = poprawny,
            )
        },
    ) { marginesy ->
        Column(
            modifier = Modifier
                .padding(marginesy)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PoleTekstowe(
                wartosc = nazwa,
                onZmiana = { nazwa = it },
                etykieta = R.string.nazwa_wydarzenia,
                podpowiedz = licznikZnakow(nazwa, Walidator.DLUGOSC_NAZWY.last),
                blad = bladNazwy,
            )
            PoleTekstowe(
                wartosc = rok,
                onZmiana = { rok = it },
                etykieta = R.string.rok,
                podpowiedz = stringResource(R.string.rok_podpowiedz),
                blad = bladRoku,
                klawiatura = KeyboardOptions(keyboardType = KeyboardType.Number),
            )
            PrzelacznikEry(pne, onZmiana = { pne = it })
            PoleTekstowe(
                wartosc = ciekawostka,
                onZmiana = { ciekawostka = it },
                etykieta = R.string.ciekawostka,
                podpowiedz = licznikZnakow(ciekawostka, Walidator.MAKS_CIEKAWOSTKA),
                blad = bladCiekawostki,
                jednaLinia = false,
            )
            if (!nowe) UsuwanieWydarzenia(onUsun)
        }
    }
}

@Composable
private fun PrzelacznikEry(pne: Boolean, onZmiana: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .toggleable(value = pne, role = Role.Switch, onValueChange = onZmiana),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(stringResource(R.string.pne), style = MaterialTheme.typography.bodyLarge)
        Switch(checked = pne, onCheckedChange = null)
    }
}

@Composable
private fun UsuwanieWydarzenia(onUsun: () -> Unit) {
    var pytanie by rememberSaveable { mutableStateOf(false) }
    DodatkowyPrzycisk(
        tekst = R.string.usun_wydarzenie,
        onClick = { pytanie = true },
        modifier = Modifier.fillMaxWidth(),
        ikona = R.drawable.ikona_kosz,
    )
    if (pytanie) {
        OknoPotwierdzenia(
            tytul = stringResource(R.string.usun_wydarzenie_pytanie),
            tresc = stringResource(R.string.usun_wydarzenie_opis),
            potwierdz = R.string.usun,
            onPotwierdz = onUsun,
            onAnuluj = { pytanie = false },
        )
    }
}
