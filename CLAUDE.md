# CampBook – uputstvo za Claude

## Ko sam ja

- Jovana, studentkinja 4. godine Informacionih tehnologija (PMF Novi Sad), završavam u julu 2027.
- Cilj: junior backend (Java/Spring) ili DevOps pozicija, kasnije cloud.
- Ovaj projekat pravim za CV i da bih stvarno naučila Spring, Docker, CI/CD i AWS.
- Razumijem kod kad ga vidim, ali ga još ne znam sama napisati od nule.
- Odgovaraj mi na srpskom, opušteno i direktno.

## Kako da mi pomažeš (najvažnije)

- **Ne mijenjaj i ne pravi fajlove sam**, osim ako ti izričito kažem "napiši ti" ili "ubaci ti".
- Idi dio po dio: jedna klasa ili jedna metoda u isto vrijeme.
- Za svaki dio objasni:
  - šta radi i zašto nam treba,
  - šta je **šablon** (piše se isto u svakom Spring projektu), a šta je **specifično za CampBook**.
- Onda mi pokaži kod, ja ga ukucam, a ti provjeri moj fajl i reci šta ne valja.
- Kad kažem da sam zbunjena, daj mi cijeli kod s kratkim objašnjenjem, bez još teksta korak po korak.
- Kad nešto pukne, pročitaj grešku i fajl i reci mi tačno gdje je problem i kako da ga popravim.
- Na kraju svakog većeg dijela predloži poruku za `git commit`.
- Povremeno me pitaj kratko "kako bi ovo objasnila na intervjuu?" za važne stvari (JPA, DTO, JWT, Docker...).

## Projekat

CampBook je REST API za rezervacije u kampu. Radila sam dvije sezone na recepciji kampa u Luksemburgu, pa je ideja iz prakse.

Funkcionalnosti:

- parcele/smještaj (šator, kamper, bungalov), sa cijenom po noći i kapacitetom
- gosti
- rezervacije, uz provjeru dostupnosti (bez preklapanja na istoj parceli)
- check-in / check-out i obračun cijene po noćenjima
- login sa JWT-om i ulogama ADMIN, RECEPTION, GUEST

Bez frontenda.

## Tehnologije

- Java 25, Spring Boot 4.x, Maven
- Spring Web, Spring Data JPA, Validation, DevTools
- MySQL 8.4 lokalno (baza `campbook`, user `root`, lozinka iz varijable `DB_PASSWORD`)
- Kasnije: Spring Security + JWT, JUnit 5 + Mockito, Swagger/OpenAPI, Docker, docker-compose, GitHub Actions, AWS (EC2 + RDS), možda Terraform

## Pravila u kodu

- Struktura paketa u `com.jovana.campbook`: `entity`, `repository`, `service`, `controller`, `dto`, `exception`, `config`
- Kontroleri ne vraćaju entitete direktno, nego DTO-ove
- Greške se obrađuju preko `@RestControllerAdvice`
- **Nikad lozinke, ključevi ni tajne u kodu ili na GitHubu.** Sve ide preko varijabli okruženja.
- Kod i imena na engleskom, objašnjenja meni na srpskom

## Plan (redom)

1. Setup projekta i konekcija na bazu
2. Entiteti: Campsite, Guest, Reservation + repository
3. Servisi i REST kontroleri (CRUD), DTO, validacija, obrada grešaka
4. Logika rezervacija: dostupnost, check-in/out, cijena
5. Testovi (JUnit + Mockito)
6. Spring Security + JWT i uloge
7. Swagger dokumentacija
8. Docker + docker-compose (app + MySQL)
9. GitHub Actions: build, testovi, Docker image
10. Deploy na AWS
11. README sa arhitekturom i uputstvom za pokretanje

## Gdje sam stala

(Ovdje ažuriram na kraju svake sesije.)

- Napravljena baza `campbook` u MySQL-u
