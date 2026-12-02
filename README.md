# Livestock Records API

A REST API for livestock identity and health records, built with **Java 17, Spring Boot 3, Spring Data JPA, Bean Validation and H2**. Each animal has a unique digital tag (for example a QR or biometric id) and a list of health records such as vaccinations and checkups.

## Endpoints
| Method | Path | What it does |
|---|---|---|
| POST | `/api/animals` | Register an animal (409 if the tag already exists, 400 if fields are missing) |
| GET | `/api/animals` | List animals, optional `?owner=Ravi` filter |
| GET | `/api/animals/{id}` | Get one animal |
| GET | `/api/animals/tag/{tagId}` | Look up an animal by its scanned tag |
| PUT | `/api/animals/{id}` | Update an animal |
| DELETE | `/api/animals/{id}` | Delete an animal and its records |
| POST | `/api/animals/{id}/health-records` | Add a health record |
| GET | `/api/animals/{id}/health-records` | List an animal's health records |

## Design
- **Layers:** controller (HTTP) -> service (business rules) -> repository (database)
- **Validation:** `@Valid` on request bodies; errors return clean JSON
- **Error handling:** `@RestControllerAdvice` maps exceptions to 404, 409 and 400
- **Tests:** end-to-end tests with `MockMvc` covering create, lookup, duplicate tag, validation and health records

## Run
```bash
mvn spring-boot:run
```
API at http://localhost:8080. The in-memory H2 database resets on restart.

## Try it
```bash
curl -X POST localhost:8080/api/animals -H "Content-Type: application/json" \
  -d '{"tagId":"T-100","species":"cow","breed":"Gir","ownerName":"Ravi"}'

curl localhost:8080/api/animals/tag/T-100

curl -X POST localhost:8080/api/animals/1/health-records -H "Content-Type: application/json" \
  -d '{"type":"vaccination","notes":"FMD booster"}'
```

## Test
```bash
mvn test
```
