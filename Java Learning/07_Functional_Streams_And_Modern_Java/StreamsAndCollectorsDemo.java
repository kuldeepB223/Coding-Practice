import java.util.*;
import java.util.stream.*;

/**
 * Module 07: Streams API, Lazy Evaluation, flatMap, reduce, and Advanced Collectors.
 */
public class StreamsAndCollectorsDemo {
    record Order(String customer, String category, double amount, List<String> tags) {}

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Aarav", "Books", 499.0, List.of("tech", "java")),
                new Order("Priya", "Electronics", 2999.0, List.of("gadget")),
                new Order("Aarav", "Electronics", 1500.0, List.of("gadget", "sale")),
                new Order("Riya", "Books", 799.0, List.of("java", "design")),
                new Order("Priya", "Books", 299.0, List.of("tech"))
        );

        System.out.println("=== 1. Lazy Evaluation Proof ===");
        Optional<String> firstExpensive = orders.stream()
                .peek(o -> System.out.println("  checking: " + o.customer() + " " + o.amount()))
                .filter(o -> o.amount() > 1000)
                .map(Order::customer)
                .findFirst(); // short-circuits on the 2nd order!
        System.out.println("Found first > 1000: " + firstExpensive.orElse("none"));

        System.out.println("\n=== 2. flatMap (Flatten Nested Lists) ===");
        List<String> uniqueTags = orders.stream()
                .flatMap(o -> o.tags().stream())
                .distinct()
                .sorted()
                .toList(); // Java 16+ unmodifiable list
        System.out.println("Unique tags: " + uniqueTags);

        System.out.println("\n=== 3. groupingBy + Downstream Collectors ===");
        Map<String, Double> revenueByCategory = orders.stream()
                .collect(Collectors.groupingBy(Order::category, Collectors.summingDouble(Order::amount)));
        System.out.println("Revenue by category: " + revenueByCategory);

        Map<Boolean, List<String>> partitioned = orders.stream()
                .collect(Collectors.partitioningBy(o -> o.amount() >= 1000,
                        Collectors.mapping(o -> o.customer() + ":" + o.amount(), Collectors.toList())));
        System.out.println("Partitioned (>=1000?): " + partitioned);

        System.out.println("\n=== 4. Collectors.teeing (Java 12+) ===");
        String minMax = orders.stream().collect(Collectors.teeing(
                Collectors.minBy(Comparator.comparingDouble(Order::amount)),
                Collectors.maxBy(Comparator.comparingDouble(Order::amount)),
                (min, max) -> "min=" + min.map(Order::amount).orElse(0.0)
                        + ", max=" + max.map(Order::amount).orElse(0.0)
        ));
        System.out.println("Order range: " + minMax);
    }
}
