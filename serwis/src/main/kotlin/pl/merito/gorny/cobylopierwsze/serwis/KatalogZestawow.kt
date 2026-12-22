package pl.merito.gorny.cobylopierwsze.serwis

import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie
import pl.merito.gorny.cobylopierwsze.domena.ZestawZWydarzeniami

/** Źródła dat są w pliku docs/zrodla-dat.md. */
object KatalogZestawow {
    val zestawy = listOf(
        zestaw(
            id = 1,
            nazwa = "Historia informatyki",
            Wydarzenie(0, "Babbage ogłasza maszynę różnicową", 1822, "Pełną, działającą maszynę według jego projektu zbudowano dopiero w XX wieku."),
            Wydarzenie(0, "Komputer Z3 Konrada Zusego", 1941, "Oryginał zniszczyły bomby podczas nalotu na Berlin w 1943 roku."),
            Wydarzenie(0, "Ukończenie komputera ENIAC", 1945, "Ważył około 27 ton i zajmował całe pomieszczenie."),
            Wydarzenie(0, "Pierwszy publiczny pokaz myszy", 1968, "Prezentację Douglasa Engelbarta nazwano później „matką wszystkich pokazów”."),
            Wydarzenie(0, "Pierwszy e-mail w sieci ARPANET", 1971, "To wtedy Ray Tomlinson wybrał do adresów znak @."),
            Wydarzenie(0, "Premiera komputera IBM PC", 1981, "Prace nad nim trwały tylko około roku."),
            Wydarzenie(0, "Premiera komputera Macintosh", 1984, "Reklamę pokazaną podczas Super Bowl nakręcił reżyser Ridley Scott."),
            Wydarzenie(0, "Pomysł na sieć WWW", 1989, "Tim Berners-Lee opisał go w CERN, ale nie miał jeszcze nazwy."),
            Wydarzenie(0, "Pierwsza wersja Linuksa", 1991, "Linus Torvalds chciał nazwać swój system Freax."),
            Wydarzenie(0, "Premiera języka Java", 1995, "Na początku język nazywał się Oak, od dębu rosnącego za oknem biura."),
            Wydarzenie(0, "Deep Blue wygrywa z Kasparowem", 1997, "Komputer wygrał rewanż z mistrzem świata w szachach 3,5 do 2,5."),
            Wydarzenie(0, "Założenie firmy Google", 1998, "Nazwa to przekręcone słowo googol, czyli jedynka i sto zer."),
            Wydarzenie(0, "Start Wikipedii", 2001, "Na początku istniała tylko po angielsku."),
            Wydarzenie(0, "Premiera pierwszego iPhone’a", 2007, "Najtańszy model miał tylko 4 GB pamięci."),
            Wydarzenie(0, "Premiera ChatGPT", 2022, "Pierwszy milion użytkowników zebrał w pięć dni."),
        ),
        zestaw(
            id = 2,
            nazwa = "Historia Polski",
            Wydarzenie(0, "Zjazd gnieźnieński", 1000, "Do Gniezna przyjechał sam cesarz Otton III."),
            Wydarzenie(0, "Koronacja Bolesława Chrobrego", 1025, "Pierwszy król Polski zmarł jeszcze w tym samym roku."),
            Wydarzenie(0, "Bitwa pod Legnicą", 1241, "W walce z Mongołami zginął książę Henryk Pobożny."),
            Wydarzenie(0, "Założenie Akademii Krakowskiej", 1364, "Na początku miała trzy wydziały. Dziś to Uniwersytet Jagielloński."),
            Wydarzenie(0, "Bitwa pod Grunwaldem", 1410, "Litwini nazywają ją bitwą pod Żalgirisem."),
            Wydarzenie(0, "Hołd pruski", 1525, "Tę scenę namalował później Jan Matejko."),
            Wydarzenie(0, "Unia lubelska", 1569, "Polska i Litwa miały odtąd wspólnego króla, sejm i walutę."),
            Wydarzenie(0, "Odsiecz wiedeńska", 1683, "Do ataku ruszyła husaria, a dowodził król Jan III Sobieski."),
            Wydarzenie(0, "Konstytucja 3 maja", 1791, "Uważa się ją za pierwszą spisaną konstytucję w Europie."),
            Wydarzenie(0, "Trzeci rozbiór Polski", 1795, "Polska wróciła na mapę dopiero po 123 latach."),
            Wydarzenie(0, "Wybuch powstania listopadowego", 1830, "Zaczęli je podchorążowie, którzy zebrali się pod pomnikiem Sobieskiego."),
            Wydarzenie(0, "Bitwa Warszawska", 1920, "Nazywa się ją też Cudem nad Wisłą."),
            Wydarzenie(0, "Wybuch powstania warszawskiego", 1944, "Walki trwały 63 dni."),
            Wydarzenie(0, "Wybór Jana Pawła II na papieża", 1978, "Był pierwszym od 455 lat papieżem spoza Włoch."),
            Wydarzenie(0, "Polska wstępuje do Unii Europejskiej", 2004, "Traktat podpisano rok wcześniej w Atenach."),
        ),
        zestaw(
            id = 3,
            nazwa = "Gry komputerowe",
            Wydarzenie(0, "Tennis for Two", 1958, "Grało się na ekranie oscyloskopu."),
            Wydarzenie(0, "Spacewar!", 1962, "Powstała na uczelni MIT dla komputera PDP-1."),
            Wydarzenie(0, "Pong", 1972, "Pierwszy automat szybko się zaciął, bo był pełen monet."),
            Wydarzenie(0, "Space Invaders", 1978, "Im mniej kosmitów zostawało, tym szybciej działał procesor i sama gra."),
            Wydarzenie(0, "Pac-Man", 1980, "W Japonii nazywał się na początku Puck Man."),
            Wydarzenie(0, "Super Mario Bros.", 1985, "Najpierw zagrali w nią gracze w Japonii, na konsoli Famicom."),
            Wydarzenie(0, "Premiera konsoli Game Boy", 1989, "W Europie i Ameryce sprzedawano ją razem z Tetrisem."),
            Wydarzenie(0, "Doom", 1993, "Twórcy wrzucili grę do internetu po 30 godzinach testów bez przerwy."),
            Wydarzenie(0, "Premiera PlayStation w Japonii", 1994, "Konsola powstała po nieudanej współpracy Sony z Nintendo."),
            Wydarzenie(0, "The Sims", 2000, "Gra doczekała się siedmiu dużych dodatków."),
            Wydarzenie(0, "World of Warcraft", 2004, "Premiera wypadła na dziesiąte urodziny serii Warcraft."),
            Wydarzenie(0, "Wiedźmin", 2007, "Gra powstała na podstawie książek Andrzeja Sapkowskiego."),
            Wydarzenie(0, "Angry Birds", 2009, "Zaczynała jako gra na telefony."),
            Wydarzenie(0, "Wiedźmin 3: Dziki Gon", 2015, "Na gali Game Developers Choice Awards wybrano ją grą roku."),
            Wydarzenie(0, "Pokémon GO", 2016, "W pierwszym roku pobrano ją ponad 500 milionów razy."),
        ),
    )

    private fun zestaw(id: Long, nazwa: String, vararg wydarzenia: Wydarzenie) =
        ZestawZWydarzeniami(id, nazwa, wydarzenia.mapIndexed { i, wydarzenie -> wydarzenie.copy(id = i + 1L) })
}
