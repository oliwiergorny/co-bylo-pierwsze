package pl.merito.gorny.cobylopierwsze.ui.gra

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import pl.merito.gorny.cobylopierwsze.R
import pl.merito.gorny.cobylopierwsze.domena.Runda
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.formatujRok
import pl.merito.gorny.cobylopierwsze.ui.motyw.Koralowy
import pl.merito.gorny.cobylopierwsze.ui.motyw.Mietowy
import pl.merito.gorny.cobylopierwsze.ui.motyw.Zolty
import pl.merito.gorny.cobylopierwsze.ui.wspolne.GlownyPrzycisk
import pl.merito.gorny.cobylopierwsze.ui.wspolne.Karta
import pl.merito.gorny.cobylopierwsze.ui.wspolne.PrzyciskIkona

/** Każdy przycisk zajmuje co najmniej tę część wysokości, a przy długim tekście rośnie. */
private const val WYSOKOSC_PRZYCISKU = 0.38f

@Composable
fun PytaniePojedynku(runda: Runda, onOdpowiedz: (List<Wydarzenie>) -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val wysokosc = maxHeight * WYSOKOSC_PRZYCISKU
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(stringResource(R.string.co_bylo_wczesniej), style = MaterialTheme.typography.headlineMedium)
            runda.wydarzenia.forEach { wybrane ->
                PrzyciskWydarzenia(
                    nazwa = wybrane.nazwa,
                    onClick = { onOdpowiedz(listOf(wybrane) + (runda.wydarzenia - wybrane)) },
                    modifier = Modifier.heightIn(min = wysokosc),
                )
            }
        }
    }
}

@Composable
private fun PrzyciskWydarzenia(nazwa: String, onClick: () -> Unit, modifier: Modifier) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        color = Zolty,
        modifier = modifier.fillMaxWidth(),
    ) {
        Box(Modifier.padding(20.dp), contentAlignment = Alignment.Center) {
            Text(nazwa, style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun PytanieSerii(runda: Runda, onOdpowiedz: (List<Wydarzenie>) -> Unit) {
    // Po powrocie z tła gra losuje nowe wydarzenia, a kolejność zapisana dla starych już do nich nie pasuje.
    var kolejnoscId by key(runda.wydarzenia) {
        rememberSaveable { mutableStateOf(runda.wydarzenia.map { it.id }) }
    }
    val kolejnosc = kolejnoscId.map { id -> runda.wydarzenia.first { it.id == id } }
    fun zamien(a: Int, b: Int) {
        kolejnoscId = kolejnoscId.toMutableList().apply { add(b, removeAt(a)) }
    }

    Column(Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item { Text(stringResource(R.string.uloz_instrukcja), style = MaterialTheme.typography.titleLarge) }
            itemsIndexed(kolejnosc, key = { _, wydarzenie -> wydarzenie.id }) { numer, wydarzenie ->
                WydarzenieZeStrzalkami(
                    nazwa = wydarzenie.nazwa,
                    onWyzej = { zamien(numer, numer - 1) }.takeIf { numer > 0 },
                    onNizej = { zamien(numer, numer + 1) }.takeIf { numer < kolejnosc.lastIndex },
                    modifier = Modifier.animateItem(),
                )
            }
        }
        GlownyPrzycisk(R.string.sprawdz, onClick = { onOdpowiedz(kolejnosc) })
    }
}

/** Null zamiast czynności oznacza, że w tę stronę nie da się już przesunąć. */
@Composable
private fun WydarzenieZeStrzalkami(
    nazwa: String,
    onWyzej: (() -> Unit)?,
    onNizej: (() -> Unit)?,
    modifier: Modifier,
) {
    Surface(modifier = modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium, color = Mietowy) {
        Row(Modifier.padding(start = 16.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                nazwa,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 16.dp),
            )
            PrzyciskIkona(
                R.drawable.ikona_w_gore,
                stringResource(R.string.przesun_wyzej, nazwa),
                onClick = onWyzej ?: {},
                enabled = onWyzej != null,
            )
            PrzyciskIkona(
                R.drawable.ikona_w_dol,
                stringResource(R.string.przesun_nizej, nazwa),
                onClick = onNizej ?: {},
                enabled = onNizej != null,
            )
        }
    }
}

@Composable
fun PytanieOsi(runda: Runda, onOdpowiedz: (List<Wydarzenie>) -> Unit) {
    val os = runda.os
    fun wstawNa(miejsce: Int) = onOdpowiedz(os.take(miejsce) + runda.wydarzenia + os.drop(miejsce))

    Column(Modifier.fillMaxSize()) {
        Karta(kolor = Koralowy, modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp)) {
            Text(stringResource(R.string.gdzie_pasuje))
            Text(runda.wydarzenia.single().nazwa, style = MaterialTheme.typography.titleLarge)
        }
        LazyColumn(contentPadding = PaddingValues(20.dp)) {
            itemsIndexed(os, key = { _, wydarzenie -> wydarzenie.id }) { miejsce, wydarzenie ->
                MiejsceNaOsi(stringResource(R.string.wstaw_przed, wydarzenie.nazwa)) { wstawNa(miejsce) }
                WydarzenieNaOsi(wydarzenie)
            }
            item { MiejsceNaOsi(stringResource(R.string.wstaw_na_koncu)) { wstawNa(os.size) } }
        }
    }
}

@Composable
private fun MiejsceNaOsi(opis: String, onClick: () -> Unit) {
    PunktOsi {
        OutlinedButton(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .semantics { contentDescription = opis },
        ) {
            Icon(painterResource(R.drawable.ikona_dodaj), contentDescription = null)
            Text(stringResource(R.string.tutaj), modifier = Modifier.padding(start = 8.dp))
        }
    }
}

/** Wydarzenie na pionowej osi. [kolor] wyróżnia to, które gracz właśnie wstawił. */
@Composable
fun WydarzenieNaOsi(
    wydarzenie: Wydarzenie,
    kolor: Color = MaterialTheme.colorScheme.surface,
    ciekawostka: Boolean = false,
) {
    PunktOsi {
        Karta(kolor = kolor) {
            Text(formatujRok(wydarzenie.rok), style = MaterialTheme.typography.titleLarge)
            Text(wydarzenie.nazwa, style = MaterialTheme.typography.titleMedium)
            if (ciekawostka && wydarzenie.ciekawostka.isNotEmpty()) Text(wydarzenie.ciekawostka)
        }
    }
}

/** Rysuje po lewej linię i kropkę, które kolejne punkty łączą w jedną oś. */
@Composable
private fun PunktOsi(tresc: @Composable () -> Unit) {
    val kolor = MaterialTheme.colorScheme.primary
    Box(
        Modifier
            .drawBehind {
                val x = 8.dp.toPx()
                drawLine(kolor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 4.dp.toPx())
                drawCircle(kolor, radius = 8.dp.toPx(), center = Offset(x, center.y))
            }
            .padding(start = 32.dp, top = 5.dp, bottom = 5.dp),
    ) { tresc() }
}
