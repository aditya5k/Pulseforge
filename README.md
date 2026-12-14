# PulseForge

An incident management backend built with **Java 17 and Spring Boot**. Teams register the services they run, report incidents against them, and get an automatic **AI analysis** of each new incident (probable root cause, first steps to check, and a severity sanity check).

Built as a learning and portfolio project to practise production-style backend patterns: layered architecture, JWT security with roles, caching, event-driven processing with Kafka, and a provider-agnostic AI integration.

## Architecture

```mermaid
flowchart LR
    C[Client / Postman] -->|JWT| API[Spring Boot REST API]
    API --> SEC[Spring Security<br/>JWT filter + RBAC]
    API --> SVC[Service layer]
    SVC --> DB[(MySQL)]
    SVC <--> R[(Redis cache)]
    SVC -->|after commit| K{{Kafka topic<br/>incident-events}}
    K --> N[notification-service<br/>consumer group]
    K --> A[ai-analysis-service<br/>consumer group]
    A --> AN[IncidentAnalyzer interface]
    AN --> F[FakeIncidentAnalyzer<br/>rule-based, free]
    AN --> SA[SpringAiIncidentAnalyzer<br/>Spring AI ChatClient]
    SA --> OL[Ollama<br/>local model, free]
    SA -.-> CL[Claude<br/>Anthropic API]
    A --> DB
    N -. failures .-> DLT{{incident-events-dlt}}
    A -. failures .-> DLT
```

**Flow of a new incident**

1. `POST /api/incidents` validates the request, checks the caller's role and saves the incident in MySQL.
2. After the database transaction **commits**, an `IncidentCreatedEvent` is published to Kafka (key = incident id, so events for one incident stay in order).
3. Two consumer groups each receive every event independently:
   - **notification-service** alerts the team about CRITICAL incidents.
   - **ai-analysis-service** asks the configured `IncidentAnalyzer` for an analysis and saves it.
4. `GET /api/incidents/{id}/analysis` returns the saved analysis.
5. Messages that keep failing are moved to the **dead-letter topic** instead of being lost or blocking the topic.

## Features

| Area | What it does |
|---|---|
| Incidents & services | CRUD APIs, Bean Validation, DTOs with hand-written mappers |
| Querying | Filtering with JPA Specifications, pagination and sorting, stable `PageResponse<T>` |
| Security | Register/login, BCrypt passwords, stateless JWT, roles `ADMIN` / `DEVELOPER` / `VIEWER` with `@PreAuthorize` |
| Errors | `@RestControllerAdvice` returning one consistent `ErrorResponse` |
| Caching | Redis cache for incident reads with TTL and eviction on update/delete |
| Async events | Kafka producer after commit, two consumer groups, retries + dead-letter topic |
| AI analysis | Structured analysis per incident, idempotent, failures recorded as `FAILED` |
| Testing | JUnit 5, Mockito, `@WebMvcTest`, `@DataJpaTest`, `@SpringBootTest` with H2 (53 tests) |

## AI analysis design

The AI sits behind an interface, so the rest of the app never depends on a vendor:

```java
public interface IncidentAnalyzer {
    AnalyzerResponse analyze(AnalysisInput input);
}
```

| Implementation | When | Notes |
|---|---|---|
| `FakeIncidentAnalyzer` | `AI_PROVIDER=fake` (default) | Keyword rules. Free, used in tests and local runs |
| `SpringAiIncidentAnalyzer` | `AI_PROVIDER=spring-ai` | Spring AI `ChatClient` with structured output (`responseEntity(AiAnalysisResult.class)`) |

`SpringAiIncidentAnalyzer` never names a vendor. The model behind it is picked by one property:

| `AI_CHAT_MODEL` | Model | Cost |
|---|---|---|
| `ollama` (default) | Local open-source model via [Ollama](https://ollama.com) (default `qwen2.5:7b`) | Free, runs on your machine |
| `anthropic` | Claude (`claude-opus-5-5`) | Paid API key |

Safety rules:

- **AI suggests, humans decide.** A disagreement on severity only sets `severityMismatch: true`. The incident itself is never changed.
- **Idempotent.** Kafka delivers at least once, so the consumer skips incidents that already have an analysis (plus a unique DB constraint).
- **No long transactions.** The slow AI call happens outside any DB transaction.
- **Prompt-injection aware.** User text is wrapped in `<incident>` tags and the system prompt treats it as data, never as instructions.
- **Graceful failure.** If the provider fails, the analysis is saved as `FAILED` with the reason; the rest of the app keeps working.

Example response from `GET /api/incidents/7/analysis` (fake provider, token and timestamp fields left out):

```json
{
  "incidentId": 7,
  "status": "COMPLETED",
  "summary": "[Rule-based] Payment service down for all users on payment-service (PRODUCTION)",
  "probableRootCause": "Not enough detail to guess a root cause; start with recent changes and error logs.",
  "suggestedSteps": [
    "Check error logs and dashboards for the affected service around the start time.",
    "Check deployments or config changes made shortly before the incident.",
    "Check the health of the service's dependencies (DB, cache, downstream APIs).",
    "Roll back the most recent change if it lines up with the start time."
  ],
  "suggestedSeverity": "CRITICAL",
  "severityMismatch": true,
  "provider": "fake",
  "model": "keyword-rules-v1"
}
```

## API

| Method | Endpoint | Who |
|---|---|---|
| POST | `/api/auth/register`, `/api/auth/login` | Public |
| GET | `/api/incidents` (filters: `severity`, `status`, `environment`, `serviceId`; paging: `page`, `size`, `sort`) | Any logged-in user |
| GET | `/api/incidents/{id}` | Any logged-in user |
| POST / PUT | `/api/incidents`, `/api/incidents/{id}` | ADMIN, DEVELOPER |
| DELETE | `/api/incidents/{id}` | ADMIN |
| GET | `/api/incidents/{id}/analysis` | Any logged-in user |
| GET | `/api/services`, `/api/services/{id}` | Any logged-in user |
| POST / PUT / DELETE | `/api/services`, `/api/services/{id}` | ADMIN |

Send the token from login as `Authorization: Bearer <token>`.

## Running locally

Requirements: JDK 17+, MySQL 8, Docker.

```bash
docker run -d --name pulseforge-redis -p 6379:6379 redis:7
docker run -d --name pulseforge-kafka -p 9092:9092 apache/kafka:4.1.0
```

Create a MySQL database named `pulseforge_db`, then set these environment variables:

| Variable | Purpose |
|---|---|
| `DB_PASSWORD` | MySQL password |
| `JWT_SECRET` | Base64 key, at least 256 bits |
| `ADMIN_EMAIL`, `ADMIN_PASSWORD` | Optional first admin user |
| `AI_PROVIDER` | `fake` (default) or `spring-ai` |
| `AI_CHAT_MODEL` | With `spring-ai`: `ollama` (default) or `anthropic` |
| `OLLAMA_MODEL` | Ollama model name, default `qwen2.5:7b` |
| `ANTHROPIC_API_KEY` | Only for `AI_CHAT_MODEL=anthropic` |

To use a real model for free: install Ollama, run `ollama pull qwen2.5:7b`, then start the app with `AI_PROVIDER=spring-ai`.

```bash
./mvnw spring-boot:run
```

Tests use H2 and the fake analyzer, so they need no MySQL, Redis, Kafka or API key:

```bash
./mvnw test
```

## Tech stack

Java 17 · Spring Boot 4 · Spring Web MVC · Spring Data JPA / Hibernate · MySQL · Spring Security · JWT (jjwt) · BCrypt · Redis · Apache Kafka · Spring AI (Ollama, Anthropic) · JUnit 5 · Mockito · H2 · Maven · Docker
