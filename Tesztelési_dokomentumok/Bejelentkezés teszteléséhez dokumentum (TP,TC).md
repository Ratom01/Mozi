# Tesztjegyzőkönyv - `Bejelentkezés teszteléséhez'

Az alábbi tesztdokumentum a `MovieBase` projekthez tartozó `8.3.17.2. Bejelentkezés` funkcióihoz készült. Felelőse: `Kotroczó Csaba`.

``` 
## 1. Teszteljárások (TP)

### 1.1. Bejelentkezés tesztelése
- Azonosító: TP-01
- Tesztesetek: TC-01
- Leírás: A felhasználó bejelentkezés tesztelése
  - 0. lépés: Nyissuk meg az oldalt és kattintsunk a bejelentkezés gombra.
  - 1. lépés: Töltsük ki az űrlap mezőit érvényes adatokkal a bejelentkezéshez.
  - 2. lépés: Kattintsunk a "Bejelentkezés" gombra.
  - 3. lépés: Ha sikeres, akkor a főoldalra írányít át minket az oldal, ahol láthatjuk például a profilunkat is.

## 2. Tesztesetek (TC)

### 2.1. Bejelentkezés tesztesetek

#### 2.1.1. TC-01
- TP: TP-01
- Leírás: Bejelentkezés a helyesen kitöltött űrlapon.
- Bemenet: 
    - Email: "Feri@gmail.com"
    - Password: "Feri123"
- Művelet: Kattintson a "Bejelentkezés" gombra.
- Elvárt kimenet: Átírányít minket a főoldalra és láthatjuk a profilunkat.

### 2.2. Hibaüzenetek ellenőrzése tesztesetek

####2.2.1. TC-02
- TP: TP-01
- Leírás: Üresen hagyott beviteli mezők
- Bemenet:
    - Email: ""
    - Password: ""
- Művelet: Kattintson a "Bejelentkezés" gombra.
- Elvárt kimenet: "Kérjük töltse ki az összes mezőt." hibaüzenet jelenik meg.

####2.2.2. TC-03
- TP: TP-01
- Leírás: Túl kevés karakter a beviteli mezőkben
- Bemenet:
    - Email: "a"
    - Password: "a"
- Művelet: Kattintson a "Bejelentkezés" gombra.
- Elvárt kimenet: "Kérjük legalább 6 karaktert adjon meg." hibaüzenet jelenik meg.

####2.2.3. TC-04
- TP: TP-01
- Leírás: Túl sok karakter a beviteli mezőkben
- Bemenet:
    - Email: "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@aaaaaaaaaaaaaaaaaaaaaaaaaaaaa.a"
    - Password: "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
- Művelet: Kattintson a "Bejelentkezés" gombra.
- Elvárt kimenet: "Maximum 30 karaktert adjon meg." hibaüzenet jelenik meg.

## 3. Tesztriportok (TR)

### 3.1. Bejelentkezés riportjai.

#### 3.1.1. TR-01 (TC-01)
- TP: TP-01
  - 1. lépés: A bejelenzkezés űrlap helyes kitöltése.
  - 2. lépés: A "Bejelentkezés" gomb megnyomása.
  - 3. lépés: Átírányítva a főoldalra, látjuk a profilunkat.

### 3.2. Hibaüzenetek ellenőrzése tesztriportjai

#### 3.2.1. TR-02 (TC-02)
- TP: TP-01
  - 1. lépés: Kötelező mezők üresen hagyva.
  - 2. lépés: A "Bejelentkezés" gomb megnyomása.
  - 3. lépés: "Kérjük töltse ki az összes a mezőt." hibaüzenet jelent meg.

#### 3.2.2. TR-03 (TC-03)
- TP: TP-01
  - 1. lépés: Kötelező mezők üresen hagyva.
  - 2. lépés: A "Bejelentkezés" gomb megnyomása.
  - 3. lépés: "Kérjük legalább 6 karaktert adjon meg." hibaüzenet jelent meg.

#### 3.2.3. TR-04 (TC-04)
- TP: TP-01
  - 1. lépés: Kötelező mezők üresen hagyva.
  - 2. lépés: A "Bejelentkezés" gomb megnyomása.
  - 3. lépés: "Maximum 30 karaktert adjon meg." hibaüzenet jelent meg.
