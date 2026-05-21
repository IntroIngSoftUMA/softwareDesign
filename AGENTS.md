# AGENTS.md

Guidance for AI agents working on this repository.

## Project purpose

Didactic Maven project (Java 21) for the IIS2026 software design course at Universidad de Málaga. Examples are intentionally minimal — their goal is pedagogical clarity, not production completeness.

## Build and test

```bash
mvn compile          # compile all sources
mvn test             # run tests (src/test/ if present)
mvn site             # generate Javadoc and project reports
```

Always run `mvn compile` after editing Java sources to verify there are no compilation errors.

## Package layout

```
src/main/java/org/iis/
├── designpatterns/
│   └── factory/               # Factory pattern example
│       └── vehicle/           # Concrete products (Car, Motorcycle, Truck)
└── solid/
    └── dependenceinversion/   # SOLID-D example
        ├── withoutdip/        # Intentional violation — do NOT fix the coupling
        └── withdip/           # Correct DIP implementation
```

Each top-level concept has an `Example.java` with a `main` method that serves as a runnable demo.

## Conventions

Follow the Java coding standards in [JAVA_CODING_GUIDELINES.md](JAVA_CODING_GUIDELINES.md) for all production and test code. Key points:

- **Java 21**, standard Maven layout (`src/main/java`, `src/test/java`).
- **Group ID:** `org.iis` — keep all new code under this namespace.
- **Javadoc:** all public types and methods must have Javadoc. Use `@see` to link related classes.
- **No framework dependencies** in `src/main/` — examples must be self-contained.
- **Tests** go in `src/test/java/org/iis/...`, mirroring the main layout. Use JUnit Jupiter (`org.junit.jupiter`).

## Adding a new design pattern

1. Create a package `org.iis.designpatterns.<patternname>/`.
2. Add an `Example.java` with a `main` method demonstrating the pattern.
3. Follow the existing Javadoc style.
4. Add a row to the summary table in [README.md](README.md) (pattern name, package, one-line problem statement).
5. Add a full section to [TUTORIAL.md](TUTORIAL.md) following the existing structure: Problem, Intent, Structure, Key Components, How it works, Usage Example, Benefits.

## Adding a new SOLID principle

1. Create `org.iis.solid.<principlename>/` with `without<abbr>/` and `with<abbr>/` subpackages.
2. The `without` package must illustrate the violation explicitly (comments welcome).
3. The `with` package must show the correct design.
4. Add a shared `Example.java` at the principle level comparing both.
5. Add a row to the summary table in [README.md](README.md) (principle name, package, one-line problem statement).
6. Add a full section to [TUTORIAL.md](TUTORIAL.md) following the existing structure: Problem, Without/With comparison, Key Components, Usage Example, Benefits.

## Git and commits

Follow the conventions in [GIT_GUIDELINES.md](GIT_GUIDELINES.md). Key rules:

- Use Conventional Commits format: `<type>: <short imperative description>`
- One logical change per commit — no mixing of code, tests, or docs.
- Run `mvn clean test` before committing to ensure the project builds and all tests pass.

## What NOT to do

- Do not refactor `withoutdip` or any `without*` package — violations are intentional teaching material.
- Do not add runtime dependencies to `src/main/` (no Spring, no Guava, etc.).
- Do not add comments that explain *what* the code does; only add comments when the *why* is non-obvious or when explicitly demonstrating a design smell (e.g., `// Direct dependency on a low-level module (violates DIP)`).
- Do not remove or shorten Javadoc — it is part of the course deliverable.
