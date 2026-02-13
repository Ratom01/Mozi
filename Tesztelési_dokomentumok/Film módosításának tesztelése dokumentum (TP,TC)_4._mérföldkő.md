# Tesztjegyzőkönyv - `Film módosításának teszteléséhez'

Az alábbi tesztdokumentum a `MovieBase` projekthez tartozó `8.4.4.4. Film módosítása` funkcióihoz készült. Felelőse: `Herczeg Adrián`.

``` 
## 1. Teszteljárások (TP)

### 1.1. Film adatok sikeres módosítása
- **Azonosító**: TP-01  
- **Tesztesetek**: TC-01  
- **Leírás**: Az adminisztrátor módosítja egy film adatait az űrlap helyes kitöltésével.  
  - **0. lépés**: Az adminisztrátor bejelentkezik, és navigál a "Film szerkesztése" oldalra.  
  - **1. lépés**: Töltsük ki az űrlap mezőit érvényes adatokkal a meglévő film módosításához.  
  - **2. lépés**: Kattintsunk a "Film módosítása" gombra.  
  - **3. lépés**: Ellenőrizzük, hogy a film adatai sikeresen frissültek, és megjelennek a filmek listájában.  

### 1.2. Hibák és alapértelmezett értékek kezelése érvénytelen adatok esetén
- **Azonosító**: TP-02  
- **Tesztesetek**: TC-02, TC-03, TC-04  
- **Leírás**: Vizsgáljuk meg, hogy a rendszer megfelelő hibaüzeneteket vagy alapértelmezett értékeket ad, ha kötelező mezők vagy egyéb mezők hibás értékeket tartalmaznak.  
  - **0. lépés**: Az adminisztrátor bejelentkezik, és navigál a "Film szerkesztése" oldalra.  
  - **1. lépés**: Töltsük ki az űrlapot hibás vagy hiányos adatokkal.  
  - **2. lépés**: Kattintsunk a "Film módosítása" gombra.  
  - **3. lépés**: Ellenőrizzük, hogy megfelelő hibaüzenet vagy alapértelmezett érték jelenik meg.  

---

## 2. Tesztesetek (TC)

### 2.1. Film adatok sikeres módosítása

#### 2.1.1. TC-01
- **TP**: TP-01  
- **Leírás**: Film adatainak módosítása minden mező helyes kitöltésével.  
- **Bemenet**:  
    - Film neve: "Lost in Space"  
    - Időtartam: 45 perc  
    - Megjelenés éve: 2021  
    - Rendező: "Matt Sazama"  
    - Leírás: "Egy család a világűrben próbál túlélni váratlan kihívások között."  
    - Kép URL: https://motivatevalmorgan.com/wp-content/uploads/2016/06/default-movie.jpg  
    - Évad: 3  
    - Epizód: 10  
- **Művelet**: Kattintson a "Film módosítása" gombra.  
- **Elvárt kimenet**: A film módosított adatai sikeresen megjelennek a filmek listájában, beleértve a kép URL-t.  

---

### 2.2. Hibás adatok kezelése

#### 2.2.1. TC-02
- **TP**: TP-02  
- **Leírás**: Kötelező mező (film neve) üresre módosítása.  
- **Bemenet**:  
    - Film neve: üres  
    - Időtartam: 50 perc  
    - Megjelenés éve: 2010  
    - Rendező: "Christopher Nolan"  
    - Leírás: "Egy izgalmas sci-fi kaland."  
    - Kép URL: https://motivatevalmorgan.com/wp-content/uploads/2016/06/default-movie.jpg  
    - Évad: 1  
    - Epizód: 5  
- **Művelet**: Kattintsunk a "Film módosítása" gombra.  
- **Elvárt kimenet**: "Kérjük, töltse ki ezt a mezőt!" hibaüzenet jelenik meg.  

#### 2.2.2. TC-03
- **TP**: TP-02  
- **Leírás**: A kötelező mező (időtartam) érvénytelen értékre módosítása.  
- **Bemenet**:  
    - Film neve: "The Martian"  
    - Időtartam: -5 perc  
    - Megjelenés éve: 2015  
    - Rendező: "Ridley Scott"  
    - Leírás: "Egy űrhajós túlélésért folytatott küzdelme a Marson."  
    - Kép URL: https://motivatevalmorgan.com/wp-content/uploads/2016/06/default-movie.jpg  
    - Évad: 1  
    - Epizód: 0  
- **Művelet**: Kattintsunk a "Film módosítása" gombra.  
- **Elvárt kimenet**: "Az időtartam értéke legyen nagyobb vagy egyenlő, mint 1." hibaüzenet jelenik meg.  

#### 2.2.3. TC-04
- **TP**: TP-02  
- **Leírás**: Érvénytelen kép URL megadása.  
- **Bemenet**:  
    - Film neve: "Interstellar"  
    - Időtartam: 169 perc  
    - Megjelenés éve: 2014  
    - Rendező: "Christopher Nolan"  
    - Leírás: "Egy űrutazás a túlélés reményében egy távoli galaxisba."  
    - Kép URL: "invalid-url"  
    - Évad: 1  
    - Epizód: 0  
- **Művelet**: Kattintsunk a "Film módosítása" gombra.  
- **Elvárt kimenet**: A kép URL automatikusan az alapértelmezett értékre áll be: `https://motivatevalmorgan.com/wp-content/uploads/2016/06/default-movie.jpg`.  

---

## 3. Tesztriportok (TR)

### 3.1. Film adatok sikeres módosítása tesztriportjai

#### 3.1.1. TR-01 (TC-01)
- **TP**: TP-01  
  - **1. lépés**: A "Lost in Space" sorozat adatainak helyes kitöltése.  
  - **2. lépés**: A "Film módosítása" gomb megnyomása.  
  - **3. lépés**: A film adatai sikeresen frissültek, és megjelennek a filmek listájában.  

### 3.2. Hibás adatok ellenőrzése tesztriportjai

#### 3.2.1. TR-02 (TC-02)
- **TP**: TP-02  
  - **1. lépés**: A film nevét üresre állítjuk.  
  - **2. lépés**: A "Film módosítása" gomb megnyomása.  
  - **3. lépés**: "Kérjük, töltse ki ezt a mezőt!" hibaüzenet jelent meg.  

#### 3.2.2. TR-03 (TC-03)
- **TP**: TP-02  
  - **1. lépés**: Az időtartamot érvénytelen értékre állítjuk (-5 perc).  
  - **2. lépés**: A "Film módosítása" gomb megnyomása.  
  - **3. lépés**: "Az időtartam értéke legyen nagyobb vagy egyenlő, mint 1." hibaüzenet jelent meg.  

#### 3.2.3. TR-04 (TC-04)
- **TP**: TP-02  
  - **1. lépés**: Az érvénytelen kép URL-t ("invalid-url") adjuk meg.  
  - **2. lépés**: A "Film módosítása" gomb megnyomása.  
  - **3. lépés**: A kép URL automatikusan az alapértelmezett értékre állt be: `https://motivatevalmorgan.com/wp-content/uploads/2016/06/default-movie.jpg`.  

---
