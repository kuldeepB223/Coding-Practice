# Java Interview Prep — Scratch to Senior

## Beginner & Core Java

**Q1. JDK vs JRE vs JVM?**
- **JVM** executes bytecode and manages GC; **JRE** = JVM + runtime libraries; **JDK** = JRE + compiler/dev tools (`javac`, `jstack`, `jshell`).

**Q2. Is Java pass-by-value or pass-by-reference?**
- **Always pass-by-value.** For objects, a copy of the reference is passed — mutating the object's fields affects the caller, reassigning the parameter does not.

**Q3. `==` vs `.equals()`?**
- `==` compares primitive values or object *references* (memory identity). `.equals()` compares logical *content* equality (when overridden).

**Q4. Why is `String` immutable in Java?**
- Thread safety, security (URLs, class names, credentials), safe String Pool sharing, and cached `hashCode()`.

**Q5. `String` vs `StringBuilder` vs `StringBuffer`?**
- `String` is immutable; `StringBuilder` is mutable & fast (non-synchronized, default); `StringBuffer` is mutable & synchronized.

**Q6. Explain the `equals()` / `hashCode()` contract.**
- Equal objects **must** return the same `hashCode()`. Unequal objects *may* collide. Overriding `equals()` without `hashCode()` breaks hash-based collections (`HashMap`, `HashSet`).

**Q7. Abstract class vs Interface?**
- Abstract classes express **IS-A** with single inheritance, state, and constructors. Interfaces express **CAN-DO** contracts with multiple implementation, constants, and `default`/`static`/`private` methods.

---

## Intermediate: Collections, Generics & Modern Java

**Q8. How does `HashMap` work internally (Java 8+)?**
- Bucket array (default 16, load factor 0.75). Index = `(n - 1) & hash(key)`. Collisions start as a linked list; when bucket size ≥ 8 and capacity ≥ 64, it **treeifies** to a Red-Black tree (O(log n) worst case).

**Q9. Why shouldn't you use mutable objects as `HashMap` keys?**
- Changing a field used in `hashCode()` after insertion makes future lookups hash to the wrong bucket — the entry becomes unreachable!

**Q10. Fail-Fast vs Fail-Safe iterators?**
- Fail-fast (`ArrayList`, `HashMap`) check `modCount` and throw `ConcurrentModificationException`. Fail-safe/weakly consistent (`ConcurrentHashMap`, `CopyOnWriteArrayList`) allow safe concurrent modifications.

**Q11. What is type erasure in Java Generics?**
- Generic type parameters exist only at compile time and are replaced with their bounds (`Object` by default) in bytecode for backward compatibility.

**Q12. Explain PECS.**
- **Producer `extends`, Consumer `super`**: read from `List<? extends T>`, write into `List<? super T>`.

**Q13. `Optional.orElse()` vs `Optional.orElseGet()`?**
- `orElse(val)` **always evaluates** `val` eagerly even when the `Optional` is non-empty. `orElseGet(supplier)` evaluates lazily only when empty.

**Q14. What are `record`s and `sealed` classes in Java 17–21?**
- `record` creates concise immutable data carriers. `sealed` restricts allowed subtypes (`permits ...`), enabling **exhaustive pattern matching** in Java 21 `switch` without `default`.

---

## Advanced: Concurrency & JVM Internals

**Q15. `volatile` vs `synchronized` vs `AtomicInteger`?**
- `volatile`: visibility + ordering only (**not** atomic compound ops like `count++`).
- `synchronized`: mutual exclusion + visibility via intrinsic monitor lock.
- `AtomicInteger`: lock-free atomicity + visibility via CPU **CAS** (Compare-And-Swap).

**Q16. What is a deadlock and how do you prevent it?**
- Circular wait where threads hold locks each other needs. Prevent by acquiring locks in a **global consistent order**, or using `ReentrantLock.tryLock(timeout)`.

**Q17. What are Java 21 Virtual Threads and when should you NOT use them?**
- Lightweight JVM-managed threads multiplexed onto carrier platform threads that unmount on blocking I/O — ideal for high-throughput **I/O-bound** apps. **Do not** use them for CPU-bound work (they don't add CPU cores) or pin them with blocking I/O inside `synchronized` blocks (use `ReentrantLock` in Java 21).

**Q18. How does JVM memory divide up?**
- **Heap** (shared: Young Gen = Eden + S0/S1; Old Gen), **Metaspace** (native memory for class metadata), and **per-thread** Stack, PC Register, and Native Method Stack.

**Q19. G1GC vs ZGC?**
- **G1GC** (default) divides the heap into regions for balanced throughput & predictable pauses. **ZGC** (generational in Java 21) targets **sub-millisecond** pauses on very large heaps.

**Q20. Can a Java application leak memory despite GC?**
- Yes! Any object still reachable from GC roots won't be collected — e.g., unbounded `static` caches, unclosed resources/listeners, `ThreadLocal` not cleared in thread pools, mutable `HashMap` keys.
