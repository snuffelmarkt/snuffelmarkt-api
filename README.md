# Snuffelmarkt

A Marktplaats-inspired online marketplace backend, built with Spring Boot.

The project follows **onion architecture** with **domain-driven design (DDD)**, and is developed **test-first (TDD)**. Listings can be fixed-price or auction-based; auction listings are not implemented yet — the current focus is fixed-price listings and their CRUD operations.

## Tech stack

- Java 25
- Spring Boot 4.1.1 (Spring MVC)
- Gradle (wrapper included, no local Gradle install needed)
- JUnit 5, AssertJ, Mockito for testing

## Getting started

Requires a JDK compatible with Java 25 (Gradle's toolchain support will provision one if configured to).

```bash
# run the app (starts on http://localhost:8080)
./gradlew bootRun

# run the test suite
./gradlew test
```

## Storage

Persistence is currently **in-memory** (`InMemoryFixedListingRepository`) — data is not saved to a database and resets every time the application restarts. PostgreSQL integration is planned for a future iteration.

## API endpoints

| Method | Path | Description | Request body | Response |
|---|---|---|---|---|
| `POST` | `/listings` | Create a new fixed-price listing | `{ "title": string, "description": string, "price": number }` | `201 Created`, `Location` header, body: the created listing |
| `GET` | `/listings` | List all fixed-price listings | – | `200 OK`, body: array of listings |

A listing in the response body looks like:

```json
{
  "id": "uuid",
  "title": "string",
  "description": "string",
  "price": 0.00,
  "status": "ACTIVE",
  "createdAt": "instant"
}
```
