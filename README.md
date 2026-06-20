# JavaUML — UML Relationships in Java

Small Java examples for UML class-diagram relationships. The five relationships and how they map to Java are explained in [UML Class Diagram Relationships, Aggregation, Composition](https://usna86-techbits.blogspot.com/2012/11/uml-class-diagram-relationships.html) by Russ Jackson. That article summarizes them as:

| Relationship | Meaning | Java example |
|---|---|---|
| **Dependency** | Class A uses class B | A method receives `B` as a parameter |
| **Aggregation** | Class A has a class B | A stores a reference to `B` (e.g. via setter injection) |
| **Composition** | Class A owns class B | A creates and controls the lifecycle of `B` |
| **Inheritance** | Class B is a class A | `class B extends A` |
| **Realization** | Class B realizes class A | `class B implements A` (interface) |

Aggregation is the weaker form of containment; composition is the stronger form—the containing object is responsible for creating and managing the contained object.

## Examples in this repo

| Relationship | Entry point | Real-world case |
|---|---|---|
| Dependency | `src/dependency/Dependency.java` | A mechanic **uses** a car (passed as a method parameter) |
| Aggregation | `src/aggregation/Aggregation.java` | A rental fleet **has** cars (cars exist independently) |
| Composition | `src/composition/Composition.java` | A car **owns** its engine |
| Inheritance | `src/inheritance/Inheritance.java` | A truck **is a** vehicle |
| Realization | `src/realization/Realization.java` | An email notifier **implements** the notifier contract |

Shared classes live in `src/shared/` (`Car`, `Engine`) and are used by the dependency, composition, and aggregation examples.

## Project layout

```
JavaUML/
├── src/
│   ├── shared/          Car, Engine
│   ├── dependency/      Mechanic, Dependency
│   ├── composition/     Composition
│   ├── aggregation/     Fleet, Aggregation
│   ├── inheritance/     Vehicle, Truck, Inheritance
│   └── realization/     Notifier, EmailNotifier, Realization
├── build/               compiled .class files (generated)
├── .gitignore
└── README.md
```

Compile once into `build/`, then run any entry point:

```bash
mkdir -p build
javac -d build $(find src -name "*.java")

java -cp build dependency.Dependency
java -cp build composition.Composition
java -cp build aggregation.Aggregation
java -cp build inheritance.Inheritance
java -cp build realization.Realization
```

### Overview

All five relationships used in this project:

```mermaid
classDiagram
    Mechanic ..> Car : dependency
    Fleet o-- Car : aggregation
    Car *-- Engine : composition
    Truck --|> Vehicle : inheritance
    EmailNotifier ..|> Notifier : realization
```

Legend: `..>` dependency · `o--` aggregation · `*--` composition · `--|>` inheritance · `..|>` realization

---

## Dependency — mechanic uses a car

A **mechanic uses a car** only for the duration of a service call. The car is passed in as a method parameter; the mechanic does not store it, matching the blog’s dependency pattern (`doSomething(B b)`).

- **`Mechanic`** — accepts a `Car` in `service(Car car)`.
- **`Dependency`** — creates a car and hands it to the mechanic.

```mermaid
classDiagram
    class Mechanic {
        +service(car: Car) void
    }
    class Car {
        -model: String
        +start() void
        +stop() void
        +getModel() String
    }
    Mechanic ..> Car : uses
```

```bash
java -cp build dependency.Dependency
```

```
Servicing Toyota Camry...
Starting Toyota Camry...
V6 engine started.
V6 engine stopped.
Toyota Camry is parked.
Service complete for Toyota Camry.
```

---

## Composition — car owns engine

A **car owns its engine**. The engine is not created or used on its own; the `Car` creates it in its constructor and delegates start/stop behavior to it.

- **`Engine`** — the part (package-private).
- **`Car`** — the whole; creates `new Engine(engineType)` in its constructor.
- **`Composition`** — demo with two cars.

```mermaid
classDiagram
    class Car {
        -model: String
        -engine: Engine
        +start() void
        +stop() void
        +getModel() String
        +isEngineRunning() boolean
    }
    class Engine {
        -type: String
        -running: boolean
        +start() void
        +stop() void
        +isRunning() boolean
    }
    Car *-- Engine : owns
```

```bash
java -cp build composition.Composition
```

```
Starting Toyota Camry...
V6 engine started.
Toyota Camry engine running: true
V6 engine stopped.
Toyota Camry is parked.
Starting Tesla Model 3...
Electric engine started.
Electric engine stopped.
Tesla Model 3 is parked.
```

---

## Aggregation — fleet has cars

A **rental fleet has cars**, but does not create them. Cars are built elsewhere and added with `addCar`, matching the blog’s setter-injection style of aggregation. Those same cars could be moved to another fleet without being destroyed.

- **`Fleet`** — stores references to existing `Car` instances.
- **`Aggregation`** — creates cars first, then adds them to a fleet.

```mermaid
classDiagram
    class Fleet {
        -name: String
        -cars: List~Car~
        +addCar(car: Car) void
        +deployAll() void
        +size() int
    }
    class Car {
        -model: String
        +start() void
        +getModel() String
    }
    Fleet o-- Car : has
```

```bash
java -cp build aggregation.Aggregation
```

```
Fleet size: 2
Deploying fleet: City Rentals
Starting Toyota Camry...
V6 engine started.
Starting Tesla Model 3...
Electric engine started.
```

---

## Inheritance — truck is a vehicle

A **truck is a vehicle**. `Truck` extends `Vehicle` and adds payload capacity and hauling behavior.

- **`Vehicle`** — base class with shared `make` and `describe()`.
- **`Truck`** — subclass; overrides `describe()` and adds `haul()`.
- **`Inheritance`** — demo with a Ford truck.

```mermaid
classDiagram
    class Vehicle {
        #make: String
        +describe() String
    }
    class Truck {
        -payloadCapacity: double
        +describe() String
        +haul(weight: double) void
    }
    Truck --|> Vehicle
```

```bash
java -cp build inheritance.Inheritance
```

```
Ford truck (payload: 12.5 tons)
Ford truck (payload: 12.5 tons) hauling 8.0 tons.
Cannot haul 15.0 tons — exceeds capacity.
```

---

## Realization — email notifier implements contract

An **email notifier realizes a notifier interface**. `EmailNotifier` implements `Notifier`, providing a concrete way to send messages.

- **`Notifier`** — interface defining `send(recipient, message)`.
- **`EmailNotifier`** — concrete implementation.
- **`Realization`** — sends a sample notification.

```mermaid
classDiagram
    class Notifier {
        <<interface>>
        +send(recipient: String, message: String) void
    }
    class EmailNotifier {
        +send(recipient: String, message: String) void
    }
    EmailNotifier ..|> Notifier
```

```bash
java -cp build realization.Realization
```

```
Email to driver@example.com: Your car service is complete.
```

---

## See also

Diagrams use [Mermaid](https://mermaid.js.org/syntax/classDiagram.html) class-diagram syntax (rendered on GitHub and in many Markdown viewers).

- [UML Class Diagram Relationships, Aggregation, Composition](https://usna86-techbits.blogspot.com/2012/11/uml-class-diagram-relationships.html) — dependency, aggregation, composition, inheritance, and realization in Java.
- [UML basics: The class diagram](https://www.ibm.com/developerworks/rational/library/content/RationalEdge/sep04/bell/) — linked from the blog post for broader class-diagram guidance.
