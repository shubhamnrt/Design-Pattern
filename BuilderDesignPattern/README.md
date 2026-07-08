# Builder Design Pattern

## Overview

The **Builder Design Pattern** is a **creational design pattern** that lets you construct **complex objects step-by-step**. The same construction process can create different representations, and the final object is typically **immutable**.

It is the go-to pattern when a class has many constructor parameters — especially when several are optional — and you want to avoid the dreaded **telescoping constructor anti-pattern** or the equally bad **JavaBean (setter-soup) anti-pattern**.

> "Separate the construction of a complex object from its representation so that the same construction process can create different representations." — *Gang of Four*

---

## Intent

- Construct a complex object **piece by piece** in a readable, fluent way.
- Avoid huge constructors with many parameters (`new Computer(cpu, ram, ssd, gpu, os, bt, wifi, ...)`).
- Produce **immutable** objects without sacrificing flexibility.
- Enforce **required vs. optional** parameters at compile time / construction time.
- Allow the same construction code to produce different final products.

---

## The Problems Builder Solves

### 1. Telescoping Constructor Anti-Pattern
```java
public Computer(String cpu, String ram) { ... }
public Computer(String cpu, String ram, String storage) { ... }
public Computer(String cpu, String ram, String storage, String gpu) { ... }
public Computer(String cpu, String ram, String storage, String gpu, String os) { ... }
```
- Hard to read at the call site (`new Computer("i5", "8GB", null, null, "Linux", false, true)`).
- Easy to swap arguments by mistake — type system can't help when many params share types.
- Doesn't scale: each new optional field forces another constructor overload.

### 2. JavaBean Anti-Pattern (Setter Soup)
```java
Computer c = new Computer();
c.setCpu("i5");
c.setRam("8GB");
```
- Object is **in an inconsistent state** between calls.
- Cannot be made **immutable** (setters defeat the purpose).
- Easy to forget required fields.
- Thread-unsafe during construction.

### Builder solves both
```java
Computer c = new Computer.Builder("i5", "8GB")
        .storage("1TB SSD")
        .gpu("RTX 4070")
        .build();
```
✅ Readable. ✅ Required fields enforced. ✅ Immutable result. ✅ Easy to extend.

---

## When to Use

Use the Builder pattern when:

- A class has **4+ parameters**, especially with many optional ones.
- You want **immutable** objects (`final` fields, no setters).
- The construction process should be **independent** of the parts that make up the object.
- The same construction logic must produce **different representations** (e.g., XML vs. JSON exporters).
- You need **step-by-step validation** during construction.
- You want a fluent, readable API for object creation.

Common real-world examples:
- `StringBuilder` / `StringBuffer`
- `java.lang.ProcessBuilder`
- `java.net.http.HttpRequest.newBuilder()`
- `Stream.builder()`
- Lombok's `@Builder` annotation
- Lombok's `@SuperBuilder`
- AssertJ / Mockito fluent APIs
- SQL query builders (e.g., jOOQ, QueryDSL)

---

## Variants of the Builder Pattern

There are **three commonly used variants**:

### 1. Classic GoF Builder (with Director)
A separate **Director** class orchestrates the building steps. The Builder is just a passive collector.

```java
class CarDirector {
    public Car buildSportsCar(CarBuilder b) {
        return b.setEngine("V8").setSeats(2).setRoof("convertible").build();
    }
}
```

- **Pros:** Reusable construction sequences. Builder swappable without changing the recipe.
- **Cons:** Heavier — extra class. Rarely seen in modern Java.

### 2. Fluent Builder (Effective Java / Modern Java) — *most common today*
The Builder is a **static nested class** inside the product. The client drives the steps directly.

- **Pros:** Concise, idiomatic, IDE-friendly.
- **Cons:** Client owns the build sequence; no enforced order.
- **This module's example uses this variant.**

### 3. Step Builder (a.k.a. Staged Builder)
Each step returns a **different interface** that only exposes the next valid method. Compile-time guarantee of mandatory order.

```java
Computer c = ComputerBuilder.newBuilder()
    .cpu("i5")          // returns RamStep
    .ram("8GB")         // returns OptionalsStep
    .storage("1TB")     // returns OptionalsStep
    .build();
```

- **Pros:** Impossible to misuse — the type system enforces the recipe.
- **Cons:** Lots of interfaces. Verbose. Overkill unless ordering really matters.

---

## Structure

```
            ┌─────────────────┐
            │     Client      │
            └────────┬────────┘
                     │ uses
                     ▼
            ┌─────────────────────────┐
            │     Computer.Builder    │   <<static nested>>
            │  + storage(...)         │
            │  + gpu(...)             │
            │  + bluetoothEnabled(..) │
            │  + build(): Computer    │
            └────────┬────────────────┘
                     │ produces
                     ▼
            ┌─────────────────┐
            │    Computer     │   <<immutable>>
            │  - cpu          │
            │  - ram          │
            │  - storage      │
            │  - gpu          │
            │  - os           │
            └─────────────────┘
```

---

## Implementation in This Module

This example uses the **Fluent Builder** variant — the most idiomatic in modern Java — to build a `Computer` object that may have many optional components.

### Files

| File | Role | Description |
|------|------|-------------|
| `Computer.java` | **Product + Builder** | Immutable `Computer` class with a static nested `Builder`. The builder's constructor takes required fields; setter-style methods configure optional fields fluently. |
| `Main.java` | **Client** | Builds three different computers (basic laptop, gaming rig, macOS workstation) using the same Builder API. |

### Key Implementation Nuances

1. **Required fields in the Builder's constructor** — `cpu` and `ram` are mandatory, enforced at builder instantiation. No way to forget them.

2. **Defaults for optional fields** — `storage`, `gpu`, `operatingSystem`, etc. have sensible defaults declared in the Builder. Callers override only what they care about.

3. **Fluent setters return `this`** — Every configuration method returns the `Builder` itself, enabling chaining: `.storage(...).gpu(...).build()`.

4. **Private product constructor** — `Computer` has a `private` constructor that takes the `Builder`. Clients **cannot bypass the Builder**.

5. **Immutability** — All `Computer` fields are `final`. There are no setters. Once built, a `Computer` cannot change.

6. **Validation in the Builder, not the Product** — Throw `IllegalArgumentException` for invalid required fields in the Builder constructor. The Product trusts the Builder.

7. **`build()` returns the Product** — The terminal call assembles and returns the final immutable instance.

8. **Static nested class (not inner)** — `Builder` is `static`. An inner (non-static) class would hold an implicit reference to an enclosing `Computer`, defeating the point.

---

## How to Run

From the `BuilderDesignPattern/src` directory:

```bash
javac *.java
java Main
```

### Expected Output

```
Basic Laptop:
Computer {
  cpu='Intel i5',
  ram='8GB',
  storage='256GB SSD',
  gpu='Integrated',
  operatingSystem='Linux',
  bluetoothEnabled=false,
  wifiEnabled=true
}

Gaming Rig:
Computer {
  cpu='AMD Ryzen 9 7950X',
  ram='32GB DDR5',
  storage='2TB NVMe SSD',
  gpu='NVIDIA RTX 4090',
  operatingSystem='Windows 11',
  bluetoothEnabled=true,
  wifiEnabled=true
}

Workstation:
Computer {
  cpu='Apple M3 Max',
  ram='64GB Unified',
  storage='4TB SSD',
  gpu='Integrated',
  operatingSystem='macOS Sonoma',
  bluetoothEnabled=true,
  wifiEnabled=true
}
```

---

## Comparison Table

| Aspect | Telescoping Ctor | JavaBean (setters) | Fluent Builder | Step Builder |
|--------|-----------------|--------------------|----------------|--------------|
| **Readability at call site** | ❌ Poor | ⚠️ Verbose | ✅ Excellent | ✅ Excellent |
| **Immutability** | ✅ Yes | ❌ No | ✅ Yes | ✅ Yes |
| **Required fields enforced** | ⚠️ At runtime only | ❌ No | ✅ At builder ctor | ✅ At compile time |
| **Optional fields** | ❌ Each adds a ctor | ✅ Easy | ✅ Easy | ✅ Easy |
| **Thread safety during build** | ✅ N/A | ❌ Inconsistent | ✅ Builder is single-thread | ✅ Same |
| **Boilerplate** | Low | Low | Medium | High |

---

## Real-World Nuances & Best Practices

### ✅ Do
- **Make required fields constructor parameters of the Builder.** This is the cleanest way to enforce "must-have" inputs at compile time.
- **Make the product class immutable** — `final` fields, no setters. The Builder is the *only* way to construct it.
- **Use `static` nested Builder** — never a non-static inner class.
- **Provide sensible defaults** in the Builder for optional fields.
- **Validate in `build()`** for cross-field invariants (e.g., "if `bluetoothEnabled`, then `wifiEnabled` must be true").
- **Return `this`** from every setter — keep the chain alive.
- **Use Lombok's `@Builder` / `@SuperBuilder`** in production Java code to eliminate boilerplate.
- **Consider Records + Builder** in Java 14+ — records give you immutability for free; the Builder gives you the fluent API.
- **Name methods after the field** (`storage(...)`) rather than `setStorage(...)` — `set` implies mutation.

### ❌ Don't
- Don't make the Builder reuse the same instance across `build()` calls if the product is mutable.
- Don't expose the product's constructor publicly — the Builder must be the only path.
- Don't put **business logic** in the Builder. Builders construct; they don't operate.
- Don't allow `null` for required fields silently — fail fast.
- Don't confuse Builder with Factory: **Factory chooses a type; Builder configures an instance**.
- Don't use Builder for objects with 1–3 parameters — it's overkill.

### ⚠️ Watch Out For
- **Inheritance + Builder is tricky.** Use the *curiously recurring generic Builder* pattern or Lombok's `@SuperBuilder` to handle subclassing cleanly.
- **Reusable Builders** can leak state if not reset. Prefer one Builder per Product.
- **Thread safety** — Builders are typically *not* thread-safe. Don't share a Builder across threads mid-construction.
- **Mandatory ordering** — Fluent Builder doesn't enforce order. Use Step Builder if ordering matters.
- **Mutable parts of the product** (e.g., a `List` field) — defensively copy them in the product's constructor or use `List.copyOf(...)`.

---

## Builder vs. Factory — Important Distinction

| Aspect | Factory | Builder |
|--------|---------|---------|
| **What it decides** | *Which* concrete class to create | *How* to configure one specific class |
| **Number of params** | Few — usually 0–2 | Many — often 5+ |
| **Returns** | Product (one of several types) | Product (one configured instance) |
| **Use when** | Type is determined at runtime | Object has many optional fields |
| **JDK example** | `Calendar.getInstance()` | `StringBuilder`, `HttpRequest.newBuilder()` |

They are often combined — e.g., a Factory might internally use Builders.

---

## Pros and Cons

### Pros
- Eliminates telescoping constructors.
- Enables **immutable** products with rich optional configuration.
- Readable, **self-documenting** call sites.
- Each builder method has a meaningful name.
- Encourages **fail-fast validation**.
- Same Builder code can produce **different representations** (with multiple `build()` methods or Director).
- Easy to **extend** without breaking existing client code.

### Cons
- More boilerplate than a plain constructor (mitigated by Lombok's `@Builder`).
- Doubles the number of classes (Product + Builder).
- Easy to forget required fields if they aren't in the Builder's constructor.
- Slightly more memory — Builder is an intermediate object.
- Inheritance with Builders is non-trivial.

---

## Related Patterns

| Pattern | Relationship |
|---------|--------------|
| **Factory Method** | Factory *chooses* a type; Builder *configures* one. Often used together. |
| **Abstract Factory** | Could return Builders for product families. |
| **Prototype** | Alternative for complex construction — clones instead of building. |
| **Fluent Interface** | Builder is the most common application of a Fluent Interface. |
| **Composite** | Builders often construct composite trees step-by-step. |
| **Step Builder** | A type-safe variant of Builder using interface chaining. |

---

## Bonus: Lombok `@Builder`

In production Java, you rarely write Builders by hand. Lombok generates the entire thing:

```java
@Builder
public class Computer {
    private final String cpu;
    private final String ram;
    private final String storage;
    private final String gpu;
}

Computer c = Computer.builder()
    .cpu("i5").ram("8GB").storage("1TB").build();
```

For inheritance, use `@SuperBuilder`. For required fields, combine `@Builder` with `@NonNull`.

---

## Summary

The Builder pattern trades a little boilerplate for **massive readability and safety** when constructing complex, immutable objects. Use it whenever you find yourself writing constructors with more than ~4 parameters or reaching for setters on what should be an immutable type. In modern Java, prefer the **Fluent Builder** as a `static` nested class; reach for **Step Builder** only when compile-time ordering really matters; and let **Lombok's `@Builder`** save you the typing once you're comfortable with the pattern.
