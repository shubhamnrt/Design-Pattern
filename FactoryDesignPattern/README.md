# Factory Design Pattern

## Overview

The **Factory Design Pattern** is a **creational design pattern** that provides a way to create objects **without exposing the instantiation logic** to the client. Instead of instantiating objects directly using `new`, the client asks a **factory** to produce the object on its behalf.

It promotes **loose coupling** by separating the *process of creation* from the *use* of the created object.

> "Define an interface for creating an object, but let subclasses (or a factory class) decide which class to instantiate." — *Gang of Four*

---

## Intent

- Encapsulate object creation logic in a dedicated place.
- Decouple the client from concrete classes.
- Make it easy to add new product types without modifying client code (Open/Closed Principle).
- Centralize configuration, validation, and conditional construction.

---

## When to Use

Use the Factory pattern when:

- The exact type of object to create is **decided at runtime** (e.g., based on user input, config, or environment).
- You want to **hide the complexity** of object construction from the client.
- A class **cannot anticipate** the class of objects it must create.
- You want to provide a **library** where clients use products but don't know their concrete classes.
- You want to centralize creation logic for **consistency, validation, or caching**.
- You expect the set of product types to **grow over time**.

Common real-world examples:
- `java.util.Calendar.getInstance()`
- `java.text.NumberFormat.getInstance()`
- `javax.xml.parsers.DocumentBuilderFactory.newInstance()`
- Spring's `BeanFactory` / `ApplicationContext`
- JDBC's `DriverManager.getConnection()`

---

## Variants of the Factory Pattern

There are **three commonly discussed variants**. They are often confused but are distinct:

### 1. Simple Factory (a.k.a. Static Factory) — *Not a GoF pattern, but widely used*
A single class with a method (often `static`) that returns one of several possible products based on input.

- **Pros:** Simple, easy to implement.
- **Cons:** Violates Open/Closed Principle — adding a new product requires modifying the factory's `switch`/`if`.
- **This module's example uses this variant for clarity.**

### 2. Factory Method (GoF) — *True Factory Pattern*
Defines an interface (or abstract class) for creating an object, but lets **subclasses decide** which class to instantiate. Creation is deferred to subclasses.

```java
abstract class Dialog {
    abstract Button createButton();
    void render() {
        Button b = createButton();
        b.onClick();
    }
}
class WindowsDialog extends Dialog {
    Button createButton() { return new WindowsButton(); }
}
```

- **Pros:** Open/Closed compliant. Each subclass owns its creation logic.
- **Cons:** Requires creating a subclass per product family. More boilerplate.

### 3. Abstract Factory (GoF)
Provides an interface for creating **families of related or dependent objects** without specifying their concrete classes. A factory of factories.

```java
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
class MacFactory implements GUIFactory { ... }
class WindowsFactory implements GUIFactory { ... }
```

- **Pros:** Ensures product compatibility (e.g., MacButton + MacCheckbox always go together).
- **Cons:** Adding a new product *kind* (say `Slider`) requires updating every concrete factory.

---

## Structure

```
        ┌──────────────┐
        │   Client     │
        └──────┬───────┘
               │ asks for object
               ▼
        ┌──────────────────────┐
        │ NotificationFactory  │
        └──────┬───────────────┘
               │ returns
               ▼
        ┌──────────────┐
        │ Notification │ <<interface>>
        └──────▲───────┘
               │ implements
   ┌───────────┼────────────────┐
   │           │                │
┌──┴──┐    ┌──┴──┐         ┌────┴────┐
│Email│    │ SMS │         │  Push   │
└─────┘    └─────┘         └─────────┘
```

---

## Implementation in This Module

This example demonstrates a **Simple Factory** that creates different types of `Notification` based on a string channel.

### Files

| File | Role | Description |
|------|------|-------------|
| `Notification.java` | **Product Interface** | Contract that all notification types implement. |
| `EmailNotification.java` | **Concrete Product** | Sends an email-style notification. |
| `SmsNotification.java` | **Concrete Product** | Sends an SMS-style notification. |
| `PushNotification.java` | **Concrete Product** | Sends a push-style notification. |
| `NotificationFactory.java` | **Factory** | Decides which concrete `Notification` to instantiate based on input. |
| `Main.java` | **Client** | Uses the factory — never instantiates concrete products directly. |

### Key Implementation Nuances

1. **Programming to an interface, not an implementation** — `Main` declares variables as `Notification`, never as `EmailNotification`. This is the whole point of the pattern.

2. **Input validation in the factory** — `createNotification()` throws `IllegalArgumentException` on null/empty/unknown channels. Factories are the perfect place to enforce preconditions.

3. **Case-insensitive matching** — `channel.toUpperCase()` makes the factory tolerant of `"email"`, `"Email"`, `"EMAIL"`.

4. **`switch` over chained `if`** — Cleaner and slightly more efficient. Modern Java allows switch expressions for even cleaner code.

5. **No state in the factory** — `NotificationFactory` is stateless, so it's safe to share across threads. (If it held caches or configs, you'd need to think about thread safety.)

6. **Returns the abstraction (`Notification`)** — Never the concrete type. This prevents leaky abstractions.

---

## How to Run

From the `FactoryDesignPattern/src` directory:

```bash
javac *.java
java Main
```

### Expected Output

```
[EMAIL]: Your order has been shipped.
[SMS]: Your OTP is 482913.
[PUSH]: You have a new message.
```

---

## Comparison Table

| Aspect | Simple Factory | Factory Method | Abstract Factory |
|--------|---------------|----------------|------------------|
| **GoF Pattern?** | ❌ No | ✅ Yes | ✅ Yes |
| **Number of products per call** | One | One | A family (multiple) |
| **Extension mechanism** | Modify factory class | Create new subclass | Create new factory class |
| **Open/Closed compliance** | ❌ Violates | ✅ Compliant | ✅ Compliant |
| **Complexity** | Low | Medium | High |
| **Use when** | A few product types, rarely changing | Subclasses know what to create | Need consistent families of products |

---

## Real-World Nuances & Best Practices

### ✅ Do
- **Return the interface type**, never the concrete class — this preserves loose coupling.
- **Make factory methods descriptive** — `createWithDefaults()`, `fromConfig()`, `forUser()` beat overloaded `create()` methods.
- **Validate input early** in the factory — it's the single point of entry.
- **Combine with Singleton** when only one factory instance is needed (e.g., `FactoryClass.getInstance()`).
- **Use enums for keys** in production code instead of strings — `createNotification(Channel.EMAIL)` is type-safe and refactor-friendly.
- **Document supported product types** clearly in the factory's Javadoc.

### ❌ Don't
- Don't expose concrete types in factory return signatures.
- Don't put **business logic** in the factory — factories *create*, they don't *operate*.
- Don't return `null` for unknown types — throw an exception or return `Optional`.
- Don't use Simple Factory if products will be **added frequently** — switch to Factory Method.
- Don't confuse a factory with a builder — **factories choose a type; builders configure an instance**.

### ⚠️ Watch Out For
- **Reflection-based factories** (instantiating from class names) are powerful but harder to debug and slower.
- **Static factory methods** lose polymorphism — they cannot be overridden. Use instance methods when subclassing matters.
- **Factory + Singleton + lazy init** can introduce subtle thread-safety bugs (see double-checked locking).
- **Hidden coupling** — even though the client doesn't know concrete classes, the *factory* is tightly coupled to all of them. This is acceptable and expected.

---

## Static Factory Methods (Bonus)

A close cousin: instead of a separate factory class, the product class itself exposes static creation methods.

```java
public static Notification email() { return new EmailNotification(); }
public static Notification sms()   { return new SmsNotification(); }
```

Examples in the JDK:
- `List.of(...)`, `Set.of(...)`, `Map.of(...)`
- `Optional.of(...)`, `Optional.empty()`
- `Integer.valueOf(...)`
- `Path.of(...)`

**Advantages over constructors** (Effective Java, Item 1):
1. They have **names** — `BigInteger.probablePrime()` vs `new BigInteger(...)`.
2. They are **not required to create a new object** — enable caching/flyweight.
3. They can return **any subtype** of their return type.
4. The returned class **can vary** from call to call.
5. The class of the returned object **need not exist** when the factory class is written.

---

## Pros and Cons

### Pros
- **Decouples client from concrete classes.**
- Centralizes object creation — easier to maintain.
- Supports the **Open/Closed Principle** (especially Factory Method / Abstract Factory).
- Simplifies adding new product types.
- Enables caching, pooling, or returning different subclasses transparently.

### Cons
- Adds an extra layer of abstraction — may be overkill for simple cases.
- Simple Factory violates Open/Closed (must edit factory to add new types).
- Can lead to a proliferation of small factory classes (Abstract Factory).
- Harder for new developers to trace object creation through the indirection.

---

## Related Patterns

| Pattern | Relationship |
|---------|--------------|
| **Singleton** | Factories are often Singletons. |
| **Abstract Factory** | A higher-level Factory that produces related families of objects. |
| **Builder** | Builds complex objects step-by-step; Factory chooses *which* object to build. |
| **Prototype** | An alternative to Factory — clones an existing instance instead of constructing from scratch. |
| **Dependency Injection** | DI containers (Spring, Guice) are essentially sophisticated factories. |

---

## Summary

The Factory Pattern hides the `new` keyword behind an abstraction so the client doesn't care *which* concrete class it gets — only that it implements the required interface. Start with **Simple Factory** for clarity, graduate to **Factory Method** when subclasses should own creation, and reach for **Abstract Factory** when entire families of products must stay consistent.
