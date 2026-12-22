package pl.merito.gorny.cobylopierwsze.dane

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import pl.merito.gorny.cobylopierwsze.domena.RodzajTrybu

/** [usunietoO] równe null oznacza zestaw aktywny, a czas w milisekundach oznacza zestaw w koszu. */
@Entity(tableName = "zestawy")
data class ZestawEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nazwa: String,
    val usunietoO: Long? = null,
)

/** Lata p.n.e. są zapisane w [rok] jako liczby ujemne. */
@Entity(
    tableName = "wydarzenia",
    foreignKeys = [
        ForeignKey(
            entity = ZestawEntity::class,
            parentColumns = ["id"],
            childColumns = ["zestawId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("zestawId")],
)
data class WydarzenieEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val zestawId: Long,
    val nazwa: String,
    val rok: Int,
    val ciekawostka: String,
)

@Entity(
    tableName = "wyniki",
    foreignKeys = [
        ForeignKey(
            entity = ZestawEntity::class,
            parentColumns = ["id"],
            childColumns = ["zestawId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("zestawId")],
)
data class WynikEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val zestawId: Long,
    val tryb: RodzajTrybu,
    val punkty: Int,
    val zagranoO: Long,
)
