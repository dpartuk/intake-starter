# Contributing

## Code style

- Java 17. Follow the Google Java Style Guide; `.editorconfig` holds the formatting settings.
- Package by feature (`accounts`, `imports`, ...), not by layer.

## Time

- Always get the current time from the injected `common.time.Clock`.
- Never call `Instant.now()`, `LocalDate.now()`, `LocalDateTime.now()` or
  `System.currentTimeMillis()` in production code. `SystemClock` is the only exception.
- In tests, use `FakeClock`.

## Database

- All schema changes are Flyway migrations in `src/main/resources/db/migration`.
- Never edit a migration that has already been applied; add a new one.
- Every query on tenant data filters by tenant.

## Logging

- Use SLF4J.
- `DEBUG`: routine, per-item logging (per row, per batch, per request).
- `INFO`: rare lifecycle events only, such as startup or configuration loaded.
- `WARN`: something went wrong but the system recovers by itself.
- `ERROR`: failures that need someone's attention.
- Never log secrets or customer personal data. Customer file rows count as personal data.

## Tests

- JUnit 5 and AssertJ.
- Core logic gets unit tests. Prefer fast tests that don't start Spring.
- Database tests extend `support.PostgresTestBase`.
