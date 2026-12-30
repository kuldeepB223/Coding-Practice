import java.util.concurrent.*;

/**
 * Module 09: ConcurrentHashMap, ArrayBlockingQueue (Producer-Consumer), CountDownLatch, Semaphore.
 */
public class ConcurrentCollectionsAndSyncToolsDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Producer-Consumer with ArrayBlockingQueue ===");
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);
        int items = 6;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= items; i++) {
                    queue.put(i); // blocks if queue is full
                    System.out.println("  Produced: " + i);
                }
                queue.put(-1); // poison pill signals consumer to stop
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    int val = queue.take(); // blocks if queue is empty
                    if (val == -1) break;
                    System.out.println("  Consumed: " + val);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("\n=== 2. ConcurrentHashMap Atomic Updates ===");
        ConcurrentHashMap<String, Integer> hits = new ConcurrentHashMap<>();
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            for (int i = 0; i < 400; i++) {
                String key = (i % 2 == 0) ? "/home" : "/api";
                pool.submit(() -> hits.merge(key, 1, Integer::sum));
            }
        }
        System.out.println("Concurrent hits: " + hits);

        System.out.println("\n=== 3. CountDownLatch (Wait for N Tasks) ===");
        CountDownLatch latch = new CountDownLatch(3);
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            for (int i = 1; i <= 3; i++) {
                int id = i;
                pool.submit(() -> {
                    try { Thread.sleep(20L * id); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                    System.out.println("  Service " + id + " ready");
                    latch.countDown();
                });
            }
            latch.await();
            System.out.println("All services ready — launching app!");
        }

        System.out.println("\n=== 4. Semaphore (Limit Concurrent Access to 2 Permits) ===");
        Semaphore permits = new Semaphore(2);
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            for (int i = 1; i <= 4; i++) {
                int id = i;
                pool.submit(() -> {
                    try {
                        permits.acquire();
                        System.out.println("  Worker " + id + " acquired permit (available=" + permits.availablePermits() + ")");
                        Thread.sleep(25);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        permits.release();
                    }
                });
            }
        }
    }
}
