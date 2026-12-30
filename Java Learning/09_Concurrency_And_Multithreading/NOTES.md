# Module 09 — Concurrency, Multithreading & Virtual Threads (Java 21)

## 1. Concurrency vs Parallelism & Thread Lifecycle

- **Concurrency:** Structuring tasks to make overlapping progress (e.g., handling 10,000 I/O requests on 4 cores).
- **Parallelism:** Literally executing multiple tasks at the same instant across multiple CPU cores.
- **Thread states:** `NEW` → `RUNNABLE` → (`BLOCKED` / `WAITING` / `TIMED_WAITING`) → `TERMINATED`.
- Always call **`thread.start()`** (spawns a new thread), **never `thread.run()`** (runs on current thread!).

---

## 2. Java Memory Model (JMM) & Visibility

Without synchronization, CPU caches and instruction reordering can cause one thread to **never see** another thread's writes!

- **`volatile`:** Guarantees **visibility** and prevents instruction reordering (happens-before edge), but **NOT atomicity** (`volatile count++` is still a race condition!).
- **`synchronized`:** Intrinsic monitor lock — guarantees **both mutual exclusion AND visibility**.
- **`ReentrantLock`:** Explicit lock with `tryLock()`, fairness option, interruptible wait, multiple `Condition`s. Always unlock inside `finally`!
- **`AtomicInteger` / `AtomicReference`:** Lock-free atomic updates using CPU **CAS (Compare-And-Swap)**.

---

## 3. Deadlock & Prevention

Four necessary conditions (Coffman): Mutual Exclusion, Hold-and-Wait, No Preemption, **Circular Wait**.
- **Easiest fix:** Always acquire multiple locks in a **consistent global order** (or use `tryLock` with timeout).

---

## 4. High-Level Concurrency (`java.util.concurrent`)

- **`ExecutorService`:** Manages thread pools (`newFixedThreadPool`, `newVirtualThreadPerTaskExecutor`). Always shut down cleanly (Java 19+ implements `AutoCloseable`!).
- **`CompletableFuture`:** Non-blocking async pipelines (`supplyAsync`, `thenApply`, `thenCompose`, `thenCombine`, `allOf`, `exceptionally`).
- **Synchronizers:** `CountDownLatch`, `CyclicBarrier`, `Semaphore`.
- **Concurrent collections:** `ConcurrentHashMap` (lock-free reads, per-bin locking, **no null keys/values**), `BlockingQueue` (producer-consumer), `CopyOnWriteArrayList` (read-heavy).

---

## 5. Java 21 Virtual Threads (Project Loom!)

- Traditional **Platform Threads** wrap OS threads (~1 MB stack each, expensive context switches → thousands max).
- **Virtual Threads** are ultra-lightweight JVM-managed threads multiplexed onto a small pool of carrier platform threads.
  - When a virtual thread blocks on I/O or `Thread.sleep()`, the JVM **unmounts** it so the carrier thread serves other tasks!
  - You can comfortably spawn **100,000+ virtual threads** with simple synchronous-looking code!
  - **Best for:** High-throughput I/O-bound workloads (HTTP calls, DB queries, file I/O). **NOT** for CPU-bound crunching.
  - **Pitfall (Java 21):** Avoid long blocking I/O inside `synchronized` blocks (causes *pinning* to the carrier thread); prefer `ReentrantLock`!

---

## Files in This Module

1. [ThreadsAndSyncDemo.java](ThreadsAndSyncDemo.java) — Race condition proof vs `synchronized` vs `AtomicInteger`, `volatile` visibility.
2. [ExecutorsAndCompletableFutureDemo.java](ExecutorsAndCompletableFutureDemo.java) — `ExecutorService` (`try-with-resources`), `CompletableFuture` composition & error handling.
3. [ConcurrentCollectionsAndSyncToolsDemo.java](ConcurrentCollectionsAndSyncToolsDemo.java) — `ConcurrentHashMap`, `ArrayBlockingQueue` producer-consumer, `CountDownLatch`, `Semaphore`.
4. [VirtualThreadsDemo.java](VirtualThreadsDemo.java) — Running **5,000 concurrent virtual threads** in milliseconds with Java 21 `Executors.newVirtualThreadPerTaskExecutor()`.
5. [Exercises.java](Exercises.java) — Thread-safe counter, bounded producer-consumer, parallel sum with `CompletableFuture`.
