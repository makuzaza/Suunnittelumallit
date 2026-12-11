# Suunnittelumallit

My solutions to the assignments for the **Design Patterns** course at Metropolia University of Applied Sciences.
Course material: [vesavvo/design_patterns](https://github.com/vesavvo/design_patterns)

All implementations are in Java under [`tasks/src/main/java/`](tasks/src/main/java/).

---

## How to run

**Requirements:** Java 17+, Maven 3.6+

**Clone the repo:**
```bash
git clone https://github.com/makuzaza/Suunnittelumallit.git
cd Suunnittelumallit
```

**Run from IntelliJ IDEA (recommended):**
1. Open the project root in IntelliJ IDEA
2. Navigate to the assignment folder under `tasks/src/main/java/<pattern>/`
3. Open `Main.java` and click the green run button

**Run from the command line:**
```bash
mvn compile exec:java -Dexec.mainClass="<package>.Main"
```
Replace `<package>` with the pattern folder name, e.g.:
```bash
mvn compile exec:java -Dexec.mainClass="factory_method.Main"
mvn compile exec:java -Dexec.mainClass="observer.Main"
```

> Assignments using JavaFX (e.g. `command`, `mediator`, `memento`, `flyweight`) require JavaFX on the module path. Running them through IntelliJ IDEA handles this automatically.

---

## Overview

| # | Pattern | Type | Folder |
|---|---------|------|--------|
| 1 | [Factory Method](#1-factory-method) | Creational | [factory_method](tasks/src/main/java/factory_method/) |
| 2 | [Abstract Factory](#2-abstract-factory) | Creational | [abstract_factory](tasks/src/main/java/abstract_factory/) |
| 3 | [Builder](#3-builder) | Creational | [builder](tasks/src/main/java/builder/) |
| 4 | [Prototype](#4-prototype) | Creational | [prototype](tasks/src/main/java/prototype/) |
| 5 | [Singleton](#5-singleton) | Creational | [singleton](tasks/src/main/java/singleton/) |
| 6 | [Adapter](#6-adapter) | Structural | [adapter](tasks/src/main/java/adapter/) |
| 7 | [Bridge](#7-bridge) | Structural | [bridge](tasks/src/main/java/bridge/) |
| 8 | [Composite](#8-composite) | Structural | [composite](tasks/src/main/java/composite/) |
| 9 | [Decorator](#9-decorator) | Structural | [decorator](tasks/src/main/java/decorator/) |
| 10 | [Facade](#10-facade) | Structural | [facade](tasks/src/main/java/facade/) |
| 11 | [Flyweight](#11-flyweight) | Structural | [flyweight](tasks/src/main/java/flyweight/) |
| 12 | [Proxy](#12-proxy) | Structural | [proxy](tasks/src/main/java/proxy/) |
| 13 | [Chain of Responsibility](#13-chain-of-responsibility) | Behavioral | [chain_of_responsibility](tasks/src/main/java/chain_of_responsibility/) |
| 14 | [Command](#14-command) | Behavioral | [command](tasks/src/main/java/command/) |
| 15 | [Iterator](#15-iterator) | Behavioral | [iterator](tasks/src/main/java/iterator/) |
| 16 | [Mediator](#16-mediator) | Behavioral | [mediator](tasks/src/main/java/mediator/) |
| 17 | [Memento](#17-memento) | Behavioral | [memento](tasks/src/main/java/memento/) |
| 18 | [Observer](#18-observer) | Behavioral | [observer](tasks/src/main/java/observer/) |
| 19 | [State](#19-state) | Behavioral | [state](tasks/src/main/java/state/) |
| 20 | [Strategy](#20-strategy) | Behavioral | [strategy](tasks/src/main/java/strategy/) |
| 21 | [Template Method](#21-template-method) | Behavioral | [template](tasks/src/main/java/template/) |
| 22 | [Visitor](#22-visitor) | Behavioral | [visitor](tasks/src/main/java/visitor/) |

---

## Creational Patterns

### 1. Factory Method

**Pattern:** Factory Method - subclasses decide which objects to instantiate.

**Task:** Implement a tile-based game map where the type of map (city or wilderness) determines which tile types are created. Each map subclass overrides a factory method to produce its own tile variants.

**What it does:** `CityMap` generates `BuildingTile` and `RoadTile` objects; `WildernessMap` generates `ForestTile`, `SwampTile`, and `WaterTile` objects. The abstract `Map` class calls `createTile()` without knowing the concrete type.

**Output:**

![screenshot](screenshots/factory.png)

[🔗 Source](tasks/src/main/java/factory_method/)

---

### 2. Abstract Factory

**Pattern:** Abstract Factory - create families of related objects without specifying their concrete classes.

**Task:** Implement two UI style families (Style A and Style B) that each produce a full set of UI components: `Button`, `Checkbox`, and `TextField`. The active factory is selected at startup, and the rest of the app works through interfaces only.

**What it does:** `AFactory` and `BFactory` each implement `UIFactory` and return their own variants of `ButtonA`/`ButtonB`, `CheckboxA`/`CheckboxB`, and `TextFieldA`/`TextFieldB`. `Main` wires up the chosen factory and renders the components.

**Output:**

![screenshot](screenshots/abstract_factory.png)

[🔗 Source](tasks/src/main/java/abstract_factory/)

---

### 3. Builder

**Pattern:** Builder - construct complex objects step by step, separating construction from representation.

**Task:** Implement a `Computer` builder that assembles different configurations (gaming vs. office) using a director. The same construction process should produce distinct `Computer` objects depending on which builder is supplied.

**What it does:** `GamingComputerBuilder` and `OfficeComputerBuilder` implement `ComputerBuilder`. `ComputerDirector` calls the build steps in order. `Main` asks the director to assemble both configurations and prints the results.

**Output:**

![screenshot](screenshots/builder.png)

[🔗 Source](tasks/src/main/java/builder/)

---

### 4. Prototype

**Pattern:** Prototype - clone existing objects without depending on their concrete classes.

**Task:** Implement a `Book` recommendation system where recommendation objects can be cloned to produce modified copies without calling the constructor again.

**What it does:** `Book` implements a `Prototype` interface with a `clone()` method. `Recommendation` wraps a book and can be duplicated cheaply. `Main` demonstrates creating a base recommendation and cloning it to produce variations.

**Output:**

<img src="screenshots/prototype_1.png" width="49%"> <img src="screenshots/prototype_2.png" width="49%">

[🔗 Source](tasks/src/main/java/prototype/)

---

### 5. Singleton

**Pattern:** Singleton - ensure a class has only one instance and provide a global access point.

**Task:** Implement an application-wide `Logger` that writes timestamped entries to a file. Only one logger instance should ever exist, regardless of how many times `getInstance()` is called.

**What it does:** `Logger.getInstance()` returns the single instance (created lazily). It opens a file on first use, appends log lines via `write()`, and flushes/closes the stream with `close()`.

**Output:**

![screenshot](screenshots/singleton.png)

[🔗 Source](tasks/src/main/java/singleton/)

---

## Structural Patterns

### 6. Adapter

**Pattern:** Adapter - make an incompatible interface compatible with an expected interface.

**Task:** Wrap the legacy `java.util.Calendar` API behind a modern `NewDateInterface` that exposes clean `getDay()`, `setDay()`, `getMonth()`, `setMonth()`, `getYear()`, `setYear()`, and `advanceDays()` methods.

**What it does:** `CalendarToNewDateAdapter` holds a `Calendar` instance internally and delegates all calls to it, translating between the new interface conventions and `Calendar`'s zero-based months and field constants.

**Output:**

![screenshot](screenshots/adapter.png)

[🔗 Source](tasks/src/main/java/adapter/)

---

### 7. Bridge

**Pattern:** Bridge - decouple an abstraction from its implementation so both can vary independently.

**Task:** Model remote controls and electronic devices as two independent hierarchies. Any remote should be able to operate any device without a combinatorial explosion of subclasses.

**What it does:** The `Remote` hierarchy (`BasicRemote`, `AdvancedRemote`, `SmartRemote`) holds a reference to a `Device` interface implemented by `Tv`, `Radio`, and `SmartTV`. `Demo` pairs different remotes with different devices to show independent variation.

**Output:**

<img src="screenshots/bridge_1.png" width="49%"> <img src="screenshots/bridge_2.png" width="49%">

[🔗 Source](tasks/src/main/java/bridge/)

---

### 8. Composite

**Pattern:** Composite - compose objects into tree structures to represent part-whole hierarchies.

**Task:** Model a company as a tree of departments and employees. The tree should support calculating the total salary of any node and serializing the entire structure to XML.

**What it does:** `OrgComponent` is the shared interface. `Employee` is a leaf; `Department` is a composite that holds children. `Organization` owns the root node. `Main` builds a two-department company, prints the total salary, and outputs the XML representation before and after removing an employee.

**Output:**

![screenshot](screenshots/composite.png)

[🔗 Source](tasks/src/main/java/composite/)

---

### 9. Decorator

**Pattern:** Decorator - attach additional responsibilities to an object dynamically by wrapping it.

**Task:** Extend a `BasicPrinter` with optional behaviors: encryption and XML formatting. Decorators should be stackable so a printer can be encrypted, XML-wrapped, or both simultaneously.

**What it does:** `Printer` is the common interface. `PrinterDecorator` is the abstract wrapper. `EncryptedPrinter` transforms the output text before forwarding it. `XMLPrinter` wraps the output in XML tags. `Main` demonstrates combining the decorators in different orders.

**Output:**

![screenshot](screenshots/decorator.png)

[🔗 Source](tasks/src/main/java/decorator/)

---

### 10. Facade

**Pattern:** Facade - provide a simplified interface to a complex subsystem.

**Task:** Build a `JokeClient` that fetches a random joke from a public REST API and prints it, using a facade to hide the HTTP request, JSON parsing, and response handling complexity.

**What it does:** `ApiFacade` orchestrates `HttpRequester` (makes the HTTP GET), `JsonParser` (extracts the joke fields), and `ResponseHandler` (formats the output). `JokeClient` calls a single method on the facade. `Main` runs the client.

**Output:**

![screenshot](screenshots/facade.png)

[🔗 Source](tasks/src/main/java/facade/)

---

### 11. Flyweight

**Pattern:** Flyweight - share common state among many fine-grained objects to reduce memory usage.

**Task:** Optimize the tile-based game map (see Factory Method) so that the graphical representation of each tile type is created only once and shared across all tiles of that type.

**What it does:** `TileGraphicFactory` acts as the flyweight factory, caching one graphic object per tile type. Each `Tile` subclass holds only its intrinsic state (the shared graphic) while extrinsic state (position) is passed in at render time. `Game` launches a JavaFX window showing the map.

**Output:**

![screenshot](screenshots/flyweight.png)

[🔗 Source](tasks/src/main/java/flyweight/)

---

### 12. Proxy

**Pattern:** Proxy - provide a surrogate that controls access to another object.

**Task:** Implement a document library where certain documents are protected. A proxy should intercept content requests, check whether the requesting user is authorized, and either forward the call or throw an `AccessDeniedException`.

**What it does:** `IDocument` is the common interface. `Document` holds actual content. `DocumentProxy` wraps a protected document and delegates `getContent(user)` only if the user is on the allow-list; `getCreationDate()` is always forwarded without a check. `Library` stores both plain and proxied documents.

**Output:**

![screenshot](screenshots/proxy.png)

[🔗 Source](tasks/src/main/java/proxy/)

---

## Behavioral Patterns

### 13. Chain of Responsibility

**Pattern:** Chain of Responsibility - pass a request along a chain of handlers until one handles it.

**Task:** Route incoming customer service messages to the correct department handler based on message type. Each handler should process only the messages it is responsible for and forward the rest down the chain.

**What it does:** `Handler` defines `handle(Message)` and `setNextHandler()`. Concrete handlers - `CompensationClaimHandler`, `ContactRequestHandler`, `DevelopmentSuggestionHandler`, and `GeneralFeedbackHandler` - each check `MessageType` and either process or forward the message. `Main` builds the chain and sends four different messages through it.

**Output:**

![screenshot](screenshots/chain_of_responsibility.png)

[🔗 Source](tasks/src/main/java/chain_of_responsibility/)

---

### 14. Command

**Pattern:** Command - encapsulate a request as an object, enabling undo, redo, and queuing.

**Task:** Build a JavaFX pixel art editor with a grid of toggleable pixels. Cursor movement (up, down, left, right), pixel toggling, and code generation must each be encapsulated as a `Command` object so that all actions can be undone.

**What it does:** `PixelGrid` holds the pixel state and cursor position. Each action (`MoveCursorUpCommand`, `MoveCursorDownCommand`, `MoveCursorLeftCommand`, `MoveCursorRightCommand`, `TogglePixelCommand`, `GenerateCodeCommand`) implements `Command`. `PixelEditor` maintains the undo stack. `GUI` renders the editor in a JavaFX window.

**Output:**

<img src="screenshots/command_1.png" width="49%"> <img src="screenshots/command_2.png" width="49%">

[🔗 Source](tasks/src/main/java/command/)

---

### 15. Iterator

**Pattern:** Iterator - provide sequential access to elements of a collection without exposing its internal structure.

**Task:** Implement a `FibonacciSequence` class that behaves like an `Iterable`, backed by a custom `FibonacciIterator` that lazily generates the next Fibonacci number on each call to `next()`.

**What it does:** `FibonacciSequence` implements `Iterable<Long>` and returns a fresh `FibonacciIterator` from `iterator()`. The iterator holds the two previous values and computes the next on demand. `Main` uses a for-each loop to print the first several Fibonacci numbers.

**Output:**

![screenshot](screenshots/iterator.png)

[🔗 Source](tasks/src/main/java/iterator/)

---

### 16. Mediator

**Pattern:** Mediator - centralize complex communication between objects to reduce direct dependencies.

**Task:** Build a JavaFX multi-window chat application where users can send messages to each other. Chat windows must not communicate directly; all messages must route through a central mediator.

**What it does:** `ChatMediator` is the interface. `ChatHub` is the concrete mediator that holds registered `ChatWindow` instances and broadcasts messages. `ChatWindow` calls the mediator to send and receives incoming messages via a callback. `ChatController` and `ChatApp` wire up the JavaFX UI.

**Output:**

![screenshot](screenshots/mediator.png)

[🔗 Source](tasks/src/main/java/mediator/)

---

### 17. Memento

**Pattern:** Memento - capture and restore an object's internal state without violating encapsulation.

**Task:** Build a JavaFX color-picker application where the user can change a colored box and undo previous color choices via a visible history panel.

**What it does:** `Model` is the originator; it creates `Memento` snapshots of its current color. `Controller` acts as the caretaker, pushing mementos onto a history stack. `Gui` and `ColorBox` render the current state. `HistoryWindow` displays past states and triggers restore on click.

**Output:**

<img src="screenshots/memento.png" width="49%"> <img src="screenshots/memento_1.png" width="49%">

[🔗 Source](tasks/src/main/java/memento/)

---

### 18. Observer

**Pattern:** Observer - define a one-to-many dependency so that when one object changes state, all dependents are notified automatically.

**Task:** Implement a `WeatherStation` that generates periodic weather readings on a background thread and notifies all registered `WeatherObserver` instances. Observers should be dynamically attachable and detachable at runtime.

**What it does:** `WeatherStation` holds a list of `WeatherObserver`s, starts a timer thread, and calls each observer's update method when new data is available. `ConsoleObserver` prints the reading with its name. `Main` registers three observers, waits 8 seconds, then removes one to demonstrate dynamic unsubscription.

**Output:**

![screenshot](screenshots/observer.png)

[🔗 Source](tasks/src/main/java/observer/)

---

### 19. State

**Pattern:** State - allow an object to alter its behavior when its internal state changes.

**Task:** Model a game character that progresses through four skill levels - Novice, Intermediate, Expert, and Master - where the character's abilities and actions change at each level.

**What it does:** `CharacterState` is the state interface. `NoviceState`, `IntermediateState`, `ExpertState`, and `MasterState` each implement different behavior for the character's actions and trigger the transition to the next state. `GameCharacter` delegates all calls to its current state. `Main` creates a hero and calls `operate()` to run through the progression.

**Output:**

<img src="screenshots/state.png" width="49%"> <img src="screenshots/state_1.png" width="49%">

[🔗 Source](tasks/src/main/java/state/)

---

### 20. Strategy

**Pattern:** Strategy - define a family of interchangeable algorithms and make them swappable at runtime.

**Task:** Implement a `Sorter` that can sort integer arrays using any of three strategies - Bubble Sort, Quick Sort, or Cycle Sort - and benchmark each strategy on both small and large arrays.

**What it does:** `SortStrategy` is the interface with a `sort(int[])` method. `BubbleSortStrategy`, `QuickSortStrategy`, and `CycleSortStrategy` are the concrete implementations. `Sorter` holds a strategy reference and delegates sorting to it. `Main` measures and prints the execution time for each combination of strategy and array size.

**Output:**

![screenshot](screenshots/strategy.png)

[🔗 Source](tasks/src/main/java/strategy/)

---

### 21. Template Method

**Pattern:** Template Method - define the skeleton of an algorithm in a base class and let subclasses fill in the steps.

**Task:** Define a `Game` abstract class with a `play(rounds)` template method that calls `initialize()`, `startPlay()`, and `endPlay()`. Implement a concrete `DiceGame` that fills in the dice-rolling logic.

**What it does:** `Game.play()` calls the three abstract hooks in sequence. `DiceGame` overrides each hook with dice-game-specific behavior (setting up players, rolling dice each round, announcing the winner). `Main` creates a `DiceGame` and plays three rounds.

**Output:**

![screenshot](screenshots/template.png)

[🔗 Source](tasks/src/main/java/template/)

---

### 22. Visitor

**Pattern:** Visitor - separate an algorithm from the object structure it operates on.

**Task:** Build a file system tree of directories and files, then apply two independent operations - total size calculation and file search by extension - without modifying the file system classes.

**What it does:** `FileSystemElement` declares `accept(FileSystemVisitor)`. `File` and `Directory` implement it. `SizeCalculatorVisitor` accumulates the total size in MB across all files. `SearchVisitor` collects all files matching a given extension. `Main` constructs a tree, runs both visitors, and prints the results.

**Output:**

![screenshot](screenshots/visitor.png)

[🔗 Source](tasks/src/main/java/visitor/)
