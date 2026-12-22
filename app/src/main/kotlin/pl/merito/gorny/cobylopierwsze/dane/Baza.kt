package pl.merito.gorny.cobylopierwsze.dane

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ZestawEntity::class, WydarzenieEntity::class, WynikEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class Baza : RoomDatabase() {
    abstract fun zestawDao(): ZestawDao
    abstract fun wydarzenieDao(): WydarzenieDao
    abstract fun wynikDao(): WynikDao

    /** Singleton: cała aplikacja korzysta z jednej instancji bazy. */
    companion object {
        @Volatile
        private var instancja: Baza? = null

        fun pobierz(kontekst: Context): Baza =
            instancja ?: synchronized(this) {
                instancja ?: Room.databaseBuilder(kontekst.applicationContext, Baza::class.java, "zestawy.db")
                    .addCallback(DodajZestawyStartowe)
                    .build()
                    .also { instancja = it }
            }
    }
}
