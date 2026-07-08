# Singleton Design Pattern

## Overview

The **Singleton Design Pattern** is a creational design pattern that ensures a class has only **one instance** and provides a **global point of access** to it. It is useful when exactly one object is needed to coordinate actions across the system.

## Intent

- Ensure that a class has only one instance.
- Provide a global access point to that instance.
- Control concurrent access to shared resources.

## When to Use

- Logging systems
- Configuration managers
- Database connection pools
- Cache managers
- Thread pools
- Driver objects (e.g., printer spoolers)

## Structure

The Singleton class:
1. Has a `private static` instance of itself.
2. Has a `private` constructor to prevent external instantiation.
3. Exposes a `public static` method (`getInstance()`) to return the single instance.

## Implementation in This Module

This example demonstrates a **thread-safe Singleton** using the **Double-Checked Locking** approach.

### Files

| File | Description |
|------|-------------|
| `Logger.java` | The Singleton class. Provides one global `Logger` instance using double-checked locking with the `volatile` keyword for thread safety. |
| `Main.java` | Demonstrates that calling `Logger.getInstance()` multiple times returns the same instance. |

### Key Implementation Details

- **`private static volatile Logger instance;`** — The `volatile` modifier ensures visibility of changes across threads.
- **`private Logger()`** — Prevents instantiation from outside the class.
- **Double-checked locking** — The instance is checked twice (outside and inside the `synchronized` block) for performance, so synchronization happens only during the first creation.

## How to Run

From the `SingletonDesignPattern/src` directory:

```bash
javac *.java
java Main
```

### Expected Output

```
[LOG]: Application started
[LOG]: Same instance used
Are both instances same? true
```

## Variations of Singleton

| Variation | Description |
|-----------|-------------|
| **Eager Initialization** | Instance created when the class is loaded. Simple but cannot handle exceptions. |
| **Lazy Initialization** | Instance created only when needed. Not thread-safe by default. |
| **Thread-safe (synchronized method)** | Simple but slower due to method-level locking. |
| **Double-Checked Locking** | Used here. Combines performance with thread safety. |
| **Bill Pugh Singleton (Static Inner Class)** | Lazy-loaded, thread-safe without synchronization overhead. |
| **Enum Singleton** | Simplest and safest against reflection and serialization attacks. |

## Pros and Cons

### Pros
- Controlled access to a single instance.
- Reduced memory footprint for shared resources.
- Global access point.

### Cons
- Difficult to unit test (hidden global state).
- Can introduce tight coupling.
- Violates the Single Responsibility Principle (manages both its lifecycle and business logic).
- Can mask poor design if overused.

## Related Patterns

- **Factory Pattern** — Singleton can be used internally by a Factory.
- **Facade Pattern** — Often implemented as a Singleton.
- **Builder Pattern** — Singletons can act as a registry of Builders.
