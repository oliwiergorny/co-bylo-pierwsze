package pl.merito.gorny.cobylopierwsze.dane

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu

data class Rekord(val tryb: RodzajTrybu, val punkty: Int)

@Dao
interface WynikDao {
    @Query("SELECT * FROM wyniki WHERE zestawId = :zestawId AND tryb = :tryb ORDER BY id DESC")
    fun historia(zestawId: Long, tryb: RodzajTrybu): Flow<List<WynikEntity>>

    @Query("SELECT tryb, MAX(punkty) AS punkty FROM wyniki WHERE zestawId = :zestawId GROUP BY tryb")
    fun rekordy(zestawId: Long): Flow<List<Rekord>>

    @Insert
    suspend fun dodaj(wynik: WynikEntity): Long
}
