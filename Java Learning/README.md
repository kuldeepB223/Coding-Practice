# Java Learning: Scratch to Advanced (Java 21 LTS)

A complete, self-contained, hands-on Java curriculum designed for daily practice. Every module includes:

- **`NOTES.md`** — Deep, structured explanations, diagrams, mental models, tables, and common pitfalls.
- **Runnable `.java` demos** — Clean, well-commented Java 21 programs requiring **zero external libraries** and **zero preview flags**.
- **`Exercises.java`** — Self-checking coding challenges (run the file and it grades your solutions automatically with clear PASS/FAIL output!).

> **Verified environment:** Java 21 LTS (`java 21.0.4` / `javac 21.0.4`).

---

## How to Run Any Lesson

From inside any module directory, use either method:

```powershell
# Method 1: Quick run (Java 11+ single-file source launcher)
java VariablesAndTypes.java

# Method 2: Classic compile + execute
javac VariablesAndTypes.java
java VariablesAndTypes
```

To verify the **entire** curriculum compiles and runs cleanly:

```powershell
.\verify_all.ps1
```

---

## Full Roadmap & Progress Tracker

| # | Module | Key Topics | Level | Done? |
|---|--------|------------|-------|-------|
| 01 | [01_Fundamentals](01_Fundamentals/NOTES.md) | JVM/JRE/JDK, primitives, casting, overflow, operators, I/O, String intro | Beginner | [ ] |
| 02 | [02_ControlFlow_And_Methods](02_ControlFlow_And_Methods/NOTES.md) | Conditionals, modern `switch` expressions, loops, methods, pass-by-value, recursion | Beginner | [ ] |
| 03 | [03_Arrays_And_Strings](03_Arrays_And_Strings/NOTES.md) | 1D/2D/jagged arrays, String Pool, immutability, `StringBuilder`, text blocks, Regex | Beginner | [ ] |
| 04 | [04_OOP_Foundations](04_OOP_Foundations/NOTES.md) | Encapsulation, constructors, inheritance, polymorphism, interfaces, `Object` contract | Core | [ ] |
| 05 | [05_Exceptions_And_Generics](05_Exceptions_And_Generics/NOTES.md) | Exception hierarchy, try-with-resources, custom exceptions, generics, wildcards, enums, nested classes | Core | [ ] |
| 06 | [06_Collections_Framework](06_Collections_Framework/NOTES.md) | List/Set/Queue/Deque/Map, `HashMap` internals, `Comparable`/`Comparator`, Sequenced Collections, LRU Cache | Core–Int | [ ] |
| 07 | [07_Functional_Streams_And_Modern_Java](07_Functional_Streams_And_Modern_Java/NOTES.md) | Lambdas, `Optional`, Streams & Collectors, `java.time`, Records, Sealed Classes, Pattern Matching | Modern | [ ] |
| 08 | [08_IO_NIO_And_Serialization](08_IO_NIO_And_Serialization/NOTES.md) | Byte/char streams, buffering, NIO.2 `Path`/`Files`, directory walking, serialization, UTF-8 | Intermediate | [ ] |
| 09 | [09_Concurrency_And_Multithreading](09_Concurrency_And_Multithreading/NOTES.md) | Thread lifecycle, JMM, `synchronized`, `volatile`, Locks, Atomics, `ExecutorService`, `CompletableFuture`, Virtual Threads | Advanced | [ ] |
| 10 | [10_JVM_Internals_DesignPatterns_And_Testing](10_JVM_Internals_DesignPatterns_And_Testing/NOTES.md) | ClassLoaders, Heap/Stack/Metaspace, GC (G1/ZGC), Reflection, Annotations, SOLID, GoF patterns | Senior | [ ] |
| 11 | [11_Capstone_TaskManager](11_Capstone_TaskManager/NOTES.md) | End-to-end Task Manager integrating OOP, Records, Sealed types, Generics, Streams, NIO.2, Async & Patterns | Capstone | [ ] |

### Reference Guides

- **[CHEAT_SHEET.md](CHEAT_SHEET.md)** — Quick-lookup syntax, primitives, Big-O table, access modifiers, and Java 8–21 timeline.
- **[INTERVIEW_PREP.md](INTERVIEW_PREP.md)** — Curated Q&A from Junior fundamentals to Senior JVM & concurrency deep dives.
- **[verify_all.ps1](verify_all.ps1)** — Automated compile-and-run test runner for all Java files.

---

## Suggested Daily Study Loop

1. **Read** the module's `NOTES.md` (focus on the *why* and mental models, not just syntax).
2. **Run** each demo `.java` file and read its output side-by-side with the source code.
3. **Break & tweak** one line in each demo to confirm your intuition.
4. **Solve** `Exercises.java` (try implementing methods from scratch before reading the solution!).
5. **Check off** the module in the table above.
6. **Review** the corresponding section in `INTERVIEW_PREP.md`.

### Recommended Pacing (6–8 Weeks, ~1 hr/day)

- **Week 1:** Modules 01–02 (Syntax, memory basics, control flow, recursion)
- **Week 2:** Module 03 + first half of 04 (Arrays, Strings, Classes & Encapsulation)
- **Week 3:** Rest of 04 + Module 05 (OOP pillars, Exceptions, Generics, Enums)
- **Week 4:** Module 06 (Collections Framework internals + LRU cache)
- **Week 5:** Module 07 (Lambdas, Streams, `Optional`, `java.time`, Java 21 features)
- **Week 6:** Module 08 + start Module 09 (I/O, NIO.2, Threads & Synchronization)
- **Week 7:** Finish Module 09 + Module 10 (CompletableFuture, Virtual Threads, JVM, Design Patterns)
- **Week 8:** Module 11 Capstone + `INTERVIEW_PREP.md` review
