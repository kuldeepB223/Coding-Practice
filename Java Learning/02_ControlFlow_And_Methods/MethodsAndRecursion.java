/**
 * Module 02: Pass-by-Value Truth, Overloading, Varargs, and Recursion vs Iteration.
 */
public class MethodsAndRecursion {
    static class Counter {
        int value;
        Counter(int value) { this.value = value; }
    }

    // Primitive copy: caller's variable is untouched
    static void tryChangePrimitive(int x) {
        x = 999;
    }

    // Reference copy: mutating the object IS visible to caller
    static void mutateObject(Counter c) {
        c.value = 99;
    }

    // Reference copy: reassigning the parameter is NOT visible to caller
    static void reassignReference(Counter c) {
        c = new Counter(777);
    }

    // Method Overloading (compile-time resolution)
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }

    // Varargs
    static int sumAll(int... numbers) {
        int total = 0;
        for (int n : numbers) total += n;
        return total;
    }

    // Recursion: factorial
    static long factorialRecursive(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        if (n <= 1) return 1;
        return n * factorialRecursive(n - 1);
    }

    // Iteration: Fibonacci (O(n) time, O(1) space — avoids exponential recursion!)
    static long fibIterative(int n) {
        if (n <= 1) return n;
        long prev = 0, curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Pass-by-Value Proof ===");
        int num = 10;
        tryChangePrimitive(num);
        System.out.println("After tryChangePrimitive: num = " + num + " (unchanged)");

        Counter c = new Counter(1);
        mutateObject(c);
        System.out.println("After mutateObject:       c.value = " + c.value + " (mutated!)");

        reassignReference(c);
        System.out.println("After reassignReference:  c.value = " + c.value + " (still 99, NOT 777!)");

        System.out.println("\n=== 2. Overloading & Varargs ===");
        System.out.println("add(2, 3)       = " + add(2, 3));
        System.out.println("add(2.5, 3.1)   = " + add(2.5, 3.1));
        System.out.println("sumAll()        = " + sumAll());
        System.out.println("sumAll(1,2,3,4) = " + sumAll(1, 2, 3, 4));

        System.out.println("\n=== 3. Recursion & Iteration ===");
        System.out.println("factorial(6)    = " + factorialRecursive(6));
        System.out.println("fib(10)         = " + fibIterative(10));
        System.out.println("fib(40)         = " + fibIterative(40));
    }
}
