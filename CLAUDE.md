# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

Spring Boot 4.1.3 starter for REST APIs on **Java 25**, built with Maven (wrapper included, no global Maven install). Generated from start.spring.io. Dependencies: Web MVC (`spring-boot-starter-webmvc`), DevTools, Actuator, SpringDoc OpenAPI 3.2.1 (`springdoc-openapi-starter-webmvc-ui`). No persistence dependency yet (no JPA/driver). The user writes in Spanish; README, code comments and API texts are in Spanish.

## Commands

```bash
./mvnw spring-boot:run                                   # run on http://localhost:8080
./mvnw test                                              # all tests
./mvnw test -Dtest=ApplicationTests                      # one test class
./mvnw test -Dtest=ApplicationTests#contextLoads         # one test method
./mvnw compile                                           # recompile -> DevTools restarts a running app
./mvnw package                                           # JAR in target/
```

No linter or formatter is configured.

## JDK gotcha (Windows)

The machine has both Oracle JDK 21 (`C:\Program Files\Common Files\Oracle\Java\javapath`) and Amazon Corretto 25 (`C:\Program Files\Amazon Corretto\jdk25.0.5_1`, the system `JAVA_HOME`). Shells/IDEs started before JDK 25 was installed may still resolve Java 21, which causes `release version 25 not supported` or `UnsupportedClassVersionError ... class file version 69.0`. Check with `./mvnw -v`; if it shows 21, set `JAVA_HOME` to the Corretto 25 path for that shell (or restart the app/IDE). Do not lower `java.version` in `pom.xml`.

## Architecture

Base package `com.alexis.course.claude.springboot`, layered by package: `controller` (REST), `services`, `repositories`, `entities`, `models` (DTOs), `config`. `services`, `repositories` and `entities` currently hold only `package-info.java` placeholders; `models` has `UserDTO` and `MessageDTO`, immutable `record`s (JSON field order follows the record components). Both override `toString()` to return their JSON via a static Jackson 3 `JsonMapper` (`tools.jackson.databind`, not `com.fasterxml.jackson.databind`).

Configuration is properties-only (`src/main/resources/application.properties`) and drives code across files:

- **SpringDoc only documents `/api/**`** (`springdoc.paths-to-match`) within the base package — new REST controllers must be mapped under `/api/...` to appear in Swagger UI (`/swagger-ui.html` → `/swagger-ui/index.html`, spec at `/v3/api-docs`).
- `config/OpenApiConfig` builds the `OpenAPI` bean from `app.openapi.title|description|version` properties; change API metadata there, not in code.
- Controllers use `io.swagger.v3.oas.annotations` (`@Tag`, `@Operation`, `@Parameter`) for docs; `IndexController` is the reference example (`GET /api/v1/hello`, `GET /api/v1/user`, `GET /api/v1/user-dto`, `GET /api/v1/user-response`).
- Response bodies keep a fixed JSON field order: build them with `LinkedHashMap` (not `Map.of`, which has no order). `/user`, `/user-dto` and `/user-response` all return `message`, `timestamp`, `user{nombre, apellido, email}`: `/user` builds it with a `LinkedHashMap` whose `user` is an immutable ordered map (`Collections.unmodifiableSequencedMap`), `/user-dto` returns a `MessageDTO` record with a nested `UserDTO`; `/user-response` returns the same `MessageDTO` wrapped in `ResponseEntity` (status and content type set in code, whereas `/user` and `/user-dto` declare them with `produces` + `@ResponseStatus`). `IndexControllerTest` asserts this order with regexes, so update it when a response shape changes.
- Actuator exposes `health, info, env, beans, mappings` under `/actuator`.
- DevTools restart + LiveReload (port 35729) are enabled; static/templates changes don't trigger a restart.

## Skills

Project skills live in `.claude/skills/`:

- **calculadora** (`.claude/skills/calculadora/SKILL.md`): whenever the user sends numbers separated by commas (e.g. `10, 5, 2`), use this skill — offer to add, subtract, multiply, divide or average them (left to right, in the given order) and show the full calculation with the result.

## Git

Branch `main`, remote `origin` = `https://github.com/ajaureg417/spring-boot-con-claude-app.git`.
