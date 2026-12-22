package pl.merito.gorny.cobylopierwsze.ui.gra

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Runda
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.ZasadyPunktacji
import pl.merito.gorny.cobylopierwsze.ui.wspolne.EkranZTytulem
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.OknoPotwierdzenia
import pl.merito.gorny.cobylopierwsze.ui.wspolne.wyglad

@Composable
fun GraEkran(viewModel: GraViewModel, rodzaj: RodzajTrybu, onWyjscie: () -> Unit, onKoniec: (Long) -> Unit) {
    val stan by viewModel.stan.collectAsStateWithLifecycle()
    var pytanieOWyjscie by rememberSaveable { mutableStateOf(false) }

    BackHandler { pytanieOWyjscie = true }
    LaunchedEffect(stan?.wynikId) { stan?.wynikId?.let(onKoniec) }

    stan?.let { TrescGry(it, rodzaj, { pytanieOWyjscie = true }, viewModel::odpowiedz, viewModel::dalej) }

    if (pytanieOWyjscie) {
        OknoPotwierdzenia(
            tytul = stringResource(R.string.przerwac_gre),
            tresc = stringResource(R.string.przerwac_gre_opis),
            potwierdz = R.string.przerwij,
            onPotwierdz = onWyjscie,
            onAnuluj = { pytanieOWyjscie = false },
            anuluj = R.string.gram_dalej,
        )
    }
}

@Composable
private fun TrescGry(
    stan: StanGry,
    rodzaj: RodzajTrybu,
    onWstecz: () -> Unit,
    onOdpowiedz: (List<Wydarzenie>) -> Unit,
    onDalej: () -> Unit,
) {
    EkranZTytulem(
        tytul = stringResource(rodzaj.wyglad.nazwa),
        onWstecz = onWstecz,
        akcje = {
            Text(
                pluralStringResource(R.plurals.liczba_punktow, stan.punkty, stan.punkty),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(end = 20.dp),
            )
        },
        dol = {
            if (stan.ocena != null) {
                GlownyPrzycisk(if (stan.ostatniaRunda) R.string.zobacz_wynik else R.string.dalej, onDalej)
            }
        },
    ) { marginesy ->
        Column(
            Modifier
                .padding(marginesy)
                .consumeWindowInsets(marginesy),
        ) {
            Postep(stan.runda, rodzaj)
            AnimatedContent(
                targetState = stan,
                contentKey = { it.runda.numer to (it.ocena == null) },
                label = "runda",
                modifier = Modifier.weight(1f),
            ) { pokazany ->
                val ocena = pokazany.ocena
                if (ocena == null) {
                    Pytanie(rodzaj, pokazany.runda, onOdpowiedz)
                } else {
                    OcenaOdpowiedzi(ocena, pokazany.runda)
                }
            }
        }
    }
}

@Composable
private fun Pytanie(rodzaj: RodzajTrybu, runda: Runda, onOdpowiedz: (List<Wydarzenie>) -> Unit) =
    when (rodzaj) {
        RodzajTrybu.POJEDYNEK -> PytaniePojedynku(runda, onOdpowiedz)
        RodzajTrybu.ULOZ_SERIE -> PytanieSerii(runda, onOdpowiedz)
        RodzajTrybu.WSTAW_NA_OS -> PytanieOsi(runda, onOdpowiedz)
    }

@Composable
private fun Postep(runda: Runda, rodzaj: RodzajTrybu) {
    Column(
        modifier = Modifier.padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(stringResource(rodzaj.wyglad.postep, runda.numer, runda.liczbaRund))
            runda.seria?.let { Text(stringResource(R.string.seria_dobrych, it)) }
            runda.zycia?.let { Zycia(it) }
        }
        LinearProgressIndicator(
            progress = { runda.numer.toFloat() / runda.liczbaRund },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp),
        )
    }
}

@Composable
private fun Zycia(zycia: Int) {
    val opis = pluralStringResource(R.plurals.zostaly_zycia, zycia, zycia)
    Row(Modifier.clearAndSetSemantics { contentDescription = opis }) {
        repeat(ZasadyPunktacji.ZYCIA) { numer ->
            Icon(
                painterResource(if (numer < zycia) R.drawable.ikona_serce else R.drawable.ikona_serce_puste),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
            )
        }
    }
}
