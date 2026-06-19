# Returning Video Tapes

A microservices-based video rental system built as part of the COMP30220 Distributed Systems module at University College Dublin. The project migrates a monolithic application to a distributed microservices architecture using Docker and Maven.

## Architecture

The system is composed of the following services:

| Service | Description |
|---------|-------------|
| `monolith/` | Original monolithic implementation |
| `api/` | Shared API definitions and interfaces |
| `authentication_service/` | Handles user authentication |
| `inventory_service/` | Manages video inventory |
| `payment_service/` | Processes rental payments |

## Running with Docker

```bash
docker-compose up
```

## Running Locally

```bash
mvn clean compile exec:java
```

## Requirements

- Java 8+
- Maven
- Docker & Docker Compose

## Module

**COMP30220 — Distributed Systems**, University College Dublin
