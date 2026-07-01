# restassured-jsonplaceholder-api

A BDD API test suite (**Java + REST Assured + Cucumber-JVM**, built with **Gradle**)
targeting the live public fake API at `https://jsonplaceholder.typicode.com`.

Scenarios are plain Gherkin (`Feature` / user story / `Scenario`); step definitions
drive the HTTP calls through REST Assured. The step vocabulary is resource-agnostic,
so posts, users and todos all compose the same sentences.

## Requirements

- **JDK 21** (`JAVA_HOME` set). No local Gradle needed — the committed wrapper
  downloads Gradle 8.10.2 on first run.

## Run

macOS / Linux / Git Bash:

```bash
./gradlew test
```

Windows PowerShell:

```powershell
.\gradlew.bat test
```

Point the suite at a different host (e.g. a local mock) — **quote the `-D` in PowerShell**:

```powershell
.\gradlew.bat test "-DbaseUri=http://localhost:3000"
```

Reports:

- Cucumber: `build/reports/cucumber/cucumber-report.html` (+ `cucumber.json`)
- JUnit: `build/reports/tests/test/index.html`

## Layout

```
src/test/resources/features/*.feature          Gherkin specs (the readable contract)
src/test/resources/schemas/*.json              JSON Schemas for contract assertions
src/test/resources/junit-platform.properties   cucumber.glue + reporters
src/test/java/com/jsonplaceholder/
  runner/RunCucumberTest    @Suite + Cucumber engine (runs every feature)
  support/ApiConfig         base URI + REST Assured request spec
  context/TestContext       per-scenario state (request + last response), PicoContainer DI
  steps/RequestSteps        Given/When: build and send the request
  steps/AssertionSteps      Then: assert status, shape, fields and schema
```

## Conventions

- **Live fake API**: writes (`POST`/`PUT`/`PATCH`/`DELETE`) are echoed back with a
  synthetic id but never persisted. Scenarios assert the request/response **contract**,
  not persistence.
- Keep assertions on shape/behaviour. Field-value checks target stable seed data
  (e.g. user 1 is `Bret`).
- Reuse steps; a new scenario should mostly compose existing sentences.

## Coverage

| Feature            | Resource        | Verbs exercised            |
|--------------------|-----------------|----------------------------|
| `posts_read`       | /posts          | GET (collection, item, 404, filter, nested) |
| `posts_write`      | /posts          | POST, PUT, PATCH, DELETE   |
| `users`            | /users          | GET (collection, item, filter) + schema |
| `todos`            | /todos          | GET (collection, item, filters) |
