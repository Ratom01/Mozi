# MovieBase Projektterv 2024

http://159.223.20.242:8080/

## 1. Összefoglaló 

A MovieBase egy olyan átfogó online adatbázis, amely lehetőséget biztosít a felhasználóknak, hogy könnyedén hozzáférjenek filmek, sorozatok, színészek, rendezők és egyéb filmes adatok részletes információihoz. A platform célja, hogy a filmrajongók számára egy központi forrást nyújtson, ahol kereshetnek, böngészhetnek, értékelhetnek és véleményezhetnek különböző alkotásokat. A felhasználók saját profilt hozhatnak létre, és nyomon követhetik kedvenc filmjeiket. A weboldalon különböző szempontok alapján rendezett listákat is találhatnak, például a legnépszerűbb filmekről vagy a legújabb megjelenésekről, megkönnyítve ezzel a tartalmak felfedezését. 


## 2. A projekt bemutatása

Ez a projektterv a MovieBase projektet mutatja be, amely 2024-09-20-től 2024-12-01-ig fog tartani, azaz összesen 72 napon keresztül fog futni. A projekten összesen 9 darab fejlesztő fog dolgozni, az elvégzett feladatokat pedig négy alkalommal fogjuk prezentálni a megrendelőnek, azaz a gyakorlat oktatójának, annak érdekében, hogy biztosítsuk a projekt folyamatos előrehaladását.


### 2.1. Rendszerspecifikáció

A MovieBase egy többrétegű architektúrán alapuló webes platfrom, amely egy stalib backendből és egy felhasználóbarát frontendből áll. A felhasználóknak lehetőségűk van regisztrálni az oldalra, természetesen regiszráció nélkül is látogatható lesz. A regisztrált felhasználók képesek megőrízni a számukra releváns filmeket, sorozatokat, és megosztani azokat a többi felhasználóval. Az adatbázis a filmek, sorozatok, színészek, rendezők, és a regisztrált felhasználók adatainak tárolására szolgál. A rendszer képes nagy mennyiségű adat hatékony kezelésére, és biztonságos felhasználói autentikációt biztosít

### 2.2. Funkcionális követelmények

#### Vendég (Guest) funkciók:
##### Filmek és sorozatok böngészése:
    A vendég felhasználók szabadon böngészhetnek a weboldalon található filmek és sorozatok között.
    Elérhetők a filmek alapvető információi (cím, műfaj, szereplők, rendező stb.) és a felhasználók által adott értékelések, vélemények.

##### Regisztrálás és belépés
    A vendégek lehetőséget kapnak fiók létrehozására és bejelentkezésre. 
    A regisztráció során meg kell adniuk egy felhasználónevet, jelszót, valamint egy e-mail címet.
    Belépés után a vendégek automatikusan felhasználói státuszba kerülnek, hozzáférést kapnak további funkciókhoz.

##### Szűrés alapú böngészés (műfajok szerint)
    A vendégek különböző szűrők alapján (műfaj) böngészhetik a filmeket és sorozatokat.

##### Film adatlapjának megtekintése
    A vendégek hozzáférhetnek a filmek és sorozatok részletes adatlapjához.
    Az adatlap tartalmazza a filmről/sorozatról szóló összes információt (például cím, tartalom, szereplők, rendező, leírás, előzetes stb.).

##### Népszerűségi listák
    A vendégek különféle népszerűségi listákat böngészhetnek.

##### Vélemények és értékelések megtekintése
    A vendégek megtekinthetik más felhasználók által írt véleményeket és értékeléseket.
    Filmek adatlapján látható lesz az értékelési átlag.


#### Felhasználó (User) funkciók:
A felhasználók minden funkcióhoz hozzáférnek, amit a vendégek, ezen kívül további lehetőségeket is kapnak.

##### Filmek és sorozatok értékelése (1-10 skálán)
    Bejelentkezett felhasználók értékelhetik a filmeket és sorozatokat egy 1-től 10-ig terjedő skálán.

##### Vélemények írása
    A felhasználók részletes véleményeket írhatnak a filmekről és sorozatokról. Ezeket a véleményeket más felhasználók is elolvashatják.

##### Kedvencekhez adás
    A felhasználók saját listákat hozhatnak létre, ahová kedvenc filmjeiket és sorozataikat menthetik el.

##### Profil kezelése
    A felhasználók módosíthatják saját profiljukat, beleértve a jelszót, e-mail címet és egyéb profiladatokat.
    Lehetőségük van fiókjuk törlésére is, amennyiben szeretnék.
    A felhasználók megtekinthetik korábban írt véleményeiket, értékeléseiket, és kedvenceik listáját.


#### Adminisztrátor (Admin) funkciók:
Az adminisztrátorok hozzáférhetnek egy külön kezelőfelülethez.

##### Filmek és sorozatok létrehozása/módosítása
    Az adminisztrátorok új filmeket és sorozatokat hozhatnak létre a rendszerben,
    és feltölthetik az azokhoz kapcsolódó adatokat (pl. cím, műfaj, szereplők, rendező, megjelenési dátum, tartalomleírás, kép).
    Már létező filmek és sorozatok adatait is módosíthatják, például ha új információk jelennek meg, vagy hibás adatok kerültek fel.

##### Vélemények törlése
    Az adminisztrátorok jogosultak törölni a nem megfelelő véleményeket.

##### Filmek/sorozatok adatainak feltöltése/módosítása
    Az adminisztrátorok további részletes adatokat adhatnak meg a filmekhez.

##### Felhasználók törlése
    Az adminisztrátorok jogosultak felhasználói fiókok törlésére is.


### 2.3. Nem funkcionális követelmények

 - A kliens oldal böngészőfüggetlen 
 - Reszponzív megjelenítés
 - Az adatok biztonságos tárolása, szabványnak megfelelően
 - A legfrissebb technológiákat használja a rendszer
 - Felhasználóbarát kezelőfelület
 - A rendszernek képesnek kell lennie nagyszámú egyidejű felhasználói kérés gyors kiszolgálására

### 2.4 Jogosultsági szintek kezelése

Az admin, user és guest jogosultsági szintek vannak. Az admin minden funkcióhoz hozzáfér, amihez a user vagy a guest, és a user hozzá fér azokhoz a funciókhoz, amihez a guest is hozzáfér.

| Jogosultság neve           | Funkció          |   Leírás        |
|---------------|------------------|-------------------------------|
| Guest | Az oldalon történő navigálás | Szabadon tud navigálni az oldalakon |
| Guest | Filmek/Sorozatok keresése | Tud keresni és szűrni a filmek és sorozatok között |
| Guest | Értékelések/vélemények megtekintése | Megtudja nézni az értékeléseket/véleményeket |
| Guest | Regisztrálni/Bejelentkezni tud |  Tud regisztrálni/bejelentkezni az oldalra  |
| User | Értékelések/vélemények írása | Tud értékelni filmeket és sorozatokat |
| User | Kedvencekhez adás | Tud kedvencekhez adni filmeket és sorozatokat |
| User | Profil oldal kezelése | A megjelenő adatok módosítása |
| Admin | Filmek/Sorozatok kezelése | Az összes CRUD művelethez hozzá fér |
| Admin | Értékelések és vélemények kezelése | Az összes CRUD művelethez hozzá fér |
| Admin | Felhasználók törlése | Képes törölni létező felhasználói fiókokat |



## 3. Költség- és erőforrás-szükségletek

Az erőforrásigényünk összesen 79 személynap, átlagosan 9 személynap/fő.

A rendelkezésünkre áll összesen 9 * 70 = 360 pont.



## 4. Szervezeti felépítés és felelősségmegosztás

A projekt megrendelője Dr. Pflanzner Tamás. A MovieBase projektet a projektcsapat fogja végrehajtani, amely jelenleg kilenc fejlesztőből áll. A csapatot főként pályakezdő programozók alkotják.
projekttagok:
 - Komlódi Tamás (3. éves egyetemi hallgató)
 - Magyar Balázs (1 év tapasztalat)
 - Herczeg Adrián (3. éves egyetemi hallgató)
 - Kotroczó Csaba (2. éves egyetemi hallgató)
 - Lencse Bálint (3. éves egyetemi hallgató)
 - Sebők Lajos (3. éves egyetemi hallgató)
 - Szombati Konrád(3. éves egyetemi hallgató)
 - Tóth Szabolcs (3. éves egyetemi hallgató)
 - Vass Levente (1,5 év tapaszalat)



### 4.1 Projektcsapat

A projekt a következő emberekből áll:

| Név           | Pozíció          |   E-mail cím (stud-os)        |
|---------------|------------------|-------------------------------|
|Komlódi Tamás  | Projekt tag      | h265647@stud.u-szeged.hu      |
|Magyar Balázs  | Projekt tag      | h048536@stud.u-szeged.hu      |
|Herczeg Adrián | Projekt tag      | h261543@stud.u-szeged.hu      |
|Kotroczó Csaba | Projekt tag      | h369751@stud.u-szeged.hu      | 
|Lencse Bálint  | Projekt tag      | h267178@stud.u-szeged.hu      |
|Sebők Lajos    | Projektmenedzser | h269029@stud.u-szeged.hu      |
|Szombati Konrád| Projekt tag      | h269631@stud.u-szeged.hu      |
|Tóth Szabolcs  | Projekt tag      | h270267@stud.u-szeged.hu      |
|Vass Levente   | Projekt tag      | h166066@stud.u-szeged.hu      |


## 5. A munka feltételei

### 5.1. Munkakörnyezet

A projekt a következő munkaállomásokat fogja használni a munka során:

 - Munkaállomások: 3 db, Windows 10-es operációs rendszerrel, 4 db Windows 11- es operációs  rendszerrel, 2db Linux alapú rendszer
 - Asztali számítógép (CPU: AMD Ryzen 5 5600X 6-Core Processor, RAM: 16 GB, GPU: NVIDIA RTX 3060 Ti )
 - Acer Aspire 573g laptop (CPU: i3 5005U, RAM: 4 GB, GPU: Nvidia 920M)
 - Asztali számítógép (CPU: i5 13600k, RAM: 32GB, GPU: Nvidia RTX 4060)
 - Asztali számítógép (CPU: i5 12400F, RAM: 32GB, GPU: Nvidia RTX 3070)
 - Asztali számítógép (CPU: i5 9400, RAM: 16GB, GPU: Nvidia GTX1060)
 - Asztali számítógép (CPU: i5 10400k, RAM: 16GB, GPU: Nvidia GTX 3060 Ti)
 - Asztali számítógép (CPU: Ryzen 5 5600x, RAM: 16 GB, GPU: AMD RADEON RX 6700 XT)
 - Asztali számítógép (CPU: i5 11400F, RAM: 16GB, GPU: Nvidia RTX 3060 TI)
 - Asztali számítógép (CPU: i9 12900KF, RAM: 32GB, GPU: Nvidia RTX 3070TI)

A projekt a következő technológiákat/szoftvereket fogja használni a munka során: 

 - Heroku platformszolgáltatás
 - Heroku által biztosított PostgreSQL adatbázisszerver
 - Spring Boot (backend)
 - HTML + CSS + JavaScript (frontend)
 - Maven szoftverprojekt menedzselő szoftver
 - IntelliJ IDEA Ultimate
 - Visual Studio Code
 - Nodepad++
 - Git verziókövető (GitLab)
 


### 5.2. Rizikómenedzsment

| Kockázat                                    | Leírás                                                                                                                                                                                     | Valószínűség | Hatás  |
|---------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|--------|
| Betegség                                    | Súlyosságtól függően hátráltatja vagy bizonyos esetekben teljes mértékben korlátozza a munkavégzőt, így az egész projektre kihatással van. Megoldás: a feladatok átcsoportosítása         | nagy         |  erős  |
| Kommunikációs fennakadás a csapattagokkal   | A csapattagok között nem elégséges az információ áramlás, nem pontosan, esetleg késve vagy nem egyértelműen tájékoztatjuk egymást. Megoldás: még gyakoribb megbeszélések és ellenőrzések  | kis          |  erős  |
| Szoftveres/hardveres meghibásodás   		  | A fejlesztői környezetben vagy más kapcsolódó szoftverekben előforduló hibák, illetve eszközhiba fellépése. Megoldás: Alternatív eszközök használata, valamint rendszeres biztonsági mentések készítése.  | kis          |  erős  |
| Felelősség nem egyértelműsége               | A csapattagok között nem egyértelműek a feladatkörök, ami munkakettőzéshez vagy kihagyott feladatokhoz vezethet. Megoldás: Munkamegosztás tisztázása.| kis       |  közepes |
| Túlterheltség                               | Egy vagy több csapattag túlterhelt más tantárgyakkal vagy feladatokkal, ami a projekt feladatainak elhanyagolásához vezethet. Megoldás: Feladatok átszervezése, egyeztetés.| nagy     |  erős  |
| Technológiai inkompetencia                  | Egyes csapattagok nem rendelkeznek megfelelő technikai ismeretekkel vagy jártassággal a használt eszközökben. Megoldás: Támogatás, oktatás biztosítása, online források keresése. | közepes       |  erős |
| Csapattag kilépése                          | Egy csapattag kilépése vagy hosszan tartó távolléte a projektből súlyosan befolyásolhatja az előrehaladást. Megoldás: Feladatok újraosztása, kommunikáció az egyetemi vezetőséggel. | kis       |  erős |
| Projektcélok félreértése	                  | Ha a csapattagok nem értenek egyet a projekt céljaiban, vagy azok nem egyértelműek, az félrevezető munkát eredményezhet. Megoldás: Projekt célok egyértelmű meghatározása és egyeztetése.	 | kis       |  erős |
| Tanulmányi elfoglaltságok ütközése          | Több kurzus egyidejű követelményei (házi feladatok, beadandók) miatt a csapattagok nem tudnak megfelelő figyelmet fordítani a projektre. Megoldás: Prioritások meghatározása és korai feladatkezdés.	 | nagy       |  erős |


## 6. Jelentések

### 6.1. Munka menedzsment
A munkát Sebők Lajos koordinálja. Fő feladata, hogy folyamatosan egyeztessen a csapattagokkal az előrehaladásról és a fellépő problémákról, esetlegesen a megoldásban is segítséget nyújhat a projekt csúszásának elkerülése végett. További feladata a heti szinten tartandó csoportgyűlések időpontjának és helyszínének leszervezése, erről Discord üzenetben tájékoztatja a projektcsapat további tagjait.


### 6.2. Csoportgyűlések

A projekt hetente ülésezik, hogy megvitassák az azt megelőző hét problémáit, illetve hogy megbeszéljék a következő hét feladatait. A megbeszélésről minden esetben memó készül.

1. megbeszélés:
 - Időpont: 2024.09.27.
 - Hely: Pivovár - TIK Szeged, Ady tér 10.
 - Résztvevők: A csapat összes tagja
 - Érintett témák: Ismerkedés, projekttéma kiválasztása

2. megbeszélés:
 - Időpont: 2024.10.08.
 - Hely: Discord
 - Résztvevők: A csapat összes tagja
 - Érintett témák: A projektben használt technológiák, a dokumentáció felépítése, szerepkörök kiosztása, dokumentáció kisebb részekre felosztása

3. megbeszélés:
 - Időpont: 2024.10.9.
 - Hely: Discord
 - Résztvevők: A csapat összes tagja
 - Érintett témák: A dokumentáció felépítése, maradék szerepkörök kiosztása, dokumentáció kisebb részekre felosztása, Gantt-Diagramm megbeszélése.
 
 4. megbeszélés:
 - Időpont: 2024.10.14.
 - Hely: Discord
 - Résztvevők: A csapat összes tagja
 - Érintett témák: M2 átbeszélése
 
5. megbeszélés:
 - Időpont: 2024.10.28.
 - Hely: Discord
 - Résztvevők: A csapat összes tagja
 - Érintett témák: M3 átbeszélése
 
6. megbeszélés:
 - Időpont: 2024.11.18.
 - Hely: Discord
 - Résztvevők: A csapat összes tagja
 - Érintett témák: M4 átbeszélése
 
### 6.3. Minőségbiztosítás

Az elkészült terveket a terveken nem dolgozó csapattársak közül átnézik, hogy megfelel-e a specifikációnak és az egyes diagramtípusok összhangban vannak-e egymással. A meglévő rendszerünk helyes működését a prototípusok bemutatása előtt a tesztelési dokumentumban leírtak végrehajtása alapján ellenőrizzük és összevetjük a specifikációval, hogy az elvárt eredményt kapjuk-e. További tesztelési lehetőségek: unit tesztek írása az egyes modulokhoz vagy a kód közös átnézése (code review) egy, a vizsgált modul programozásában nem résztvevő csapattaggal. Szoftverünk minőségét a végső leadás előtt javítani kell a rendszerünkre lefuttatott kódelemzés során kapott metrikaértékek és szabálysértések figyelembevételével.
Az alábbi lehetőségek vannak a szoftver megfelelő minőségének biztosítására:
- Specifikáció és tervek átnézése (kötelező)
- Teszttervek végrehajtása (kötelező)
- Unit tesztek írása (választható)
- Kód átnézése (választható)

### 6.4. Átadás, eredmények elfogadása

A projekt eredményeit a megrendelő, Dr. Pflanzner Tamás fogja elfogadni. A projektterven változásokat csak a megrendelő írásos engedélyével lehet tenni. A projekt eredményesnek bizonyul, ha specifikáció helyes és határidőn belül készül el. Az esetleges késések pontlevonást eredményeznek. 
Az elfogadás feltételeire és beadás formájára vonatkozó részletes leírás a következő honlapon olvasható: https://okt.inf.szte.hu/rf1/

### 6.5. Státuszjelentés

Minden mérföldkő leadásnál a projekten dolgozók jelentést tesznek a mérföldkőben végzett munkájukról a a megadott sablon alapján. A gyakorlatvezetővel folytatott csapatmegbeszéléseken a csapat áttekintik és felmérik az eredményeket és teendőket. Továbbá gazdálkodnak az erőforrásokkal és szükség esetén a megrendelővel egyeztetnek a projektterv módosításáról.

## 7. A munka tartalma

### 7.1. Tervezett szoftverfolyamat modell és architektúra

A szoftver fejlesztése során az agilis fejlesztési modellt alkalmazzuk. A fejlesztés során nagy hangsúlyt fektetünk a folyamatos kommunikcióra. A fejlesztés során a szoftver specifikációi rugalmasan vátozhatnak, és ezzel a módszertannal tudunk a leggyorsabban alkalmazkodni az új elvárásokhoz.
A szoftver MVC alapú REST webszolgáltatásként működik. A szerver és a kliens függetlenek, csupán API végpontok segítségével kommunikálnak.

### 7.2. Átadandók és határidők

A főbb átadandók és határidők a projekt időtartama alatt a következők:


| Szállítandó |                 Neve                                                        |   Határideje  |
|:-----------:|:---------------------------------------------------------------------------:|:-------------:|
|      D1     |      Projektterv és Gantt chart, prezentáció, egyéni jelentés               |  2024-10-09   |
|    P1+D2    |      UML, adatbázis- és képernyőtervek, prezentáció, egyéni jelentés        |  2024-10-23   |
|    P1+D3    |      Prototípus I. és tesztelési dokumentáció, egyéni jelentés              |  2024-11-13   |
|    P2+D4    |      Prototípus II. és frissített tesztelési dokumentáció, egyéni jelentés  |  2024-12-04   |



## 8. Feladatlista

A következőkben a tervezett feladatok részletes összefoglalása található.


### 8.1. Projektterv (1. mérföldkő)

Ennek a feladatnak az a célja, hogy megvalósításhoz szükséges lépéseket, az erőforrásigényeket, az ütemezést, a felelősöket és a feladatok sorrendjét meghatározzuk, majd vizualizáljuk Gantt diagram segítségével.

Részfeladatai a következők:

#### 8.1.1. Projektterv kitöltése

Felelős: Magyar Balázs

Résztvevők: Mindenki

Tartam:  4 nap

Erőforrásigény:  1 személynap/fő

#### 8.1.2. Gant diagram elkészítése

Felelős: Vass Levente

Tartam:  4 nap

Erőforrásigény:  0.5 személynap

#### 8.1.3. Bemutató elkészítése

Felelős: Kotroczó Csaba

Tartam:  2 nap

Erőforrásigény:  0.5 személynap


### 8.2. UML és adatbázis- és képernyőtervek (2. mérföldkő)

Ennek a feladatnak az a célja, hogy a rendszerarchitektúrát, az adatbázist és webalkalmazás kinézetét megtervezzük.

Részfeladatai a következők:

#### 8.2.1. Use Case diagram

Felelős: Magyar Balázs

Tartam:  3 nap

Erőforrásigény:  2 személynap

#### 8.2.2. Class diagram

Felelős: Komlódi Tamás

Tartam:  4 nap

Erőforrásigény:  2 személynap

#### 8.2.3. Sequence diagram

Felelős: Tóth Szabolcs

Tartam:  3 nap

Erőforrásigény:  2 személynap

#### 8.2.4. Egyed-kapcsolat diagram adatbázishoz

Felelős: Sebők Lajos

Tartam:  4 nap

Erőforrásigény:  2 személynap

#### 8.2.5. Package diagram

Felelős: Kotroczó Csaba

Tartam:  3 nap

Erőforrásigény:  1 személynap

#### 8.2.6. Képernyőtervek

Felelős: Vass Levente

Tartam:  3 nap

Erőforrásigény: 2 személynap

#### 8.2.7. Bemutató elkészítése

Felelős: Kotroczó Csaba

Tartam:  3 nap

Erőforrásigény:  1 személynap

#### 8.2.8. Elkészült diagrammok ellenőrzése

Felelős: Lencse Bálint

Résztvevők: Lencse Bálint, Szombati Konrád

Tartam:  3 nap

Erőforrásigény:  1 személynap/fő

#### 8.2.9. Bemutató  Ellenőrzése

Felelős: Herczeg Adrián

Tartam:  1 nap

Erőforrásigény:  0.5 személynap

#### 8.2.10. Képernyőtervek  Ellenőrzése

Felelős: Herczeg Adrián

Tartam:  1 nap

Erőforrásigény:  1 személynap


### 8.3. Prototípus I. (3. mérföldkő)

Ennek a feladatnak az a célja, hogy egy működő prototípust hozzunk létre, ahol a vállalt funkcionális követelmények nagy része már prezentálható állapotban van.

Részfeladatai a következők:



#### 8.3.1. Filmek/sorozatok adatbázis létrehozása és adatok felvétele

Felelős: Komlódi Tamás

Tartam:  3 nap

Erőforrásigény:  1.5 személynap

#### 8.3.2. Kedvencek és vélemények adatbázis létrehozása és adatok felvétele

Felelős: Komlódi Tamás

Tartam:  4 nap

Erőforrásigény:  1.5 személynap

#### 8.3.3.1. Felhasználók adatbázis létrehozása és adatok felvétele

Felelős: Komlódi Tamás

Tartam:  4 nap

Erőforrásigény:  1.5 személynap

#### 8.3.4. Bejelentkezés/regisztráció

##### 8.3.4.1. Regisztrációs funkció

Felelős: Kotroczó Csaba

Tartam:  4 nap

Erőforrásigény:  1 személynap

##### 8.3.4.2. Bejelentkezés funkció

Felelős: Kotroczó Csaba

Tartam:  4 nap

Erőforrásigény:  1 személynap
	
#### 8.3.5. Profil oldal

##### 8.3.5.1. Profil oldal adatok megjelenítése
	
Felelős: Tóth Szabolcs

Tartam:  4 nap

Erőforrásigény: 1 személynap
		
##### 8.3.5.2. Profil oldal adatok módosítása 
	
Felelős: Tóth Szabolcs

Tartam:  4 nap

Erőforrásigény: 1 személynap
		
##### 8.3.5.3. Kedvencek megjelenítése és törlése 
	
Felelős: Herczeg Adrián

Tartam:  4 nap

Erőforrásigény: 1.5 személynap
		
##### 8.3.5.4. Vélemények megjelenítése
	
Felelős: Szombati Konrád
	
Tartam:  4 nap

Erőforrásigény: 1 személynap
	
##### 8.3.5.5. Vélemények módosítása és törlése
		
Felelős: Szombati Konrád

Tartam:  4 nap

Erőforrásigény: 1 személynap
		
#### 8.3.6. Szerkesztő oldal

##### 8.3.6.1. Új film létrehozása
	
Felelős: Sebők Lajos

Tartam:  4 nap

Erőforrásigény: 1 személynap
		
##### 8.3.6.2. Film módosítása, törlése
	
Felelős: Sebők Lajos

Tartam:  5 nap

Erőforrásigény: 1.5 személynap
		
#### 8.3.7. Kezdőoldal szűréssel top 2-3 műfajonként (műfajokkal)

Felelős: Lencse Bálint

Tartam:  4 nap

Erőforrásigény: 1 személynap
		
#### 8.3.8. Filmek oldal szűréssel

Felelős: Magyar Balázs

Tartam: 5  nap

Erőforrásigény: 1.5 személynap
	
#### 8.3.9. Filmek külön megjelenítése kattintás hatására és vélemények listázása

Felelős: Sebők Lajos

Tartam: 10 nap

Erőforrásigény: 2.5 személynap
	
#### 8.3.10. Navigációs menü létrehozása az oldalak között

Felelős: Magyar Balázs

Tartam: 7 nap

Erőforrásigény: 1.5 személynap
	
#### 8.3.11. Felhasználói jogosultságok kezelése

Felelős: Magyar Balázs

Tartam: 5 nap

Erőforrásigény: 2 személynap
	
#### 8.3.12. Kezdőlap felületének formázása (front-end)

Felelős: Szombati Konrád

Tartam:  4 nap

Erőforrásigény: 1 személynap
	
#### 8.3.13. Filmek oldal felületének formázása (front-end)

Felelős: Szombati Konrád

Tartam:  4 nap

Erőforrásigény: 1 személynap
	
#### 8.3.14. Profil oldal felületének formázása (front-end)

Felelős: Tóth Szabolcs

Tartam: 4  nap

Erőforrásigény: 1 személynap
	
#### 8.3.15. Szerkesztő oldal felületének formázása (front-end)

Felelős: Vass Levente

Tartam:  4 nap

Erőforrásigény: 1 személynap

#### 8.3.16.1 Admin oldal létrehozása/Admin oldal user add/edit/delete

Felelős: Maggyar Balázs

Tartam:  2 nap

Erőforrásigény: 1 személynap

#### 8.3.17. Tesztelések

##### 8.3.17.1. Regisztráció teszteléséhez dokumentum (TP, TC)
	
Felelős: Kotroczó Csaba

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.3.17.2. Bejelentkezés teszteléséhez dokumentum (TP, TC)
	
Felelős: Kotroczó Csaba

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.3.17.3. Új fim létrehozásának teszteléséhez dokumentum (TP, TC)
	
Felelős: Herczeg Adrián

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.3.17.4. Film módosításának teszteléséhez dokumentum (TP, TC)
	
Felelős: Herczeg Adrián

Tartam: 3 nap

Erőforrásigény: 1 személynap

##### 8.3.17.5. Felhasználói adatok módosításának teszteléséhez dokumentum (TP, TC)
	
Felelős: Lencse Bálint

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.3.17.6. Kedvencek kezelésének teszteléséhez dokumentum (TP, TC) 
	
Felelős: Lencse Bálint

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.3.17.7. Filmek szűrésének teszteléséhez dokumentum (TP, TC) 
	
Felelős: Vass Levente

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.3.17.8. Vélemény írásának teszteléséhez dokumentum (TP, TC) 
	
Felelős: Tóth Szabolcs

Tartam: 3 nap

Erőforrásigény: 1 személynap

#### 8.3.18. A prototípus kitelepítése éles környezetbe 

Felelős: Vass Levente

Tartam: 4 nap

Erőforrásigény: 1.5 személynap

### 8.4. Prototípus II. (4. mérföldkő)

Ennek a feladatnak az a célja, hogy `az előző mérföldkő hiányzó funkcióit pótoljuk, illetve a hibásan működő funkciókat és az esetlegesen felmerülő új funkciókat megvalósítsuk. Továbbá az alkalmazás alapos tesztelése is a mérföldkőben történik az előző mérföldkőben összeállított tesztesetek alapján.`

Részfeladatai a következők:

#### 8.4.1. Javított minőségű prototípus új funkciókkal

Felelős: Tóth Szabolcs

Tartam:  5 nap

Erőforrásigény:  2.5 személynap

#### 8.4.2. Javított minőségű prototípus javított funkciókkal

Felelős: Szombati Konrád

Tartam:  5 nap

Erőforrásigény:  2.5 személynap

#### 8.4.3. Javított minőségű prototípus a korábbi hiányzó funkciókkal

Felelős: Lencse Bálint

Tartam:  5 nap

Erőforrásigény:  2 személynap

#### 8.4.4. Tesztelések

##### 8.4.4.1. Regisztráció teszteléséhez dokumentum (TR)
	
Felelős: Kotroczó Csaba

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.4.4.2. Bejelentkezés teszteléséhez dokumentum (TR)
	
Felelős: Kotroczó Csaba

Tartam: 3 nap

Erőforrásigény: 0.5 személynap
		
##### 8.4.4.3. Új fim létrehozásának teszteléséhez dokumentum (TR)
	
Felelős: Herczeg Adrián

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.4.4.4. Film módosításának teszteléséhez dokumentum (TR)
	
Felelős: Herczeg Adrián

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.4.4.5. Felhasználói adatok módosításának teszteléséhez dokumentum (TR)
	
Felelős: Sebők Lajos

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.4.4.6. Kedvencek kezelésének teszteléséhez dokumentum (TR) 
	
Felelős: Komlódi Tamás 

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.4.4.7. Filmek szűrésének teszteléséhez dokumentum (TR) 
	
Felelős: Magyar Balázs

Tartam: 3 nap

Erőforrásigény: 1 személynap
		
##### 8.4.4.8. Vélemény írásának teszteléséhez dokumentum (TR)
	
Felelős: Vass Levente

Tartam: 3 nap

Erőforrásigény: 1 személynap

#### 8.4.5. A prototípus kitelepítésének frissítése

Felelős: Vass Levente

Tartam:  3 nap

Erőforrásigény:  1 személynap

#### 8.4.6. Bemutató elkészítése

Felelős: Magyar Balázs

Tartam:  3 nap

Erőforrásigény:  1 személynap


## 9. Részletes időbeosztás

![image](./gantt-diagram-kep.webp)



## 10. Projekt költségvetés


### 10.1. Részletes erőforrásigény (személynap)


| Név           |   M1  |   M2  |   M3 |   M4  | Összesen |
|---------------|-------|-------|------|-------|----------|
|Komlódi Tamás  | 1 | 2 | 4.5 | 1   |   8.5   |
|Magyar Balázs  | 1 | 2 | 3.5 | 4.5   |  8.5    |
|Herczeg Adrián | 1 | 1.5 | 3.5 | 2   |  9    |
|Kotroczó Csaba | 1.5 | 2 | 4 | 1.5   |   9   |
|Lencse Bálint  | 1 | 1 | 4.5 | 2   |   8.5   |
|Sebők Lajos    | 1 | 2 | 5 | 1   |   9   |
|Szombati Konrád| 1 | 1 | 4 | 2.5  |   8.5   |
|Tóth Szabolcs  | 1 | 2 | 4 | 2.5   |    9.5  |
|Vass Levente   | 1 | 2 | 3.5 | 2   |   8.5   |




### 10.2. Részletes feladatszámok

| Név           |   M1  |   M2  |   M3	|   M4  | Összesen |
|---------------|-------|-------|-------|-------|----------|
|Komlódi Tamás  | 1 	| 1 	| 3		| 1		| 6        |
|Magyar Balázs  | 1 	| 1 	|  4	| 1		| 5        |
|Herczeg Adrián | 1 	| 2 	| 3 	| 2		| 8        |
|Kotroczó Csaba | 1 	| 2 	| 4 	| 2		| 9        |
|Lencse Bálint  | 1 	| 1 	|  4	| 1		| 7        |
|Sebők Lajos    | 1 	| 1 	|  3	| 1		| 6        |
|Szombati Konrád| 1 	| 1 	|  4	| 1		| 7        |
|Tóth Szabolcs  | 1 	| 1 	|  4	| 1		| 7        |
|Vass Levente   | 1 	| 1 	|  3	| 1		| 6        |


### 10.3. Részletes költségvetés

| Név                                 | M1      | M2       | M3       | M4       | Összesen  |
|-------------------------------------|---------|----------|----------|----------|-----------|
| Maximálisan megszerezhető pontszám  |  (7)    | (20)     | (35)     |  (28)    | 100% (70) |
|Komlódi Tamás                        | 4   | 16    | 32     | 18      | 70     |70
|Magyar Balázs                        | 4   | 14    | 28     | 24      | 70      |70
|Herczeg Adrián                       | 4   | 13    | 28     | 25      | 70      |70
|Kotroczó Csaba                       | 7   | 14    | 30     | 19      | 70      |70
|Lencse Bálint                        | 4   | 10    | 32     | 24      | 70      |70
|Sebők Lajos                          | 4   | 14    | 35     | 17      | 70      |70
|Szombati Konrád                      | 4   | 11    | 30     | 25      | 70      |70
|Tóth Szabolcs                        | 4   | 11    | 30     | 25      | 70      |70
|Vass Levente                         | 4   | 13    | 28     | 25      | 70      |70

Szeged, 2024-11.18.
