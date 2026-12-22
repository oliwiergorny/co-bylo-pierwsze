package pl.merito.gorny.cobylopierwsze.dane

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

/** Room woła onCreate tylko raz, przy tworzeniu pliku bazy, więc usunięty zestaw sam nie wraca. */
object DodajZestawStartowy : RoomDatabase.Callback() {

    val wydarzenia = listOf(
        Wydarzenie(0, "Pierwszy lot ludzi balonem", 1783, "Dwa miesiące wcześniej balonem poleciały owca, kaczka i kogut."),
        Wydarzenie(0, "Stetoskop", 1816, "Zaczęło się od kartki zwiniętej w rulon, którą lekarz przyłożył do klatki piersiowej."),
        Wydarzenie(0, "Patent na dynamit", 1867, "Alfred Nobel wziął nazwę od greckiego słowa, które znaczy „siła”."),
        Wydarzenie(0, "Patent na telefon", 1876, "Tego samego dnia co Bell w urzędzie zgłosił się też jego konkurent, Elisha Gray."),
        Wydarzenie(0, "Fonograf Edisona", 1877, "Na próbę Edison nagrał dziecięcy wierszyk o Mary i jej owieczce."),
        Wydarzenie(0, "Odkrycie promieni X", 1895, "Röntgen dał im literę X, bo nie wiedział jeszcze, czym są."),
        Wydarzenie(0, "Pierwszy lot samolotu braci Wright", 1903, "Trwał 12 sekund, a samolot pokonał w tym czasie 37 metrów."),
        Wydarzenie(0, "Odkrycie penicyliny", 1928, "Fleming zauważył przypadkiem, że pleśń zabija bakterie w jego szalce."),
        Wydarzenie(0, "Patent na długopis", 1938, "László Bíró był dziennikarzem i miał dość rozmazanego atramentu."),
        Wydarzenie(0, "Pierwszy tranzystor", 1947, "Jego trzej twórcy dostali za niego Nagrodę Nobla w 1956 roku."),
        Wydarzenie(0, "Sputnik 1", 1957, "Pierwszy sztuczny satelita ważył niecałe 84 kilogramy i nadawał sygnał przez 22 dni."),
        Wydarzenie(0, "Patent na współczesny klocek LEGO", 1958, "Klocki z tamtego roku nadal pasują do dzisiejszych."),
        Wydarzenie(0, "Pierwszy laser", 1960, "Świecił na czerwono, a jego sercem był syntetyczny rubin."),
        Wydarzenie(0, "Kostka Rubika", 1974, "Jej twórca sam potrzebował około miesiąca, żeby ją ułożyć."),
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
}
