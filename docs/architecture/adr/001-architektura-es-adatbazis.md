# ADR 001: Relációs adatbázis (MySQL 8.4) és rétegzett monolit architektúra választása

## Státusz
Elfogadva

## Kontextus
A KönyvMoly alkalmazás egy 2 fős csapat által fejlesztett, konténerizált webalkalmazás. Az adatok (felhasználók, könyvek, kölcsönzési tranzakciók) között szigorú relációs kapcsolatok és konzisztencia-elvárások vannak (pl. egy könyv nem lehet egyszerre két embernél kikölcsönözve). Emellett a fejlesztői környezetnek könnyen ellenőrizhetőnek kell lennie.

## Döntés
1. **Architektúra:** Egyetlen konténerben futó rétegzett monolit backendet (Controller -> Service -> Repository) választunk Java 21 / Spring Boot alapon, mikroszolgáltatások helyett.
2. **Adatbázis:** Relációs adatbázisként **MySQL 8.4**-et használunk, fejlesztői adatbázis-kezelő felületként pedig **phpMyAdmin**-t csatolunk hozzá Docker Compose-ban.

## Következmények
* **Előnyök:** Egyszerű lokális indítás (`docker-compose up`), erős tranzakciókezelés a könyvstátuszok váltásakor, és alacsony üzemeltetési komplexitás 2 fejlesztő számára.
* **Hátrányok / Kockázatok:** Nagyobb skálázásnál a monolitot egyben kell újrafordítani, de a projekt léptékénél ez nem jelent szűk keresztmetszetet.
