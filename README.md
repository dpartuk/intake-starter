# intake-starter

Starter project for the Intake bulk import POC.

## Requirements

- Java 17
- Maven 3.8 or later
- Docker (for PostgreSQL and for Testcontainers)

## Run the service

```bash
docker compose up -d
mvn spring-boot:run
```

The service starts on http://localhost:8080 and applies the Flyway migrations in
`src/main/resources/db/migration`.

## Sample files

`samples/` holds example files exported by real customers. To create a large file for
performance testing:

```bash
samples/generate-large.sh            # 1,000,000 rows to samples/large.csv
samples/generate-large.sh 50000 /tmp/small.csv
```

## Run the tests

```bash
mvn test
```

Tests that need a database use Testcontainers and are skipped when Docker isn't available.

## Layout

| Path | What it holds |
|---|---|
| `src/main/java/com/example/intake/accounts` | `Account` entity and `AccountRepository` |
| `src/main/java/com/example/intake/common/time` | `Clock` abstraction |
| `src/main/resources/db/migration` | Flyway migrations |
| `src/test/java/com/example/intake/support` | `PostgresTestBase` for database tests |
| `samples/` | Example customer files and the large-file generator |

See `CONTRIBUTING.md` for team conventions.
