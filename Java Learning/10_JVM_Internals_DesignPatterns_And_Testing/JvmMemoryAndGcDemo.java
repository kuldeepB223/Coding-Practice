import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;

/**
 * Module 10: Inspecting JVM ClassLoaders, Heap/Non-Heap Memory, and Garbage Collectors.
 */
public class JvmMemoryAndGcDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. ClassLoader Hierarchy (Parent Delegation) ===");
        ClassLoader appLoader = JvmMemoryAndGcDemo.class.getClassLoader();
        System.out.println("App class loader      : " + appLoader);
        System.out.println("Parent (Platform)     : " + appLoader.getParent());
        System.out.println("Grandparent (Boot)    : " + appLoader.getParent().getParent() + " (native C++)");
        System.out.println("String.class loader   : " + String.class.getClassLoader());

        System.out.println("\n=== 2. Runtime & Memory MXBean ===");
        Runtime rt = Runtime.getRuntime();
        System.out.println("Available CPU cores   : " + rt.availableProcessors());
        System.out.printf("Heap max / total / free: %d MB / %d MB / %d MB%n",
                rt.maxMemory() / (1024 * 1024),
                rt.totalMemory() / (1024 * 1024),
                rt.freeMemory() / (1024 * 1024));

        MemoryMXBean mem = ManagementFactory.getMemoryMXBean();
        MemoryUsage nonHeap = mem.getNonHeapMemoryUsage();
        System.out.printf("Non-Heap (incl. Metaspace) used: %.2f MB%n",
                nonHeap.getUsed() / (1024.0 * 1024.0));

        System.out.println("\n=== 3. Active Garbage Collectors ===");
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
            System.out.printf("  %-25s | collections=%d | time=%d ms%n",
                    gc.getName(), gc.getCollectionCount(), gc.getCollectionTime());
        }
    }
}
