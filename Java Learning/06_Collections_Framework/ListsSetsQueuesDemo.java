import java.util.*;

/**
 * Module 06: List, Set, Queue, Deque, PriorityQueue, and Safe Modification During Iteration.
 */
public class ListsSetsQueuesDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. ArrayList & Safe Removal ===");
        List<String> langs = new ArrayList<>(List.of("Java", "Python", "C", "Rust", "Go"));
        langs.removeIf(s -> s.length() <= 2); // safe! avoids ConcurrentModificationException
        System.out.println("After removeIf(len <= 2): " + langs);

        // Unmodifiable list (Java 9+)
        List<Integer> immutable = List.of(10, 20, 30);
        System.out.println("Immutable list: " + immutable);

        System.out.println("\n=== 2. Set Implementations ===");
        List<String> raw = List.of("pear", "apple", "banana", "apple", "cherry");
        System.out.println("HashSet (unordered)        : " + new HashSet<>(raw));
        System.out.println("LinkedHashSet (insertion)  : " + new LinkedHashSet<>(raw));
        System.out.println("TreeSet (sorted)           : " + new TreeSet<>(raw));

        System.out.println("\n=== 3. ArrayDeque as Stack & Queue ===");
        Deque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack pop order: " + stack.pop() + ", " + stack.pop() + ", " + stack.pop());

        Deque<String> queue = new ArrayDeque<>();
        queue.offer("first");
        queue.offer("second");
        queue.offer("third");
        System.out.println("Queue poll order: " + queue.poll() + ", " + queue.poll() + ", " + queue.poll());

        System.out.println("\n=== 4. PriorityQueue (Min-Heap & Max-Heap) ===");
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(List.of(30, 10, 50, 20));
        System.out.print("Min-heap poll: ");
        while (!minHeap.isEmpty()) System.out.print(minHeap.poll() + " ");
        System.out.println();

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.addAll(List.of(30, 10, 50, 20));
        System.out.print("Max-heap poll: ");
        while (!maxHeap.isEmpty()) System.out.print(maxHeap.poll() + " ");
        System.out.println();
    }
}
