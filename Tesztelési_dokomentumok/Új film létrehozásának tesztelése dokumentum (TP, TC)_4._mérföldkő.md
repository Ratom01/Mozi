# Tesztjegyzőkönyv - `Új fim létrehozásának teszteléséhez'

Az alábbi tesztdokumentum a `MovieBase` projekthez tartozó `8.4.4.3 Új fim létrehozása` funkcióihoz készült. Felelőse: `Herczeg Adrián`.

``` 
## 1. Teszteljárások (TP)

### 1.1. Új film sikeres hozzáadása
- Azonosító: TP-01
- Tesztesetek: TC-01
- Leírás: Az adminisztrátor új filmet ad hozzá a rendszerhez az űrlap helyes kitöltésével.
  - 0. lépés: Az adminisztrátor bejelentkezik, és navigál az "Új film hozzáadása" oldalra.
  - 1. lépés: Töltsük ki az űrlap minden mezőjét érvényes adatokkal.
  - 2. lépés: Kattintsunk a "Film hozzáadása" gombra.
  - 3. lépés: Ellenőrizzük, hogy a film sikeresen bekerült az adatbázisba, és megjelenik a filmek listájában.

### 1.2. Hibaüzenetek ellenőrzése hiányos adatok esetén
- Azonosító: TP-02
- Tesztesetek: TC-02, TC-03
- Leírás: Teszteljük, hogy megfelelő hibaüzenetek jelennek meg, ha kötelező mezők hiányoznak.
  - 0. lépés: Az adminisztrátor bejelentkezik, és navigál az "Új film hozzáadása" oldalra.
  - 1. lépés: Töltsük ki az űrlapot hiányos adatokkal (pl. üresen hagyott kötelező mezők).
  - 2. lépés: Kattintsunk a "Film hozzáadása" gombra.
  - 3. lépés: Ellenőrizzük, hogy megfelelő hibaüzenet jelenik meg.

## 2. Tesztesetek (TC)

### 2.1. Új film sikeres hozzáadása tesztesetek

#### 2.1.1. TC-01
- TP: TP-01
- Leírás: Új film hozzáadása minden mező kitöltésével.
- Bemenet: 
    -Film neve: "The Matrix"
    -Időtartam: 136
    -Megjelenés éve: 1999
    -Rendező: "Lana Wachowski, Lilly Wachowski"
    -Leírás: "A számítógépes hacker rájön, hogy a valóság, amelyben él, egy szimuláció."
    -Évad: 0
    -Epizód: 0
- Művelet: Kattintson a "Film hozzáadása" gombra.
- Elvárt kimenet: A film megjelenik a filmek listájában.

### 2.2. Hibaüzenetek ellenőrzése tesztesetek

####2.2.1. TC-02
- TP: TP-02
- Leírás: Hiányos adatok (film neve üres).
- Bemenet:
    - Film neve: üres
    - Időtartam: 120
    - Megjelenés éve: 2010
    - Rendező: "Christopher Nolan"
    - Leírás: "Egy álomutazás története."
    - Évad: 0
    - Epizód: 0
- Művelet: Kattintson a "Film hozzáadása" gombra.
- Elvárt kimenet: "Kérjük, töltse ki ezt a mezőt." hibaüzenet jelenik meg.

####2.2.2. TC-03
- TP: TP-02
- Leírás: Hiányos adatok (időtartam üres).
- Bemenet:
    - Film neve: "Inception"
    - Időtartam: -5
    - Megjelenés éve: 2010
    - Rendező: "Christopher Nolan"
    - Leírás: "Egy álomutazás története."
    - Évad: üres
    - Epizód: üres
- Művelet: Kattintson a "Film hozzáadása" gombra.
- Elvárt kimenet: "Az érték legyen nagyobb vagy egyenlő, mint 1." hibaüzenet jelenik meg.

## 3. Tesztriportok (TR)

### 3.1. Új film sikeres hozzáadása tesztriportjai

#### 3.1.1. TR-01 (TC-01)
- TP: TP-01
  - 1. lépés: A "The Matrix" film adatainak helyes kitöltése.
  - 2. lépés: A "Film hozzáadása" gomb megnyomása.
  - 3. lépés: A film sikeresen megjelenik a filmek listájában.

### 3.2. Hibaüzenetek ellenőrzése tesztriportjai

#### 3.2.1. TR-02 (TC-02)
- TP: TP-02
  - 1. lépés: Hiányos adatokkal (film neve üres) próbálkozás.
  - 2. lépés: A "Film hozzáadása" gomb megnyomása.
  - 3. lépés: "Kérjük töltse ki ezt a mezőt." hibaüzenet jelent meg.

#### 3.2.2. TR-03 (TC-03)
- TP: TP-02
  - 1. lépés: Időtartam érvénytelen értékre (-5) módosítása.
  - 2. lépés: A "Film hozzáadása" gomb megnyomása.
  - 3. lépés: "Kérjük töltse ki ezt a mezőt." hibaüzenet jelent meg.

#### 3.2.3. TR-04 (TC-04)
- TP: TP-03
  - 1.lépés: Az "Év" mezőbe érvénytelen adat (pl. "abcd") megadása.
  - 2. lépés: A Film hozzáadása gomb megnyomása.
  - 3.lépés: "Az év mező csak számokat tartalmazhat." hibaüzenet jelent meg.

