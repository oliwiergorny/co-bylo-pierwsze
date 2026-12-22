package pl.merito.gorny.cobylopierwsze.domena

import org.junit.Assert.assertEquals
import org.junit.Test

class RokTest {
    @Test
    fun `rok naszej ery to sama liczba`() {
        assertEquals("1969", formatujRok(1969))
        assertEquals("1", formatujRok(1))
    }

    @Test
    fun `rok ujemny ma dopisek p n e`() {
        assertEquals("753 p.n.e.", formatujRok(-753))
        assertEquals("1 p.n.e.", formatujRok(-1))
    }
}
