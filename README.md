# joblisting_ — job-board app (Spring Boot 3 + MongoDB + React)

Post and search job listings: `POST /post` creates a listing (validated), `GET /allPosts` lists all, `GET /posts/{text}` full-text-searches techs/description/profile (case-insensitive, experience-sorted, top 5), Swagger UI at `/swagger-ui.html`.

> ⚠️ **Security:** an Atlas MongoDB password was once committed in `application.properties`. It's now env-only (`MONGODB_URI`, see `.env.example`) — **rotate that password** (see [SECURITY.md](SECURITY.md)).

## Quick start
```bash
docker compose up --build        # mongo + backend :8080 + frontend :3000
# dev: cd backend && ./mvnw spring-boot:run   (needs Mongo at MONGODB_URI, default localhost:27017)
#      cd frontend && npm ci && npm start     (REACT_APP_API_URL=http://localhost:8080)
```

## Tests & benchmarks
```bash
cd backend && ./mvnw test        # 6 tests (MockMvc + query builder, no DB needed)
cd frontend && npm run build
```

## Benchmark results (measured — [BENCHMARKS.md](BENCHMARKS.md))
| Gate | Before | After |
|---|---|---|
| Backend tests | 1 context smoke (needed live Atlas) | **6 passing, DB-free** |
| Framework | Spring Boot 2.5.7 EOL + springfox | **Spring Boot 3.3.5 + springdoc** |
| Search portability | Atlas-only `$search`, hard-coded DB | portable regex query, configurable collection |

## What improved — X improved Y by doing Z
| X (before) | Improved Y (after) | By doing Z |
|---|---|---|
| Live Atlas credentials in git | Env-only config | `${MONGODB_URI:...}` placeholder + rotation notice (SECURITY.md) |
| EOL Boot 2.5 + unmaintained springfox; `sendRedirect` on HttpServletRequest (won't compile) | Supported stack that builds | Boot 3.3.5/jakarta, springdoc, HttpServletResponse fix |
| Atlas-only `$search` + hard-coded names | Search works on any Mongo | MongoTemplate regex query, extracted pure `buildQuery()` (tested) |
| No validation (blank/negative posts saved) | 400 on invalid input | Bean Validation (@NotBlank/@Min/@NotEmpty), MockMvc-tested |

## Architecture
```mermaid
flowchart LR
  FE["React frontend<br/>REACT_APP_API_URL"] --> BE["Spring Boot API<br/>PostController (validated)"]
  BE --> REPO["PostRepository / SearchRepositoryImpl<br/>MongoTemplate regex query"]
  REPO --> MONGO[(MongoDB<br/>JobPost collection)]
```

## Deployment
`docker compose up --build` (mongo + backend + frontend nginx) or split: backend jar on any Java host with `MONGODB_URI` set, frontend static build anywhere. Add Spring Security before exposing writes publicly (see SECURITY.md).

## Docs & license
[AUDIT.md](AUDIT.md) (incl. credential post-mortem) · [BENCHMARKS.md](BENCHMARKS.md) · [SECURITY.md](SECURITY.md) (OWASP + rotation) · [CONTRIBUTING.md](CONTRIBUTING.md) · [CHANGELOG.md](CHANGELOG.md)
License: **GPL-3.0-or-later** (see [LICENSE](LICENSE)).
