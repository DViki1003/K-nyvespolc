# Rendszerterv, Adatmodell és API Szerződés – KönyvMoly

## 1. Use Case-ekhez rendelt üzleti szabályok

* **UC-01 (Új könyv felvétele) $\rightarrow$ BR-01:** Az ISBN kódnak kötelezően 10 vagy 13 számjegyből kell állnia (kötőjelek nélkül). Az új könyv alapértelmezett státusza `AVAILABLE`.
* **UC-02 (Könyv törlése) $\rightarrow$ BR-02:** Könyvet kizárólag a saját tulajdonosa törölhet, és csak akkor, ha a könyv státusza `AVAILABLE` (nem igényelt és nincs kikölcsönözve).
* **UC-03 (Kölcsönzés igénylése) $\rightarrow$ BR-03:** Felhasználó nem igényelheti a saját könyvét (`borrower_id != owner_id`), és csak `AVAILABLE` státuszú könyvre adhat le igényt.
* **UC-04 (Késés figyelése) $\rightarrow$ BR-04:** Ha egy kölcsönzés `ACTIVE` státuszban van és az aktuális dátum meghaladja a `due_date` értéket, a rendszer késedelmi napokat számol.

---

## 2. Adatmodell (ERD – Kapcsolatok és kényszerek)

A rendszer 3 relációs táblából áll MySQL 8.4 adatbázisban:

1. **`users` (Felhasználók)**
   * `id`: BIGINT, Primary Key, Auto Increment
   * `name`: VARCHAR(100), NOT NULL
   * `email`: VARCHAR(150), NOT NULL, UNIQUE
   * `password_hash`: VARCHAR(255), NOT NULL

2. **`books` (Könyvek)**
   * `id`: BIGINT, Primary Key, Auto Increment
   * `owner_id`: BIGINT, NOT NULL, Foreign Key $\rightarrow$ `users(id)` (ON DELETE CASCADE)
   * `title`: VARCHAR(200), NOT NULL
   * `author`: VARCHAR(150), NOT NULL
   * `isbn`: VARCHAR(13), NOT NULL
   * `status`: VARCHAR(20), NOT NULL, DEFAULT `'AVAILABLE'` (értékek: `AVAILABLE`, `REQUESTED`, `BORROWED`)

3. **`loans` (Kölcsönzések)**
   * `id`: BIGINT, Primary Key, Auto Increment
   * `book_id`: BIGINT, NOT NULL, Foreign Key $\rightarrow$ `books(id)`
   * `borrower_id`: BIGINT, NOT NULL, Foreign Key $\rightarrow$ `users(id)`
   * `due_date`: DATE, NOT NULL
   * `status`: VARCHAR(20), NOT NULL, DEFAULT `'PENDING'` (értékek: `PENDING`, `ACTIVE`, `RETURNED`)

**Kapcsolatok:**
* Egy felhasználóhoz több könyv tartozhat (`users 1 : N books`).
* Egy felhasználó több kölcsönzést indíthat (`users 1 : N loans`).
* Egy könyvhöz időben több kölcsönzési előzmény is tartozhat (`books 1 : N loans`).

---

## 3. REST API Szerződés

| Művelet | Javasolt API | Metódus | Sikeres válasz | Megjegyzés |
| :--- | :--- | :--- | :--- | :--- |
| Regisztráció | `/api/auth/register` | `POST` | `201 Created` | Új felhasználó mentése hashelt jelszóval |
| Könyvek listázása | `/api/books` | `GET` | `200 OK` | Az összes rögzített könyv lekérése |
| Új könyv felvétele | `/api/books` | `POST` | `201 Created` | JSON body (`title`, `author`, `isbn`, `ownerId`); BR-01 ellenőrzés |
| Könyv törlése | `/api/books/{id}` | `DELETE` | `204 No Content` | Query param: `requesterId`; BR-02 ellenőrzés (`403` hiba esetén) |
| Kölcsönzés igénylése | `/api/loans` | `POST` | `201 Created` | Query param: `bookId`, `borrowerId`; BR-03 ellenőrzés |
| Igény jóváhagyása | `/api/loans/{id}/approve` | `PATCH` | `200 OK` | Loan státusz `ACTIVE`, Book státusz `BORROWED` lesz |
| Visszahozatal rögzítése | `/api/loans/{id}/return` | `PATCH` | `200 OK` | Loan státusz `RETURNED`, Book státusz újra `AVAILABLE` |

---

## 4. UI/UX User Flow (Fő felhasználói folyamat)

**Folyamat: Könyv kikölcsönzése a közös polcról**
1. A felhasználó megnyitja a főoldalt, ahol betöltődik a könyvlista (`GET /api/books`).
2. A listában minden könyv mellett színes státuszjelvény látható (Zöld: *Elérhető*, Sárga: *Igényelt*, Piros: *Kikölcsönözve*).
3. A felhasználó rákattint egy más tulajdonában lévő, *Elérhető* könyv mellett található **„Kölcsönzés”** gombra.
4. A rendszer elküldi az igényt (`POST /api/loans`), visszajelzést jelenít meg („Kölcsönzési igény elküldve”), és a könyv jelvénye *Igényelt* állapotra frissül.
