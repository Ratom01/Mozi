# Tesztjegyzőkönyv - `Regisztráció teszteléséhez'

Az alábbi tesztdokumentum a `MovieBase` projekthez tartozó `8.3.17.1. Regisztráció` funkcióihoz készült. Felelőse: `Kotroczó Csaba`.

``` 
## 1. Teszteljárások (TP)

### 1.1. Regisztráció tesztelése
- Azonosító: TP-01
- Tesztesetek: TC-01
- Leírás: Új felhasználó regisztráció tesztelése
  - 0. lépés: Nyissuk meg az oldalt és kattintsunk a regisztráció gombra.
  - 1. lépés: Töltsük ki az űrlap mezőit érvényes adatokkal a regisztrációhoz.
  - 2. lépés: Kattintsunk a "Regisztráció" gombra.
  - 3. lépés: Ha sikeres, akkor a főoldalra írányít át minket az oldal.

## 2. Tesztesetek (TC)

### 2.1. Regisztrációs tesztesetek

#### 2.1.1. TC-01
- TP: TP-01
- Leírás: Regisztrálás a helyesen kitöltött űrlapon.
- Bemenet: 
    - Username: "Feri"
    - Email: "Feri@gmail.com"
    - Password: "Feri123"
    - Role: User
- Művelet: Kattintson a "Regisztráció" gombra.
- Elvárt kimenet: Átírányít minket a főoldalra.

### 2.2. Hibaüzenetek ellenőrzése tesztesetek

####2.2.1. TC-02
- TP: TP-01
- Leírás: Üresen hagyott beviteli mezők
- Bemenet:
    - Username: ""
    - Email: ""
    - Password: ""
    - Role: User
- Művelet: Kattintson a "Regisztráció" gombra.
- Elvárt kimenet: "Kérjük töltse ki az összes mezőt." hibaüzenet jelenik meg.

####2.2.2. TC-03
- TP: TP-01
- Leírás: Nem elegendő karakter a beviteli mezőkben.
- Bemenet:
    - Username: "a"
    - Email: "a"
    - Password: "a"
    - Role: User
- Művelet: Kattintson a "Regisztráció" gombra.
- Elvárt kimenet: "Kérjük legalább 6 karaktert adjon meg." hibaüzenet jelenik meg.

####2.2.3. TC-04
- TP: TP-01
- Leírás: Túl sok karakter a beviteli mezőkben.
- Bemenet:
    - Username: "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
    - Email: "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@aaaaaaaaaaaaaaaaaaaaaaaaaaaaa.a"
    - Password: "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
    - Role: User
- Művelet: Kattintson a "Regisztráció" gombra.
- Elvárt kimenet: "Maximum 30 karaktert adjon meg." hibaüzenet jelenik meg.

####2.2.4. TC-05
- TP: TP-01
- Leírás: Már regisztrált felhasználónév.
- Bemenet:
    - Username: "Feri"
    - Email: "Feri@gmail.com"
    - Password: "Feri123"
    - Role: User
- Művelet: Kattintson a "Regisztráció" gombra.
- Elvárt kimenet: "Ez a felhasználónév már foglalt." hibaüzenet jelenik meg.

## 3. Tesztriportok (TR)

### 3.1. Regisztráció riportjai.

#### 3.1.1. TR-01 (TC-01)
- TP: TP-01
  - 1. lépés: A regisztráció űrlap helyes kitöltése.
  - 2. lépés: A "Regisztráció" gomb megnyomása.
  - 3. lépés: Átírányítva a főoldalra.

### 3.2. Hibaüzenetek ellenőrzése tesztriportjai

#### 3.2.1. TR-02 (TC-02)
- TP: TP-01
  - 1. lépés: Kötelező mezők üresen hagyva.
  - 2. lépés: A "Regisztráció" gomb megnyomása.
  - 3. lépés: "Kérjük töltse ki az összes a mezőt." hibaüzenet jelent meg.

#### 3.2.2. TR-03 (TC-03)
- TP: TP-01
  - 1. lépés: Kötelező mezők kevés karakterrel lettek kitőltve.
  - 2. lépés: A "Regisztráció" gomb megnyomása.
  - 3. lépés: "Kérjük legalább 6 karaktert adjon meg." hibaüzenet jelent meg.

#### 3.2.3. TR-04 (TC-04)
- TP: TP-01
  - 1. lépés: Kötelező mezők túl sok karakterrel lettek kitőltve.
  - 2. lépés: A "Regisztráció" gomb megnyomása.
  - 3. lépés: "Maximum 30 karaktert adjon meg." hibaüzenet jelent meg.

#### 3.2.4. TR-05 (TC-05)
- TP: TP-01
  - 1. lépés: Kötelező mezők már regisztrált adatokkal lettek kitőltve.
  - 2. lépés: A "Regisztráció" gomb megnyomása.
  - 3. lépés: "Ez a felhasználónév már foglalt." hibaüzenet jelent meg.