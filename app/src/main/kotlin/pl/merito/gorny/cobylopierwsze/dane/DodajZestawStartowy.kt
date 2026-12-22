package pl.merito.gorny.cobylopierwsze.dane

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

/** Room woła onCreate tylko raz, przy tworzeniu pliku bazy, więc usunięty zestaw sam nie wraca. */
object DodajZestawStartowy : RoomDatabase.Callback() {

    val wydarzenia = listOf(
        wydarzenie(1783, "Pierwszy lot ludzi balonem", "Dwa miesiące wcześniej balonem poleciały owca, kaczka i kogut."),
        wydarzenie(1816, "Stetoskop", "Zaczęło się od kartki zwiniętej w rulon, którą lekarz przyłożył do klatki piersiowej."),
        wydarzenie(1867, "Patent na dynamit", "Alfred Nobel wziął nazwę od greckiego słowa, które znaczy „siła”."),
        wydarzenie(1876, "Patent na telefon", "Tego samego dnia co Bell w urzędzie zgłosił się też jego konkurent, Elisha Gray."),
        wydarzenie(1877, "Fonograf Edisona", "Na próbę Edison nagrał dziecięcy wierszyk o Mary i jej owieczce."),
        wydarzenie(1895, "Odkrycie promieni X", "Röntgen dał im literę X, bo nie wiedział jeszcze, czym są."),
        wydarzenie(1903, "Pierwszy lot samolotu braci Wright", "Trwał 12 sekund, a samolot pokonał w tym czasie 37 metrów."),
        wydarzenie(1928, "Odkrycie penicyliny", "Fleming zauważył przypadkiem, że pleśń zabija bakterie w jego szalce."),
        wydarzenie(1938, "Patent na długopis", "László Bíró był dziennikarzem i miał dość rozmazanego atramentu."),
        wydarzenie(1947, "Pierwszy tranzystor", "Jego trzej twórcy dostali za niego Nagrodę Nobla w 1956 roku."),
        wydarzenie(1957, "Sputnik 1", "Pierwszy sztuczny satelita ważył niecałe 84 kilogramy i nadawał sygnał przez 22 dni."),
        wydarzenie(1958, "Patent na współczesny klocek LEGO", "Klocki z tamtego roku nadal pasują do dzisiejszych."),
        wydarzenie(1960, "Pierwszy laser", "Świecił na czerwono, a jego sercem był syntetyczny rubin."),
        wydarzenie(1974, "Kostka Rubika", "Jej twórca sam potrzebował około miesiąca, żeby ją ułożyć."),
    )

    override fun onCreate(db: SupportSQLiteDatabase) {
        val zestaw = ContentValues().apply { put("nazwa", "Wynalazki") }
        val zestawId = db.insert("zestawy", SQLiteDatabase.CONFLICT_ABORT, zestaw)
        wydarzenia.forEach {
            val wiersz = ContentValues().apply {
                put("zestawId", zestawId)
                put("nazwa", it.nazwa)
                put("rok", it.rok)
                put("ciekawostka", it.ciekawostka)
            }
            db.insert("wydarzenia", SQLiteDatabase.CONFLICT_ABORT, wiersz)
        }
    }

    private fun wydarzenie(rok: Int, nazwa: String, ciekawostka: String) =
        Wydarzenie(id = 0, nazwa = nazwa, rok = rok, ciekawostka = ciekawostka)
}
