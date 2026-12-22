package pl.merito.gorny.cobylopierwsze.dane

import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.ZestawNaLiscie
import pl.merito.gorny.cobylopierwsze.domena.ZestawZWydarzeniami
import java.io.IOException

/** Serwis z jednym zestawem, który można wyłączyć. */
class FakeApi : ZestawyApi {
    var dziala = true

    override suspend fun zestawy(): List<ZestawNaLiscie> {
        sprawdzPolaczenie()
        return listOf(ZestawNaLiscie(id = 7, nazwa = "Starożytność", liczbaWydarzen = 1))
    }

    override suspend fun zestaw(id: Long): ZestawZWydarzeniami {
        sprawdzPolaczenie()
        return ZestawZWydarzeniami(id, "Starożytność", listOf(Wydarzenie(1, "Założenie Rzymu", -753, "Legenda")))
    }

    private fun sprawdzPolaczenie() {
        if (!dziala) throw IOException("Serwis nie działa")
    }
}
