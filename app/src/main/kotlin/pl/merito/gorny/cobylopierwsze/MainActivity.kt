package pl.merito.gorny.cobylopierwsze

import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import pl.merito.gorny.cobylopierwsze.domena.Walidator
import pl.merito.gorny.cobylopierwsze.ui.motyw.Motyw
import pl.merito.gorny.cobylopierwsze.ui.nawigacja.Nawigacja
import java.time.Year
import java.util.Locale

class MainActivity : ComponentActivity() {

    /** Teksty są po polsku, więc odmiana (1 punkt, 2 punkty) też musi być polska, także na telefonie po angielsku. */
    override fun attachBaseContext(bazowy: Context) {
        val poPolsku = Configuration().apply { setLocale(Locale.forLanguageTag("pl")) }
        super.attachBaseContext(bazowy.createConfigurationContext(poPolsku))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val jasnyPasek = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = jasnyPasek, navigationBarStyle = jasnyPasek)
        val repozytorium = (application as CoByloPierwszeApp).repozytorium
        setContent {
            Motyw { Nawigacja(repozytorium, Walidator(biezacyRok = Year.now().value)) }
        }
    }
}
