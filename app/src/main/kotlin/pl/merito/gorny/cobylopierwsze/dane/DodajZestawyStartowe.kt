package pl.merito.gorny.cobylopierwsze.dane

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

/** Room woła onCreate tylko raz, przy tworzeniu pliku bazy, więc usunięty zestaw sam nie wraca. */
object DodajZestawyStartowe : RoomDatabase.Callback() {

    val zestawy = mapOf(
        "Na rozgrzewkę" to listOf(
            Wydarzenie(0, "Zabójstwo Juliusza Cezara", -44, "Zginął w idy marcowe, czyli 15 marca."),
            Wydarzenie(0, "Chrzest Polski", 966, "Mieszko I przyjął go po ślubie z czeską księżniczką Dobrawą."),
            Wydarzenie(0, "Bitwa pod Grunwaldem", 1410, "Litwini nazywają ją bitwą pod Żalgirisem."),
            Wydarzenie(0, "Kolumb dopływa do Ameryki", 1492, "Prawdopodobnie do śmierci wierzył, że dotarł do Azji."),
            Wydarzenie(0, "Konstytucja 3 maja", 1791, "Uważa się ją za pierwszą spisaną konstytucję w Europie."),
            Wydarzenie(0, "Wynalezienie telefonu", 1876, "Tego samego dnia co Bell do urzędu patentowego zgłosił się też jego konkurent."),
            Wydarzenie(0, "Ukończenie wieży Eiffla", 1889, "Miała stać tylko 20 lat."),
            Wydarzenie(0, "Zatonięcie Titanica", 1912, "To był jego pierwszy rejs z pasażerami."),
            Wydarzenie(0, "Wybuch II wojny światowej", 1939, "Zaczęło się 1 września od ataku Niemiec na Polskę."),
            Wydarzenie(0, "Pierwsi ludzie na Księżycu", 1969, "Załoga Apollo 11 przywiozła na Ziemię ponad 21 kilogramów skał i pyłu."),
            Wydarzenie(0, "Upadek muru berlińskiego", 1989, "Mur dzielił miasto przez 28 lat."),
            Wydarzenie(0, "Polska wstępuje do Unii Europejskiej", 2004, "Traktat podpisano rok wcześniej w Atenach."),
            Wydarzenie(0, "Wybuch pandemii koronawirusa", 2020, "Światowa Organizacja Zdrowia ogłosiła ją 11 marca."),
        ),
        "Wynalazki" to listOf(
            Wydarzenie(0, "Pierwszy lot ludzi balonem", 1783, "Dwa miesiące wcześniej balonem poleciały owca, kaczka i kogut."),
            Wydarzenie(0, "Pierwsza publiczna kolej parowa", 1825, "Ruszyła w Anglii, między miastami Stockton i Darlington."),
            Wydarzenie(0, "Pierwsze metro na świecie", 1863, "Otwarto je w Londynie, a wagony ciągnęły parowozy."),
            Wydarzenie(0, "Wynalezienie telefonu", 1876, "Tego samego dnia co Bell do urzędu patentowego zgłosił się też jego konkurent."),
            Wydarzenie(0, "Samochód Karla Benza", 1886, "Miał tylko trzy koła."),
            Wydarzenie(0, "Odkrycie promieni rentgenowskich", 1895, "Röntgen nazwał je promieniami X, bo nie wiedział jeszcze, czym są."),
            Wydarzenie(0, "Pierwszy lot samolotu braci Wright", 1903, "Trwał 12 sekund, a samolot pokonał w tym czasie 37 metrów."),
            Wydarzenie(0, "Odkrycie penicyliny, pierwszego antybiotyku", 1928, "Fleming zauważył przypadkiem, że pleśń zabija bakterie w jego szalce."),
            Wydarzenie(0, "Patent na długopis", 1938, "László Bíró był dziennikarzem i miał dość rozmazanego atramentu."),
            Wydarzenie(0, "Klocki LEGO, jakie znamy dziś", 1958, "Klocki z tamtego roku nadal pasują do dzisiejszych."),
            Wydarzenie(0, "Pierwsza rozmowa przez telefon komórkowy", 1973, "Telefon ważył ponad kilogram."),
            Wydarzenie(0, "Pierwszy Walkman", 1979, "Firma Sony sprzedawała go najpierw tylko w Japonii."),
            Wydarzenie(0, "Pierwszy SMS", 1992, "Miał treść „Merry Christmas”, czyli „Wesołych Świąt”."),
            Wydarzenie(0, "Premiera pierwszego iPhone’a", 2007, "Najtańszy model miał tylko 4 GB pamięci."),
            Wydarzenie(0, "Premiera ChatGPT", 2022, "Pierwszy milion użytkowników zebrał w pięć dni."),
        ),
        "Film i muzyka" to listOf(
            Wydarzenie(0, "Pierwszy płatny pokaz kina", 1895, "Bracia Lumière pokazali w paryskiej kawiarni dziesięć krótkich filmów."),
            Wydarzenie(0, "Myszka Miki w „Parowcu Willie”", 1928, "Głosu użyczył jej sam Walt Disney."),
            Wydarzenie(0, "„Królewna Śnieżka” Disneya", 1937, "Disney dostał za nią jednego dużego Oscara i siedem małych."),
            Wydarzenie(0, "Pierwszy film o Jamesie Bondzie", 1962, "W filmie „Doktor No” agenta 007 zagrał Sean Connery."),
            Wydarzenie(0, "Serial „Czterej pancerni i pies”", 1966, "Czołg nazywał się Rudy, a pies Szarik."),
            Wydarzenie(0, "Rozpad zespołu The Beatles", 1970, "W kwietniu Paul McCartney ogłosił, że nie pracuje już z zespołem."),
            Wydarzenie(0, "Premiera „Gwiezdnych wojen”", 1977, "Podtytuł „Nowa nadzieja” film dostał dopiero później."),
            Wydarzenie(0, "Album „Thriller” Michaela Jacksona", 1982, "Żaden inny album na świecie nie sprzedał się lepiej."),
            Wydarzenie(0, "„Kevin sam w domu”", 1990, "Kevin ma w filmie osiem lat, a zagrał go Macaulay Culkin."),
            Wydarzenie(0, "„Titanic” Jamesa Camerona", 1997, "Zdobył 11 Oscarów, tyle samo co wcześniej „Ben-Hur”."),
            Wydarzenie(0, "„Shrek”", 2001, "Dostał pierwszego w historii Oscara dla pełnometrażowej animacji."),
            Wydarzenie(0, "„Avatar”", 2009, "Nakręcił go James Cameron, ten sam reżyser, który zrobił „Titanica”."),
            Wydarzenie(0, "„Kraina lodu”", 2013, "Twórców zainspirowała „Królowa Śniegu” Andersena."),
            Wydarzenie(0, "Piosenka „Despacito”", 2017, "Jej teledysk jako pierwszy na YouTube przekroczył trzy miliardy wyświetleń."),
            Wydarzenie(0, "Film „Barbie”", 2023, "Barbie zagrała Margot Robbie, a Kena Ryan Gosling."),
        ),
        "Sport" to listOf(
            Wydarzenie(0, "Pierwsze nowożytne igrzyska olimpijskie", 1896, "Zwycięzcy dostawali srebrny medal i gałązkę oliwną."),
            Wydarzenie(0, "Pierwszy wyścig Tour de France", 1903, "Wymyśliła go gazeta, która chciała sprzedawać więcej egzemplarzy."),
            Wydarzenie(0, "Pierwsze zimowe igrzyska olimpijskie", 1924, "Odbyły się we francuskim Chamonix."),
            Wydarzenie(0, "Pierwsze mistrzostwa świata w piłce nożnej", 1930, "Wygrał gospodarz, Urugwaj. W finale pokonał Argentynę 4:2."),
            Wydarzenie(0, "Pierwsze wejście na Mount Everest", 1953, "Na szczycie stanęli Edmund Hillary i Tenzing Norgay."),
            Wydarzenie(0, "Trzecie miejsce Polski na mundialu w RFN", 1974, "Królem strzelców był Grzegorz Lato, który zdobył siedem bramek."),
            Wydarzenie(0, "Maradona strzela gola „ręką Boga”", 1986, "Cztery minuty później minął pięciu Anglików i strzelił „gola stulecia”."),
            Wydarzenie(0, "Tyson odgryza kawałek ucha Holyfieldowi", 1997, "Został za to zdyskwalifikowany."),
            Wydarzenie(0, "Pierwsza Kryształowa Kula Adama Małysza", 2001, "W tym samym sezonie wygrał też Turniej Czterech Skoczni."),
            Wydarzenie(0, "Olimpijskie złoto Otylii Jędrzejczak", 2004, "Zdobyła je w Atenach na 200 metrów stylem motylkowym."),
            Wydarzenie(0, "Robert Kubica wygrywa wyścig Formuły 1", 2008, "Wygrał Grand Prix Kanady."),
            Wydarzenie(0, "Euro w Polsce i Ukrainie", 2012, "W finale Hiszpania wygrała z Włochami 4:0."),
            Wydarzenie(0, "Lewandowski strzela 5 goli w 9 minut", 2015, "Wszedł na boisko z ławki, gdy Bayern przegrywał 0:1."),
            Wydarzenie(0, "Iga Świątek pierwszy raz wygrywa Roland Garros", 2020, "W całym turnieju nie przegrała ani jednego seta."),
        ),
    )

    override fun onCreate(db: SupportSQLiteDatabase) = zestawy.forEach { (nazwa, wydarzenia) ->
        val zestaw = ContentValues().apply { put("nazwa", nazwa) }
        val zestawId = db.insert("zestawy", SQLiteDatabase.CONFLICT_ABORT, zestaw)
        wydarzenia.forEach {
            val wiersz = ContentValues().apply {
                put("zestawId", zestawId)
                put("nazwa", it.nazwa)
                put("rok", it.rok)
                put("ciekawostka", it.ciekawostka)
            }
            db.insert("wydarzenia", SQLiteDatabase.CONFLICT_ABORT, wiersz)
        }
    }
}
