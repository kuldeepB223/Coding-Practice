/**
 * Module 01: Self-Checking Practice Exercises.
 * Run with: java Exercises.java
 *
 * Try covering each method body and writing your own solution first!
 */
public class Exercises {
    // 1. Convert Celsius to Fahrenheit: F = C * 9/5 + 32
    static double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    // 2. Return true if n is even (use bitwise &)
    static boolean isEven(int n) {
        return (n & 1) == 0;
    }

    // 3. Return true if n is a power of two (n > 0 and only one set bit)
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // 4. Safely add two ints; return true if addition would overflow 32-bit int
    static boolean wouldOverflowAdd(int a, int b) {
        try {
            Math.addExact(a, b);
            return false;
        } catch (ArithmeticException ex) {
            return true;
        }
    }

    // 5. Return the last digit (non-negative) of any integer, e.g., -123 -> 3
    static int lastDigit(int n) {
        return Math.abs(n % 10);
    }

    // 6. Format total seconds into "HH:MM:SS", e.g., 3661 -> "01:01:01"
    static String formatDuration(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    // --- Mini Test Harness ---
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        check("celsiusToFahrenheit(0) == 32", Math.abs(celsiusToFahrenheit(0) - 32.0) < 1e-9);
        check("celsiusToFahrenheit(100) == 212", Math.abs(celsiusToFahrenheit(100) - 212.0) < 1e-9);
        check("isEven(4) == true", isEven(4));
        check("isEven(-3) == false", !isEven(-3));
        check("isPowerOfTwo(16) == true", isPowerOfTwo(16));
        check("isPowerOfTwo(0) == false", !isPowerOfTwo(0));
        check("isPowerOfTwo(12) == false", !isPowerOfTwo(12));
        check("wouldOverflowAdd(MAX, 1) == true", wouldOverflowAdd(Integer.MAX_VALUE, 1));
        check("wouldOverflowAdd(10, 20) == false", !wouldOverflowAdd(10, 20));
        check("lastDigit(-123) == 3", lastDigit(-123) == 3);
        check("lastDigit(0) == 0", lastDigit(0) == 0);
        check("formatDuration(3661) == 01:01:01", "01:01:01".equals(formatDuration(3661)));
        check("formatDuration(59) == 00:00:59", "00:00:59".equals(formatDuration(59)));

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
