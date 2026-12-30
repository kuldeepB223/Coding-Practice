/**
 * Module 01: Arithmetic, Increment, Short-Circuit Logic, Bitwise, and Ternary Operators.
 */
public class OperatorsAndExpressions {
    public static void main(String[] args) {
        System.out.println("=== 1. Division & Remainder ===");
        System.out.println("7 / 2     = " + (7 / 2));     // integer division -> 3
        System.out.println("7 / 2.0   = " + (7 / 2.0));   // floating-point -> 3.5
        System.out.println("7 % 2     = " + (7 % 2));     // remainder -> 1
        System.out.println("-7 % 2    = " + (-7 % 2));    // sign follows dividend -> -1

        System.out.println("\n=== 2. Pre- vs Post-Increment ===");
        int i = 5;
        System.out.println("i++ returns " + (i++) + ", now i = " + i);
        System.out.println("++i returns " + (++i) + ", now i = " + i);

        System.out.println("\n=== 3. Short-Circuit Logical Operators ===");
        int denom = 0;
        // Safe because left side is false, so right side (division by zero) is NEVER evaluated
        boolean safeCheck = (denom != 0) && (10 / denom > 2);
        System.out.println("Short-circuit prevented ArithmeticException: safeCheck=" + safeCheck);

        System.out.println("\n=== 4. Bitwise Operators ===");
        int a = 0b0101; // 5
        int b = 0b0011; // 3
        System.out.printf("a = %4s (%d)%n", Integer.toBinaryString(a), a);
        System.out.printf("b = %4s (%d)%n", Integer.toBinaryString(b), b);
        System.out.println("a & b  (AND)   = " + (a & b));   // 1
        System.out.println("a | b  (OR)    = " + (a | b));   // 7
        System.out.println("a ^ b  (XOR)   = " + (a ^ b));   // 6
        System.out.println("a << 1 (x2)    = " + (a << 1));  // 10
        System.out.println("a >> 1 (/2)    = " + (a >> 1));  // 2
        System.out.println("Is 7 odd? ((7 & 1) == 1) -> " + ((7 & 1) == 1));

        // Practical trick: XOR swap without temp variable (educational; prefer temp in real code!)
        int p = 12, q = 99;
        p = p ^ q;
        q = p ^ q;
        p = p ^ q;
        System.out.println("After XOR swap: p=" + p + ", q=" + q);

        // Unsigned right shift vs signed right shift
        int neg = -8;
        System.out.println("-8 >> 1  (signed)   = " + (neg >> 1));
        System.out.println("-8 >>> 1 (unsigned) = " + (neg >>> 1));

        System.out.println("\n=== 5. Ternary Operator & Precedence ===");
        int score = 78;
        String result = score >= 60 ? "PASS" : "FAIL";
        System.out.println("Score " + score + " -> " + result);
        System.out.println("2 + 3 * 4   = " + (2 + 3 * 4));     // 14
        System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));   // 20
        System.out.println("\"Sum: \" + 1 + 2 = " + ("Sum: " + 1 + 2));     // left-to-right concat -> "Sum: 12"
        System.out.println("\"Sum: \" + (1+2) = " + ("Sum: " + (1 + 2)));   // "Sum: 3"
    }
}
