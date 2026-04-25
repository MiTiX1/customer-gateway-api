# customer-gateway-api

The main API gateway for the Astramoneta banking platform. Built with Spring Boot 4, following hexagonal architecture.
 
---

## Tech Stack

- **Java 23** + **Spring Boot 4**
- **PostgreSQL** — persistent storage
- **Redis** — refresh token storage
- **Flyway** — database migrations
- **JWT (jjwt)** — authentication
- **Docker Compose** — local infrastructure
---

## Architecture

The project follows hexagonal architecture split across four Maven modules:

```
customer-gateway-api-core           # Domain models, ports, use cases, services (no framework dependencies)
customer-gateway-api-adapters       # Inbound REST adapters (controllers, DTOs, mappers, filters)
customer-gateway-api-infrastructure # Outbound adapters (JPA persistence, Redis, JWT)
customer-gateway-api-bootstrap      # Spring Boot entry point, config, Flyway migrations
```
 
---

## Prerequisites

- Java 23
- Maven
- Docker
---

## Running locally

Start the infrastructure:

```bash
docker-compose up -d
```

Build and run:

```bash
mvn clean install -DskipTests
```

Then run `GatewayApiApplication` from IntelliJ using the Spring Boot run configuration, or:

```bash
cd customer-gateway-api-bootstrap
mvn spring-boot:run
```

The API is available at `http://localhost:8080/api/v1`