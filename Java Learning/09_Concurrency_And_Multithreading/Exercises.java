import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.LongAdder;

/**
 * Module 09: Self-Checking Concurrency Exercises.
 */
public class Exercises {
    // 1. Thread-safe high-contention counter using LongAdder (faster than AtomicLong under contention!)
    static long concurrentCount(int threads, int perThread) throws InterruptedException {
        LongAdder adder = new LongAdder();
        Thread[] arr = new Thread[threads];
        for (int i = 0; i < threads; i++) {
            arr[i] = Thread.ofVirtual().start(() -> {
                for (int j = 0; j < perThread; j++) adder.increment();
            });
        }
        for (Thread t : arr) t.join();
        return adder.sum();
    }

    // 2. Parallel sum of list segments using CompletableFuture
    static long parallelSum(List<Integer> numbers) throws Exception {
        int mid = numbers.size() / 2;
        try (ExecutorService pool = Executors.newFixedThreadPool(2)) {
            CompletableFuture<Long> left = CompletableFuture.supplyAsync(
                    () -> numbers.subList(0, mid).stream().mapToLong(Integer::longValue).sum(), pool);
            CompletableFuture<Long> right = CompletableFuture.supplyAsync(
                    () -> numbers.subList(mid, numbers.size()).stream().mapToLong(Integer::longValue).sum(), pool);
            return left.thenCombine(right, Long::sum).get();
        }
    }

    // 3. Deadlock-free bank transfer using consistent lock ordering by account id
    static class Account {
        final int id;
        long balance;
        Account(int id, long balance) { this.id = id; this.balance = balance; }
    }

    static void safeTransfer(Account from, Account to, long amount) {
        if (from.id == to.id) return;
        Account first = from.id < to.id ? from : to;
        Account second = from.id < to.id ? to : from;
        synchronized (first) {
            synchronized (second) {
                if (from.balance >= amount) {
                    from.balance -= amount;
                    to.balance += amount;
                }
            }
        }
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) throws Exception {
        check("concurrentCount (16 * 10000 == 160000)", concurrentCount(16, 10_000) == 160_000L);
        check("parallelSum(1..1000) == 500500",
                parallelSum(java.util.stream.IntStream.rangeClosed(1, 1000).boxed().toList()) == 500_500L);

        // Concurrent opposing transfers MUST conserve total money without deadlocking!
        Account a = new Account(1, 10_000);
        Account b = new Account(2, 10_000);
        Thread t1 = new Thread(() -> { for (int i = 0; i < 5_000; i++) safeTransfer(a, b, 1); });
        Thread t2 = new Thread(() -> { for (int i = 0; i < 5_000; i++) safeTransfer(b, a, 1); });
        t1.start(); t2.start(); t1.join(); t2.join();
        check("safeTransfer conserves total balance (no deadlock, no lost money)", a.balance + b.balance == 20_000);

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
