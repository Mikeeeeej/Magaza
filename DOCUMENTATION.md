# DOKUMENTACIJA PROJEKTNOG ZADATKA - MAGAZA
## Predmet: IT355 - Web sistemi 2 (Metropolitan Univerzitet)

Aplikacija **Magaza** je savremena web prodavnica namenjena deci i ljubiteljima igara, sa posebnim fokusom na dečije igračke, kartaške igre (npr. Yu-Gi-Oh!, Uno) i društvene igre (npr. Monopoly, Catan). Projekat je razvijen korišćenjem **Spring Boot (Java)** framework-a i **Thymeleaf** šablona (templates), stilizovan namenskim, modernim CSS-om u tamnom režimu rada.

---

## 1. Arhitektura Aplikacije (MVC)
Projekat prati striktan **MVC (Model-View-Controller)** šablon dizajna, sa jasnim razdvajanjem poslovne logike, podataka i korisničkog interfejsa:

*   **Modeli (`com.magaza.magaza.model`)**: Predstavljaju strukture podataka koje se koriste u domenskom sloju.
*   **Repozitorijumi (`com.magaza.magaza.repository`)**: Zaduženi za upravljanje podacima aplikacije u memoriji.
*   **Servisi (`com.magaza.magaza.service`)**: Sadrže poslovnu logiku (business logic) za manipulaciju podacima i validacije.
*   **Kontroleri (`com.magaza.magaza.controller`)**: Prihvataju HTTP zahteve klijenta, komuniciraju sa servisima i vraćaju odgovarajuće Thymeleaf preglede.
*   **Pregledi (Views - Thymeleaf)**: HTML datoteke koje se dinamički popunjavaju podacima na serverskoj strani i šalju klijentu.

---

## 2. Domenski Modeli (Najmanje 5 klasa)
Projekat implementira tačno 5 domenskih klasa koje pokrivaju poslovne zahteve prodavnice:

1.  **`Toy.java`**: Glavni entitet koji sadrži informacije o igrački (id, naziv, opis, cena, količina na zalihama, preporučeni uzrast i URL slike).
2.  **`Category.java`**: Predstavlja kategoriju kojoj igračka pripada (npr. Društvene igre, Plišane igračke, Edukativne). Sadrži i naziv ikone iz FontAwesome-a za vizuelni prikaz u navigaciji.
3.  **`Manufacturer.java`**: Predstavlja brend/proizvođača (npr. LEGO, Hasbro, Ravensburger) sa podacima o državi porekla i zvaničnom web sajtu.
4.  **`Review.java`**: Predstavlja korisničku recenziju za određenu igračku (id, id igračke, ime recenzenta, komentar, ocena od 1 do 5 zvezdica i datum kreiranja).
5.  **`CartItem.java`**: Predstavlja stavku u šoping korpi, povezujući konkretnu igračku sa količinom koju kupac želi da kupi.

---

## 3. Application Scope (U memoriji aplikacije)
Umesto eksterne baze podataka (poput MySQL ili PostgreSQL), podaci o igračkama se čuvaju u **Application Scope-u** preko Spring Singleton komponente:

*   Klasa **`InMemoryDataStore.java`** je obeležena sa `@Component`, što znači da postoji samo jedna instanca u aplikaciji.
*   Sve kolekcije (`List`) za čuvanje podataka su tipa `CopyOnWriteArrayList` što obezbeđuje **thread-safety** (bezbednost pri konkurentnom pristupu više korisnika istovremeno).
*   Metoda obeležena sa `@PostConstruct` generiše bogate seed podatke (7 igračaka, 5 kategorija, 4 proizvođača i 5 početnih recenzija sa ocenama).
*   Za dodeljivanje jedinstvenih primarnih ključeva (IDs) koriste se `AtomicLong` objekti.

---

## 4. Korisnički Interfejs i CSS Stilovi
Dizajn aplikacije je kreiran prema najvišim standardima modernog web dizajna:
*   **Dark Mode**: Aplikacija podrazumeva ugodan tamni izgled zasnovan na tamno-plavim i sivim tonovima (Obsidian/Slate), uz upotrebu blagih gradijenata i senki koje pružaju dubinu.
*   **Fokus na Igranje**: Korišćeni su svetli, kontrastni akcenti poput Indigo (`#6366f1`), Amber/Gold (`#f59e0b`) za ocene i Emerald (`#10b981`) za statuse o zalihama.
*   **Tipografija**: Uvezeni su Google fontovi **Inter** (čist sans-serif za čitljivost teksta) i **Poppins** (geometrijski font za upečatljive naslove).
*   **Animacije**: Hover efekti na karticama igračaka blago podižu karticu i dodaju sjaj (neon glow), pružajući povratnu informaciju korisniku.
*   **Prilagođenost (Responsive Design)**: Aplikacija je potpuno responzivna i odlično izgleda na mobilnim telefonima, tabletima i desktop računarima.

---

## 5. Uputstvo za Pokretanje Aplikacije

Za pokretanje aplikacije potreban je **Java JDK 21**. Pošto Maven nije instaliran na korisničkom sistemu, projekat sadrži **Maven Wrapper (`mvnw`)** koji automatski preuzima i pokreće Maven.

### Koraci za pokretanje:

1.  Otvorite PowerShell ili Command Prompt u korenu projekta:
    `C:\Users\arsav\.gemini\antigravity\scratch\magaza`
2.  Pokrenite sledeću komandu za preuzimanje zavisnosti i pokretanje Spring Boot aplikacije:
    ```powershell
    ./mvnw spring-boot:run
    ```
3.  Sačekajte da se u terminalu pojavi poruka da je server startovan:
    `Tomcat started on port 8080 (http) with context path '/'`
4.  Otvorite internet pretraživač i idite na adresu:
    **`http://localhost:8080`**

---

## 6. Uputstvo za Korišćenje Funkcionalnosti (CRUD i ostalo)

### A. Pregled i Filtriranje (Read)
*   **Početna strana (`/`)**: Prikazuje katalog svih igračaka u obliku kartica.
*   **Pretraga**: U vrhu stranice upišite pojam (npr. "lego" ili "monopoly") u traku za pretragu i pritisnite Enter da biste filtrirali rezultate po nazivu ili opisu.
*   **Bočni filteri**: Sa leve strane možete kliknuti na određenu kategoriju (npr. "Društvene Igre") ili brend (npr. "LEGO Group") kako biste brzo izdvojili te igračke.
*   **Detaljan pregled (`/toys/{id}`)**: Klikom na sliku ili dugme "Brzi pregled" na kartici otvara se stranica sa punim detaljima, opisom, specifikacijama brenda i recenzijama.

### B. Dodavanje Nove Igračke (Create)
*   U gornjem meniju kliknite na dugme **"Dodaj Igračku"** (ili idite na `/toys/new`).
*   Popunite obavezna polja (Naziv, Cena, Količina na stanju, Uzrast, Kategorija i Proizvođač).
*   Ukoliko ostavite polje "URL Slike" prazno, aplikacija će automatski dodeliti standardnu sliku.
*   Kliknite na **"Sačuvaj igračku"**. U slučaju neispravnih vrednosti (npr. negativna cena), aplikacija će prikazati upozorenje sa greškom.

### C. Izmena Podataka (Update)
*   Na kartici igračke na početnoj strani ili na stranici sa detaljima kliknite na ikonicu olovke (Uredi/Edit).
*   Formulari će biti unapred popunjeni trenutnim podacima igračke.
*   Izmenite željene vrednosti i kliknite **"Sačuvaj igračku"** da biste ažurirali informacije.

### D. Brisanje Igračke (Delete)
*   Na kartici igračke (ili stranici sa detaljima) kliknite na crveno dugme sa ikonicom kante za smeće.
*   Pojaviće se sistemski prozor za potvrdu. Kliknite **OK** i igračka će biti trajno uklonjena iz memorije.

### E. Sistem Korpe (Shopping Cart)
*   Klikom na dugme **"Kupi"** na kartici igračke dodajete jedan komad u korpu.
*   Na stranici sa detaljima možete izabrati tačnu količinu pre klika na dodavanje.
*   **Stranica Korpa (`/cart`)**: Prikazuje tabelu artikala. Možete menjati količinu za svaki proizvod (što automatski ažurira ukupnu cenu) ili izbaciti artikal klikom na kantu.
*   **Checkout**: Klikom na dugme "Završi kupovinu" uspešno naručujete igračke. Aplikacija će **umanjiti količinu na stanju (lager)** za kupljene artikle i isprazniti korpu. Ukoliko u međuvremenu nema dovoljno robe na stanju, aplikacija će blokirati checkout i prikazati grešku.

### F. Ostavljanje Utisaka (Reviews)
*   Na stranici sa detaljima igračke nalazi se sekcija za recenzije.
*   Kupci mogu upisati svoje ime, odabrati ocenu (1 do 5 zvezdica) i ostaviti komentar.
*   Nakon slanja, prosečna ocena igračke u vrhu stranice se automatski preračunava, a novi komentar se prikazuje hronološki.
