package pl.merito.gorny.cobylopierwsze.ui.nawigacja

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import pl.merito.gorny.cobylopierwsze.ui.formularz.FormularzWydarzeniaEkran
import pl.merito.gorny.cobylopierwsze.ui.formularz.FormularzWydarzeniaViewModel
import pl.merito.gorny.cobylopierwsze.ui.formularz.FormularzZestawuEkran
import pl.merito.gorny.cobylopierwsze.ui.formularz.FormularzZestawuViewModel
import pl.merito.gorny.cobylopierwsze.ui.gra.GraEkran
import pl.merito.gorny.cobylopierwsze.ui.gra.GraViewModel
import pl.merito.gorny.cobylopierwsze.ui.kosz.KoszEkran
import pl.merito.gorny.cobylopierwsze.ui.kosz.KoszViewModel
import pl.merito.gorny.cobylopierwsze.ui.pobieranie.PobieranieEkran
import pl.merito.gorny.cobylopierwsze.ui.pobieranie.PobieranieViewModel
import pl.merito.gorny.cobylopierwsze.ui.start.StartEkran
import pl.merito.gorny.cobylopierwsze.ui.start.StartViewModel
import pl.merito.gorny.cobylopierwsze.ui.szczegoly.SzczegolyEkran
import pl.merito.gorny.cobylopierwsze.ui.szczegoly.SzczegolyViewModel
import pl.merito.gorny.cobylopierwsze.ui.wynik.WynikEkran
import pl.merito.gorny.cobylopierwsze.ui.wynik.WynikViewModel

private const val CZAS_PRZEJSCIA_MS = 250

/** Graf nawigacji całej aplikacji. */
@Composable
fun Nawigacja(repozytorium: Repozytorium, walidator: Walidator) {
    val nawigator = rememberNavController()
    val wstecz: () -> Unit = { nawigator.navigateUp() }

    NavHost(
        navController = nawigator,
        startDestination = Start,
        enterTransition = { fadeIn(tween(CZAS_PRZEJSCIA_MS)) },
        exitTransition = { fadeOut(tween(CZAS_PRZEJSCIA_MS)) },
    ) {
        composable<Start> {
            StartEkran(
                viewModel = viewModel { StartViewModel(repozytorium) },
                onZestaw = { nawigator.idzDo(Szczegoly(it)) },
                onNowyZestaw = { nawigator.idzDo(FormularzZestawu()) },
                onPobieranie = { nawigator.idzDo(Pobieranie) },
                onKosz = { nawigator.idzDo(Kosz) },
            )
        }
        composable<Szczegoly> { wpis ->
            val zestawId = wpis.toRoute<Szczegoly>().zestawId
            SzczegolyEkran(
                viewModel = viewModel { SzczegolyViewModel(repozytorium, zestawId) },
                onWstecz = wstecz,
                onGra = { nawigator.idzDo(Gra(zestawId, it)) },
                onEdytujZestaw = { nawigator.idzDo(FormularzZestawu(zestawId)) },
                onWydarzenie = { nawigator.idzDo(FormularzWydarzenia(zestawId, it)) },
                onNoweWydarzenie = { nawigator.idzDo(FormularzWydarzenia(zestawId)) },
            )
        }
        composable<FormularzZestawu> { wpis ->
            val zestawId = wpis.toRoute<FormularzZestawu>().zestawId
            FormularzZestawuEkran(
                viewModel = viewModel { FormularzZestawuViewModel(repozytorium, zestawId) },
                walidator = walidator,
                onWstecz = wstecz,
                onZapisano = { nawigator.zastapEkran(Szczegoly(it)) },
            )
        }
        composable<FormularzWydarzenia> { wpis ->
            val trasa = wpis.toRoute<FormularzWydarzenia>()
            FormularzWydarzeniaEkran(
                viewModel = viewModel {
                    FormularzWydarzeniaViewModel(repozytorium, trasa.zestawId, trasa.wydarzenieId)
                },
                walidator = walidator,
                onWstecz = wstecz,
            )
        }
        composable<Gra> { wpis ->
            val trasa = wpis.toRoute<Gra>()
            GraEkran(
                viewModel = viewModel { GraViewModel(repozytorium, trasa.zestawId, trasa.tryb) },
                rodzaj = trasa.tryb,
                onWyjscie = wstecz,
                onKoniec = { nawigator.zastapEkran(Wynik(trasa.zestawId, trasa.tryb, it)) },
            )
        }
        composable<Wynik> { wpis ->
            val trasa = wpis.toRoute<Wynik>()
            WynikEkran(
                viewModel = viewModel {
                    WynikViewModel(repozytorium, trasa.zestawId, trasa.tryb, trasa.wynikId)
                },
                onWstecz = wstecz,
                onJeszczeRaz = { nawigator.zastapEkran(Gra(trasa.zestawId, trasa.tryb)) },
            )
        }
        composable<Kosz> {
            KoszEkran(viewModel = viewModel { KoszViewModel(repozytorium) }, onWstecz = wstecz)
        }
        composable<Pobieranie> {
            PobieranieEkran(viewModel = viewModel { PobieranieViewModel(repozytorium) }, onWstecz = wstecz)
        }
    }
}

/** Dwa szybkie dotknięcia nie otwierają tego samego ekranu dwa razy. */
private fun NavHostController.idzDo(trasa: Any) = navigate(trasa) { launchSingleTop = true }

/** Obecny ekran znika ze stosu, więc Wstecz do niego nie wraca. */
private fun NavHostController.zastapEkran(trasa: Any) = navigate(trasa) {
    launchSingleTop = true
    currentDestination?.let { popUpTo(it.id) { inclusive = true } }
}
