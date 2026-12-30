# Java 21 Quick-Reference Cheat Sheet

## 1. Primitive Types

| Type | Size | Default (field) | Range / Example |
|------|------|-----------------|-----------------|
| `byte` | 8-bit | `0` | -128 to 127 |
| `short` | 16-bit | `0` | -32,768 to 32,767 |
| `int` | 32-bit | `0` | -2³¹ to 2³¹-1 (~±2.14B) |
| `long` | 64-bit | `0L` | -2⁶³ to 2⁶³-1 (`100_000L`) |
| `float` | 32-bit | `0.0f` | IEEE 754 ~6–7 digits (`3.14f`) |
| `double` | 64-bit | `0.0d` | IEEE 754 ~15–16 digits (`3.14159`) |
| `char` | 16-bit | `'\u0000'` | UTF-16 code unit (`'A'`, `0`–`65535`) |
| `boolean` | ~1-bit (JVM-dep.) | `false` | `true` / `false` |

> Local variables have **no default value** — you must initialize them before reading.

---

## 2. Access Modifiers

| Modifier | Same Class | Same Package | Subclass (other pkg) | Everywhere |
|----------|------------|--------------|----------------------|------------|
| `private` | Yes | No | No | No |
| *(package-private)* | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes* | No |
| `public` | Yes | Yes | Yes | Yes |

\* In another package, a subclass can access inherited `protected` members only through a reference of its own subtype (or `this`/`super`).

---

## 3. Collections Big-O Complexity

| Collection | `get`/lookup | `add`/insert | `remove` | Ordered? | Nulls? |
|------------|--------------|--------------|----------|----------|--------|
| `ArrayList` | O(1) by index | O(1) amort. end / O(n) mid | O(n) | Insertion | Yes |
| `LinkedList` | O(n) by index | O(1) ends | O(1) ends / O(n) val | Insertion | Yes |
| `HashSet` | O(1) avg | O(1) avg | O(1) avg | No | 1 null |
| `LinkedHashSet` | O(1) avg | O(1) avg | O(1) avg | Insertion | 1 null |
| `TreeSet` | O(log n) | O(log n) | O(log n) | Sorted | No* |
| `PriorityQueue` | O(1) peek | O(log n) | O(log n) poll | Heap | No |
| `ArrayDeque` | O(1) ends | O(1) amort. ends | O(1) ends | FIFO/LIFO | No |
| `HashMap` | O(1) avg | O(1) avg | O(1) avg | No | 1 null key |
| `LinkedHashMap` | O(1) avg | O(1) avg | O(1) avg | Insertion/Access | 1 null key |
| `TreeMap` | O(log n) | O(log n) | O(log n) | Sorted by key | No null key* |
| `ConcurrentHashMap` | O(1) avg | O(1) avg | O(1) avg | No | **No null k/v** |

\* Unless a custom `Comparator` explicitly handles `null`.

---

## 4. Functional Interfaces (`java.util.function`)

| Interface | Signature | Use Case |
|-----------|-----------|----------|
| `Predicate<T>` | `T -> boolean` | Filtering (`filter`) |
| `Function<T, R>` | `T -> R` | Transforming (`map`) |
| `Consumer<T>` | `T -> void` | Side effects (`forEach`) |
| `Supplier<T>` | `() -> T` | Lazy creation (`orElseGet`) |
| `UnaryOperator<T>` | `T -> T` | Same-type transform |
| `BinaryOperator<T>` | `(T, T) -> T` | Folding/reducing (`reduce`) |
| `BiFunction<T, U, R>` | `(T, U) -> R` | Two-arg transform (`Map.merge`) |

---

## 5. Key Java Evolution Timeline (8 → 21)

- **Java 8 (2014):** Lambdas, Streams API, `Optional`, `java.time`, default interface methods, `CompletableFuture`.
- **Java 9 (2017):** Modules (JPMS), `List.of()` / `Set.of()` / `Map.of()`, private interface methods, JShell.
- **Java 10 (2018):** Local variable type inference (`var`).
- **Java 11 LTS (2018):** Single-file source launch (`java File.java`), `HttpClient`, `String.isBlank/strip/repeat/lines`, `Files.readString`.
- **Java 14 (2020):** `switch` expressions (`case X -> ...`).
- **Java 15 (2020):** Text blocks (`"""..."""`).
- **Java 16 (2021):** `record`, Pattern Matching for `instanceof`, `Stream.toList()`.
- **Java 17 LTS (2021):** `sealed` classes/interfaces, stronger JDK encapsulation.
- **Java 21 LTS (2023):** **Virtual Threads**, Pattern Matching for `switch`, Record Patterns, **Sequenced Collections** (`getFirst`/`getLast`/`reversed`), generational ZGC.

---

## 6. Classic Java Gotchas

1. **`==` vs `.equals()`:** Use `.equals()` for `String` and objects (or `Objects.equals(a, b)` for null safety).
2. **`Integer` cache:** `-128` to `127` are cached, so `Integer.valueOf(100) == Integer.valueOf(100)` is `true`, while `200 == 200` is `false`!
3. **Floating-point money:** Never use `double`/`float` for currency — use `BigDecimal` (constructed from `String`, e.g., `new BigDecimal("0.1")`).
4. **Java is always pass-by-value:** Object references are copied by value. You can mutate the object inside a method, but reassigning the parameter won't change the caller's variable.
5. **Modifying a collection during `for-each`:** Throws `ConcurrentModificationException` — use `Iterator.remove()` or `removeIf()`.
6. **Overriding `equals()` without `hashCode()`:** Breaks `HashMap` / `HashSet` contracts silently!
7. **Empty `catch` blocks:** Never swallow exceptions silently. Log, wrap with context, or rethrow.
8. **`ThreadLocal` / Virtual Threads:** Don't pin virtual threads with long blocking `synchronized` I/O in Java 21 (use `ReentrantLock` when blocking inside critical sections).
9. **Double-checked locking without `volatile`:** Broken due to instruction reordering! Always mark the instance field `volatile` (or prefer the Bill Pugh holder / `enum` singleton).
10. **Calling `run()` instead of `start()`:** `thread.run()` executes synchronously on the **current** thread!
