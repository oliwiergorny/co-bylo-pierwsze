package pl.merito.gorny.cobylopierwsze.dane

import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

/** Jedyne miejsce, z którego ViewModele biorą dane. */
class Repozytorium(
    private val zestawDao: ZestawDao,
    private val wydarzenieDao: WydarzenieDao,
    private val wynikDao: WynikDao,
    private val api: ZestawyApi,
    private val zegar: () -> Long = System::currentTimeMillis,
) {
    fun zestawy() = zestawDao.aktywne()

    fun kosz() = zestawDao.wKoszu()

    fun nazwaZestawu(id: Long) = zestawDao.nazwa(id)

    /** Dodaje zestaw, gdy id = 0, a w innym wypadku zmienia nazwę. Zwraca id zestawu. */
    suspend fun zapiszZestaw(id: Long, nazwa: String): Long {
        if (id == 0L) return zestawDao.dodaj(ZestawEntity(nazwa = nazwa.trim()))
        zestawDao.zmienNazwe(id, nazwa.trim())
        return id
    }

    suspend fun zestawyZSerwisu() = api.zestawy()

    /** Pobiera zestaw z serwisu i zapisuje go w bazie jako zwykły zestaw, który można edytować. */
    suspend fun pobierzZestaw(id: Long) {
        val zestaw = api.zestaw(id)
        zestawDao.dodajZWydarzeniami(zestaw.nazwa, zestaw.wydarzenia)
    }

    suspend fun przeniesDoKosza(id: Long) = zestawDao.ustawUsunietoO(id, zegar())

    suspend fun przywroc(id: Long) = zestawDao.ustawUsunietoO(id, null)

    suspend fun usunNaStale(id: Long) = zestawDao.usunNaStale(id)

    fun wydarzenia(zestawId: Long) = wydarzenieDao.zZestawu(zestawId)

    suspend fun wydarzenie(id: Long) = wydarzenieDao.znajdz(id)

    suspend fun zapiszWydarzenie(zestawId: Long, wydarzenie: Wydarzenie) = wydarzenieDao.zapisz(
        WydarzenieEntity(
            id = wydarzenie.id,
            zestawId = zestawId,
            nazwa = wydarzenie.nazwa.trim(),
            rok = wydarzenie.rok,
            ciekawostka = wydarzenie.ciekawostka.trim(),
        ),
    )

    suspend fun usunWydarzenie(id: Long) = wydarzenieDao.usun(id)

    fun wyniki(zestawId: Long, tryb: RodzajTrybu) = wynikDao.historia(zestawId, tryb)

    fun rekordy(zestawId: Long) = wynikDao.rekordy(zestawId)

    suspend fun zapiszWynik(zestawId: Long, tryb: RodzajTrybu, punkty: Int): Long =
        wynikDao.dodaj(WynikEntity(zestawId = zestawId, tryb = tryb, punkty = punkty, zagranoO = zegar()))
}
