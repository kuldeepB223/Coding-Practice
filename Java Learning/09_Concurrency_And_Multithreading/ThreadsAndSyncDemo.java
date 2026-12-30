import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Module 09: Race Conditions vs synchronized, ReentrantLock, AtomicInteger, and volatile.
 */
public class ThreadsAndSyncDemo {
    private static int unsafeCounter = 0;
    private static int syncCounter = 0;
    private static int lockCounter = 0;
    private static final AtomicInteger atomicCounter = new AtomicInteger(0);
    private static final ReentrantLock reentrantLock = new ReentrantLock();
    private static volatile boolean stopRequested = false;

    private static synchronized void incrementSync() {
        syncCounter++;
    }

    private static void incrementWithLock() {
        reentrantLock.lock();
        try {
            lockCounter++;
        } finally {
            reentrantLock.unlock(); // ALWAYS unlock in finally!
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Race Condition vs Thread-Safe Counters ===");
        int threads = 8;
        int incrementsPerThread = 50_000;
        Thread[] workers = new Thread[threads];

        for (int t = 0; t < threads; t++) {
            workers[t] = new Thread(() -> {
                for (int i = 0; i < incrementsPerThread; i++) {
                    unsafeCounter++;                  // NOT atomic -> lost updates!
                    incrementSync();                  // safe (monitor lock)
                    incrementWithLock();              // safe (ReentrantLock)
                    atomicCounter.incrementAndGet();  // safe (lock-free CAS)
                }
            });
            workers[t].start();
        }
        for (Thread w : workers) w.join();

        int expected = threads * incrementsPerThread;
        System.out.println("Expected      : " + expected);
        System.out.println("unsafeCounter : " + unsafeCounter + " (likely LOST updates!)");
        System.out.println("syncCounter   : " + syncCounter);
        System.out.println("lockCounter   : " + lockCounter);
        System.out.println("atomicCounter : " + atomicCounter.get());

        System.out.println("\n=== 2. volatile Visibility ===");
        Thread watcher = new Thread(() -> {
            long spins = 0;
            while (!stopRequested) {
                spins++;
            }
            System.out.println("Watcher observed volatile stopRequested=true after " + spins + " spins.");
        });
        watcher.start();
        Thread.sleep(20);
        stopRequested = true; // visible immediately across threads because of volatile
        watcher.join();
    }
}
