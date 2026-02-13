# Tesztjegyzőkönyv - ` Felhasználói adatok módosításának teszteléséhez'
Az alábbi tesztdokumentum a `MovieBase` projekthez tartozó `8.3.5.2. Profil oldal adatok módosítása` funkcióihoz készült. Felelőse: `Sebők Lajos`.

``` 

#1. Teszteljárások (TP)
##1.1. Felhasználónév sikeres módosítása
Azonosító: TP-01
Tesztesetek: TC-01
Leírás: A felhasználó sikeresen módosítja a saját felhasználónevét.
0. lépés: A felhasználó bejelentkezik, és navigál a "Saját profil" oldalra.
1. lépés: Megadja az új felhasználónevet az űrlapon.
2. lépés: Kattint a "Módosítás mentése" gombra.
3. lépés: Ellenőrzi, hogy a változás sikeresen megtörtént, például az új felhasználónév jelenik meg a profilban.
###1.2. Email-cím sikeres módosítása
Azonosító: TP-02
####Tesztesetek: TC-02
Leírás: A felhasználó sikeresen módosítja a saját email-címét.
0. lépés: A felhasználó bejelentkezik, és navigál a "Saját profil" oldalra.
1. lépés: Megadja az új email-címet az űrlapon.
2. lépés: Kattint a "Módosítás mentése" gombra.
3. lépés: Ellenőrzi, hogy a változás sikeresen megtörtént, például egy visszaigazoló üzenetet kap, vagy az új email-cím megjelenik a profilban.
1.3. Jelszó sikeres módosítása
Azonosító: TP-03
####Tesztesetek: TC-03
Leírás: A felhasználó sikeresen módosítja a saját jelszavát.
0. lépés: A felhasználó bejelentkezik, és navigál a "Saját profil" oldalra.
1. lépés: Megadja a jelenlegi jelszavát, majd az új jelszót és annak megerősítését az űrlapon.
2. lépés: Kattint a "Módosítás mentése" gombra.
3. lépés: Ellenőrzi, hogy a változás sikeresen megtörtént, például újra be tud jelentkezni az új jelszóval.
1.4. Hibaüzenetek ellenőrzése hiányos vagy érvénytelen adatok esetén
Azonosító: TP-04
####Tesztesetek: TC-04, TC-05, TC-06
Leírás: Ellenőrizzük, hogy megfelelő hibaüzenetek jelennek meg, ha a felhasználó helytelen vagy hiányos adatokat ad meg.
0. lépés: A felhasználó bejelentkezik, és navigál a "Saját profil" oldalra.
1. lépés: Kitölti az űrlapot érvénytelen vagy hiányos adatokkal (pl. üres mezők vagy helytelen formátumú email-cím).
2. lépés: Kattint a "Módosítás mentése" gombra.
3. lépés: Ellenőrzi, hogy megfelelő hibaüzenetek jelennek meg.
##2. Tesztesetek (TC)
###2.1. Felhasználónév sikeres módosítása tesztesetek
####2.1.1. TC-01
TP: TP-01
Leírás: Felhasználónév módosítása.
Bemenet:
Új felhasználónév: "JohnDoe123"
Művelet: Kattintson a "Módosítás mentése" gombra.
Elvárt kimenet: A felhasználó új neve "JohnDoe123" jelenik meg a profiloldalon.
2.2. Email-cím sikeres módosítása tesztesetek
####2.2.1. TC-02
TP: TP-02
Leírás: Email-cím módosítása.
Bemenet:
Új email-cím: "johndoe@example.com"
Művelet: Kattintson a "Módosítás mentése" gombra.
Elvárt kimenet: Az email-cím frissül "johndoe@example.com"-ra, és ez jelenik meg a profiloldalon.
##2.3. Jelszó sikeres módosítása tesztesetek
####2.3.1. TC-03
TP: TP-03
Leírás: Jelszó módosítása.
Bemenet:
Jelenlegi jelszó: "OldPass123"
Új jelszó: "NewPass456"
Jelszó megerősítése: "NewPass456"
Művelet: Kattintson a "Módosítás mentése" gombra.
Elvárt kimenet: A felhasználó az új jelszót használva be tud jelentkezni.
###2.4. Hibaüzenetek ellenőrzése tesztesetek
####2.4.1. TC-04
TP: TP-04
Leírás: Üres felhasználónév megadása.
Bemenet:
Új felhasználónév: üres
Művelet: Kattintson a "Módosítás mentése" gombra.
Elvárt kimenet: "Kérjük, adja meg a felhasználónevet." hibaüzenet jelenik meg.
###2.4.2. TC-05
####TP: TP-04
Leírás: Helytelen formátumú email-cím megadása.
Bemenet:
Új email-cím: "invalidemail"
Művelet: Kattintson a "Módosítás mentése" gombra.
Elvárt kimenet: "Kérjük, érvényes email-címet adjon meg." hibaüzenet jelenik meg.
###2.4.3. TC-06
####TP: TP-04
Leírás: Jelszó és megerősítés nem egyeznek.
Bemenet:
Jelenlegi jelszó: "OldPass123"
Új jelszó: "NewPass456"
Jelszó megerősítése: "MismatchPass"
Művelet: Kattintson a "Módosítás mentése" gombra.
Elvárt kimenet: "A jelszavak nem egyeznek." hibaüzenet jelenik meg.