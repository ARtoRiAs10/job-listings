# Changelog

## 1.1.0 — security & framework upgrade
- **Secret removed from git**: Atlas Mongo URI with credentials replaced by `${MONGODB_URI}` env (rotation still required — SECURITY.md). Flattened backend/frontend to root dirs.
- Spring Boot 2.5.7 → 3.3.5; springfox → springdoc-openapi; jakarta servlet namespace; fixed `sendRedirect` on the wrong request type (would not compile).
- Portable search: MongoTemplate regex (was Atlas-only `$search` + hard-coded DB names), configurable collection, pure `buildQuery()` unit-tested.
- Bean Validation on Post (@NotBlank/@Min/@NotEmpty); constructor injection; CORS via env; frontend API URL via `REACT_APP_API_URL`.
- Tests: 6 backend (MockMvc controller 4 + query builder 2). Frontend CRA build verified. Docker compose (mongo+backend+frontend).

## 1.0.0
- Original Spring Boot 2.5 + MongoDB job listing app with React frontend.
