# Könyvespolc
# 📖 KönyvMoly – Közös Családi/Baráti Könyvespolc és Kölcsönző

Projektalapú egyetemi kurzus (Rendszerfejlesztés technológiája) keretében készülő konténerizált webalkalmazás.

## 👥 Csapattagok és felelősségi körök
* **1. fő (Zavanyi Amina):** Felhasználókezelés, Könyvespolc CRUD, ISBN validáció, könyv törlési szabályok.
* **2. fő (Dobrai Viktória):** Kölcsönzési folyamat (igénylés, jóváhagyás, visszavétel), késedelmi logika.

## 🛠️ Technológiai stack
* **Backend:** Java 21, Spring Boot 3.4
* **Adatbázis:** MySQL 8.4 + phpMyAdmin
* **Konténerizáció:** Docker & Docker Compose
* **Tesztelés & CI:** JUnit 5, GitHub Actions

## ✅ Definition of Done (DoD)
Egy feladat (Issue) akkor tekinthető késznek, ha:
1. A kód külön `feature/...` branchen készült el.
2. Tartalmazza a szükséges egységteszteket (`mvn test` zöld).
3. Pull Requesten keresztül a másik csapattag átnézte (Code Review) és jóváhagyta.
4. Be lett mergelve a `main` ágba.
