# Tesztjegyzőkönyv-`Vélemény írásának teszteléséhez`

Az alábbi tesztdokumentum a `MovieBase` projekthez tartozó `8.3.17.8. Vélemény írása` funkcióihoz készült. Felelőse: `Tóth Szabolcs` 


## 1. Teszteljárások (TP)

### 1.1. Vélemény írás funkció tesztelése
- Azonosító: TP-01
- Tesztesetek: TC-01, TC-02, TC-03
- Leírás: Vélemény írása
    0. lépés: Nyissuk meg az alkalmazást bejelentkezett felhasználóval, és navigáljunk a kiválasztott film adatlapjára.
    1. lépés: A film alaplapján navigáljunk a Vélemény írása szekcióhoz
    2. lépés: Írjuk be a szövegbeviteli mezőbe a vélemény szövegét    
    3. lépés: Nyomjuk meg a "Vélemény közzététele" gombot.
    4. lépés: Ellenőrizzük az eredményt az értékelések között. Elvárt eredmény: A vélemény megjelenik az értékelések között.

### 1.2. Hibaüzenetek ellenőrzése érvénytelen adatok esetén
- Azonosító: TP-02
- Tesztesetek: TC-02, TC-03
- Leírás: Teszteljük, hogy megfelelő hibaüzenetek jelennek meg, ha kötelező mezők érvénytelen adatokkal kerülnek módosításra.
    0. lépés: Nyissuk meg az alkalmazást bejelentkezett felhasználóval, és navigáljunk a kiválasztott film adatlapjára.
    1. lépés: A film alaplapján navigáljunk a Vélemény írása szekcióhoz
    2. lépés: Írjunk be a túl hosszú szöveget a szövegbeviteli mezőbe, vagy ne írjunk semmit
    3. lépés: Nyomjuk meg a "Vélemény közzététele" gombot.
    4. lépés: Ellenőrizzük, hogy megfelelő hibaüzenet jelenik-e meg.

### 1.3. Egy adott filmhez meglévő véleményem módosítása
- Azonosító: TP-03
- Tesztesetek: TC-04
- Leírás: Meglévő vélemény módosítása
    0. lépés: Nyissuk meg az alkalmazást bejelentkezett felhasználóval, és navigáljunk a kiválasztott film adatlapjára.
    1. lépés: A film alaplapján navigáljunk a Vélemény szerkesztése szekcióhoz
    2. lépés: Írjuk be a szövegbeviteli mezőbe a vélemény szövegét    
    3. lépés: Nyomjuk meg a "Vélemény szerkesztése" gombot.
    4. lépés: Ellenőrizzük az eredményt az értékelések között. Elvárt eredmény: A módosított vélemény megjelenik az értékelések között.



## 2. Teszesetek (TC)

### 2.1. Vélemény írás funkció tesztesetei

#### 2.1.1. TC-01
- TP: TP-01
- Leírás: Érvényes szöveg megadása.
- Bemenet: `COMMENT` = "Ez egy remek film!"
- Művelet: Nyomjuk meg a `Vélemény közzététele` gombot.
- Elvárt kimenet: A vélemény megjelenik a következő szöveggel: "Ez egy remek film!"

### 2.2. Hibaüzenetek ellenőrzése tesztesetek

#### 2.2.1. TC-02
- TP: TP-02
- Leírás: Üres szöveg megadása.
- Bemenet: `COMMENT` = ""
- Művelet: Nyomjuk meg a `Vélemény közzététele` gombot. 
- Elvárt kimenet: Hibaüzenet: "Kérjük, töltse ki ezt a mezőt."


#### 2.2.2. TC-03
- TP: TP-02
- Leírás: Túl hosszú szöveg megadása.
- Bemenet: `COMMENT` = 1000+ karakter hosszúságú szöveg
- Művelet: Nyomjuk meg a `Vélemény közzététele` gombot. 
- Elvárt kimenet: Hibaüzenet: "A vélemény túl hosszú!"

#### 2.2.2. TC-04
- TP: TP-04
- Leírás: Vélemény módosítása.
- Előfeltétel: meglévő vélemény egy adott filmhez
- Bemenet: `COMMENT` = "Nagyon jó film"
- Művelet: Nyomjuk meg a `Vélemény szerkesztése` gombot. 
- Elvárt kimenet: A vélemény sikeresen módosítva lett és az jelenik meg a vélemények között.



## 3. Tesztriportok (TR)

### 3.1. Vélemény írás funkció tesztriportjai

#### 3.1.1. TR-01 (TC-01)
- TP: TP-01
    1. lépés: Navigáltam egy film adatlapjára.
    2. lépés: Beírtam a véleményem 
    3. lépés: Megnyomtam a `Vélemény közzététele` gombot.
    4. lépés: A vélemény helyesen megjelent
 
### 3.2. Hibaüzenetek ellenőrzése tesztriportjai
   

#### 3.2.1. TR-02 (TC-02)
- TP: TP-02
    1. lépés: Navigáltam egy film adatlapjára.
    2. lépés: Nem írtam semmit a szövegmezőbe. 
    3. lépés: Megnyomtam a `Vélemény közzététele` gombot.
    4. lépés: Helyes hibaüzenetet kaptam: "Kérjük, töltse ki ezt a mezőt."



#### 3.2.2. TR-03 (TC-03)
- TP: TP-02
    1. lépés: Navigáltam egy film adatlapjára.
    2. lépés: 1000+ karakter hosszúságú szöveget írtam be a szövegmezőbe. 
    3. lépés: Megnyomtam a `Vélemény közzététele` gombot.
    4. lépés: Helyes hibaüzenetet kaptam: "A vélemény túl hosszú!"

#### 3.2.3. TR-04 (TC-04)

-TP: TP-04

    1. lépés: Navigáltam egy film adatlapjára.
    2. lépés: Mivel már van véleményem egy adott filmhez ezért csak szerkezteni tudom
    3. lépés: Megnyomtam a Vélemény szerkesztése gombot.
    4. lépés: A vélemény helyesen módosult.



    
