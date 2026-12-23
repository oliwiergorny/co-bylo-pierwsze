# Co było pierwsze

Gra na Androida o kolejności wydarzeń. Gracz zgaduje, co wydarzyło się wcześniej, układa wydarzenia po kolei i wstawia je na oś czasu. Może grać na gotowych zestawach, pobrać kolejne z małego serwisu REST albo stworzyć własne.

Projekt zaliczeniowy z przedmiotu „Programowanie urządzeń mobilnych”. Autor: Oliwier Górny.

**Cel:** pomóc zapamiętać daty. Zamiast wkuwać rok, gracz porównuje wydarzenia ze sobą, a po każdej odpowiedzi widzi prawdziwe daty i ciekawostkę.

## Ekrany

| Start | Szczegóły zestawu | Pojedynek | Ocena odpowiedzi |
|---|---|---|---|
| ![Start](docs/zrzuty/start.png) | ![Szczegóły](docs/zrzuty/szczegoly.png) | ![Pojedynek](docs/zrzuty/pojedynek.png) | ![Ocena](docs/zrzuty/ocena.png) |

| Ułóż serię | Wstaw na oś | Wynik | Formularz wydarzenia |
|---|---|---|---|
| ![Ułóż serię](docs/zrzuty/uloz-serie.png) | ![Wstaw na oś](docs/zrzuty/wstaw-na-os.png) | ![Wynik](docs/zrzuty/wynik.png) | ![Formularz](docs/zrzuty/formularz.png) |

| Walidacja | Zestawy do pobrania | Brak połączenia | Kosz |
|---|---|---|---|
| ![Walidacja](docs/zrzuty/walidacja.png) | ![Pobieranie](docs/zrzuty/pobieranie.png) | ![Brak połączenia](docs/zrzuty/brak-polaczenia.png) | ![Kosz](docs/zrzuty/kosz.png) |

## Zasady gry

| Tryb | Na czym polega | Punkty | Czego potrzebuje |
|---|---|---|---|
| Pojedynek | 10 pytań: które z dwóch wydarzeń było wcześniej. Jeśli zestaw na to pozwala, dzieli je co najmniej 20 lat, a pytania się nie powtarzają. | 10 za dobrą odpowiedź i 2 więcej za każdą poprzednią z rzędu, najwyżej 20 | 2 wydarzenia z różnych lat |
| Ułóż serię | 3 rundy po 5 wydarzeń do ustawienia po kolei. Gra stara się, żeby daty dzieliło około 10 lat. | 1 za każdą dobrze ustawioną parę, najwyżej 10 w rundzie | 5 wydarzeń |
| Wstaw na oś | Kolejne wydarzenia trafiają na oś czasu, najwyżej 10 w jednej grze. Gra stara się, żeby daty dzieliło około 10 lat. | 10 za trafienie, trzeci błąd kończy grę | 5 wydarzeń |

Wydarzenia z tego samego roku pasują w każdej kolejności. W małych zestawach i tam, gdzie są same nowe daty, odstępy bywają mniejsze.

## Budowa

Aplikacja używa wzorca MVVM (w wymaganiach zapisanego jako „MVVC”): ekran → ViewModel → repozytorium → baza Room albo API.

| Moduł | Zawartość |
|---|---|
| `domena` | Zasady gry, walidacja i modele. Czysty Kotlin, bez Androida. |
| `app` | Aplikacja: ekrany w Compose, ViewModele, repozytorium, Room i Retrofit. |
| `serwis` | Mikroserwis REST w Ktorze, z sześcioma zestawami do pobrania. |

`app` i `serwis` zależą od `domena`, więc oba korzystają z tych samych modeli.

### Graf nawigacji

Kod grafu: [Nawigacja.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/ui/nawigacja/Nawigacja.kt), trasy z argumentami: [Trasy.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/ui/nawigacja/Trasy.kt).

```mermaid
flowchart TD
    Start -->|zestawId| Szczegoly[Szczegóły zestawu]
    Start --> NowyZestaw[Formularz zestawu]
    Start --> Pobieranie[Zestawy do pobrania]
    Start --> Kosz
    NowyZestaw -->|"zapis, zestawId"| Szczegoly
    Szczegoly -->|zestawId| NowyZestaw
    Szczegoly -->|"zestawId, wydarzenieId"| Wydarzenie[Formularz wydarzenia]
    Szczegoly -->|"zestawId, tryb"| Gra
    Gra -->|"zestawId, tryb, wynikId"| Wynik
    Wynik -->|"zestawId, tryb"| Gra
```

Po skończonej grze ekran gry znika ze stosu, więc „Wstecz” na ekranie wyniku wraca do szczegółów zestawu.

### Model danych

| Tabela | Kolumny | Relacja |
|---|---|---|
| `zestawy` | `id`, `nazwa`, `usunietoO` (`null` oznacza zestaw aktywny) | |
| `wydarzenia` | `id`, `zestawId`, `nazwa`, `rok` (p.n.e. jako liczba ujemna), `ciekawostka` | wiele wydarzeń w jednym zestawie, klucz obcy `zestawId` |
| `wyniki` | `id`, `zestawId`, `tryb`, `punkty`, `zagranoO` | wiele wyników jednego zestawu, klucz obcy `zestawId` |

- **Soft delete:** przeniesienie do kosza wpisuje czas do `usunietoO`. Przywrócenie wpisuje tam `null`.
- **Hard delete:** „Usuń na stałe” kasuje wiersz, a `ForeignKey.CASCADE` kasuje też wydarzenia i wyniki zestawu.

### Zestawy wydarzeń

Gra jest dla każdego, także dla kogoś, kto nie zna dat. Dlatego w zestawach są tylko znane wydarzenia, a pierwszy zestaw to mieszanka tych najbardziej znanych. Jest 10 zestawów po 31–34 wydarzenia, każde z rokiem i ciekawostką:

- **od razu w aplikacji:** Na rozgrzewkę, Wynalazki, Film i muzyka, Sport
- **do pobrania z serwisu:** Komputery i internet, Historia Polski, Gry komputerowe, Historia świata, Słynne budowle, Książki i bajki

Zestawy startowe trafiają do bazy tylko przy jej tworzeniu, czyli przy pierwszym uruchomieniu. Po aktualizacji ze starszej wersji nowe pojawią się dopiero po ponownej instalacji, która usuwa też własne zestawy i wyniki. Bez niej zostaje też stary rekord w „Wstaw na oś”, którego może nie dać się pobić, bo gra ma teraz najwyżej 10 rund. Źródła wszystkich dat: [docs/zrodla-dat.md](docs/zrodla-dat.md).

Aplikacja rozpoznaje pobrany zestaw po nazwie. Dlatego własny zestaw o takiej samej nazwie trzeba przemianować, żeby pobrać gotowy. Zestaw z kosza można pobrać drugi raz, a po przywróceniu będą dwa takie same.

## Uruchomienie

Potrzebne: Android Studio z SDK 36 i emulator z Androidem 8.0 (API 26) lub nowszym.

### Aplikacja

1. W Android Studio wybierz **File > Open** i wskaż folder repozytorium.
2. Poczekaj na koniec synchronizacji Gradle.
3. Wybierz konfigurację `app` i emulator, potem kliknij **Run**.

Gra działa bez serwisu. Serwis jest potrzebny tylko do pobierania nowych zestawów.

### Serwis

W zakładce **Terminal** w Android Studio:

```powershell
.\gradlew.bat :serwis:run
```

Serwis działa pod adresem `http://localhost:8080` i zatrzymuje się po naciśnięciu Ctrl+C. Emulator łączy się z nim przez adres `10.0.2.2`, który oznacza komputer, na którym działa emulator. Aplikacja pozwala na zwykłe HTTP tylko dla tego adresu ([siec.xml](app/src/main/res/xml/siec.xml)). Na prawdziwym telefonie pobieranie nie zadziała, a reszta aplikacji tak.

Jeśli `gradlew` nie znajduje Javy, wskaż tę z Android Studio (popraw ścieżkę, jeśli masz inną):

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
```

## REST API

| Zapytanie | Odpowiedź |
|---|---|
| `GET /zestawy` | 200 i lista zestawów |
| `GET /zestawy/{id}` | 200 i zestaw z wydarzeniami |
| `GET /zestawy/{id}`, gdy takiego id nie ma | 404 i opis błędu |
| `GET /zestawy/{id}`, gdy id nie jest liczbą | 400 i opis błędu |

`GET /zestawy`:

```json
[
  {"id": 1, "nazwa": "Komputery i internet", "liczbaWydarzen": 32},
  {"id": 2, "nazwa": "Historia Polski", "liczbaWydarzen": 32},
  {"id": 3, "nazwa": "Gry komputerowe", "liczbaWydarzen": 31},
  {"id": 4, "nazwa": "Historia świata", "liczbaWydarzen": 33},
  {"id": 5, "nazwa": "Słynne budowle", "liczbaWydarzen": 32},
  {"id": 6, "nazwa": "Książki i bajki", "liczbaWydarzen": 34}
]
```

`GET /zestawy/1` (skrócone do jednego wydarzenia):

```json
{
  "id": 1,
  "nazwa": "Komputery i internet",
  "wydarzenia": [
    {
      "id": 1,
      "nazwa": "Ukończenie wielkiego komputera ENIAC",
      "rok": 1945,
      "ciekawostka": "Ważył około 27 ton i zajmował całe pomieszczenie."
    }
  ]
}
```

`GET /zestawy/999`:

```json
{"blad": "Nie ma zestawu o id 999"}
```

## Testy

| Co | Polecenie | Wynik z 23.12.2026 |
|---|---|---|
| Jednostkowe domeny | `.\gradlew.bat :domena:test` | 46 z 46 |
| Jednostkowe aplikacji (ViewModele, repozytorium) | `.\gradlew.bat :app:testDebugUnitTest` | 26 z 26 |
| Serwis, w tym integracyjne przez HTTP | `.\gradlew.bat :serwis:test` | 6 z 6 |
| Integracyjne na emulatorze (Room i cała gra) | `.\gradlew.bat :app:connectedDebugAndroidTest` | 13 z 13 |
| Mutacyjne domeny (Pitest) | `.\gradlew.bat :domena:pitest` | 137 ze 160 mutantów zabitych, 86% |
| Lint | `.\gradlew.bat :app:lintDebug` | 0 błędów |

Kod powstawał w cyklu TDD: w historii commitów test jest przed kodem, który go spełnia („najpierw test”).

**Pitest:** pokrycie linii to 94% (168 ze 178), a budowanie nie przechodzi poniżej 80% zabitych mutantów. Pominięte są tylko serializery JSON, które generuje kompilator. Pozostałe 23 mutanty to głównie kod, który Kotlin dopisuje sam (domyślne metody interfejsów i wnętrze `count`, `all`, `sortedBy`).

**Pitest na Windowsie nie znajduje testów, gdy ścieżka do projektu ma polskie znaki.** Wtedy podłącz folder jako dysk i uruchom go stamtąd:

```powershell
subst X: "$PWD"; Push-Location X:\; .\gradlew.bat :domena:pitest; Pop-Location; subst X: /D
```

Raport jest w `domena/build/reports/pitest/index.html`.

## Biblioteki

| Biblioteka | Do czego |
|---|---|
| Jetpack Compose, Material 3 | Interfejs |
| Navigation Compose | Przechodzenie między ekranami |
| Lifecycle ViewModel | Stan ekranów |
| Room (z KSP) | Baza danych |
| Retrofit, kotlinx.serialization | Pobieranie zestawów i JSON |
| Ktor, Logback | Serwis REST i jego logi |
| JUnit 4, coroutines-test, Compose UI Test | Testy |
| Pitest | Testy mutacyjne |

Wersje są w [libs.versions.toml](gradle/libs.versions.toml).

## Wymagania techniczne i miejsce w kodzie

| Wymaganie | Gdzie |
|---|---|
| Kotlin | Cały kod, bez plików Java |
| Git i GitHub | To repozytorium, commity po każdym etapie, tag `v1.4.1` |
| Singleton | `Baza.pobierz` w [Baza.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/dane/Baza.kt), `object ZasadyPunktacji`, `object KatalogZestawow` |
| MVVM („MVVC”) | Pakiety `ui/*` (ekran i ViewModel) oraz [Repozytorium.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/dane/Repozytorium.kt) |
| Clean Code, No Dead Code | Krótkie funkcje, nazwy po polsku, zero błędów lint, brak nieużywanych zasobów i importów |
| Relacyjna baza danych | Trzy tabele z kluczami obcymi: [Encje.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/dane/Encje.kt) |
| SOLID | Jedna odpowiedzialność: `Walidator`, `Repozytorium`. Otwarte na rozszerzenia: nowy tryb to nowa klasa, wpis w `RodzajTrybu` i wygląd ekranu, a `GraViewModel` zostaje bez zmian. Podstawianie: `GraViewModel` zna tylko `TrybGry`. Małe interfejsy: `Losujacy`, `Punktowany`. Odwrócenie zależności: `Repozytorium` dostaje interfejsy DAO i `ZestawyApi`, a testy podstawiają swoje. |
| DRY | Wspólne `TrybGry`, `Punktowany`, [Elementy.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/ui/wspolne/Elementy.kt), modele z `domena` używane w aplikacji i w serwisie |
| KISS | Bez Hilta i bez osobnych klas dla każdej warstwy. Repozytorium tworzy jedna klasa: `CoByloPierwszeApp`. |
| Polimorfizm | `GraViewModel` wywołuje `gra.odpowiedz()` tak samo dla każdego trybu |
| Klasa abstrakcyjna | [TrybGry.kt](domena/src/main/kotlin/pl/merito/gorny/cobylopierwsze/domena/TrybGry.kt) |
| Interfejsy | [Losujacy.kt](domena/src/main/kotlin/pl/merito/gorny/cobylopierwsze/domena/Losujacy.kt), [Punktowany.kt](domena/src/main/kotlin/pl/merito/gorny/cobylopierwsze/domena/Punktowany.kt), interfejsy DAO, `ZestawyApi` |
| Wielodziedziczenie | `Pojedynek`, `UlozSerie` i `WstawNaOs` dziedziczą po `TrybGry` oraz po dwóch interfejsach z gotowym kodem. Kotlin nie pozwala dziedziczyć po dwóch klasach. |
| Klasy i obiekty | `data class Wydarzenie`, `object ZasadyPunktacji`, `companion object` w `Walidator` i `Baza` |
| CRUD | [ZestawDao.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/dane/ZestawDao.kt), [WydarzenieDao.kt](app/src/main/kotlin/pl/merito/gorny/cobylopierwsze/dane/WydarzenieDao.kt) |
| Soft delete i hard delete | `ustawUsunietoO` i `usunNaStale` w `ZestawDao` |
| Mikroserwis REST API | [Serwis.kt](serwis/src/main/kotlin/pl/merito/gorny/cobylopierwsze/serwis/Serwis.kt) |
| Testy jednostkowe | `domena/src/test`, `app/src/test` |
| Testy integracyjne | [SerwisTest.kt](serwis/src/test/kotlin/pl/merito/gorny/cobylopierwsze/serwis/SerwisTest.kt), [BazaTest.kt](app/src/androidTest/kotlin/pl/merito/gorny/cobylopierwsze/dane/BazaTest.kt), [CalaGraTest.kt](app/src/androidTest/kotlin/pl/merito/gorny/cobylopierwsze/ui/CalaGraTest.kt) |
| Testy mutacyjne | Pitest w [domena/build.gradle.kts](domena/build.gradle.kts) |
