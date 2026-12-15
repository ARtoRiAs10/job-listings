# Contributing

```bash
# backend (tests need no Mongo server: MockMvc + pure query tests)
cd backend && ./mvnw test
# frontend
cd frontend && npm ci && npm run build
# full stack
docker compose up --build   # mongo + backend :8080 + frontend :3000
```

Rules: credentials only via env (`MONGODB_URI`); search logic stays in `buildQuery()` (pure, tested). GPL-3.0-or-later.
