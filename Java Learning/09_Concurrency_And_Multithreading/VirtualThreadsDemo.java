import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

/**
 * Module 09: Java 21 Virtual Threads (Project Loom).
 * Runs 5,000 concurrent blocking tasks effortlessly — something that would exhaust OS threads
 * with traditional platform thread pools!
 */
public class VirtualThreadsDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Creating a Single Virtual Thread ===");
        Thread vt = Thread.ofVirtual().name("my-vthread").start(() ->
                System.out.println("Running on: " + Thread.currentThread() + " | isVirtual=" + Thread.currentThread().isVirtual())
        );
        vt.join();

        System.out.println("\n=== 2. Running 5,000 Concurrent Simulated I/O Tasks ===");
        int taskCount = 5_000;
        AtomicInteger completed = new AtomicInteger();
        Instant start = Instant.now();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, taskCount).forEach(i -> executor.submit(() -> {
                try {
                    Thread.sleep(Duration.ofMillis(100)); // simulated I/O — virtual thread unmounts cleanly!
                    completed.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }));
        } // waits for all 5,000 virtual threads to complete

        long elapsedMs = Duration.between(start, Instant.now()).toMillis();
        System.out.printf("Completed %d/%d tasks in %d ms! (Sequential would take ~500,000 ms)%n",
                completed.get(), taskCount, elapsedMs);
    }
}
