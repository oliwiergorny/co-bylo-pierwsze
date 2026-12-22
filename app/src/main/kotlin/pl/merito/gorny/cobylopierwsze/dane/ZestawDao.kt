package pl.merito.gorny.cobylopierwsze.dane

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie

@Dao
interface ZestawDao {
    @Query(
        """
        SELECT z.id, z.nazwa, COUNT(w.id) AS liczbaWydarzen
        FROM zestawy z LEFT JOIN wydarzenia w ON w.zestawId = z.id
        WHERE z.usunietoO IS NULL
        GROUP BY z.id ORDER BY z.id
        """,
    )
    fun aktywne(): Flow<List<ZestawNaLiscie>>

    @Query(
        """
        SELECT z.id, z.nazwa, COUNT(w.id) AS liczbaWydarzen
        FROM zestawy z LEFT JOIN wydarzenia w ON w.zestawId = z.id
        WHERE z.usunietoO IS NOT NULL
        GROUP BY z.id ORDER BY z.usunietoO DESC
        """,
    )
    fun wKoszu(): Flow<List<ZestawNaLiscie>>

    @Query("SELECT nazwa FROM zestawy WHERE id = :id")
    fun nazwa(id: Long): Flow<String?>

    @Insert
    suspend fun dodaj(zestaw: ZestawEntity): Long

    @Insert
    suspend fun dodajWydarzenia(wydarzenia: List<WydarzenieEntity>)

    /** Zapisuje wszystko albo nic. */
    @Transaction
    suspend fun dodajZWydarzeniami(nazwa: String, wydarzenia: List<Wydarzenie>): Long {
        val zestawId = dodaj(ZestawEntity(nazwa = nazwa))
        dodajWydarzenia(
            wydarzenia.map {
                WydarzenieEntity(zestawId = zestawId, nazwa = it.nazwa, rok = it.rok, ciekawostka = it.ciekawostka)
            },
        )
        return zestawId
    }

    @Query("UPDATE zestawy SET nazwa = :nazwa WHERE id = :id")
    suspend fun zmienNazwe(id: Long, nazwa: String)

    /** Soft delete: czas przenosi zestaw do kosza, null go przywraca. */
    @Query("UPDATE zestawy SET usunietoO = :usunietoO WHERE id = :id")
    suspend fun ustawUsunietoO(id: Long, usunietoO: Long?)

    /** Hard delete: działa tylko na zestaw z kosza, wydarzenia i wyniki usuwa CASCADE. */
    @Query("DELETE FROM zestawy WHERE id = :id AND usunietoO IS NOT NULL")
    suspend fun usunNaStale(id: Long)
}
