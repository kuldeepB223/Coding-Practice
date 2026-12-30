# Module 07 — Functional Programming, Streams & Modern Java (8 → 21)

## 1. Lambdas & Functional Interfaces

A **functional interface** (`@FunctionalInterface`) has **exactly one abstract method** (e.g., `Predicate`, `Function`, `Consumer`, `Supplier`).

**Method References** are shorthand for simple lambdas:
- Static: `Integer::parseInt` (`s -> Integer.parseInt(s)`)
- Instance (bound): `System.out::println`
- Instance (unbound): `String::toUpperCase` (`s -> s.toUpperCase()`)
- Constructor: `ArrayList::new`

> Variables captured by a lambda must be **final or effectively final** (never reassigned).

---

## 2. `Optional<T>` Best Practices

- Use `Optional` as a **method return type** when absence is normal.
- **Avoid** using `Optional` for fields, method parameters, or `List<Optional<T>>`.
- **Never** call `.get()` blindly — use `.orElse()`, `.orElseGet()` (lazy!), `.orElseThrow()`, `.map()`, `.flatMap()`, or `.ifPresentOrElse()`.
- **Subtle trap:** `opt.orElse(expensiveCall())` **always executes** `expensiveCall()` even when `opt` is present! Use `opt.orElseGet(() -> expensiveCall())`.

---

## 3. Streams API

A Stream is a **lazy, single-use** pipeline (NOT a data structure):

```text
Source ──> Intermediate Ops (lazy: filter, map, flatMap, sorted, distinct) ──> Terminal Op (collect, toList, reduce, count, findFirst)
```

- **Nothing runs** until a terminal operation is invoked!
- **Parallel streams** (`parallelStream()`): Only use for CPU-heavy work on large splittable sources with **zero shared mutable state**.

---

## 4. `java.time` Date-Time API (Replacing Legacy `Date`/`Calendar`)

All `java.time` classes are **immutable and thread-safe**:
- `LocalDate`, `LocalTime`, `LocalDateTime` — without timezone
- `Instant` — UTC machine timestamp (epoch nanos)
- `ZonedDateTime` — human date/time + timezone (handles DST!)
- `Duration` (time-based: hours/sec/ms) vs `Period` (date-based: years/months/days)

---

## 5. Modern Java 16–21 Highlights

- **`record`** (Java 16): Concise immutable data carrier with auto-generated constructor, accessors, `equals`, `hashCode`, `toString`. Supports compact constructors for validation!
- **`sealed` classes/interfaces** (Java 17): Restrict which subtypes may extend/implement them (`permits ...`), enabling **exhaustive pattern matching**!
- **Pattern Matching for `switch`** & **Record Patterns** (Java 21): Deconstruct records and match types with `when` guards directly in `switch`, with **compile-time exhaustiveness checking**!

---

## Files in This Module

1. [LambdasAndOptionalDemo.java](LambdasAndOptionalDemo.java) — Functional interfaces, composition, method refs, `Optional` (`orElse` vs `orElseGet`).
2. [StreamsAndCollectorsDemo.java](StreamsAndCollectorsDemo.java) — `filter`/`map`/`flatMap`/`reduce`, `groupingBy`, `partitioningBy`, `teeing`, lazy evaluation proof.
3. [DateTimeApiDemo.java](DateTimeApiDemo.java) — `LocalDate`, `ZonedDateTime`, `Instant`, `Period`, `Duration`, `DateTimeFormatter`.
4. [ModernJava21FeaturesDemo.java](ModernJava21FeaturesDemo.java) — `record` with compact constructor, `sealed interface`, exhaustive `switch` + record patterns + `when` guards!
5. [Exercises.java](Exercises.java) — Stream pipeline & Java 21 pattern matching exercises.
