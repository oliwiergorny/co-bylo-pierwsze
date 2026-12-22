package pl.merito.gorny.cobylopierwsze.dane

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

@Dao
interface WydarzenieDao {
    @Query("SELECT id, nazwa, rok, ciekawostka FROM wydarzenia WHERE zestawId = :zestawId ORDER BY rok, id")
    fun zZestawu(zestawId: Long): Flow<List<Wydarzenie>>

    @Query("SELECT id, nazwa, rok, ciekawostka FROM wydarzenia WHERE id = :id")
    suspend fun znajdz(id: Long): Wydarzenie?

    /** Dodaje wydarzenie, gdy id = 0, a w innym wypadku zmienia istniejące. */
    @Upsert
    suspend fun zapisz(wydarzenie: WydarzenieEntity)

    @Query("DELETE FROM wydarzenia WHERE id = :id")
    suspend fun usun(id: Long)
}
