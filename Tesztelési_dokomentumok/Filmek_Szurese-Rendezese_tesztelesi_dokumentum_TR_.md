
### **Tesztelési Riport a Filmek Rendezéséhez, Szűréséhez és Kereséséhez**

----------

#### **1. Célkitűzés**

Az oldal filmrendezési, szűrési és keresési funkcióinak tesztelése. A cél, hogy ellenőrizzük az egyes funkciók helyes működését a megadott paraméterekkel, biztosítva a felhasználók számára a releváns találatok megjelenítését.

----------

#### **2. Tesztelési Környezet**

-   **Alkalmazás verziója:** v1.0.0
-   **Böngésző:** Google Chrome v324
-   **Operációs rendszer:** Windows 11
-   **Adatbázis állapota:** Vegyes típusú (film és sorozat) elemek, különböző rendezőkkel, műfajokkal, értékelésekkel és megjelenési dátumokkal.

----------

#### **3. Tesztelendő Funkciók**

##### **3.1. Rendezés**

-   **ID, Cím, Név, Leírás, Rendező szerint (A-Z és Z-A sorrendben).**
-   **Megjelenési dátum szerint:**
    -   Régebbi-előre
    -   Újabb-előre
-   **Időtartam szerint**
    -   Csökkenő sorrendben
    -   Növekvő sorrendben

##### **3.2. Szűrés**

-   **Típus:** Film vagy Sorozat.
-   **Megjelenési év:** Adott intervallumban, minimum és maximum megadásával
-   **Rendező szerint:** Egyedi rendezők kiválasztása.

##### **3.3. Keresés**

-   Kulcsszó alapján történő keresés a következő mezőkben:
    -   Cím
    
### **4. Tesztforgatókönyvek**

#### **4.1. Rendezés**

| Teszt ID | Forgatókönyv                               | Input                     | Várt kimenet                                            | Megjegyzés            |
|----------|-------------------------------------------|---------------------------|--------------------------------------------------------|-----------------------|
| TC-R1    | Rendezés cím szerint növekvő              | Rendezési feltétel: Cím ↑ | Filmek címe szerint növekvő sorrendben jelenjenek meg. |                      |
| TC-R2    | Rendezés ID szerint csökkenő              | Rendezési feltétel: ID ↓ | Filmek ID szerint csökkenő sorrendben jelenjenek meg. |                      |
| TC-R3    | Rendezés rendező szerint csökkenő         | Rendezési feltétel: Rendező ↓ | Filmek rendező neve szerint csökkenő sorrendben jelenjenek meg. |                      |
| TC-R4    | Rendezés időtartam szerint növekvő        | Rendezési feltétel: Időtartam ↑ | Filmek időtartama szerint növekvő sorrendben jelenjenek meg. |                      |
| TC-R5    | Rendezés megjelenési dátum szerint újabb előre | Rendezési feltétel: Újabb-előre | Az újabb megjelenési dátumú filmek kerüljenek előre.   |                      |
| TC-R6    | Rendezés leírás szerint csökkenő       | Rendezési feltétel: Leírás ↓ | A filmek leírása szereint ABC szerint csökkenő sorrendben jelennek meg .           |                      |

---

#### **4.2. Szűrés**

| Teszt ID | Forgatókönyv                              | Input                     | Várt kimenet                                            | Megjegyzés            |
|----------|------------------------------------------|---------------------------|--------------------------------------------------------|-----------------------|
| TC-F1    | Szűrés típus szerint: Film               | Típus: Film               | Csak filmek jelenjenek meg az oldalon.                |                      |
| TC-F2    | Szűrés típus szerint: Sorozat              | Típus: Sorozat              | Csak sorozatok jelenjenek meg az oldalon.                |                      |
| TC-F3    | Szűrés típus szerint: Mind             | Típus: Mind              | Az összes Film/Sorozat megjelenítése az oldalon.                |                      |
| TC-F3    | Szűrés megjelenési év szerint            | Év: 2015-2020             | Csak 2015 és 2020 között megjelent filmek jelenjenek meg. |                      |
| TC-F4    | Szűrés rendező szerint                  | Rendező: "Spielberg"      | Csak Spielberg által rendezett filmek jelenjenek meg. |                      |

---

#### **4.3. Keresés**

| Teszt ID | Forgatókönyv                              | Input                     | Várt kimenet                                            | Megjegyzés            |
|----------|------------------------------------------|---------------------------|--------------------------------------------------------|-----------------------|
| TC-K1    | Keresés címben                           | Kulcsszó: "Star"          | Csak azok az elemek, amelyek címében szerepel "Star". |                      |
| TC-K1    | Keresés címben                           | Kulcsszó: ""          | Az összes elem megjelenítése |                      |