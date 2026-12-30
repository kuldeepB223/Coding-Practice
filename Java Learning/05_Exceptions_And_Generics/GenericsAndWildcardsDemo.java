import java.util.ArrayList;
import java.util.List;

/**
 * Module 05: Generics, Bounded Type Parameters, and PECS Wildcards.
 */
public class GenericsAndWildcardsDemo {
    // Generic class
    static class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
        void set(T value) { this.value = value; }
        @Override public String toString() { return "Box[" + value + "]"; }
    }

    // Bounded generic method: T must be Comparable to itself
    static <T extends Comparable<T>> T maxOf(List<T> items) {
        if (items.isEmpty()) throw new IllegalArgumentException("Empty list");
        T best = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            if (items.get(i).compareTo(best) > 0) {
                best = items.get(i);
            }
        }
        return best;
    }

    // PECS: Producer Extends (we READ Numbers from source)
    static double sumNumbers(List<? extends Number> source) {
        double sum = 0;
        for (Number n : source) sum += n.doubleValue();
        return sum;
    }

    // PECS: Consumer Super (we WRITE Integers into dest)
    static void addRange(List<? super Integer> dest, int start, int endInclusive) {
        for (int i = start; i <= endInclusive; i++) dest.add(i);
    }

    // Combined PECS (just like Collections.copy!)
    static <T> void copyAll(List<? extends T> src, List<? super T> dest) {
        for (T item : src) dest.add(item);
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Generic Box ===");
        Box<String> strBox = new Box<>("Java Generics");
        Box<Integer> intBox = new Box<>(21);
        System.out.println(strBox + " | " + intBox);

        System.out.println("\n=== 2. Bounded Generic Method ===");
        System.out.println("maxOf ints    : " + maxOf(List.of(12, 99, 45, 7)));
        System.out.println("maxOf strings : " + maxOf(List.of("apple", "pear", "banana")));

        System.out.println("\n=== 3. PECS Wildcards ===");
        List<Integer> ints = List.of(1, 2, 3, 4);
        List<Double> doubles = List.of(1.5, 2.5, 3.0);
        System.out.println("sumNumbers(List<Integer>) = " + sumNumbers(ints));
        System.out.println("sumNumbers(List<Double>)  = " + sumNumbers(doubles));

        List<Number> numbers = new ArrayList<>();
        addRange(numbers, 1, 5);
        System.out.println("After addRange into List<Number>: " + numbers);

        List<Object> objects = new ArrayList<>();
        copyAll(ints, objects);
        System.out.println("After copyAll(List<Integer>, List<Object>): " + objects);
    }
}
