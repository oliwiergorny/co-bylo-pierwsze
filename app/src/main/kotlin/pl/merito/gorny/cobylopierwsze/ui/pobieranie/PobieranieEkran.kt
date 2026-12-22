package pl.merito.gorny.cobylopierwsze.ui.pobieranie

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.ui.motyw.kolorKarty
import pl.merito.gorny.cobylopierwsze.ui.wspolne.EkranZTytulem
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Karta
import pl.merito.gorny.cobylopierwsze.ui.wspolne.KomunikatZMaskotka

@Composable
fun PobieranieEkran(viewModel: PobieranieViewModel, onWstecz: () -> Unit) {
    val stan by viewModel.stan.collectAsStateWithLifecycle()

    EkranZTytulem(
        tytul = stringResource(R.string.zestawy_do_pobrania),
        onWstecz = onWstecz,
        dol = {
            if (stan is StanPobierania.BrakPolaczenia) GlownyPrzycisk(R.string.sprobuj_ponownie, viewModel::wczytaj)
        },
    ) { marginesy ->
        val modifier = Modifier.padding(marginesy)
        when (val obecny = stan) {
            is StanPobierania.Lista -> ListaDoPobrania(obecny.zestawy, viewModel::pobierz, modifier)
            StanPobierania.BrakPolaczenia ->
                KomunikatZMaskotka(R.string.brak_polaczenia, modifier.verticalScroll(rememberScrollState()))
            StanPobierania.Wczytywanie, null -> Wczytywanie(modifier)
        }
    }
}

@Composable
private fun Wczytywanie(modifier: Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
    ) {
        CircularProgressIndicator()
        Text(stringResource(R.string.wczytywanie))
    }
}

@Composable
private fun ListaDoPobrania(zestawy: List<ZestawDoPobrania>, onPobierz: (Long) -> Unit, modifier: Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        itemsIndexed(zestawy, key = { _, pozycja -> pozycja.zestaw.id }) { numer, pozycja ->
            KartaDoPobrania(pozycja, kolorKarty(numer), onPobierz = { onPobierz(pozycja.zestaw.id) })
        }
    }
}

@Composable
private fun KartaDoPobrania(pozycja: ZestawDoPobrania, kolor: Color, onPobierz: () -> Unit) {
    val liczbaWydarzen = pozycja.zestaw.liczbaWydarzen
    Karta(kolor = kolor) {
        Text(pozycja.zestaw.nazwa, style = MaterialTheme.typography.titleLarge)
        Text(pluralStringResource(R.plurals.liczba_wydarzen, liczbaWydarzen, liczbaWydarzen))
        if (pozycja.pobrany) {
            Text(
                stringResource(R.string.pobrany),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 12.dp),
            )
        } else {
            Button(onClick = onPobierz, enabled = !pozycja.wToku, modifier = Modifier.fillMaxWidth()) {
                Icon(painterResource(R.drawable.ikona_pobierz), contentDescription = null)
                Text(stringResource(R.string.pobierz), Modifier.padding(8.dp))
            }
        }
    }
}
