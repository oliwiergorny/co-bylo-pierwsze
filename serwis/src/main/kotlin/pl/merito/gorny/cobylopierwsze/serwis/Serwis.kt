package pl.merito.gorny.cobylopierwsze.serwis

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie

/** Emulator widzi ten komputer pod adresem 10.0.2.2. */
fun main() {
    embeddedServer(Netty, port = 8080, host = "127.0.0.1", module = Application::serwis).start(wait = true)
}

fun Application.serwis() {
    install(ContentNegotiation) { json() }
    routing {
        get("/zestawy") {
            call.respond(KatalogZestawow.zestawy.map { ZestawNaLiscie(it.id, it.nazwa, it.wydarzenia.size) })
        }
        get("/zestawy/{id}") {
            val id = call.parameters["id"]?.toLongOrNull()
            val zestaw = KatalogZestawow.zestawy.find { it.id == id }
            when {
                id == null -> call.respond(HttpStatusCode.BadRequest, blad("Id zestawu musi być liczbą"))
                zestaw == null -> call.respond(HttpStatusCode.NotFound, blad("Nie ma zestawu o id $id"))
                else -> call.respond(zestaw)
            }
        }
    }
}

private fun blad(opis: String) = mapOf("blad" to opis)
