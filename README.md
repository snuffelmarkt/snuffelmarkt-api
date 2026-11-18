# Snuffelmarkt

A Marktplaats-inspired online marketplace backend, built with Spring Boot.

The project follows **onion architecture** with **domain-driven design (DDD)**, and is developed **test-first (TDD)**. Listings can be fixed-price or auction-based; auction listings are not implemented yet — the current focus is fixed-price listings and their CRUD operations.

## Tech stack

- Java 25
- Spring Boot 4.1.1 (Spring MVC, Spring Data JPA)
- PostgreSQL 18 (Docker), Flyway for database migrations
- Gradle (wrapper included, no local Gradle install needed)
- JUnit 5, AssertJ, Mockito, H2 (in-memory database for tests) for testing

## Getting started

Requires a JDK compatible with Java 25 (Gradle's toolchain support will provision one if configured to) and Docker.

```bash
# start the database (PostgreSQL on localhost:5434)
docker compose up -d

# run the app (starts on http://localhost:8080)
./gradlew bootRun

# run the test suite
./gradlew test
```

```bash
# stop the database (data is kept in a Docker volume)
docker compose down

# stop it and delete all data
docker compose down -v
```

The tests don't need Docker: they run against an in-memory H2 database.

## Storage

Listings are stored in PostgreSQL. The schema is managed by Flyway (`src/main/resources/db/migration`); Hibernate only validates that the entities match it (`ddl-auto=validate`). To change the schema, add a new migration file (`V2__...sql`) instead of editing an existing one.

The domain stays free of JPA: `JpaFixedListingRepository` implements the domain's `FixedListingRepository` and maps between `FixedListing` and the `FixedListingEntity` database class.

Connection settings can be overridden with the `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` environment variables. On first start, `ListingSeeder` adds six example listings if the table is empty.

## API endpoints

| Method | Path | Description | Request body | Response |
|---|---|---|---|---|
| `POST` | `/api/listings` | Create a new fixed-price listing | `{ "title": string, "description": string, "price": number }` | `201 Created`, `Location` header, body: the created listing |
| `GET` | `/api/listings` | List all fixed-price listings | – | `200 OK`, body: array of listings |
| `GET` | `/api/listings/{id}` | Get one listing | – | `200 OK`, or `404 Not Found` (ProblemDetail) |
| `PUT` | `/api/listings/{id}` | Update a listing | same as `POST` | `200 OK`, body: the updated listing, or `400` / `404` |
| `DELETE` | `/api/listings/{id}` | Delete a listing | – | `204 No Content`, or `404 Not Found` |

Validation: `title` max 100 characters, `description` max 1000, `price` must be positive. Invalid requests return `400 Bad Request`.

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
