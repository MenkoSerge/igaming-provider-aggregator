# iGaming Provider Aggregator

A Game Provider Aggregator that routes requests between multiple iGaming game providers (Pragmatic Play, Evolution) using the Strategy design pattern.

## Architecture

```
Operator (Casino)
      ↓
AggregatorController  ← accepts HTTP requests
      ↓
AggregatorService     ← business logic
      ↓
ProviderRouter        ← selects provider by name (Strategy Pattern)
      ↓
GameProvider (interface)
      ↓
PragmaticProvider     ← implementation 1
EvolutionProvider     ← implementation 2
      ↓
PostgreSQL            ← all requests logged
```

## Tech Stack

- Java 17 + Spring Boot 3
- PostgreSQL 16
- Spring Data JPA / Hibernate
- Docker Compose
- Swagger / OpenAPI
- JUnit 5 + Mockito

## Design Pattern

**Strategy Pattern** — each provider implements the `GameProvider` interface. The `ProviderRouter` selects the correct implementation at runtime based on the provider name. Adding a new provider requires only creating a new class — no existing code changes needed.

## Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /aggregator/launch | Get game launch URL |
| POST | /aggregator/debit | Debit player balance |
| POST | /aggregator/credit | Credit player balance |
| GET | /aggregator/logs/provider/{name} | Get logs by provider |
| GET | /aggregator/logs/user/{userId} | Get logs by user |

## Example Requests

Get launch URL from Pragmatic Play:
```
GET http://localhost:8081/aggregator/launch?provider=pragmatic&gameId=sweet-bonanza&userId=user-1&token=abc123
```

Debit via Evolution:
```
POST http://localhost:8081/aggregator/debit?provider=evolution&userId=user-1&txId=tx-001&amount=500
```

## API Documentation

Swagger UI: `http://localhost:8081/swagger-ui/index.html`

## Run locally

```bash
docker-compose up --build
```

## Supported Providers

| Provider | Name | Status |
|----------|------|--------|
| Pragmatic Play | pragmatic | ✅ Mock |
| Evolution | evolution | ✅ Mock |

## Status

✅ Provider routing — done  
✅ Request logging — done  
✅ Strategy Pattern — done  
✅ JUnit tests — done  
✅ Docker Compose — done  
✅ Swagger UI — done  
```
