# Design_Decisions.md

## Goal
Keep the project Core-Java focused (no Spring) and teach OOP, SOLID-like separation, file persistence, and utilities.

## Major decisions
- **CSV persistence**: chosen over DB for simplicity and ease of setup for mentees.
- **DataStore<T>**: generic in-memory store (Map) that services use to hide persistence implementation.
- **Services**: encapsulate business logic; each service loads/saves CSV.
- **Entities**: plain POJOs; `Person` base class with `Doctor` and `Patient` inheriting.
- **Bill & BillSummary**: runtime/derived objects (not persisted) to keep consistency and simplicity.
- **CSV mapping**: per-entity mappers (util/csv/) to avoid reflection complexity and keep parsing explicit.
- **IdGenerator**: simple UUID substring for readable unique IDs.
- **Validator & DateUtil**: utility classes to centralize validation and scheduling checks.

## Extensibility
- Replace CSV persistence with DB by implementing repository layer without changing service API.
- Add unit tests (JUnit) and CI pipeline.
