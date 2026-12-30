import java.util.*;

/**
 * Module 06: HashMap Modern Methods, LinkedHashMap Access Order, TreeMap, and Mutable Key Trap.
 */
public class MapsAndInternalsDemo {
    static class MutableKey {
        String id;
        MutableKey(String id) { this.id = id; }
        @Override public boolean equals(Object o) { return (o instanceof MutableKey m) && Objects.equals(id, m.id); }
        @Override public int hashCode() { return Objects.hash(id); }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Word Counting with Map.merge ===");
        String[] words = {"java", "code", "java", "stream", "code", "java"};
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.merge(w, 1, Integer::sum); // idiomatic Java 8+ counter!
        }
        System.out.println("Frequencies: " + freq);

        System.out.println("\n=== 2. Grouping with computeIfAbsent ===");
        Map<Integer, List<String>> byLength = new HashMap<>();
        for (String w : List.of("a", "hi", "go", "cat", "java", "dog")) {
            byLength.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        }
        System.out.println("Grouped by length: " + byLength);

        System.out.println("\n=== 3. LinkedHashMap Access-Order ===");
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>(16, 0.75f, true);
        lhm.put("A", 1);
        lhm.put("B", 2);
        lhm.put("C", 3);
        lhm.get("A"); // accessing "A" moves it to the END (most recently used)
        System.out.println("Access-ordered keys after get(\"A\"): " + lhm.keySet());

        System.out.println("\n=== 4. TreeMap Navigable Operations ===");
        NavigableMap<Integer, String> scores = new TreeMap<>();
        scores.put(60, "Pass");
        scores.put(75, "Merit");
        scores.put(90, "Distinction");
        System.out.println("floorEntry(82)   : " + scores.floorEntry(82));
        System.out.println("ceilingEntry(82) : " + scores.ceilingEntry(82));

        System.out.println("\n=== 5. Mutable Key Trap ===");
        Map<MutableKey, String> badMap = new HashMap<>();
        MutableKey key = new MutableKey("K1");
        badMap.put(key, "SecretValue");
        key.id = "K2"; // mutates hashCode after insertion!
        System.out.println("Lookup after mutating key: " + badMap.get(key) + " <-- LOST!");
    }
}
