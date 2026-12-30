import java.util.List;

/**
 * Module 07: Modern Java 16-21 — Records, Sealed Interfaces, Pattern Matching for switch, Record Patterns.
 */
public class ModernJava21FeaturesDemo {
    // Immutable Record with compact constructor validation (Java 16+)
    record Point(double x, double y) {
        Point {
            if (Double.isNaN(x) || Double.isNaN(y)) {
                throw new IllegalArgumentException("Coordinates cannot be NaN");
            }
        }
    }

    // Sealed hierarchy (Java 17+): compiler knows EVERY possible subtype!
    sealed interface Payment permits CardPayment, UpiPayment, CashPayment {}
    record CardPayment(String last4, double amount) implements Payment {}
    record UpiPayment(String handle, double amount) implements Payment {}
    record CashPayment(double amount) implements Payment {}

    // Exhaustive Pattern Matching for switch + Record Patterns + when guards (Java 21!)
    static String processPayment(Payment payment) {
        return switch (payment) {
            case CardPayment(var last4, var amount) when amount > 50_000 ->
                    "Card ****" + last4 + " (₹" + amount + ") -> OTP verification required";
            case CardPayment(var last4, var amount) ->
                    "Card ****" + last4 + " (₹" + amount + ") -> Approved";
            case UpiPayment(var handle, var amount) ->
                    "UPI " + handle + " (₹" + amount + ") -> Instant settlement";
            case CashPayment(var amount) ->
                    "Cash (₹" + amount + ") -> Receipt issued";
            // NO default branch needed — compiler verifies exhaustiveness!
        };
    }

    // Handling null cleanly inside Java 21 switch
    static String classifyInput(Object obj) {
        return switch (obj) {
            case null -> "Nothing (null)";
            case Integer i when i < 0 -> "Negative int: " + i;
            case Integer i -> "Non-negative int: " + i;
            case String s when s.isBlank() -> "Blank string";
            case String s -> "String of length " + s.length();
            case Point(var x, var y) -> "Point(" + x + ", " + y + ")";
            default -> "Other: " + obj.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Sealed Types + Record Patterns + Exhaustive Switch ===");
        List<Payment> payments = List.of(
                new CardPayment("4242", 1200),
                new CardPayment("9876", 75000),
                new UpiPayment("dev@upi", 450),
                new CashPayment(200)
        );
        payments.forEach(p -> System.out.println("  " + processPayment(p)));

        System.out.println("\n=== 2. Pattern Matching for Any Object (incl. null) ===");
        for (Object item : new Object[]{null, -5, 42, "   ", "Java 21", new Point(3, 4)}) {
            System.out.println("  " + classifyInput(item));
        }
    }
}
