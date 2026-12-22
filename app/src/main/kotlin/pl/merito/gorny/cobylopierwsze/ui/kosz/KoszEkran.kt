package pl.merito.gorny.cobylopierwsze.ui.kosz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie
import pl.merito.gorny.cobylopierwsze.ui.wspolne.DodatkowyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.EkranZTytulem
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Karta
import pl.merito.gorny.cobylopierwsze.ui.wspolne.KomunikatZMaskotka
import pl.merito.gorny.cobylopierwsze.ui.wspolne.OknoPotwierdzenia

@Composable
fun KoszEkran(viewModel: KoszViewModel, onWstecz: () -> Unit) {
    val zestawy by viewModel.zestawy.collectAsStateWithLifecycle()

    EkranZTytulem(tytul = stringResource(R.string.kosz), onWstecz = onWstecz) { marginesy ->
        LazyColumn(
            modifier = Modifier.padding(marginesy),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            zestawy?.let { lista ->
                if (lista.isEmpty()) item { KomunikatZMaskotka(R.string.pusty_kosz) }
                items(lista, key = { it.id }) { zestaw ->
                    ZestawWKoszu(
                        zestaw = zestaw,
                        onPrzywroc = { viewModel.przywroc(zestaw.id) },
                        onUsun = { viewModel.usunNaStale(zestaw.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ZestawWKoszu(zestaw: ZestawNaLiscie, onPrzywroc: () -> Unit, onUsun: () -> Unit) {
    var pytanie by rememberSaveable { mutableStateOf(false) }
    Karta {
        Text(zestaw.nazwa, style = MaterialTheme.typography.titleLarge)
        Text(pluralStringResource(R.plurals.liczba_wydarzen, zestaw.liczbaWydarzen, zestaw.liczbaWydarzen))
        Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            DodatkowyPrzycisk(R.string.przywroc, onPrzywroc, Modifier.weight(1f))
            DodatkowyPrzycisk(R.string.usun_na_stale, { pytanie = true }, Modifier.weight(1f))
        }
    }
    if (pytanie) {
        OknoPotwierdzenia(
            tytul = stringResource(R.string.usun_na_stale_pytanie, zestaw.nazwa),
            tresc = stringResource(R.string.usun_na_stale_opis),
            potwierdz = R.string.usun_na_stale,
            onPotwierdz = onUsun,
            onAnuluj = { pytanie = false },
        )
    }
}
