# Követelményspecifikáció – KönyvMoly

## 1. Funkcionális követelmények (User Story-k)

### 1. csapattag (Zavanyi Amina) – Felhasználók és Könyvespolc

**FR-01, Új könyv rögzítése a polcra**
* **Leírás:** Mint regisztrált felhasználó, szeretném a saját fizikai könyveimet felvinni a közös könyvespolcra, hogy a barátaim láthassák, mit tudnak tőlem kölcsönözni.
* **Elfogadási kritériumok:** Adott (Given), hogy be vagyok jelentkezve és az „Új könyv” oldalon vagyok, amikor (when) megadok egy érvényes címet, szerzőt és egy 10 vagy 13 számjegyű ISBN-számot, majd a „Mentés” gombra kattintok, akkor (then) a könyv elmentődik az adatbázisba `ELÉRHETŐ` státusszal, és megjelenik a főoldali könyvespolcon.

**FR-02, Könyv törlése a polcról**
* **Leírás:** Mint könyvtulajdonos, szeretném törölni a saját könyvemet a rendszerből, hogy naprakészen tartsam a polcomat, kivéve, ha az éppen ki van kölcsönözve.
* **Elfogadási kritériumok:** Adott (Given), hogy én vagyok a tulajdonosa egy `ELÉRHETŐ` státuszú könyvnek, amikor (when) a „Törlés” gombra kattintok, akkor (then) a könyv törlődik a rendszerből. *(Ha a könyv `KIKÖLCSÖNÖZVE` vagy `IGÉNYELT` státuszban van, a rendszer megakadályozza a törlést.)*

---

### 2. csapattag (Dobrai Viktória) – Kölcsönzési folyamat

**FR-03, Könyvkölcsönzés igénylése**
* **Leírás:** Mint felhasználó, szeretnék kikölcsönözni egy másik felhasználó tulajdonában lévő, elérhető könyvet, hogy elolvashassam.
* **Elfogadási kritériumok:** Adott (Given), hogy egy másik felhasználó könyve `ELÉRHETŐ` státuszban van, amikor (when) a „Kölcsönzés igénylése” gombra kattintok és kiválasztok egy visszahozatali dátumot, akkor (then) létrejön egy kölcsönzési igény, és a könyv státusza `IGÉNYELT` állapotra vált.

**FR-04, Kölcsönzés jóváhagyása és visszavétele**
* **Leírás:** Mint könyvtulajdonos, szeretném jóváhagyni a kölcsönzési igényt, később pedig visszahozottként megjelölni a könyvet, hogy mindig tudjam, kinél van a könyvem.
* **Elfogadási kritériumok:** Adott (Given), hogy a könyvemre érkezett egy `IGÉNYELT` státuszú kölcsönzés, amikor (when) a „Jóváhagyás” gombra kattintok, akkor (then) a könyv státusza `KIKÖLCSÖNÖZVE` állapotra vált, és rögzítésre kerül a visszahozatali határidő.

---

## 2. Nem-funkcionális követelmények (NFR)

### 1. csapattag (Zavanyi Amina)
* **NFR-01 (Biztonság):** A felhasználók jelszavait tilos nyílt szövegként tárolni; az adatbázisba kizárólag bcrypt algoritmussal titkosított formában kerülhetnek. A könyvek módosítását és törlését kizárólag a könyv tulajdonosa végezheti el.
* **NFR-02 (Használhatóság):** A felhasználói felület legyen reszponzív, magyar nyelvű, és a főoldali könyvlistából legfeljebb 2 kattintással lehessen kölcsönzést indítani.

### 2. csapattag (Dobrai Viktória)
* **NFR-03 (Teljesítmény):** A könyvlista lekérdezésének (`/api/books`) 50 egyidejű felhasználó mellett is 300 ms alatt kell válaszolnia.
* **NFR-04 (Hordozhatóság és Megbízhatóság):** A teljes alkalmazásnak (backend + MySQL 8.4 adatbázis) platformfüggetlenül, Docker konténerekben kell futnia, és egyetlen `docker-compose up` paranccsal reprodukálhatóan elindíthatónak kell lennie.
### 2. csapattag ([Barátnőd neve])
* **NFR-03 (Teljesítmény):** A könyvlista lekérdezésének (`/api/books`) 50 egyidejű felhasználó mellett is 300 ms alatt kell válaszolnia.
* **NFR-04 (Hordozhatóság és Megbízhatóság):** A teljes alkalmazásnak (backend + MySQL 8.4 adatbázis) platformfüggetlenül, Docker konténerekben kell futnia, és egyetlen `docker-compose up` paranccsal reprodukálhatóan elindíthatónak kell lennie.
