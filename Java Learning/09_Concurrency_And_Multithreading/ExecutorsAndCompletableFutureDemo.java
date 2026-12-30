import java.util.List;
import java.util.concurrent.*;

/**
 * Module 09: ExecutorService (Java 19+ AutoCloseable) and CompletableFuture Pipelines.
 */
public class ExecutorsAndCompletableFutureDemo {
    static void simulateDelay(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. ExecutorService with try-with-resources ===");
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            List<Future<Integer>> futures = List.of(
                    pool.submit(() -> { simulateDelay(50); return 10; }),
                    pool.submit(() -> { simulateDelay(50); return 20; }),
                    pool.submit(() -> { simulateDelay(50); return 30; })
            );
            int total = 0;
            for (Future<Integer> f : futures) total += f.get();
            System.out.println("Sum of Callable results: " + total);
        } // automatically shuts down and awaits termination!

        System.out.println("\n=== 2. CompletableFuture Async Composition ===");
        try (ExecutorService ioPool = Executors.newFixedThreadPool(4)) {
            CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(() -> {
                simulateDelay(60);
                return "Aarav";
            }, ioPool);

            CompletableFuture<Integer> scoreFuture = CompletableFuture.supplyAsync(() -> {
                simulateDelay(80);
                return 96;
            }, ioPool);

            String summary = userFuture
                    .thenCombine(scoreFuture, (user, score) -> user + " scored " + score + "/100")
                    .thenApply(String::toUpperCase)
                    .get();
            System.out.println("Combined async result: " + summary);

            // Graceful error recovery with exceptionally
            String recovered = CompletableFuture.<String>supplyAsync(() -> {
                throw new RuntimeException("Remote API timeout");
            }, ioPool).exceptionally(ex -> "Fallback response (reason: " + ex.getCause().getMessage() + ")")
                    .get();
            System.out.println("Recovered result     : " + recovered);
        }
    }
}
