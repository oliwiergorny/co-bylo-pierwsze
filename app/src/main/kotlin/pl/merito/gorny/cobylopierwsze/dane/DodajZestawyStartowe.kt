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
            Wydarzenie(0, "Wybuch Wezuwiusza niszczy Pompeje", 79, "Pod popiołem do dziś przetrwały freski na ścianach."),
            Wydarzenie(0, "Chrzest Polski", 966, "Mieszko I przyjął go po ślubie z czeską księżniczką Dobrawą."),
            Wydarzenie(0, "Koronacja Bolesława Chrobrego", 1025, "Pierwszy król Polski zmarł jeszcze w tym samym roku."),
            Wydarzenie(0, "Bitwa pod Grunwaldem", 1410, "Litwini nazywają ją bitwą pod Żalgirisem."),
            Wydarzenie(0, "Kolumb dopływa do Ameryki", 1492, "Prawdopodobnie do śmierci wierzył, że dotarł do Azji."),
            Wydarzenie(0, "Kopernik ogłasza, że Ziemia krąży wokół Słońca", 1543, "Jego książka wyszła w roku, w którym zmarł."),
            Wydarzenie(0, "Potop szwedzki", 1655, "Szwedzi nie zdobyli wtedy klasztoru na Jasnej Górze."),
            Wydarzenie(0, "Sobieski wygrywa bitwę pod Wiedniem", 1683, "Do ataku ruszyła husaria."),
            Wydarzenie(0, "Deklaracja niepodległości USA", 1776, "Jej główny autor, Thomas Jefferson, zmarł dokładnie w jej 50. rocznicę."),
            Wydarzenie(0, "Konstytucja 3 maja", 1791, "Uważa się ją za pierwszą spisaną konstytucję w Europie."),
            Wydarzenie(0, "Napoleon przegrywa pod Waterloo", 1815, "Po przegranej trafił na Wyspę Świętej Heleny."),
            Wydarzenie(0, "„Pan Tadeusz”", 1834, "Adam Mickiewicz wydał go w Paryżu."),
            Wydarzenie(0, "Wynalezienie telefonu", 1876, "Tego samego dnia co Bell do urzędu patentowego zgłosił się też jego konkurent."),
            Wydarzenie(0, "Ukończenie wieży Eiffla", 1889, "Miała stać tylko 20 lat."),
            Wydarzenie(0, "Pierwszy lot samolotu braci Wright", 1903, "Trwał 12 sekund, a samolot pokonał w tym czasie 37 metrów."),
            Wydarzenie(0, "Zatonięcie Titanica", 1912, "To był jego pierwszy rejs z pasażerami."),
            Wydarzenie(0, "Wybuch I wojny światowej", 1914, "Zaczęło się od zamachu na arcyksięcia Franciszka Ferdynanda w Sarajewie."),
            Wydarzenie(0, "Odzyskanie niepodległości", 1918, "Świętujemy je 11 listopada. Dzień wcześniej do Warszawy przyjechał Piłsudski."),
            Wydarzenie(0, "Myszka Miki w „Parowcu Willie”", 1928, "Głosu użyczył jej sam Walt Disney."),
            Wydarzenie(0, "Wybuch II wojny światowej", 1939, "Zaczęło się 1 września od ataku Niemiec na Polskę."),
            Wydarzenie(0, "Koniec II wojny światowej", 1945, "W Europie walki ustały w maju, a Japonia skapitulowała we wrześniu."),
            Wydarzenie(0, "Pierwszy człowiek w kosmosie", 1961, "Lot Jurija Gagarina trwał 108 minut."),
            Wydarzenie(0, "Pierwsi ludzie na Księżycu", 1969, "Załoga Apollo 11 przywiozła na Ziemię ponad 21 kilogramów skał i pyłu."),
            Wydarzenie(0, "Wybór Jana Pawła II na papieża", 1978, "Był pierwszym od 455 lat papieżem spoza Włoch."),
            Wydarzenie(0, "Katastrofa w Czarnobylu", 1986, "Elektrownia stała na terenie dzisiejszej Ukrainy, wtedy części ZSRR."),
            Wydarzenie(0, "Upadek muru berlińskiego", 1989, "Mur dzielił miasto przez 28 lat."),
            Wydarzenie(0, "Zamach na World Trade Center", 2001, "Obie wieże zawaliły się w niecałe dwie godziny."),
            Wydarzenie(0, "Polska wstępuje do Unii Europejskiej", 2004, "Traktat podpisano rok wcześniej w Atenach."),
            Wydarzenie(0, "Premiera pierwszego iPhone’a", 2007, "Najtańszy model miał tylko 4 GB pamięci."),
            Wydarzenie(0, "Euro w Polsce i Ukrainie", 2012, "W finale Hiszpania wygrała z Włochami 4:0."),
            Wydarzenie(0, "Wybuch pandemii koronawirusa", 2020, "Światowa Organizacja Zdrowia ogłosiła ją 11 marca."),
        ),
        "Wynalazki" to listOf(
            Wydarzenie(0, "Gutenberg drukuje Biblię", 1455, "Do dziś zachowało się 49 egzemplarzy, nie wszystkie w całości."),
            Wydarzenie(0, "Pierwszy lot ludzi balonem", 1783, "Dwa miesiące wcześniej balonem poleciały owca, kaczka i kogut."),
            Wydarzenie(0, "Pierwsza szczepionka", 1796, "Edward Jenner chronił nią przed ospą prawdziwą."),
            Wydarzenie(0, "Pierwsza bateria elektryczna", 1800, "Zbudował ją Alessandro Volta. Od jego nazwiska pochodzi wolt."),
            Wydarzenie(0, "Pierwsza publiczna kolej parowa", 1825, "Ruszyła w Anglii, między miastami Stockton i Darlington."),
            Wydarzenie(0, "Lampa naftowa Ignacego Łukasiewicza", 1853, "Oświetliła nocną operację w szpitalu we Lwowie."),
            Wydarzenie(0, "Pierwsze metro na świecie", 1863, "Otwarto je w Londynie, a wagony ciągnęły parowozy."),
            Wydarzenie(0, "Dynamit Alfreda Nobla", 1867, "Pieniądze z wynalazków Nobel przeznaczył na słynne nagrody."),
            Wydarzenie(0, "Wynalezienie telefonu", 1876, "Tego samego dnia co Bell do urzędu patentowego zgłosił się też jego konkurent."),
            Wydarzenie(0, "Żarówka Edisona", 1879, "Pierwsza udana świeciła ponad 13 godzin."),
            Wydarzenie(0, "Samochód Karla Benza", 1886, "Miał tylko trzy koła."),
            Wydarzenie(0, "Odkrycie promieni rentgenowskich", 1895, "Röntgen nazwał je promieniami X, bo nie wiedział jeszcze, czym są."),
            Wydarzenie(0, "Aspiryna", 1899, "Nazwę wymyśliła firma Bayer."),
            Wydarzenie(0, "Pierwszy sygnał radiowy przez Atlantyk", 1901, "Marconi odebrał literę S nadaną alfabetem Morse’a."),
            Wydarzenie(0, "Pierwszy lot samolotu braci Wright", 1903, "Trwał 12 sekund, a samolot pokonał w tym czasie 37 metrów."),
            Wydarzenie(0, "Ford Model T, auto dla zwykłych ludzi", 1908, "Wyprodukowano ich ponad 15 milionów."),
            Wydarzenie(0, "Pierwszy pokaz telewizji", 1926, "John Logie Baird pokazał ją naukowcom w Londynie."),
            Wydarzenie(0, "Odkrycie penicyliny, pierwszego antybiotyku", 1928, "Fleming zauważył przypadkiem, że pleśń zabija bakterie w jego szalce."),
            Wydarzenie(0, "Patent na długopis", 1938, "László Bíró był dziennikarzem i miał dość rozmazanego atramentu."),
            Wydarzenie(0, "Pierwsza kuchenka mikrofalowa w sprzedaży", 1947, "Miała około 1,8 metra wysokości i ważyła 340 kilogramów."),
            Wydarzenie(0, "Odkrycie budowy DNA", 1953, "Watson i Crick pokazali, że wygląda jak skręcona drabina."),
            Wydarzenie(0, "Klocki LEGO, jakie znamy dziś", 1958, "Klocki z tamtego roku nadal pasują do dzisiejszych."),
            Wydarzenie(0, "Pierwszy człowiek w kosmosie", 1961, "Lot Jurija Gagarina trwał 108 minut."),
            Wydarzenie(0, "Pierwszy przeszczep serca u człowieka", 1967, "Operację w Kapsztadzie przeprowadził Christiaan Barnard."),
            Wydarzenie(0, "Pierwsza rozmowa przez telefon komórkowy", 1973, "Telefon ważył ponad kilogram."),
            Wydarzenie(0, "Kostka Rubika", 1974, "Wymyślił ją węgierski nauczyciel architektury Ernő Rubik."),
            Wydarzenie(0, "Pierwszy Walkman", 1979, "Firma Sony sprzedawała go najpierw tylko w Japonii."),
            Wydarzenie(0, "Pierwsze płyty CD w sklepach", 1982, "Najpierw można je było kupić w Japonii."),
            Wydarzenie(0, "Pierwszy SMS", 1992, "Miał treść „Merry Christmas”, czyli „Wesołych Świąt”."),
            Wydarzenie(0, "Narodziny owcy Dolly", 1996, "To pierwszy ssak sklonowany z dorosłej komórki."),
            Wydarzenie(0, "Premiera pierwszego iPhone’a", 2007, "Najtańszy model miał tylko 4 GB pamięci."),
            Wydarzenie(0, "Premiera ChatGPT", 2022, "Pierwszy milion użytkowników zebrał w pięć dni."),
        ),
        "Film i muzyka" to listOf(
            Wydarzenie(0, "Pierwszy płatny pokaz kina", 1895, "Bracia Lumière pokazali w paryskiej kawiarni dziesięć krótkich filmów."),
            Wydarzenie(0, "Myszka Miki w „Parowcu Willie”", 1928, "Głosu użyczył jej sam Walt Disney."),
            Wydarzenie(0, "„Królewna Śnieżka” Disneya", 1937, "Disney dostał za nią jednego dużego Oscara i siedem małych."),
            Wydarzenie(0, "„Czarnoksiężnik z Oz”", 1939, "Dorotkę zagrała Judy Garland, a piosenka „Over the Rainbow” dostała Oscara."),
            Wydarzenie(0, "Pierwsza Eurowizja", 1956, "Wystąpiło tylko siedem krajów, a wygrała Szwajcaria."),
            Wydarzenie(0, "Pierwszy film o Jamesie Bondzie", 1962, "W filmie „Doktor No” agenta 007 zagrał Sean Connery."),
            Wydarzenie(0, "Serial „Czterej pancerni i pies”", 1966, "Czołg nazywał się Rudy, a pies Szarik."),
            Wydarzenie(0, "„Sami swoi”, film o Kargulu i Pawlaku", 1967, "Powstały jeszcze dwie dalsze części."),
            Wydarzenie(0, "Rozpad zespołu The Beatles", 1970, "W kwietniu Paul McCartney ogłosił, że nie pracuje już z zespołem."),
            Wydarzenie(0, "„Ojciec chrzestny”", 1972, "Vita Corleone zagrał Marlon Brando."),
            Wydarzenie(0, "ABBA wygrywa Eurowizję", 1974, "Zaśpiewała piosenkę „Waterloo”."),
            Wydarzenie(0, "„Szczęki”", 1975, "Mechaniczny rekin ciągle się psuł, dlatego długo go nie widać."),
            Wydarzenie(0, "Premiera „Gwiezdnych wojen”", 1977, "Podtytuł „Nowa nadzieja” film dostał dopiero później."),
            Wydarzenie(0, "„Miś” Stanisława Barei", 1981, "Prezesa Ryszarda Ochódzkiego zagrał Stanisław Tym."),
            Wydarzenie(0, "Album „Thriller” Michaela Jacksona", 1982, "Żaden inny album na świecie nie sprzedał się lepiej."),
            Wydarzenie(0, "„Seksmisja”", 1984, "Główne role zagrali Jerzy Stuhr i Olgierd Łukaszewicz."),
            Wydarzenie(0, "„Powrót do przyszłości”", 1985, "Wehikułem czasu jest samochód DeLorean."),
            Wydarzenie(0, "„Dirty Dancing”", 1987, "Główne role zagrali Patrick Swayze i Jennifer Grey."),
            Wydarzenie(0, "„Kevin sam w domu”", 1990, "Kevin ma w filmie osiem lat, a zagrał go Macaulay Culkin."),
            Wydarzenie(0, "„Park Jurajski”", 1993, "Wyreżyserował go Steven Spielberg."),
            Wydarzenie(0, "„Król Lew”", 1994, "Muzykę do filmu napisał Hans Zimmer, a piosenki Elton John."),
            Wydarzenie(0, "„Titanic” Jamesa Camerona", 1997, "Zdobył 11 Oscarów, tyle samo co wcześniej „Ben-Hur”."),
            Wydarzenie(0, "Film „Ogniem i mieczem”", 1999, "Helenę zagrała Izabella Scorupco."),
            Wydarzenie(0, "„Shrek”", 2001, "Dostał pierwszego w historii Oscara dla pełnometrażowej animacji."),
            Wydarzenie(0, "„Piraci z Karaibów”, część pierwsza", 2003, "Jacka Sparrowa zagrał Johnny Depp."),
            Wydarzenie(0, "Serial „Ranczo”", 2006, "Jego akcja toczy się w fikcyjnych Wilkowyjach."),
            Wydarzenie(0, "„Avatar”", 2009, "Nakręcił go James Cameron, ten sam reżyser, który zrobił „Titanica”."),
            Wydarzenie(0, "„Gangnam Style”", 2012, "To pierwszy film na YouTube z miliardem wyświetleń."),
            Wydarzenie(0, "„Kraina lodu”", 2013, "Twórców zainspirowała „Królowa Śniegu” Andersena."),
            Wydarzenie(0, "Piosenka „Despacito”", 2017, "Jej teledysk jako pierwszy na YouTube przekroczył trzy miliardy wyświetleń."),
            Wydarzenie(0, "Serial „Squid Game”", 2021, "Powstał w Korei Południowej."),
            Wydarzenie(0, "Film „Barbie”", 2023, "Barbie zagrała Margot Robbie, a Kena Ryan Gosling."),
        ),
        "Sport" to listOf(
            Wydarzenie(0, "Pierwsze nowożytne igrzyska olimpijskie", 1896, "Zwycięzcy dostawali srebrny medal i gałązkę oliwną."),
            Wydarzenie(0, "Założenie klubu FC Barcelona", 1899, "Założył go Szwajcar Joan Gamper."),
            Wydarzenie(0, "Pierwszy wyścig Tour de France", 1903, "Wymyśliła go gazeta, która chciała sprzedawać więcej egzemplarzy."),
            Wydarzenie(0, "Pierwsze zimowe igrzyska olimpijskie", 1924, "Odbyły się we francuskim Chamonix."),
            Wydarzenie(0, "Pierwsze olimpijskie złoto dla Polski", 1928, "Halina Konopacka zdobyła je w Amsterdamie w rzucie dyskiem."),
            Wydarzenie(0, "Pierwsze mistrzostwa świata w piłce nożnej", 1930, "Wygrał gospodarz, Urugwaj. W finale pokonał Argentynę 4:2."),
            Wydarzenie(0, "Jesse Owens zdobywa cztery złota w Berlinie", 1936, "Wygrał biegi na 100 i 200 metrów, sztafetę i skok w dal."),
            Wydarzenie(0, "Pierwsze wejście na Mount Everest", 1953, "Na szczycie stanęli Edmund Hillary i Tenzing Norgay."),
            Wydarzenie(0, "Pelé pierwszy raz zostaje mistrzem świata", 1958, "Miał wtedy 17 lat."),
            Wydarzenie(0, "Muhammad Ali zostaje mistrzem świata w boksie", 1964, "Walczył jeszcze pod nazwiskiem Cassius Clay."),
            Wydarzenie(0, "Trzecie miejsce Polski na mundialu w RFN", 1974, "Królem strzelców był Grzegorz Lato, który zdobył siedem bramek."),
            Wydarzenie(0, "Olimpijskie złoto Ireny Szewińskiej w Montrealu", 1976, "Wygrała bieg na 400 metrów i pobiła rekord świata."),
            Wydarzenie(0, "Kozakiewicz pokazuje swój słynny gest", 1980, "Zrobił to w Moskwie, gdy wygrywał skok o tyczce."),
            Wydarzenie(0, "Polska drugi raz trzecia na mundialu", 1982, "W meczu o trzecie miejsce pokonała Francję 3:2."),
            Wydarzenie(0, "Maradona strzela gola „ręką Boga”", 1986, "Cztery minuty później minął pięciu Anglików i strzelił „gola stulecia”."),
            Wydarzenie(0, "Pierwsze mistrzostwo NBA Michaela Jordana", 1991, "Z Chicago Bulls zdobył potem jeszcze pięć tytułów."),
            Wydarzenie(0, "Gołota przegrywa z Bowe’em przez dyskwalifikację", 1996, "W obu walkach z nim uderzał poniżej pasa."),
            Wydarzenie(0, "Tyson odgryza kawałek ucha Holyfieldowi", 1997, "Został za to zdyskwalifikowany."),
            Wydarzenie(0, "Pierwsza Kryształowa Kula Adama Małysza", 2001, "W tym samym sezonie wygrał też Turniej Czterech Skoczni."),
            Wydarzenie(0, "Pudzianowski pierwszy raz najsilniejszym człowiekiem świata", 2002, "Zdobył ten tytuł pięć razy, najwięcej w historii."),
            Wydarzenie(0, "Olimpijskie złoto Otylii Jędrzejczak", 2004, "Zdobyła je w Atenach na 200 metrów stylem motylkowym."),
            Wydarzenie(0, "Robert Kubica wygrywa wyścig Formuły 1", 2008, "Wygrał Grand Prix Kanady."),
            Wydarzenie(0, "Usain Bolt bije rekord świata na 100 metrów", 2009, "Przebiegł je w Berlinie w 9,58 sekundy."),
            Wydarzenie(0, "Pierwsze olimpijskie złoto Justyny Kowalczyk", 2010, "Wygrała w Vancouver bieg na 30 kilometrów."),
            Wydarzenie(0, "Euro w Polsce i Ukrainie", 2012, "W finale Hiszpania wygrała z Włochami 4:0."),
            Wydarzenie(0, "Polscy siatkarze mistrzami świata w Polsce", 2014, "W finale w katowickim Spodku pokonali Brazylię."),
            Wydarzenie(0, "Lewandowski strzela 5 goli w 9 minut", 2015, "Wszedł na boisko z ławki, gdy Bayern przegrywał 0:1."),
            Wydarzenie(0, "Stoch wygrywa wszystkie konkursy Turnieju Czterech Skoczni", 2018, "Przed nim udało się to tylko Svenowi Hannawaldowi."),
            Wydarzenie(0, "Iga Świątek pierwszy raz wygrywa Roland Garros", 2020, "W całym turnieju nie przegrała ani jednego seta."),
            Wydarzenie(0, "Messi zostaje mistrzem świata", 2022, "Argentyna wygrała w finale z Francją po rzutach karnych."),
            Wydarzenie(0, "Olimpijskie złoto Aleksandry Mirosław", 2024, "Wygrała w Paryżu wspinaczkę na czas."),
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
