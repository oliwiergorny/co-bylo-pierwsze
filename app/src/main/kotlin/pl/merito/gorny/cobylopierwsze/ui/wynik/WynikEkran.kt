package pl.merito.gorny.cobylopierwsze.ui.wynik

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.dane.WynikEntity
import pl.merito.gorny.cobylopierwsze.ui.motyw.Zolty
import pl.merito.gorny.cobylopierwsze.ui.wspolne.EkranZTytulem
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Karta
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Maskotka
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun WynikEkran(viewModel: WynikViewModel, onWstecz: () -> Unit, onJeszczeRaz: () -> Unit) {
    val stan by viewModel.stan.collectAsStateWithLifecycle()

    EkranZTytulem(
        tytul = stringResource(R.string.wynik),
        onWstecz = onWstecz,
        dol = { GlownyPrzycisk(R.string.zagraj_jeszcze_raz, onJeszczeRaz) },
    ) { marginesy ->
        stan?.let { Podsumowanie(it, Modifier.padding(marginesy)) }
    }
}

@Composable
private fun Podsumowanie(stan: StanWyniku, modifier: Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { Punkty(stan.punkty) }
        item { InformacjaORekordzie(stan) }
        item {
            Text(
                stringResource(if (stan.poprzednie.isEmpty()) R.string.pierwsza_gra else R.string.poprzednie_gry),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
        items(stan.poprzednie, key = { it.id }) { PoprzedniaGra(it) }
    }
}

@Composable
private fun Punkty(punkty: Int) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Maskotka(140.dp)
        Text(pluralStringResource(R.plurals.liczba_punktow, punkty, punkty), style = MaterialTheme.typography.displayMedium)
    }
}

@Composable
private fun InformacjaORekordzie(stan: StanWyniku) {
    if (stan.nowyRekord) {
        Karta(kolor = Zolty) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.ikona_gwiazda), contentDescription = null)
                Text(stringResource(R.string.nowy_rekord), style = MaterialTheme.typography.titleLarge)
            }
        }
    } else {
        Karta { Text(stringResource(R.string.twoj_rekord, stan.rekord)) }
    }
}

private val formatDaty = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm")

@Composable
private fun PoprzedniaGra(gra: WynikEntity) {
    Karta {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(formatDaty.format(Instant.ofEpochMilli(gra.zagranoO).atZone(ZoneId.systemDefault())))
            Text(
                pluralStringResource(R.plurals.liczba_punktow, gra.punkty, gra.punkty),
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}
