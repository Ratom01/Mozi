# Tesztjegyzőkönyv-`Kedvencek kezelése tesztelése`

## 1. Teszteljárások (TP)

### 1.1. Kedvencekhez adás tesztelése
- Azonosító: TP-01
- Tesztesetek: TC-01
- Leírás: Kedvencekhez adás tesztelése.
    - 0. lépés: Nyissuk meg az alkalmazást jelentkezzünk be, és nyissunk meg a $MOVIE-nak az oldalát.
    - 1. lépés: Nyomjuk meg a $BUTTON-t, amin a 'Kedvencekhez adás' szöveg van.
	- 2. lépés: Ellenőrizzük az eredményt. Elvárt eredmény: A gomb megváltozik 'Kedvencek törlése' feliratra.
    - 3. lépés: Navigáljunk el a profil oldalra és ellenőrizzük az eredményt a kedvenc filmek között. Elvárt eredmény: A kedvenc filmeknél megjelenik egy új sor az adott filmhez.

### 1.2. Kedvencek film oldalról való törlésének tesztelése
- Azonosító: TP-02
- Tesztesetek: TC-02
- Leírás: Kedvencek törlése a film oldalról.
    - 0. lépés: Nyissuk meg az alkalmazást jelentkezzünk be, és nyissunk meg a $MOVIE-nak az oldalát.
    - 1. lépés: Nyomjuk meg a $BUTTON-t, amin a 'Kedvencek törlése' szöveg van.
	- 2. lépés: Ellenőrizzük az eredményt. Elvárt eredmény: A gomb megváltozik 'Kedvencekhez adás' feliratra.
    - 3. lépés: Navigáljunk el a profil oldalra és ellenőrizzük az eredményt a kedvenc filmek között. Elvárt eredmény: A kedvenc filmeknél nem szerepel a törölt kedvenc film.
	
### 1.3. Kedvencek profil oldalról való törlésének tesztelése

- Tesztesetek: TC-03
- Leírás: Kedvencek törlése a profil oldalról.
    - 0. lépés: Nyissuk meg az alkalmazást jelentkezzünk be, és nyissunk meg a profil oldalt.
    - 1. lépés: Nyomjuk meg a $BUTTON-t, amin a 'Törlés' szöveg van, a $MOVIE-nál.
	- 2. lépés: Ellenőrizzük az eredményt. Elvárt eredmény: A kedvencek sor eltűnt.
    - 3. lépés: Navigáljunk el a $MOVIE oldalára és ellenőrizzük az eredményt. Elvárt eredmény: Van egy gomb 'Kedvencekhez adás' felirattal.

## 2. Teszesetek (TC)

### 2.1. Kedvencekhez adás tesztelése

- Azonosító: TC-01
- TP: TP-01
- Leírás: Kedvencekhez adás.
- Művelet: $BUTTON megnyomása, a $MOVIE=The Shawshank Redemption - nál
- Elvárt kimenet a film oldalon: A gomb megváltozik 'Kedvencek törlése' feliratra.
- Elvárt kimenet a profil oldalon: A kedvenc filmeknél megjelenik egy új sor az adott filmhez.

### 2.2. Kedvencek film oldalról való törlésének tesztelése

- Azonosító: TC-02
- TP: TP-02
- Leírás: Kedvencek törlése a film oldaldalról.
- Művelet: $BUTTON megnyomása, a $MOVIE=The Shawshank Redemption - nál
- Elvárt kimenet a film oldalon: A gomb megváltozik 'Kedvencekhez adás' feliratra.
- Elvárt kimenet a profil oldalon: A kedvenc filmeknél nem szerepel a törölt kedvenc film.

### 2.3. Kedvencek profil oldalról való törlésének tesztelése

- Azonosító: TC-03
- TP: TP-03
- Leírás: Kedvencekhez adás.
- Művelet: $BUTTON megnyomása, a $MOVIE=The Shawshank Redemption - nál
- Elvárt kimenet a profil oldalon: A kedvencek sor eltűnt.
- Elvárt kimenet a film oldalon: Van egy gomb 'Kedvencekhez adás' felirattal.

## 3. Tesztriportok (TR)

### 3.1. Vélemény írás funkció tesztriportjai

#### 3.1.1. TR-01

- Azonosító: TR-01
- TC: TC-01
    - 0. lépés: Navigáltam a 'The Shawshank Redemption' oldalára.
	- 1. lépés: Megnyomtam a 'Kedvencekhez adás' gombot.
    - 2. lépés: Helyes eredményt kaptam.
    - 3. lépés: Navigáltam a profil oldalra.
	- 4. lépés: Helyes eredményt kaptam.
   

#### 3.2. TR-02

- Azonosító: TR-02
- TC: TC-02
    - 0. lépés: Navigáltam a 'The Shawshank Redemption' oldalára.
	- 1. lépés: Megnyomtam a 'Kedvencek törlése' gombot.
    - 2. lépés: Helyes eredményt kaptam.
    - 3. lépés: Navigáltam a profil oldalra.
	- 4. lépés: Helyes eredményt kaptam.


#### 3.2. TR-03

- Azonosító: TR-03
- TC: TC-03
    - 0. lépés: Navigáltam a profil oldalra.
	- 1. lépés: Megnyomtam a 'Törlés' gombot.
    - 2. lépés: Helyes eredményt kaptam.
    - 3. lépés: Navigáltam a 'The Shawshank Redemption' oldalára.
	- 4. lépés: Helyes eredményt kaptam.
