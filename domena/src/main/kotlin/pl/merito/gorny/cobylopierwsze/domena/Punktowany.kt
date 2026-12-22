package pl.merito.gorny.cobylopierwsze.domena

/** Wydarzenia z tego samego roku pasują w każdej kolejności. */
interface Punktowany {

    /** Liczba par ustawionych tak, że wcześniejsze wydarzenie jest przed późniejszym. */
    fun dobrePary(kolejnosc: List<Wydarzenie>): Int =
        kolejnosc.withIndex().sumOf { (i, wczesniejsze) ->
            kolejnosc.drop(i + 1).count { wczesniejsze.rok <= it.rok }
        }

    fun czyPoKolei(kolejnosc: List<Wydarzenie>): Boolean =
        kolejnosc.zipWithNext().all { (pierwsze, drugie) -> pierwsze.rok <= drugie.rok }
}
