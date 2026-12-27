<h1 align="center">Restaurantto API</h1>
<h3 align="center">Point-of-sale back end for restaurants, in Kotlin and Spring Boot with Clean Architecture</h3>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
</p>

Kotlin + Spring Boot backend for [Restaurantto-Web](https://github.com/HenriqueCosta05/Restaurantto-Web), a PDV
(point-of-sale) system for restaurants. Built following Robert C. Martin's Clean Architecture: business rules are
framework-, database-, and delivery-mechanism-independent, and every dependency points inward.

**Status:** in development. There are no automated tests yet, and role-based authorization is not wired (see Known follow-ups).

## Architecture

![Layers: web adapter, application use cases, domain, and infrastructure implementing the ports against the database](.github/assets/layers.svg)

Each business capability is its own top-level package (screaming architecture), each split into four layers:

```
com.restaurantto.api.<feature>/
  domain/          plain Kotlin, zero framework imports — entities and invariants
  application/     use cases (one class per action) + ports (repository interfaces) + input/output models
  adapters/web/    REST controllers + request/response DTOs + mappers (translation only, no business rules)
  infrastructure/  JPA entities, Spring Data repositories, repository adapters implementing the application ports
```

`shared/` holds the kernel every feature depends on (`EntityId`, `Role`, domain exceptions, `Clock`/`IdGenerator`/
`PasswordHasher`/`TokenProvider` ports, paging types) plus infrastructure details owned by no single feature
(JWT, Spring Security config, CORS, global exception handling).

Dependency direction: `adapters` and `infrastructure` depend on `application`, `application` depends on `domain`.
Nothing in `domain` or `application` imports `jakarta.persistence`, `org.springframework.web`, or
`jakarta.validation` — those only appear in `adapters`/`infrastructure`.

### Features

| Feature | Package | Notes |
|---|---|---|
| Auth | `auth` | Stateless JWT login against the Collaborator repository |
| Collaborators (users) | `collaborator` | Admins, chefs, employees, and prospecting leads that become users |
| Suppliers | `supplier` | |
| Ingredients | `ingredient` | References suppliers by id (`supplierIds`) |
| Data sheets (fichas técnicas) | `datasheet` | References ingredients by id |
| Data sheet groups | `datasheetgroup` | References data sheets by id |
| Revenues | `revenue` | |
| Expenses | `expense` | |
| Finance groups | `financegroup` | References revenues/expenses by id |
| Cash flow report | `financereport` | Pure computation use case, no persistence of its own |
| Prospection (lead capture) | `prospection` | Public create endpoint, no auth required |

**Deliberate normalization decision:** the Angular frontend's DTOs nest full child objects (e.g.
`IngredientDto.supplier: SupplierDto[]`, `DataSheetDto.ingredients: IngredientDto[]`). This API instead stores and
returns id references (`supplierIds: string[]`, `ingredientIds: string[]`, ...) to avoid duplicated, potentially
stale data owned by two entities at once. The frontend will need a light adjustment to resolve ids against the
relevant list endpoint (or a future aggregation/BFF endpoint can be added without touching any use case).

## Running locally

Requires JDK 21. The Gradle wrapper is included.

```bash
./gradlew bootRun
```

The `dev` profile (active by default) uses an in-memory H2 database — nothing to configure. The H2 console is at
`/h2-console` (JDBC URL `jdbc:h2:mem:restaurantto`, user `sa`, empty password).

For `prod`, set `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD` (PostgreSQL), plus `JWT_SECRET` and
`CORS_ALLOWED_ORIGINS`, and run with `SPRING_PROFILES_ACTIVE=prod`.

## Auth

`POST /api/auth/login` with `{ "email": "...", "password": "..." }` returns `{ "token": "...", "id": "..." }`.
Send `Authorization: Bearer <token>` on every other request except `/api/auth/**` and `/api/prospections/**`,
which are public.

## Endpoints

Every CRUD feature follows the same shape: `POST /api/<resource>`, `GET /api/<resource>/{id}`,
`GET /api/<resource>?page=0&size=20`, `PUT /api/<resource>/{id}`, `DELETE /api/<resource>/{id}`.

- `/api/collaborators`
- `/api/suppliers`
- `/api/ingredients`
- `/api/datasheets`
- `/api/datasheet-groups`
- `/api/revenues`
- `/api/expenses`
- `/api/finance-groups`
- `/api/finance/cash-flow?startDate=YYYY-MM-DD&endDate=YYYY-MM-DD` (GET only, computed)
- `/api/prospections` (POST + GET only, no auth)

## Known follow-ups

- Role-based authorization (`@PreAuthorize`) is not yet wired per-endpoint; every non-public route currently only
  requires *some* valid JWT, regardless of role. `GET /api/prospections` in particular should be restricted to
  `ADMIN` once that's in place.
