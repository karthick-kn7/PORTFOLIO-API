# AI_LOG.md

## Tools used
- ChatGPT (primary tool for debugging, code generation, and design guidance)
- VS Code (development environment)
- Docker Desktop (for PostgreSQL setup)

---

## Significant prompts

### 1. Prompt
"How to implement buy and sell logic with BigDecimal in Spring Boot?"

- What AI produced:
  Provided logic for weighted average calculation and quantity updates.

- What I kept:
  Used BigDecimal operations and weighted average logic.

- What I rejected:
  Some unnecessary complexity in calculations; simplified for clarity.

---

### 2. Prompt
"How to handle insufficient quantity in sell operation?"

- What AI produced:
  Suggested custom exception handling.

- What I kept:
  Implemented `InsufficientQuantityException` and global exception handler.

- What I rejected:
  Generic RuntimeException usage.

---

### 3. Prompt
"How to implement SIP scheduler in Spring Boot?"

- What AI produced:
  @Scheduled-based solution with periodic execution.

- What I kept:
  Scheduler logic with fixed rate execution and auto-buy.

- What I rejected:
  Overcomplicated pricing logic (used fixed price instead).

---

### 4. Prompt
"How to fix Docker + PostgreSQL connection issues?"

- What AI produced:
  Multiple debugging steps.

- What I kept:
  Verified container status and DB connection.

- What I rejected:
  Some incorrect assumptions about config; manually verified environment instead.

---

### 5. Prompt
"How to persist SIP data in database instead of memory?"

- What AI produced:
  JPA entity + repository + Flyway migration.

- What I kept:
  Full DB-based SIP implementation.

- What I rejected:
  Initial in-memory HashMap approach.

---

### 6. Prompt
"How to structure Spring Boot project with controller, service, repository?"

- What AI produced:
  Layered architecture.

- What I kept:
  Controller → Service → Repository pattern.

- What I rejected:
  None (this matched standard practice).

---

### 7. Prompt
"How to test APIs using Postman?"

- What AI produced:
  API endpoints and request formats.

- What I kept:
  Used POST/GET endpoints for testing.

- What I rejected:
  None.

---

## A bug your AI introduced

AI suggested using:

```java
BigDecimal.ROUND_HALF_UP