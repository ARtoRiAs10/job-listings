# Security & OWASP checklist

Report via GitHub Security Advisories.

## 🚨 Rotate the MongoDB Atlas password committed in git history
`application.properties` previously contained `mongodb+srv://<user>:<redacted>@cluster0...`. It is removed from HEAD (env var now, see `.env.example`) but **remains in history — rotate the Atlas DB user password** and consider history cleanup after rotation.

| OWASP 2021 | Control |
|---|---|
| A02 Secrets | Mongo URI only via `MONGODB_URI` env; placeholder example committed. No credentials in tracked files (verify with grep in CI review). |
| A03 Injection | Search text is `Pattern.quote`d before regex use (tested with `C++`); MongoTemplate criteria are parameterised — no string-built queries from user input. |
| A05 Misconfiguration | CORS origin env-configurable (default localhost:3000); validation on writes (400 for blank profile/negative exp/empty techs — tested). |
| A06 Components | Spring Boot 3.3.5 (supported line) + springdoc 2.6; Dependabot maven weekly. Springfox (unmaintained) removed. |
| A01 Access control | No auth in this practice app (documented) — add Spring Security before any real deployment; posts are world-writable by design here. |
