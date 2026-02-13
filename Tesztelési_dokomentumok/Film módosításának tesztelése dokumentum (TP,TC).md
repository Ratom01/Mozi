# Tesztjegyzőkönyv - `Film módosításának teszteléséhez'

Az alábbi tesztdokumentum a `MovieBase` projekthez tartozó `8.3.17.4. Film módosítása` funkcióihoz készült. Felelőse: `Herczeg Adrián`.

``` 
## 1. Teszteljárások (TP)

### 1.1. Film adatok sikeres módosítása
- Azonosító: TP-01
- Tesztesetek: TC-01
- Leírás: Az adminisztrátor módosítja egy film adatait az űrlap helyes kitöltésével.
  - 0. lépés: Az adminisztrátor bejelentkezik, és navigál a "Film szerkesztése" oldalra.
  - 1. lépés: Töltsük ki az űrlap mezőit érvényes adatokkal a meglévő film módosításához.
  - 2. lépés: Kattintsunk a "Update Movie" gombra.
  - 3. lépés: Ellenőrizzük, hogy a film adatai sikeresen frissültek, és megjelennek a filmek listájában.

### 1.2. Hibaüzenetek ellenőrzése érvénytelen adatok esetén
- Azonosító: TP-02
- Tesztesetek: TC-02, TC-03
- Leírás: Teszteljük, hogy megfelelő hibaüzenetek jelennek meg, ha kötelező mezők érvénytelen adatokkal kerülnek módosításra.
  - 0. lépés: Az adminisztrátor bejelentkezik, és navigál a "Film szerkesztése" oldalra.
  - 1. lépés: Töltsük ki az űrlapot érvénytelen vagy hiányos adatokkal.
  - 2. lépés: Kattintsunk a "Update Movie" gombra.
  - 3. lépés: Ellenőrizzük, hogy megfelelő hibaüzenet jelenik meg.

## 2. Tesztesetek (TC)

### 2.1. Film adatok sikeres módosítása tesztesetek

#### 2.1.1. TC-01
- TP: TP-01
- Leírás: Film adatainak módosítása minden mező helyes kitöltésével.
- Bemenet: 
    -Film neve: "From"
    -Időtartam: 59
    -Megjelenés éve: 2023
    -Rendező: "Jack Bender"
    -Leírás: "The Matthews' family road trip takes a horrifying turn when they are detoured to a small town from which they cannot leave.
    -Évad: 5
    -Epizód: 9
- Művelet: Kattintson a "Update Movie" gombra.
- Elvárt kimenet: A film módosított adatai sikeresen megjelennek a filmek listájában.

### 2.2. Hibaüzenetek ellenőrzése tesztesetek

####2.2.1. TC-02
- TP: TP-02
- Leírás: Kötelező mező (film neve) üresre módosítása.
- Bemenet:
    - Film neve: üres
    - Időtartam: 47
    - Megjelenés éve: 2008
    - Rendező: "Vince Gilligan"
    - Leírás: "leírás"
    - Évad: 5
    - Epizód: 62
- Művelet: Kattintson a "Update Movie" gombra.
- Elvárt kimenet: "Kérjük töltse ki ezt a mezőt." hibaüzenet jelenik meg.

####2.2.2. TC-03
- TP: TP-02
- Leírás: Kötelező mező (időtartam) érvénytelen értékre módosítása.
- Bemenet:
    - Film neve: "Breaking Bad"
    - Időtartam: -10 perc
    - Megjelenés éve: 2008
    - Rendező: "Vince Gilligan"
    - Leírás: "A sorozat leírása."
    - Évad: 5
    - Epizód: 62
- Művelet: Kattintson a "Update Movie" gombra.
- Elvárt kimenet: "Az érték legyen nagyobb vagy egyenlő, mint 0." hibaüzenet jelenik meg.

## 3. Tesztriportok (TR)

### 3.1. Film adatok sikeres módosítása tesztriportjai

#### 3.1.1. TR-01 (TC-01)
- TP: TP-01
  - 1. lépés: Az "From" sorozat adatainak helyes kitöltése.
  - 2. lépés: A "Update Movie" gomb megnyomása.
  - 3. lépés: A film módosított adatai sikeresen megjelennek a filmek listájában.

### 3.2. Hibaüzenetek ellenőrzése tesztriportjai

#### 3.2.1. TR-02 (TC-02)
- TP: TP-02
  - 1. lépés: Kötelező mező (film neve) üresre módosítása.
  - 2. lépés: A "Update Movie" gomb megnyomása.
  - 3. lépés: "Kérjük töltse ki ezt a mezőt." hibaüzenet jelent meg.

#### 3.2.2. TR-03 (TC-03)
- TP: TP-02
  - 1. lépés: Időtartam érvénytelen értékre (-10) módosítása.
  - 2. lépés: A "Update Movie" gomb megnyomása.
  - 3. lépés: "Az érték legyen nagyobb vagy egyenlő, mint 0." hibaüzenet jelent meg.

