
# Volunteer Shift Hub

A REST API built using Java, Spring Boot, Spring Data JPA, and H2 Database.

## Technologies Used
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Jakarta Bean Validation

## Setup

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd volunteer-shift-hub
```

Prerequisites: Java 17 or later and Git.

Run the application:

```bash
./mvnw spring-boot:run
```

Application URL: http://localhost:8080

## Database

H2 file-based database:

`jdbc:h2:file:./data/volunteerdb`

## Organizer Profile Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/profiles | Create profile |
| GET | /api/profiles | Get all profiles |
| GET | /api/profiles/{id} | Get profile |
| PUT | /api/profiles/{id} | Replace profile |
| PATCH | /api/profiles/{id} | Update profile |
| GET | /api/profiles/search?tag={tag} | Search by cause |

## Volunteer Shift Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/listings | Create listing |
| GET | /api/listings | Get all listings |
| GET | /api/listings/{id} | Get listing |
| PUT | /api/listings/{id} | Replace listing |
| PATCH | /api/listings/{id} | Update listing |
| GET | /api/listings/search?tag={tag} | Search by tag |
| GET | /api/listings/by-owner/{ownerId} | Get listings by organizer |

## Implementation Details

- JPA entities and repositories.
- One-to-many relationship between organizer profiles and volunteer shifts.
- DTOs for requests and responses.
- Bean Validation.
- PUT for full replacement and PATCH for partial updates.
- Case-insensitive tag searching.
- Database-generated IDs.

## Testing

Verified using Postman:
- Creating and retrieving profiles and listings.
- Searching by tags.
- Retrieving listings by organizer.
- PUT updates.
- PATCH organizer profile.

Automated test results: 1 test passed, 0 failures.

Run tests:

```bash
./mvnw test
```

Build:

```bash
./mvnw clean package
```
