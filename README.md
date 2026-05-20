# Design Patterns Examples

A Maven project (Java 21) with didactic examples of software design concepts, including design patterns and SOLID principles.

## Project Structure

```
src/
└── main/java/org/iis/
    ├── designpatterns/
    │   └── factory/          # Factory Pattern
    └── solid/
        └── dependenceinversion/  # Dependency Inversion Principle (SOLID)
            ├── withoutdip/   # Tightly coupled implementation
            └── withdip/      # Loosely coupled implementation
```

## Build

```bash
mvn compile
mvn test
```

## Examples

### 1. Factory Pattern (`org.iis.designpatterns.factory`)

A creational pattern that centralizes object creation, decoupling the client from concrete implementations.

#### Key Components

| Class / Interface | Role |
|---|---|
| `Vehicle` | Base interface for all vehicle types |
| `VehicleFactory` | Encapsulates instantiation logic |
| `Car`, `Motorcycle`, `Truck` | Concrete implementations |
| `Example` | Runnable demo (`main` method) |

#### Usage Example

```java
VehicleFactory factory = new VehicleFactory();

Vehicle car = factory.createVehicle("CAR");
car.drive(); // Output: Driving a car

Vehicle motorcycle = factory.createVehicle("MOTORCYCLE");
motorcycle.drive(); // Output: Riding a motorcycle

Vehicle truck = factory.createVehicle("TRUCK");
truck.drive(); // Output: Driving a truck
```

> `createVehicle` is case-insensitive and throws `RuntimeException` for unknown or null types.

---

### 2. Dependency Inversion Principle (`org.iis.solid.dependenceinversion`)

Demonstrates the **D** in SOLID, contrasting a tightly coupled design with a properly abstracted one.

#### Without DIP (`withoutdip`)

- `Switch` directly instantiates `LightBulb` → rigid coupling
- Cannot be reused with other devices without modifying the class
- Difficult to test in isolation

#### With DIP (`withdip`)

- `ImprovedSwitch` depends on the `Switchable` abstraction
- `ImprovedLightBulb` and `Fan` implement `Switchable`
- Device is injected via constructor (Dependency Injection)

#### Key Components

| Class / Interface | Role |
|---|---|
| `Switchable` | Abstraction for all switchable devices |
| `ImprovedSwitch` | High-level module depending on `Switchable` |
| `ImprovedLightBulb` | Low-level module implementing `Switchable` |
| `Fan` | Low-level module implementing `Switchable` |
| `Example` | Runnable demo (`main` method) |

#### Usage Example

```java
// Without DIP — tight coupling
Switch oldSwitch = new Switch();
oldSwitch.operate();

// With DIP — depends on abstraction
ImprovedSwitch lightSwitch = new ImprovedSwitch(new ImprovedLightBulb());
lightSwitch.operate();

ImprovedSwitch fanSwitch = new ImprovedSwitch(new Fan());
fanSwitch.operate();
```

#### Benefits

- **Flexibility**: new devices can be added without modifying `ImprovedSwitch`
- **Testability**: components can be tested in isolation using mocks
- **Maintainability**: changes to low-level modules do not affect high-level modules

