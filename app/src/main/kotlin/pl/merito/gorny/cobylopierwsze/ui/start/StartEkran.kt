package pl.merito.gorny.cobylopierwsze.ui.start

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie
import pl.merito.gorny.cobylopierwsze.ui.motyw.kolorKarty
import pl.merito.gorny.cobylopierwsze.ui.wspolne.DodatkowyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Karta
import pl.merito.gorny.cobylopierwsze.ui.wspolne.KomunikatZMaskotka
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Maskotka

@Composable
fun StartEkran(
    viewModel: StartViewModel,
    onZestaw: (Long) -> Unit,
    onNowyZestaw: () -> Unit,
    onPobieranie: () -> Unit,
    onKosz: () -> Unit,
) {
    val zestawy by viewModel.zestawy.collectAsStateWithLifecycle()

    Scaffold(bottomBar = { GlownyPrzycisk(R.string.stworz_zestaw, onNowyZestaw) }) { marginesy ->
        Column(Modifier.padding(marginesy)) {
            Powitanie()
            Box(Modifier.weight(1f)) {
                zestawy?.let { ListaZestawow(it, onZestaw) }
            }
            Row(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                DodatkowyPrzycisk(R.string.pobierz_zestawy, onPobieranie, Modifier.weight(3f), R.drawable.ikona_pobierz)
                DodatkowyPrzycisk(R.string.kosz, onKosz, Modifier.weight(2f), R.drawable.ikona_kosz)
            }
        }
    }
}

@Composable
private fun Powitanie() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Maskotka(88.dp)
        Column {
            Text(stringResource(R.string.powitanie), style = MaterialTheme.typography.bodyLarge)
            Text(stringResource(R.string.w_co_zagramy), style = MaterialTheme.typography.headlineMedium)
        }
    }
}

@Composable
private fun ListaZestawow(zestawy: List<ZestawNaLiscie>, onZestaw: (Long) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (zestawy.isEmpty()) item { KomunikatZMaskotka(R.string.brak_zestawow) }
        itemsIndexed(zestawy, key = { _, zestaw -> zestaw.id }) { numer, zestaw ->
            Karta(kolor = kolorKarty(numer), onClick = { onZestaw(zestaw.id) }) {
                Text(zestaw.nazwa, style = MaterialTheme.typography.titleLarge)
                Text(pluralStringResource(R.plurals.liczba_wydarzen, zestaw.liczbaWydarzen, zestaw.liczbaWydarzen))
            }
        }
    }
}
