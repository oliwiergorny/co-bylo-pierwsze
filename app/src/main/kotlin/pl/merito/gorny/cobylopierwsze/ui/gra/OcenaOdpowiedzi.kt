package pl.merito.gorny.cobylopierwsze.ui.gra

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.Ocena
import pl.merito.gorny.cobylopierwsze.domena.Runda
import pl.merito.gorny.cobylopierwsze.ui.motyw.Koralowy
import pl.merito.gorny.cobylopierwsze.ui.motyw.Mietowy
import pl.merito.gorny.cobylopierwsze.ui.motyw.Zolty
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Karta

/** Wspólna dla wszystkich trybów: ocena, a pod nią wydarzenia we właściwej kolejności. */
@Composable
fun OcenaOdpowiedzi(ocena: Ocena, runda: Runda) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp)) {
        item { NaglowekOceny(ocena) }
        item { Text(stringResource(R.string.tak_bylo), modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)) }
        items(ocena.poprawnaKolejnosc, key = { it.id }) { wydarzenie ->
            val zTejRundy = wydarzenie in runda.wydarzenia
            WydarzenieNaOsi(
                wydarzenie = wydarzenie,
                kolor = if (zTejRundy && runda.os.isNotEmpty()) Koralowy else MaterialTheme.colorScheme.surface,
                ciekawostka = zTejRundy,
            )
        }
    }
}

@Composable
private fun NaglowekOceny(ocena: Ocena) {
    val (tekst, ikona, kolor) = when {
        ocena.dobrze -> Triple(stringResource(R.string.swietnie, ocena.punkty), R.drawable.ikona_dobrze, Mietowy)
        ocena.punkty > 0 -> Triple(stringResource(R.string.prawie, ocena.punkty), R.drawable.ikona_gwiazda, Zolty)
        else -> Triple(stringResource(R.string.nie_tym_razem), R.drawable.ikona_zle, Koralowy)
    }
    Karta(kolor = kolor, modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(painterResource(ikona), contentDescription = null, modifier = Modifier.size(32.dp))
            Text(tekst, style = MaterialTheme.typography.headlineMedium)
        }
    }
}
