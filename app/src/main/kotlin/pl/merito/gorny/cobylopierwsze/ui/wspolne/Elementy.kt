package pl.merito.gorny.cobylopierwsze.ui.wspolne

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import pl.merito.gorny.cobylopierwsze.R

/** Układ każdego ekranu poza startem: tytuł ze strzałką wstecz i jedna główna czynność na dole. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranZTytulem(
    tytul: String,
    onWstecz: () -> Unit,
    akcje: @Composable RowScope.() -> Unit = {},
    dol: @Composable () -> Unit = {},
    tresc: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        tytul,
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = { PrzyciskIkona(R.drawable.ikona_wstecz, stringResource(R.string.wstecz), onWstecz) },
                actions = akcje,
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
            )
        },
        bottomBar = dol,
        content = tresc,
    )
}

@Composable
fun PrzyciskIkona(@DrawableRes ikona: Int, opis: String, onClick: () -> Unit, enabled: Boolean = true) {
    IconButton(onClick = onClick, enabled = enabled) {
        Icon(painterResource(ikona), contentDescription = opis)
    }
}

/** Szeroki przycisk na dole ekranu. */
@Composable
fun GlownyPrzycisk(@StringRes tekst: Int, onClick: () -> Unit, enabled: Boolean = true) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom))
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .heightIn(min = 60.dp),
    ) {
        Text(stringResource(tekst), textAlign = TextAlign.Center)
    }
}

@Composable
fun DodatkowyPrzycisk(
    @StringRes tekst: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes ikona: Int? = null,
    enabled: Boolean = true,
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        modifier = modifier.heightIn(min = 52.dp),
    ) {
        ikona?.let { Icon(painterResource(it), contentDescription = null, modifier = Modifier.padding(end = 8.dp)) }
        Text(stringResource(tekst), textAlign = TextAlign.Center)
    }
}

/** Zaokrąglona karta. Z [onClick] cała karta działa jak przycisk. */
@Composable
fun Karta(
    modifier: Modifier = Modifier,
    kolor: Color = MaterialTheme.colorScheme.surface,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    tresc: @Composable ColumnScope.() -> Unit,
) {
    val dotyk = onClick?.let { Modifier.clickable(enabled = enabled, role = Role.Button, onClick = it) } ?: Modifier
    Surface(modifier = modifier.fillMaxWidth(), shape = MaterialTheme.shapes.large, color = kolor) {
        Column(dotyk.padding(20.dp), verticalArrangement = Arrangement.spacedBy(4.dp), content = tresc)
    }
}

@Composable
fun Maskotka(rozmiar: Dp) {
    Image(painterResource(R.drawable.maskotka), contentDescription = null, modifier = Modifier.size(rozmiar))
}

/** Maskotka z krótkim tekstem, np. gdy lista jest pusta. */
@Composable
fun KomunikatZMaskotka(@StringRes tekst: Int, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Maskotka(120.dp)
        Text(stringResource(tekst), textAlign = TextAlign.Center, modifier = Modifier.width(300.dp))
    }
}

@Composable
fun OknoPotwierdzenia(
    tytul: String,
    tresc: String,
    @StringRes potwierdz: Int,
    onPotwierdz: () -> Unit,
    onAnuluj: () -> Unit,
    @StringRes anuluj: Int = R.string.anuluj,
) {
    AlertDialog(
        onDismissRequest = onAnuluj,
        title = { Text(tytul) },
        text = { Text(tresc, style = MaterialTheme.typography.bodyLarge) },
        confirmButton = { TextButton(onPotwierdz) { Text(stringResource(potwierdz)) } },
        dismissButton = { TextButton(onAnuluj) { Text(stringResource(anuluj)) } },
    )
}
