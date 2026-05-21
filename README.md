# Design Patterns Examples

A Maven project (Java 21) with didactic examples of software design concepts, including design patterns and SOLID principles.

## Project Structure

```
src/
└── main/java/org/iis/
    ├── designpatterns/
    │   ├── factory/          # Factory Pattern
    │   └── observer/         # Observer Pattern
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

## Design Patterns

### 1. Factory Pattern (`org.iis.designpatterns.factory`)

**Category:** Creational

#### Intent

Centralise object creation behind a factory method so that client code depends only on the product abstraction (`Vehicle`), not on any concrete class. Adding a new vehicle type requires only a new class and a new branch in the factory — no client code changes.

#### Structure

```
          «interface»
           Vehicle
          /   |   \
        Car  Moto  Truck
               ↑
        VehicleFactory
          createVehicle(type)
```

#### Key Components

| Class / Interface | Role |
|---|---|
| `Vehicle` | Product abstraction; declares the `drive()` operation |
| `VehicleFactory` | Creator; encapsulates all instantiation logic |
| `Car` | Concrete product |
| `Motorcycle` | Concrete product |
| `Truck` | Concrete product |
| `Example` | Runnable demo (`main` method) |

#### How it works

1. The client calls `VehicleFactory.createVehicle(String type)` with a string identifier.
2. The factory decides which concrete class to instantiate and returns it as a `Vehicle`.
3. The client calls `drive()` on the returned object without knowing its concrete type.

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

> `createVehicle` is case-insensitive and throws `RuntimeException` for unknown or `null` types.

#### Benefits

- **Decoupling**: client code never references `Car`, `Motorcycle`, or `Truck` directly.
- **Open/Closed**: new vehicle types can be added without touching client code.
- **Single Responsibility**: creation logic lives in one place.

---

### 2. Observer Pattern (`org.iis.designpatterns.observer`)

**Category:** Behavioural

#### Intent

Define a one-to-many dependency between objects so that when one object (the *subject*) changes state, all its dependants (*observers*) are notified and updated automatically. This eliminates polling and avoids tight coupling between the publisher and its subscribers.

#### Structure

```
      «interface»           «interface»
        Subject    ──────▶   Observer
      registerObserver()     update(temp, hum)
      removeObserver()              ▲
      notifyObservers()      ┌──────┼──────┐
            ▲         TemperatureDisplay  HumidityDisplay  WeatherStats
            │
      WeatherStation
      setMeasurements(temp, hum)
```

#### Key Components

| Class / Interface | Role |
|---|---|
| `Subject` | Publisher abstraction; manages the observer list |
| `Observer` | Subscriber abstraction; declares `update(float, float)` |
| `WeatherStation` | Concrete subject; holds temperature and humidity state |
| `TemperatureDisplay` | Concrete observer; prints the current temperature |
| `HumidityDisplay` | Concrete observer; prints the current humidity |
| `WeatherStats` | Concrete observer; tracks average, min and max temperature |
| `Example` | Runnable demo (`main` method) |

#### How it works

1. Observers register themselves with a `Subject` via `registerObserver(Observer)`.
2. When the subject's state changes (e.g. `WeatherStation.setMeasurements()`), it calls `notifyObservers()`.
3. `notifyObservers()` iterates the internal list and calls `update(temperature, humidity)` on each observer.
4. Observers can unsubscribe at any time via `removeObserver(Observer)` and will stop receiving notifications.

#### Usage Example

```java
WeatherStation station = new WeatherStation();

TemperatureDisplay tempDisplay = new TemperatureDisplay();
HumidityDisplay   humDisplay  = new HumidityDisplay();
WeatherStats      stats       = new WeatherStats();

station.registerObserver(tempDisplay);
station.registerObserver(humDisplay);
station.registerObserver(stats);

station.setMeasurements(22.5f, 65.0f);
// Output:
// Temperature display: 22.5 °C
// Humidity display: 65.0 %
// Weather stats — avg: 22.5 °C, min: 22.5 °C, max: 22.5 °C

station.removeObserver(humDisplay);

station.setMeasurements(25.0f, 55.0f);
// Output (humDisplay no longer notified):
// Temperature display: 25.0 °C
// Weather stats — avg: 23.75 °C, min: 22.5 °C, max: 25.0 °C
```

#### Benefits

- **Loose coupling**: `WeatherStation` only knows about the `Observer` interface; it has no dependency on any display class.
- **Open/Closed**: new observer types can be added without modifying `WeatherStation`.
- **Dynamic subscriptions**: observers can subscribe and unsubscribe at runtime.

#### Connection to SOLID principles

| SOLID principle | How Observer applies it |
|---|---|
| Open/Closed (OCP) | Adding a new display requires only a new class implementing `Observer` |
| Dependency Inversion (DIP) | `WeatherStation` depends on the `Observer` abstraction, not on concrete displays |
| Single Responsibility (SRP) | Each display class has one reason to change: its own presentation logic |

---

## SOLID Principles

### 3. Dependency Inversion Principle (`org.iis.solid.dependenceinversion`)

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

