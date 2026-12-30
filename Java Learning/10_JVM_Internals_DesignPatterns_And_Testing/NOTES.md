# Module 10 — JVM Internals, Reflection, SOLID & Design Patterns

## 1. JVM Architecture & Memory Areas

```text
┌─────────────────── JVM ────────────────────┐
│  ClassLoader Subsystem                     │
│  (Bootstrap → Platform → Application)      │
├────────────────────────────────────────────┤
│  Runtime Data Areas                        │
│   • Heap (shared): Young (Eden + S0/S1)    │
│                    + Old/Tenured Gen       │
│   • Metaspace (native mem): class metadata │
│   • Per-Thread: Stack frames, PC Register, │
│                 Native Method Stack        │
├────────────────────────────────────────────┤
│  Execution Engine                          │
│   • Interpreter + JIT Compiler (C1 / C2)   │
│   • Garbage Collector (G1 / ZGC / Parallel)│
└────────────────────────────────────────────┘
```

- **Parent Delegation Model:** Application ClassLoader delegates upward to Platform → Bootstrap first, preventing malicious spoofing of `java.lang.String`!
- **Garbage Collectors:**
  - **G1GC** (default in Java 21): Balanced throughput & predictable low pause times.
  - **ZGC** (`-XX:+UseZGC -XX:+ZGenerational`): Sub-millisecond pauses even on multi-terabyte heaps!
  - **Shenandoah:** Low-pause concurrent GC.
- **Common Java Memory Leaks (even with GC!):**
  1. Unbounded `static` collections / caches.
  2. Unclosed resources / streams / listeners not unregistered.
  3. `ThreadLocal` values not `.remove()`d in pooled threads.
  4. Mutable keys in `HashMap` / `HashSet`.

---

## 2. Reflection & Custom Annotations

- **Annotations** (`@Retention(RetentionPolicy.RUNTIME)`) attach metadata inspected at runtime by frameworks like **Spring**, **JUnit**, and **Jackson** via **Reflection**.
- Use reflection sparingly in application code (slower, bypasses compile-time checks, restricted by JPMS strong encapsulation).

---

## 3. SOLID Principles

- **S — Single Responsibility:** One reason to change per class.
- **O — Open/Closed:** Open for extension, closed for modification (via interfaces/polymorphism).
- **L — Liskov Substitution:** Subtypes must honor the parent's contract without surprises.
- **I — Interface Segregation:** Small, focused interfaces instead of bloated "god" interfaces.
- **D — Dependency Inversion:** Depend on abstractions (`interface`), not concrete implementations.

---

## 4. Essential GoF Design Patterns

- **Creational:** Singleton (`enum` singleton is safest!), Builder, Factory Method.
- **Structural:** Decorator (e.g., `BufferedReader(new FileReader(...))`), Adapter, Facade.
- **Behavioral:** Strategy (swappable algorithms), Observer (event pub-sub), Template Method.

---

## Files in This Module

1. [JvmMemoryAndGcDemo.java](JvmMemoryAndGcDemo.java) — Inspect ClassLoaders, Heap stats, active GC collectors, JVM flags.
2. [ReflectionAndAnnotationsDemo.java](ReflectionAndAnnotationsDemo.java) — Custom `@Benchmark` / `@TestCase` annotation + mini JUnit-style test runner!
3. [DesignPatternsAndSolidDemo.java](DesignPatternsAndSolidDemo.java) — Enum Singleton, Builder, Factory, Strategy, Observer, Decorator.
4. [Exercises.java](Exercises.java) — Self-checking exercises (custom `@Validate` annotation processor, Decorator chain, Builder validation).
