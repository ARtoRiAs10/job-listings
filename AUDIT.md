# AUDIT — joblisting_ (SKILL.md Phase 0; Modules A+B)

Detected: **Spring Boot + React job-board app** (MongoDB-backed posts, text search, CRA frontend with json-server-era pages).

## 🚨 P0 — committed MongoDB credentials (rotation required)
`application.properties` contained a live Atlas URI `mongodb+srv://<user>:<redacted>@cluster0...` in git. This pass replaced it with `${MONGODB_URI:mongodb://localhost:27017/joblisting}` + `.env.example`, but **the password in git history must be rotated** (Atlas → Database → edit user password) — untracking alone doesn't un-leak it.

## Findings closed
- **Spring Boot 2.5.7 (EOL) → 3.3.5**: jakarta namespaces, Java 17. Springfox (unmaintained) replaced with springdoc-openapi 2.6 (Swagger UI still at /swagger-ui.html); `@EnableSwagger2`/Docket beans removed.
- **Original redirect bug**: `redirect(HttpServletRequest response)` called `sendRedirect` on the *request* type — wouldn't compile under Boot 3 (would have failed at runtime class-verification even before). Fixed to HttpServletResponse.
- **Atlas-only search**: `$search` aggregation against hard-coded DB/collection names broke everywhere except Atlas and ignored configuration. Replaced with a portable MongoTemplate regex query (techs/desc/profile, case-insensitive, exp ASC, limit 5) with the query builder extracted for DB-free unit tests (mocking MongoTemplate itself breaks on Java 25/Mockito inline — documented in test design).
- **No validation**: blank profiles/negative experience saved silently. Added Bean Validation (@NotBlank/@Min/@NotEmpty) → 400s, tested.
- **Hard-coded API origin** in frontend (`localhost:8080` ×3): now `REACT_APP_API_URL` env.
- Field-based injection → constructor injection; CORS origin env-configurable.
- Flattened `joblisting_backend/joblisting` + `joblisting_frontend1` → `backend/` + `frontend/`; docker-compose (mongo+backend+frontend) added.

Gates: mvn test 6 ✓ | frontend build ✓ | no credential strings in tracked files (grep) — verify in CI review
