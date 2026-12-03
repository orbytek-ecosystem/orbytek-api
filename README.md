# Orbytek API

**The backend for the Orbytek platform. A open-source and personal project**

![Status](https://img.shields.io/badge/status-in%20development-blue)
![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Postgres](https://img.shields.io/badge/postgres-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)
![Redis](https://img.shields.io/badge/redis-%23DD0031.svg?style=for-the-badge&logo=redis&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/Rabbitmq-%23FF6600.svg?style=for-the-badge&logo=rabbitmq&logoColor=white)

---

## What is Orbytek API?

`orbytek-api` is the backend for [Orbytek](https://github.com/Orbytek-Ecosystem), a personal and open-source platform bringing finance, fitness and daily planning together across web and mobile.

The API will provide the platform's backend capabilities and serve as the source of truth for its OpenAPI contract. The project is in its foundation stage; business modules and API endpoints are in development phase.

## Architecture

The API is planned as a **modular monolith**, with clear boundaries between Orbytek's business modules. This keeps the initial system cohesive while leaving room to evolve individual components independently.

The broader platform direction includes:

- **Modular design** for Finance, Gym and Daily bounded contexts.
- **Event-driven communication** using RabbitMQ.
- **PostgreSQL** for persistent data, with Flyway for schema migrations.
- **Redis** for data access and Spring Session storage.
- **Security by design**, with authentication flows tailored to web and mobile clients.

These are architectural goals and dependencies; the corresponding application features and configuration are still in development.

## Tech stack

| Area | Technologies |
|---|---|
| **Language / Framework** | Java 25, Spring Boot 4.2 |
| **Application structure** | Spring Modulith |
| **Data** | Spring Data JPA, PostgreSQL, Flyway |
| **Cache / Session** | Redis, Spring Session |
| **Messaging** | RabbitMQ |
| **Web / Security** | Spring MVC, Spring Security, Bean Validation |
| **Operations** | Spring Boot Actuator |
| **Build / Tests** | Maven Wrapper, JUnit, Mockito, Spring Boot Test |

## Getting started

### Requirements

- Docker Engine
- Docker Compose v2 (included with Docker Desktop)
- JDK 25 only if building or testing outside Docker

Docker and Docker Compose are the intended way to run the API and its supporting services locally. The Compose configuration has not been added to this repository yet.

### Build and test

On Windows:

```powershell
.\mvnw.cmd test
```

On macOS or Linux:

```shell
./mvnw test
```

### Run the application

When the Compose configuration is available, start the application and its dependencies with:

```shell
docker compose up --build
```

Stop the services with:

```shell
docker compose down
```

Until that configuration is added, the application cannot yet be started through Docker Compose from this repository.

## Project status

| Item | State |
|---|---|
| Application foundation | 🚧 In progress |
| Business modules and API endpoints | ⏳ Planned |
| Local development environment | ⏳ Planned |
| OpenAPI contract | ⏳ Planned |

## Orbytek ecosystem

| Repository | Purpose |
|---|---|
| [`orbytek-api`](https://github.com/Orbytek-Ecosystem/orbytek-api) | Backend and source of truth for the OpenAPI contract |
| [`orbytek-web`](https://github.com/Orbytek-Ecosystem/orbytek-web) | Web client |
| [`orbytek-app`](https://github.com/Orbytek-Ecosystem/orbytek-app) | Mobile app (Flutter) |
| [`orbytek-infra`](https://github.com/Orbytek-Ecosystem/orbytek-infra) | Infrastructure components and dependencies |
| [`orbytek-docs`](https://github.com/Orbytek-Ecosystem/orbytek-docs) | Architecture, roadmap and engineering guides |

See the [Orbytek organization profile](https://github.com/Orbytek-Ecosystem) for the full product overview and roadmap.
