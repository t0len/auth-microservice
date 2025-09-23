# Auth Microservice

Minimal **authentication & authorization** service built with **Java / Spring Boot**.  
Supports **JWT** login and protecting downstream APIs.

---

### Local (JVM)

> Prereqs: Java 17+, Maven Wrapper (`./mvnw` / `mvnw.cmd`), a running DB (e.g., Postgres) or Testcontainers if your tests use it.

#### 0) Configure environment
Create `.env` (or export vars) so the app can start:

```env
SERVER_PORT=8080
SPRING_PROFILES_ACTIVE=dev

DB_HOST=localhost
DB_PORT=5432
DB_NAME=authdb
DB_USERNAME=postgres
DB_PASSWORD=postgres

JWT_SECRET=change-me
JWT_EXPIRATION=3600000

