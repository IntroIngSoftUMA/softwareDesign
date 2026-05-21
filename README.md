# Design Patterns Examples

A Maven project (Java 21) with didactic examples of software design concepts, including design patterns and SOLID principles.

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

### 1. Factory Pattern (`org.iis.designpatterns.factory`)

**Category:** Creational

#### Problem

A system needs to create different types of vehicles (`Car`, `Motorcycle`, `Truck`) based on a
string identifier provided at runtime — for example, a value read from a configuration file or
entered by a user. Without a factory, the client would need `if`/`else` or `switch` blocks
scattered across the codebase, each referencing concrete classes directly. Adding a new vehicle
type would require finding and updating every such block.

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

#### Problem

A weather station measures temperature and humidity and must keep several independent display
components up to date whenever new readings arrive. Without Observer, `WeatherStation` would call
each display directly — coupling it to every concrete class. Adding a new display would require
modifying `WeatherStation`; the number of direct dependencies would grow with every new
subscriber, and the station would need to know the internal details of each one.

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

## Integration testing with the Observer pattern

The Observer pattern is used to illustrate **top-down integration testing** with Mockito.
Tests are placed in files ending in `IT` and run exclusively with `mvn integration-test`
(unit test files ending in `Test` are excluded from that phase via `maven-failsafe-plugin`).

### Test files

| File | Level | Mocks? | Focus |
|---|---|---|---|
| `WeatherStationIT` | 1 — top-down | Yes (`Observer`) | Subject's notification contract |
| `ObserverPatternIT` | 3 — full chain | No | End-to-end state after real interactions |

### Strategy: top-down integration

```
WeatherStation          ← system under test (level 1)
      │
      ▼ notifies
   Observer             ← replaced by a mock in WeatherStationIT
      │
      ├── TemperatureDisplay   ─┐
      ├── HumidityDisplay      ─┼─ real objects in ObserverPatternIT
      └── WeatherStats         ─┘
```

The top-down strategy tests the highest-level component first, substituting its
direct collaborators with mocks. Once the subject's behaviour is verified, a second
test class exercises the full chain with real objects.

### Level 1 — `WeatherStationIT` (interaction-based, uses mocks)

Tests `WeatherStation` in isolation. Every `Observer` is a mock created with
`mock(Observer.class)`. Assertions use `verify()` to check that the subject called
`update()` on its collaborators — not what value was stored, but that the call happened.

```java
@BeforeEach
void setUp() {
    station = new WeatherStation();
    mockObserver = mock(Observer.class);   // replace real observer with a mock
}

@Test
void givenOneRegisteredObserver_whenMeasurementsAreSet_thenUpdateIsCalledOnceWithCorrectValues() {
    station.registerObserver(mockObserver);

    station.setMeasurements(22.5f, 65.0f);

    // interaction-based assertion: did the subject call update() with the right values?
    verify(mockObserver).update(22.5f, 65.0f);
}

@Test
void givenRemovedObserver_whenMeasurementsAreSet_thenUpdateIsNeverCalled() {
    station.registerObserver(mockObserver);
    station.removeObserver(mockObserver);

    station.setMeasurements(25.0f, 55.0f);

    verify(mockObserver, never()).update(anyFloat(), anyFloat());
}
```

Key Mockito concepts illustrated:

| API | Purpose |
|---|---|
| `mock(Observer.class)` | Create a mock that records all calls |
| `verify(mock).update(...)` | Assert that `update()` was called once with exact arguments |
| `verify(mock, times(2))` | Assert an exact call count |
| `verify(mock, never())` | Assert that a method was never called |

### Level 3 — `ObserverPatternIT` (state-based, no mocks)

Tests the complete chain with real objects. Assertions use `assertEquals()` to check
the state held by each concrete observer after the station has published its measurements.

```java
@BeforeEach
void setUp() {
    station = new WeatherStation();
    tempDisplay = new TemperatureDisplay();
    humDisplay  = new HumidityDisplay();
    stats       = new WeatherStats();

    station.registerObserver(tempDisplay);
    station.registerObserver(humDisplay);
    station.registerObserver(stats);
}

@Test
void givenThreeMeasurements_whenCheckingStats_thenAverageMinAndMaxAreCorrect() {
    station.setMeasurements(10.0f, 50.0f);
    station.setMeasurements(20.0f, 60.0f);
    station.setMeasurements(30.0f, 70.0f);

    assertEquals(20.0f, stats.getAverageTemperature(), 0.001f);
    assertEquals(10.0f, stats.getMinTemperature(),     0.001f);
    assertEquals(30.0f, stats.getMaxTemperature(),     0.001f);
}

@Test
void givenHumidityDisplayUnsubscribed_whenSecondMeasurementSet_thenFirstValueRetained() {
    station.setMeasurements(15.0f, 55.0f);
    station.removeObserver(humDisplay);     // unsubscribe mid-session

    station.setMeasurements(25.0f, 80.0f);

    assertEquals(55.0f, humDisplay.getHumidity(), 0.001f); // not updated
    assertEquals(25.0f, tempDisplay.getTemperature(), 0.001f); // was updated
}
```

### State-based vs. interaction-based assertions

| | `WeatherStationIT` (level 1) | `ObserverPatternIT` (level 3) |
|---|---|---|
| Uses mocks | Yes | No |
| Assertion style | `verify()` — did the call happen? | `assertEquals()` — is the value correct? |
| What it tests | Subject's notification logic | Full chain behaviour |
| Sensitive to concrete observer impl. | No | Yes |

---

## SOLID Principles

### 3. Dependency Inversion Principle (`org.iis.solid.dependenceinversion`)

Demonstrates the **D** in SOLID, contrasting a tightly coupled design with a properly abstracted one.

#### Problem

A `Switch` needs to control an electrical device. In a naive implementation, `Switch` creates a
`LightBulb` directly with `new LightBulb()`. This means `Switch` can only ever control that
specific device: it cannot be reused for a fan, a motor, or anything else without modifying the
class itself. The high-level policy — *turn something on or off* — is locked to a low-level
detail, making the code rigid and hard to test.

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

---

### 4. Open/Closed Principle (`org.iis.solid.openclosed`)

Demonstrates the **O** in SOLID: *software entities should be open for extension but closed for modification*.

#### Problem

An application calculates the total area of a collection of shapes. Initially the system supports
`Circle` and `Rectangle`. When a `Triangle` is needed, the developer must open `AreaCalculator`,
add an `instanceof Triangle` branch, and retest the entire class. This process is risky and
repetitive: every new shape forces a modification to existing, already-tested code.

The example uses a shape area calculator. Adding a new shape should require zero changes to the calculator.

#### Without OCP (`withoutocp`)

- `Shape` is an abstract class with no `area()` method
- `AreaCalculator.calculateTotalArea()` relies on `instanceof` checks for every known shape
- Adding `Triangle` forces modifying `AreaCalculator` — a clear OCP violation

#### With OCP (`withocp`)

- `Shape` is an interface that declares `double area()`
- `AreaCalculator.calculateTotalArea()` iterates and calls `shape.area()` polymorphically
- `Triangle` was added as a new class without touching `AreaCalculator`

#### Key Components

| Class / Interface | Package | Role |
|---|---|---|
| `Shape` | `withoutocp` | Abstract class without `area()` — forces instanceof in calculator |
| `Circle` | `withoutocp` | Concrete shape with `getRadius()` only |
| `Rectangle` | `withoutocp` | Concrete shape with `getWidth()`, `getHeight()` only |
| `AreaCalculator` | `withoutocp` | Calculator using instanceof chain — must change per new shape |
| `Shape` | `withocp` | Interface declaring `double area()` |
| `Circle` | `withocp` | Implements `Shape`; `area()` = π·r² |
| `Rectangle` | `withocp` | Implements `Shape`; `area()` = width·height |
| `Triangle` | `withocp` | Implements `Shape`; `area()` = ½·base·height |
| `AreaCalculator` | `withocp` | Sums `shape.area()` with no instanceof — never needs modification |
| `Example` | `openclosed` | Runnable demo (`main` method) |

#### Usage Example

```java
// Without OCP — calculator must be modified for every new shape
AreaCalculator oldCalc = new org.iis.solid.openclosed.withoutocp.AreaCalculator();
List<org.iis.solid.openclosed.withoutocp.Shape> oldShapes = List.of(
    new org.iis.solid.openclosed.withoutocp.Circle(5.0),
    new org.iis.solid.openclosed.withoutocp.Rectangle(4.0, 6.0)
    // Adding Triangle here would require modifying AreaCalculator
);
System.out.println(oldCalc.calculateTotalArea(oldShapes));

// With OCP — new shapes extend without touching AreaCalculator
AreaCalculator newCalc = new org.iis.solid.openclosed.withocp.AreaCalculator();
List<Shape> newShapes = List.of(
    new Circle(5.0),
    new Rectangle(4.0, 6.0),
    new Triangle(3.0, 8.0)   // added with zero changes to AreaCalculator
);
System.out.println(newCalc.calculateTotalArea(newShapes));
```

#### Benefits

- **Extensibility**: new shapes require only a new class implementing `Shape`
- **Stability**: existing classes are never modified when requirements grow
- **Testability**: each shape is tested independently; `AreaCalculator` tests cover all shapes uniformly

