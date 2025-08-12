# 🏆 Sports API

REST API για διαχείριση αγώνων (**Match**) και αποδόσεων (**MatchOdds**) με χρήση **Spring Boot 3**, **PostgreSQL**, *
*Spring Data JPA**, **MapStruct** και **Swagger UI**.

---

## 📌 Τεχνολογίες

- **Java 21**
- **Spring Boot 3**
- **Spring Data JPA** (Hibernate)
- **PostgreSQL** (Docker Compose)
- **MapStruct** (Entity ↔ DTO mapping)
- **springdoc-openapi** (Swagger UI)
- **Maven**

---

## 📂 Δομή Project

```
project-root/
├── src/main/java/com/example/demo
│   ├── model/           # Entities
│   ├── dto/             # Data Transfer Objects
│   ├── mapper/          # MapStruct Mappers
│   ├── repository/      # Spring Data Repositories
│   ├── service/         # Interfaces
│   ├── service/impl/    # Implementations
│   ├── web/             # REST Controllers
│   ├── exception/       # Custom Exceptions
│   └── SportsApplication.java
├── docker/
│   ├── Dockerfile.sports-app
│   └── docker-compose.yml
├── pom.xml
└── README.md
```

---

## ⚙️ Περιβάλλον Ανάπτυξης

### 1️⃣ Προαπαιτούμενα

- Java 21
- Maven 3.9+
- Docker & Docker Compose

---

### 2️⃣ Ρύθμιση PostgreSQL & Εφαρμογής

Το αρχείο `docker/docker-compose.yml` σηκώνει:

- PostgreSQL database (`sports`)
- Spring Boot εφαρμογή

Για build & run:

```bash
cd docker
docker compose up --build
```

Η εφαρμογή θα τρέξει στο:  
👉 `http://localhost:8080/api`

---

### 3️⃣ Swagger UI

Με το springdoc-openapi, η τεκμηρίωση είναι διαθέσιμη:

- Swagger UI: [http://localhost:8080/api/swagger-ui.html](http://localhost:8080/api/swagger-ui.html)
- OpenAPI JSON: [http://localhost:8080/api/v3/api-docs](http://localhost:8080/api/v3/api-docs)

---

## 📜 Entities

### Match

| Πεδίο       | Τύπος                       |
|-------------|-----------------------------|
| id          | Long                        |
| description | String                      |
| matchDate   | LocalDate                   |
| matchTime   | LocalTime                   |
| teamA       | String                      |
| teamB       | String                      |
| sport       | Enum (FOOTBALL, BASKETBALL) |

### MatchOdds

| Πεδίο     | Τύπος  |
|-----------|--------|
| id        | Long   |
| match     | Match  |
| specifier | String |
| odd       | Double |

---

## 🔄 Mapping με MapStruct

- **DTOs** για αποφυγή έκθεσης των JPA entities.
- **Mapper interfaces** με `@Mapper(componentModel = "spring")` για αυτόματη υλοποίηση.

---

## 🗄️ Database Schema

Δημιουργείται αυτόματα στην εκκίνηση (λόγω `spring.jpa.hibernate.ddl-auto=create` στις μεταβλητές περιβάλλοντος του
container).

---

## 📌 Περιβάλλοντα

- **DEV**: Docker Compose με PostgreSQL και τοπικό build

---

## 📜 License

MIT
