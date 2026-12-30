/**
 * Module 02: Self-Checking Practice Exercises.
 */
public class Exercises {
    // 1. Classic FizzBuzz: divisible by 3 -> "Fizz", 5 -> "Buzz", both -> "FizzBuzz", else number
    static String fizzBuzz(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        if (n % 3 == 0) return "Fizz";
        if (n % 5 == 0) return "Buzz";
        return String.valueOf(n);
    }

    // 2. Efficient primality check in O(sqrt(n))
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // 3. Check if an integer is a palindrome without converting to String
    static boolean isPalindromeNumber(int n) {
        if (n < 0) return false;
        int original = n, reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }
        return original == reversed;
    }

    // 4. Greatest Common Divisor (Euclidean algorithm, recursive)
    static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        return b == 0 ? a : gcd(b, a % b);
    }

    // 5. Fast binary exponentiation: base^exp in O(log exp)
    static long fastPow(long base, int exp) {
        if (exp == 0) return 1;
        long half = fastPow(base, exp / 2);
        return (exp % 2 == 0) ? half * half : half * half * base;
    }

    // 6. Sum of digits (recursive)
    static int sumDigits(int n) {
        n = Math.abs(n);
        return n < 10 ? n : (n % 10) + sumDigits(n / 10);
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) {
        check("fizzBuzz(15)", "FizzBuzz".equals(fizzBuzz(15)));
        check("fizzBuzz(9)", "Fizz".equals(fizzBuzz(9)));
        check("fizzBuzz(10)", "Buzz".equals(fizzBuzz(10)));
        check("fizzBuzz(7)", "7".equals(fizzBuzz(7)));
        check("isPrime(29)", isPrime(29));
        check("isPrime(1) == false", !isPrime(1));
        check("isPrime(49) == false", !isPrime(49));
        check("isPalindromeNumber(12321)", isPalindromeNumber(12321));
        check("isPalindromeNumber(-121) == false", !isPalindromeNumber(-121));
        check("isPalindromeNumber(123) == false", !isPalindromeNumber(123));
        check("gcd(48, 18) == 6", gcd(48, 18) == 6);
        check("fastPow(2, 10) == 1024", fastPow(2, 10) == 1024);
        check("fastPow(3, 5) == 243", fastPow(3, 5) == 243);
        check("sumDigits(-9042) == 15", sumDigits(-9042) == 15);

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
