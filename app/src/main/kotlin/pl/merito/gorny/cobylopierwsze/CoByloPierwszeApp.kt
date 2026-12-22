package pl.merito.gorny.cobylopierwsze

import android.app.Application
import pl.merito.gorny.cobylopierwsze.dane.Baza
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.dane.utworzZestawyApi

/** Tworzy repozytorium raz na całą aplikację, zamiast używać biblioteki takiej jak Hilt. */
class CoByloPierwszeApp : Application() {
    val repozytorium by lazy {
        val baza = Baza.pobierz(this)
        Repozytorium(baza.zestawDao(), baza.wydarzenieDao(), baza.wynikDao(), utworzZestawyApi())
    }
}
