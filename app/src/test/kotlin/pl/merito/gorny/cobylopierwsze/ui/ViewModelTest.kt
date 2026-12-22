package pl.merito.gorny.cobylopierwsze.ui

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import pl.merito.gorny.cobylopierwsze.dane.FakeApi
import pl.merito.gorny.cobylopierwsze.dane.FakeBaza
import pl.merito.gorny.cobylopierwsze.dane.Repozytorium
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

/** Wspólne przygotowanie testów ViewModeli: główny wątek testowy i repozytorium w pamięci. */
@OptIn(ExperimentalCoroutinesApi::class)
abstract class ViewModelTest {
    private val baza = FakeBaza()
    protected val api = FakeApi()
    protected val repozytorium = Repozytorium(baza.zestawDao, baza.wydarzenieDao, baza.wynikDao, api)

    @Before
    fun ustawWatek() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun przywrocWatek() = Dispatchers.resetMain()

    protected suspend fun dodajZestaw(vararg lata: Int): Long {
        val id = repozytorium.zapiszZestaw(0, "Kosmos")
        lata.forEach { repozytorium.zapiszWydarzenie(id, Wydarzenie(0, "Rok $it", it)) }
        return id
    }

    protected suspend fun <T : Any> StateFlow<T?>.wczytany(): T = first { it != null }!!
}
