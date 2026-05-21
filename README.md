# Design Patterns Examples

A Maven project (Java 21) with didactic examples of software design patterns and SOLID principles.
For detailed explanations, problem statements and integration testing walkthroughs, see [TUTORIAL.md](TUTORIAL.md).

## Project Structure

```
src/
└── main/java/org/iis/
│   ├── designpatterns/
│   │   ├── factory/          # Factory Pattern
│   │   └── observer/         # Observer Pattern
│   └── solid/
        ├── dependenceinversion/  # Dependency Inversion Principle (SOLID)
        │   ├── withoutdip/   # Tightly coupled implementation
        │   └── withdip/      # Loosely coupled implementation
        └── openclosed/       # Open/Closed Principle (SOLID)
            ├── withoutocp/   # Rigid implementation using instanceof
            └── withocp/      # Extensible implementation using polymorphism
└── test/java/org/iis/
    ├── designpatterns/
    │   ├── factory/          # Unit tests for Factory
    │   └── observer/
    │       ├── *Test.java    # Unit tests (mvn test)
    │       └── *IT.java      # Integration tests (mvn integration-test)
    └── solid/
        ├── dependenceinversion/withdip/  # Unit tests for DIP
        └── openclosed/withocp/           # Unit tests for OCP
```

## Build and test

```bash
mvn compile                # compile all sources
mvn test                   # run unit tests only (*Test.java)
mvn integration-test       # run unit tests + integration tests (*IT.java)
```

## Design Patterns

| Pattern | Package | Problem solved |
|---|---|---|
| [Factory](TUTORIAL.md#1-factory-pattern-orgiisdesignpatternsfactory) | `org.iis.designpatterns.factory` | Create `Vehicle` instances from a runtime string without scattering `if`/`else` in client code |
| [Observer](TUTORIAL.md#2-observer-pattern-orgiisdesignpatternsobserver) | `org.iis.designpatterns.observer` | Keep multiple independent displays in sync with a weather station without coupling the station to each display class |

## SOLID Principles

| Principle | Package | Problem solved |
|---|---|---|
| [Dependency Inversion (DIP)](TUTORIAL.md#3-dependency-inversion-principle-orgiissoliddependenceinversion) | `org.iis.solid.dependenceinversion` | Decouple `Switch` from `LightBulb` so it can control any device without modification |
| [Open/Closed (OCP)](TUTORIAL.md#4-openclosed-principle-orgiissolidopenclosed) | `org.iis.solid.openclosed` | Add new shapes to an area calculator without modifying existing, already-tested code |

