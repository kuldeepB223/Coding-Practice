# Module 05 — Exceptions, Generics, Enums & Nested Classes

## 1. Exception Hierarchy

```text
Throwable
 ├── Error               (JVM failures — OutOfMemoryError, StackOverflowError — don't catch!)
 └── Exception
      ├── RuntimeException   (Unchecked: NullPointerException, IllegalArgumentException, ...)
      └── Other Exceptions   (Checked: IOException, SQLException — compiler forces handle/declare)
```

- **Checked vs Unchecked:** Use **checked** for recoverable external failures the caller can meaningfully handle; use **unchecked** for programming errors / violated preconditions.
- **`try-with-resources` (Java 7+):** Automatically closes any `AutoCloseable` resource in reverse order — even if an exception is thrown! Suppressed exceptions are preserved via `getSuppressed()`.
- **Best practices:** Catch specific exceptions first, never swallow exceptions silently, wrap with context (`throw new AppException("msg", cause)`), validate inputs early.

---

## 2. Generics & Type Erasure

Generics give **compile-time type safety** without casts:

- **Type Erasure:** Generic type parameters (`<T>`) are checked at compile time and **erased** to their upper bound (`Object` by default) in bytecode.
  - Because of erasure, you **cannot** do `new T()`, `new T[10]`, or `obj instanceof List<String>`.
- **Bounded types:** `<T extends Comparable<T>>` restricts `T` to subtypes of `Comparable`.
- **Wildcards & PECS (Producer `extends`, Consumer `super`):**
  - `List<? extends Number>` — **Producer** (safe to **read** as `Number`, cannot add except `null`).
  - `List<? super Integer>` — **Consumer** (safe to **write** `Integer`, reads back only as `Object`).

---

## 3. Enums & Nested Classes

- **Enums:** Full classes with fixed singleton instances! Can have fields, private constructors, methods, and even abstract per-constant behavior.
- **Nested Classes (4 kinds):**
  1. **Static nested class** — does NOT hold a reference to outer instance (prefer this by default to avoid memory leaks!).
  2. **Inner (non-static) class** — holds an implicit reference to outer instance.
  3. **Local class** — defined inside a method.
  4. **Anonymous class** — unnamed one-off implementation (often replaced by lambdas for functional interfaces).

---

## Files in This Module

1. [ExceptionsDemo.java](ExceptionsDemo.java) — Checked/unchecked, custom exception, `try-with-resources` with suppressed exceptions, multi-catch.
2. [GenericsAndWildcardsDemo.java](GenericsAndWildcardsDemo.java) — Generic class/method, bounded types, PECS wildcards (`? extends` / `? super`).
3. [EnumsAndNestedClassesDemo.java](EnumsAndNestedClassesDemo.java) — Rich enums with behavior, `EnumSet`/`EnumMap`, static vs inner nested class.
4. [Exercises.java](Exercises.java) — Generic `Pair`/`Result` type, PECS copy helper, safe parser.
