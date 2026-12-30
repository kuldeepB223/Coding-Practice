# Module 11 — Capstone Project: Concurrent Task Manager

This capstone combines concepts from **every single module** into one clean, testable Java 21 application:

| Module | Where It's Used in `TaskManagerApp.java` |
|--------|------------------------------------------|
| 01–03 Fundamentals & Strings | Input validation, string escaping/parsing, formatting |
| 04 OOP & Encapsulation | Clean Repository abstraction & Observer notifications |
| 05 Exceptions & Generics | Custom `TaskNotFoundException`, generic `Repository<ID, T>` |
| 06 Collections | `ConcurrentHashMap`, `SequencedCollection`, `Comparator` |
| 07 Modern Java 21 | `record Task`, `sealed interface TaskEvent`, exhaustive `switch`, Streams, `Optional`, `java.time.Instant` |
| 08 I/O & NIO.2 | UTF-8 CSV persistence & loading with `Files.newBufferedWriter`/`Files.lines` |
| 09 Concurrency | Virtual Threads + `CompletableFuture` async save & parallel reporting |
| 10 Design Patterns | Repository, Observer, Strategy (dynamic sorting/filtering) |

## Next-Level Extensions (Your Own Practice!)

1. Add an interactive CLI menu using `Scanner` (remember the newline rule from Module 01!).
2. Support tags (`Set<String>`) and filter by tag.
3. Implement undo/redo using `ArrayDeque<TaskEvent>` (Command / Memento pattern).
4. Persist as JSON instead of CSV (build a tiny JSON serializer or add Jackson with Maven/Gradle).
5. Build a REST API version later using **Spring Boot 3** on Java 21!
