# Smart Reseassistent

## Beskrivning

Smart Reseassistent är en Spring Boot-applikation som ger aktivitetsrekommendationer baserat på aktuellt väder.

Användaren skickar in en stad via en REST-endpoint. Systemet hämtar väderinformation från ett externt väder-API och använder sedan resultatet för att hämta aktivitetsförslag från ett externt aktivitets-API.

Projektet använder Spring WebClient för asynkrona och icke-blockerande API-anrop.

## Funktioner

* REST API med endpoint för rekommendationer
* Asynkrona API-anrop med WebClient
* Integration mot väder-API (Open-Meteo)
* Integration mot aktivitets-API (httpbin)
* DTO-klasser för dataöverföring
* Fallback-hantering vid fel i externa API:er
* Grundläggande tester

## Endpoint

### Hämta rekommendationer

```http
GET /api/recommendations?location={city}
```

### Exempel

```http
GET /api/recommendations?location=Stockholm
```

### Exempel på svar

```json
{
  "city": "Stockholm",
  "weather": "Sunny",
  "activities": [
    {
      "name": "API activity for Sunny"
    }
  ]
}
```

## Teknologier

* Java 25
* Spring Boot 3
* Spring WebClient
* Maven
* JUnit 5

## Feltolerans

Applikationen använder fallback-strategier för att hantera fel i externa tjänster.

### Väder-API

Om väderanropet misslyckas returneras standardvädret:

```text
Sunny
```

### Aktivitets-API

Om aktivitetsanropet misslyckas returneras en reservlista:

```text
Visit a museum
Go to a cafe
```

## Tester

Projektet innehåller grundläggande tester för att verifiera att applikationen kan köras och att testmiljön fungerar korrekt.

## Starta projektet

Kör applikationen via:

```bash
mvn spring-boot:run
```

Servern startar på:

```text
http://localhost:8081
```
