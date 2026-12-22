package pl.merito.gorny.cobylopierwsze.ui.wspolne

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

private const val CZAS_NA_OBROT_EKRANU = 5_000L

/** Zamienia Flow z bazy na stan ekranu. Null oznacza, że dane się jeszcze wczytują. */
fun <T> ViewModel.jakoStan(dane: Flow<T>): StateFlow<T?> =
    dane.stateIn(viewModelScope, SharingStarted.WhileSubscribed(CZAS_NA_OBROT_EKRANU), null)
