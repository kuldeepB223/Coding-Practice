import java.util.Optional;
import java.util.function.*;

/**
 * Module 07: Lambdas, Functional Interfaces, Composition, Method References, and Optional.
 */
public class LambdasAndOptionalDemo {
    static String expensiveDefault() {
        System.out.println("  [expensiveDefault() EXECUTED!]");
        return "DEFAULT";
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Functional Interface Composition ===");
        Function<String, String> trim = String::strip;
        Function<String, String> upper = String::toUpperCase;
        Function<String, String> pipeline = trim.andThen(upper);
        System.out.println("pipeline(\"  hello java  \") -> " + pipeline.apply("  hello java  "));

        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<Integer> positiveEven = isPositive.and(isEven);
        System.out.println("positiveEven(4)=" + positiveEven.test(4) + ", positiveEven(-2)=" + positiveEven.test(-2));

        System.out.println("\n=== 2. Optional: orElse vs orElseGet (Classic Interview Trap!) ===");
        Optional<String> present = Optional.of("REAL_VALUE");

        System.out.println("Calling orElse (ALWAYS evaluates argument!):");
        System.out.println("  Result: " + present.orElse(expensiveDefault()));

        System.out.println("Calling orElseGet (LAZY — skips supplier when present!):");
        System.out.println("  Result: " + present.orElseGet(LambdasAndOptionalDemo::expensiveDefault));

        System.out.println("\n=== 3. Optional Chaining ===");
        Optional<String> maybeEmail = Optional.of("  DEV@JAVA.ORG ");
        String domain = maybeEmail
                .map(String::strip)
                .map(String::toLowerCase)
                .filter(s -> s.contains("@"))
                .map(s -> s.substring(s.indexOf('@') + 1))
                .orElse("unknown");
        System.out.println("Extracted domain: " + domain);
    }
}
