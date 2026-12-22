package pl.merito.gorny.cobylopierwsze.ui.szczegoly

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.formatujRok
import pl.merito.gorny.cobylopierwsze.ui.wspolne.EkranZTytulem
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Karta
import pl.merito.gorny.cobylopierwsze.ui.wspolne.KomunikatZMaskotka
import pl.merito.gorny.cobylopierwsze.ui.wspolne.OknoPotwierdzenia
import pl.merito.gorny.cobylopierwsze.ui.wspolne.PrzyciskIkona
import pl.merito.gorny.cobylopierwsze.ui.wspolne.wyglad

@Composable
fun SzczegolyEkran(
    viewModel: SzczegolyViewModel,
    onWstecz: () -> Unit,
    onGra: (RodzajTrybu) -> Unit,
    onEdytujZestaw: () -> Unit,
    onWydarzenie: (Long) -> Unit,
    onNoweWydarzenie: () -> Unit,
) {
    val stan by viewModel.stan.collectAsStateWithLifecycle()
    var pytanieOKosz by rememberSaveable { mutableStateOf(false) }

    EkranZTytulem(
        tytul = stan?.nazwa.orEmpty(),
        onWstecz = onWstecz,
        akcje = {
            PrzyciskIkona(R.drawable.ikona_edytuj, stringResource(R.string.edytuj_zestaw), onEdytujZestaw)
            PrzyciskIkona(R.drawable.ikona_kosz, stringResource(R.string.przenies_do_kosza), { pytanieOKosz = true })
        },
        dol = { GlownyPrzycisk(R.string.dodaj_wydarzenie, onNoweWydarzenie) },
    ) { marginesy ->
        stan?.let { TrescZestawu(it, onGra, onWydarzenie, Modifier.padding(marginesy)) }
    }

    if (pytanieOKosz) {
        OknoPotwierdzenia(
            tytul = stringResource(R.string.do_kosza_pytanie),
            tresc = stringResource(R.string.do_kosza_opis),
            potwierdz = R.string.przenies_do_kosza,
            onPotwierdz = { viewModel.przeniesDoKosza(onWstecz) },
            onAnuluj = { pytanieOKosz = false },
        )
    }
}

@Composable
private fun TrescZestawu(
    stan: StanSzczegolow,
    onGra: (RodzajTrybu) -> Unit,
    onWydarzenie: (Long) -> Unit,
    modifier: Modifier,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { Naglowek(R.string.wybierz_gre) }
        items(stan.tryby, key = { it.rodzaj }) { karta -> KartaTrybuGry(karta, onClick = { onGra(karta.rodzaj) }) }
        item { Naglowek(R.string.wydarzenia) }
        if (stan.wydarzenia.isEmpty()) item { KomunikatZMaskotka(R.string.brak_wydarzen) }
        items(stan.wydarzenia, key = { it.id }) { wydarzenie ->
            KartaWydarzenia(wydarzenie, onClick = { onWydarzenie(wydarzenie.id) })
        }
    }
}

@Composable
private fun Naglowek(tekst: Int) {
    Text(stringResource(tekst), style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(top = 8.dp))
}

@Composable
private fun KartaTrybuGry(karta: KartaTrybu, onClick: () -> Unit) {
    val wyglad = karta.rodzaj.wyglad
    val dostepny = karta.ileBrakuje == 0
    Karta(kolor = wyglad.kolor, onClick = onClick, enabled = dostepny) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painterResource(wyglad.ikona),
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .alpha(if (dostepny) 1f else 0.5f),
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(stringResource(wyglad.nazwa), style = MaterialTheme.typography.titleLarge)
                if (dostepny) {
                    Text(stringResource(wyglad.opis))
                } else {
                    Text(pluralStringResource(wyglad.brakuje, karta.ileBrakuje, karta.ileBrakuje))
                }
                karta.rekord?.let { Text(stringResource(R.string.rekord, it), fontWeight = FontWeight.Bold) }
            }
        }
    }
}

@Composable
private fun KartaWydarzenia(wydarzenie: Wydarzenie, onClick: () -> Unit) {
    Karta(onClick = onClick) {
        Text(
            formatujRok(wydarzenie.rok),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(wydarzenie.nazwa, style = MaterialTheme.typography.titleMedium)
    }
}
