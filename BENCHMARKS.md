# Benchmarks — joblisting_

Reproduce: `cd backend && ./mvnw test`

| Gate | Result |
|---|---|
| Backend tests (MockMvc controller + search query builder) | **6 passing** — controller 4/4 (list, valid create, invalid→400 validation, search delegation), repository query 2/2 (regex fields, sort exp ASC, limit 5, metachar quoting) |
| Frontend production build (CRA) | passes |
| Spring Boot | 2.5.7 (EOL) → **3.3.5** (jakarta, Java 17) |

Before: no tests beyond a context-load smoke test that needed the live Atlas DB, springfox (unmaintained), and hard-coded Atlas credentials in git. Search used Atlas-only `$search` against a hard-coded database name, so it couldn't run on local Mongo at all.
