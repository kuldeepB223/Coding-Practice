import java.math.BigDecimal;

/**
 * Module 01: Primitives, Reference Types, var, Casting, Overflow, and BigDecimal.
 */
public class VariablesAndTypes {
    public static void main(String[] args) {
        System.out.println("=== 1. Primitive Types ===");
        byte age = 25;
        short year = 2026;
        int population = 1_400_000_000; // underscores improve readability
        long distanceMeters = 384_400_000L; // 'L' suffix required for long literals > int range
        float price = 19.99f;               // 'f' suffix required for float literals
        double pi = 3.141592653589793;
        char letter = 'A';
        boolean isJavaFun = true;

        System.out.printf("byte=%d, short=%d, int=%d, long=%d%n", age, year, population, distanceMeters);
        System.out.printf("float=%.2f, double=%.6f, char=%c (code=%d), boolean=%b%n",
                price, pi, letter, (int) letter, isJavaFun);

        System.out.println("\n=== 2. Local Type Inference (var) ===");
        var greeting = "Hello, Java 21!"; // inferred as String (still strongly typed!)
        var count = 42;                   // inferred as int
        System.out.println(greeting + " | type=" + greeting.getClass().getSimpleName() + " | count=" + count);

        System.out.println("\n=== 3. Widening vs Narrowing Casting ===");
        int whole = 100;
        double widened = whole;           // implicit widening
        double fractional = 9.99;
        int narrowed = (int) fractional;  // explicit narrowing truncates to 9!
        System.out.println("Widened: " + widened + ", Narrowed 9.99 -> " + narrowed);

        byte b1 = 10;
        byte b2 = 20;
        byte b3 = (byte) (b1 + b2);       // b1 + b2 is promoted to int, so cast back to byte
        System.out.println("byte sum (casted): " + b3);

        System.out.println("\n=== 4. Integer Overflow & Safe Arithmetic ===");
        int max = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE     = " + max);
        System.out.println("MAX_VALUE + 1 (wraps) = " + (max + 1)); // silent overflow!
        try {
            Math.addExact(max, 1);
        } catch (ArithmeticException ex) {
            System.out.println("Math.addExact caught overflow: " + ex.getMessage());
        }

        System.out.println("\n=== 5. Floating-Point Precision vs BigDecimal ===");
        double dSum = 0.1 + 0.2;
        System.out.println("double: 0.1 + 0.2 = " + dSum + " (equals 0.3? " + (dSum == 0.3) + ")");

        BigDecimal bdSum = new BigDecimal("0.1").add(new BigDecimal("0.2"));
        System.out.println("BigDecimal: 0.1 + 0.2 = " + bdSum + " (equals 0.3? "
                + (bdSum.compareTo(new BigDecimal("0.3")) == 0) + ")");

        System.out.println("\n=== 6. Reference Equality vs Value Equality (Integer Cache) ===");
        Integer a = 100, b = 100; // cached (-128..127)
        Integer x = 200, y = 200; // NOT cached
        System.out.println("100 == 100: " + (a == b) + " | .equals: " + a.equals(b));
        System.out.println("200 == 200: " + (x == y) + " | .equals: " + x.equals(y));
    }
}
