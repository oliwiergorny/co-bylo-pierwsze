package pl.merito.gorny.cobylopierwsze.dane

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie
import pl.merito.gorny.cobylopierwsze.domena.ZestawZWydarzeniami
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import retrofit2.http.GET
import retrofit2.http.Path
import java.time.Duration

/** Pod tym adresem emulator widzi komputer, na którym działa. */
private const val ADRES_SERWISU = "http://10.0.2.2:8080/"
private val CZAS_NA_POLACZENIE = Duration.ofSeconds(4)

interface ZestawyApi {
    @GET("zestawy")
    suspend fun zestawy(): List<ZestawNaLiscie>

    @GET("zestawy/{id}")
    suspend fun zestaw(@Path("id") id: Long): ZestawZWydarzeniami
}

fun utworzZestawyApi(): ZestawyApi = Retrofit.Builder()
    .baseUrl(ADRES_SERWISU)
    .client(OkHttpClient.Builder().connectTimeout(CZAS_NA_POLACZENIE).build())
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
    .build()
    .create()
