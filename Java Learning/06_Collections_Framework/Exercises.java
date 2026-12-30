import java.util.*;

/**
 * Module 06: Self-Checking Collections Exercises (LRU Cache, Two Sum, Top-K Frequent, Group Anagrams).
 */
public class Exercises {
    // 1. O(1) LRU Cache using LinkedHashMap (access-order + removeEldestEntry)
    static class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;

        LRUCache(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;
        }
    }

    // 2. Two Sum in O(n) time using HashMap
    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    // 3. Top-K Frequent Elements using HashMap + Min-Heap in O(n log k)
    static List<Integer> topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        for (var entry : freq.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) minHeap.poll();
        }
        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) result.add(minHeap.poll().getKey());
        Collections.reverse(result);
        return result;
    }

    // 4. Group Anagrams
    static List<List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String w : words) {
            char[] chars = w.toCharArray();
            Arrays.sort(chars);
            String signature = new String(chars);
            groups.computeIfAbsent(signature, key -> new ArrayList<>()).add(w);
        }
        return new ArrayList<>(groups.values());
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) {
        LRUCache<String, Integer> cache = new LRUCache<>(2);
        cache.put("A", 1);
        cache.put("B", 2);
        cache.get("A");      // A becomes MRU, B becomes LRU
        cache.put("C", 3);   // evicts B!
        check("LRU keeps A", cache.containsKey("A"));
        check("LRU evicts B", !cache.containsKey("B"));
        check("LRU keeps C", cache.containsKey("C"));

        check("twoSum", Arrays.equals(twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{0, 1}));
        check("topKFrequent", topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2).equals(List.of(1, 2)));
        check("groupAnagrams count == 3",
                groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")).size() == 3);

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
