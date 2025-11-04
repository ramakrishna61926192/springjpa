# Repository Guidelines

## Project Structure & Module Organization
Source code lives under `src/main/java/com/learnkafka/libraryservice`, split into `controller`, `service`, `repository`, and `model` packages. Shared entity state sits in `model/BaseEntity`. Spring Boot configuration and templates go in `src/main/resources`. Tests belong in `src/test/java/com/learnkafka/libraryservice`; mirror production fully-qualified names when you add new classes.

## Build, Test, and Development Commands
- `./mvnw spring-boot:run` — launch the API with the embedded H2 database for manual testing.
- `./mvnw clean package` — produce a runnable JAR in `target/` and verify compilation.
- `./mvnw test` — execute the JUnit 5 suite. Add `-Dspring.profiles.active=test` if you introduce profile-specific behaviour.

## Coding Style & Naming Conventions
Target Java 21. Use Lombok sparingly and prefer explicit getters/setters in domain classes that need custom behaviour. Stick to 4-space indentation and PascalCase types (`BookService`), camelCase members (`bookRepository`), and kebab-case HTTP paths (e.g., `/api/books`). Controllers should return DTOs (like `BookSummary`) rather than entities. Keep `@Transactional` boundaries inside the service layer.

## Testing Guidelines
Write JUnit 5 tests in `src/test/java`; name files with the `*Tests` suffix (`BookServiceTests`). Use MockMvc for controller tests and `@DataJpaTest` for repository coverage when you add persistence logic. Aim to cover both happy paths and failure cases (e.g., missing author IDs) before opening a pull request.

## Commit & Pull Request Guidelines
Follow Conventional Commit prefixes (`feat:`, `fix:`, `chore:`) so the history stays readable. Keep each commit buildable and include accompanying tests when behaviour changes. Pull requests should summarize the change set, list verification steps (commands run), and link any tracking issues. Attach sample requests/responses when you alter REST contracts.

## Additional Tips
Reuse `BaseEntity` for new tables so ID and audit fields stay consistent. When introducing relationships, declare both sides (`@ManyToOne` / `@OneToMany`) and update the helper methods (`addBook`, `addReview`) to keep associations in sync. Document new environment variables or profiles in `application.properties` and call them out in the PR description.
