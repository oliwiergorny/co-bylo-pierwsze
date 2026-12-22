package pl.merito.gorny.cobylopierwsze.dane

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import pl.merito.gorny.cobylopierwsze.domena.Wydarzenie

/** Room woła onCreate tylko raz, przy tworzeniu pliku bazy, więc usunięty zestaw sam nie wraca. */
object DodajZestawyStartowe : RoomDatabase.Callback() {

    val zestawy = mapOf(
        "Wynalazki" to listOf(
            Wydarzenie(0, "Pierwszy lot ludzi balonem", 1783, "Dwa miesiące wcześniej balonem poleciały owca, kaczka i kogut."),
            Wydarzenie(0, "Stetoskop", 1816, "Zaczęło się od kartki zwiniętej w rulon, którą lekarz przyłożył do klatki piersiowej."),
            Wydarzenie(0, "Patent na dynamit", 1867, "Alfred Nobel wziął nazwę od greckiego słowa, które znaczy „siła”."),
            Wydarzenie(0, "Patent na telefon", 1876, "Tego samego dnia co Bell w urzędzie zgłosił się też jego konkurent, Elisha Gray."),
            Wydarzenie(0, "Fonograf Edisona", 1877, "Na próbę Edison nagrał dziecięcy wierszyk o Mary i jej owieczce."),
            Wydarzenie(0, "Odkrycie promieni X", 1895, "Röntgen dał im literę X, bo nie wiedział jeszcze, czym są."),
            Wydarzenie(0, "Pierwszy lot samolotu braci Wright", 1903, "Trwał 12 sekund, a samolot pokonał w tym czasie 37 metrów."),
            Wydarzenie(0, "Odkrycie penicyliny", 1928, "Fleming zauważył przypadkiem, że pleśń zabija bakterie w jego szalce."),
            Wydarzenie(0, "Patent na długopis", 1938, "László Bíró był dziennikarzem i miał dość rozmazanego atramentu."),
            Wydarzenie(0, "Pierwszy tranzystor", 1947, "Jego trzej twórcy dostali za niego Nagrodę Nobla w 1956 roku."),
            Wydarzenie(0, "Sputnik 1", 1957, "Pierwszy sztuczny satelita ważył niecałe 84 kilogramy i nadawał sygnał przez 22 dni."),
            Wydarzenie(0, "Patent na współczesny klocek LEGO", 1958, "Klocki z tamtego roku nadal pasują do dzisiejszych."),
            Wydarzenie(0, "Pierwszy laser", 1960, "Świecił na czerwono, a jego sercem był syntetyczny rubin."),
            Wydarzenie(0, "Kostka Rubika", 1974, "Jej twórca sam potrzebował około miesiąca, żeby ją ułożyć."),
        ),
        "Kosmos" to listOf(
            Wydarzenie(0, "Kopernik ogłasza, że Ziemia krąży wokół Słońca", 1543, "Jego książka wyszła drukiem w Norymberdze, w roku jego śmierci."),
            Wydarzenie(0, "Galileusz odkrywa księżyce Jowisza", 1610, "Cztery największe to Io, Europa, Ganimedes i Kallisto."),
            Wydarzenie(0, "Odkrycie Urana", 1781, "William Herschel myślał najpierw, że to kometa."),
            Wydarzenie(0, "Odkrycie Neptuna", 1846, "Najpierw wyliczono, gdzie powinien być, a dopiero potem zobaczono go przez teleskop."),
            Wydarzenie(0, "Odkrycie Plutona", 1930, "Nazwę zaproponowała jedenastoletnia Venetia Burney z Oksfordu."),
            Wydarzenie(0, "Pierwszy człowiek w kosmosie", 1961, "Lot Jurija Gagarina trwał 108 minut."),
            Wydarzenie(0, "Pierwsza kobieta w kosmosie", 1963, "Walentina Tiereszkowa okrążyła Ziemię 48 razy."),
            Wydarzenie(0, "Pierwszy spacer kosmiczny", 1965, "Skafander Aleksieja Leonowa tak się nadął, że kosmonauta nie mieścił się w śluzie."),
            Wydarzenie(0, "Pierwsi ludzie na Księżycu", 1969, "Załoga Apollo 11 przywiozła na Ziemię ponad 21 kilogramów skał i pyłu."),
            Wydarzenie(0, "Start sond Voyager", 1977, "Obie wiozą złotą płytę z pozdrowieniami w 55 językach."),
            Wydarzenie(0, "Pierwszy Polak w kosmosie", 1978, "Mirosław Hermaszewski spędził tam prawie osiem dni."),
            Wydarzenie(0, "Start teleskopu Hubble’a", 1990, "Miał wadę, którą astronauci naprawili na orbicie trzy lata później."),
            Wydarzenie(0, "Łazik Curiosity ląduje na Marsie", 2012, "Jest wielkości samochodu i bada skały laserem."),
            Wydarzenie(0, "Pierwsze zdjęcie czarnej dziury", 2019, "Zrobiła je sieć teleskopów z różnych stron świata."),
            Wydarzenie(0, "Start teleskopu Webba", 2021, "Leciał złożony, bo rozłożony nie zmieściłby się w rakiecie."),
        ),
        "Sport" to listOf(
            Wydarzenie(0, "Powstanie angielskiego związku piłkarskiego", 1863, "Założono go na spotkaniu w londyńskiej tawernie."),
            Wydarzenie(0, "Wymyślenie koszykówki", 1891, "Pierwszym koszem był kosz na brzoskwinie."),
            Wydarzenie(0, "Pierwsze nowożytne igrzyska olimpijskie", 1896, "Zwycięzcy dostawali srebrny medal i gałązkę oliwną."),
            Wydarzenie(0, "Pierwszy Tour de France", 1903, "Wymyśliła go gazeta, która chciała sprzedawać więcej egzemplarzy."),
            Wydarzenie(0, "Pierwsze zimowe igrzyska olimpijskie", 1924, "Odbyły się we francuskim Chamonix."),
            Wydarzenie(0, "Pierwsze mistrzostwa świata w piłce nożnej", 1930, "Wygrał gospodarz, Urugwaj. W finale pokonał Argentynę 4:2."),
            Wydarzenie(0, "Pierwsze wejście na Mount Everest", 1953, "Na szczycie stanęli Edmund Hillary i Tenzing Norgay."),
            Wydarzenie(0, "Pierwsza mila poniżej 4 minut", 1954, "Przebiegł ją Roger Bannister, który został potem neurologiem."),
            Wydarzenie(0, "Trzecie miejsce Polski na mundialu w RFN", 1974, "Królem strzelców był Grzegorz Lato, który zdobył siedem bramek."),
            Wydarzenie(0, "Pierwsze zimowe wejście na Mount Everest", 1980, "Dokonali tego Polacy: Krzysztof Wielicki i Leszek Cichy."),
            Wydarzenie(0, "Koszykarski Dream Team na igrzyskach", 1992, "W jednej drużynie grali Michael Jordan, Magic Johnson i Larry Bird."),
            Wydarzenie(0, "Pierwsza Kryształowa Kula Adama Małysza", 2001, "W tym samym sezonie wygrał też Turniej Czterech Skoczni."),
            Wydarzenie(0, "Usain Bolt biegnie 100 metrów w 9,58 sekundy", 2009, "Rekord padł na mistrzostwach świata w Berlinie."),
            Wydarzenie(0, "Euro w Polsce i Ukrainie", 2012, "W finale Hiszpania wygrała z Włochami 4:0."),
            Wydarzenie(0, "Iga Świątek pierwszy raz wygrywa Roland Garros", 2020, "W całym turnieju nie przegrała ani jednego seta."),
        ),
        "Film i muzyka" to listOf(
            Wydarzenie(0, "Pierwszy płatny pokaz filmów braci Lumière", 1895, "W paryskiej kawiarni pokazano dziesięć krótkich filmów."),
            Wydarzenie(0, "„Śpiewak jazzbandu”", 1927, "Pierwszy film pełnometrażowy, w którym słychać mówiących aktorów."),
            Wydarzenie(0, "Myszka Miki w „Parowcu Willie”", 1928, "Głosu użyczył jej sam Walt Disney."),
            Wydarzenie(0, "Pierwsza ceremonia Oscarów", 1929, "Trwała tylko 15 minut."),
            Wydarzenie(0, "„Królewna Śnieżka” Disneya", 1937, "Disney dostał za nią jednego dużego Oscara i siedem małych."),
            Wydarzenie(0, "Pierwszy Konkurs Piosenki Eurowizji", 1956, "Wystąpiło siedem krajów, a wygrał gospodarz, Szwajcaria."),
            Wydarzenie(0, "Festiwal Woodstock", 1969, "Przyjechało na niego ponad 400 tysięcy osób."),
            Wydarzenie(0, "Premiera „Gwiezdnych wojen”", 1977, "Podtytuł „Nowa nadzieja” film dostał dopiero później."),
            Wydarzenie(0, "Start telewizji MTV", 1981, "Zaczęła od teledysku „Video Killed the Radio Star”."),
            Wydarzenie(0, "Album „Thriller” Michaela Jacksona", 1982, "Żaden inny album na świecie nie sprzedał się lepiej."),
            Wydarzenie(0, "Koncert Live Aid", 1985, "Odbywał się tego samego dnia w Londynie i w Filadelfii."),
            Wydarzenie(0, "„Toy Story”", 1995, "Pierwszy film pełnometrażowy w całości zrobiony na komputerze."),
            Wydarzenie(0, "„Titanic” Jamesa Camerona", 1997, "Zdobył 11 Oscarów, tyle samo co wcześniej „Ben-Hur”."),
            Wydarzenie(0, "Pierwszy film na YouTube", 2005, "Trwa 19 sekund i pokazuje słonie w zoo."),
            Wydarzenie(0, "Oscar dla filmu „Ida”", 2015, "To pierwszy polski film z Oscarem dla najlepszego filmu nieanglojęzycznego."),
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
