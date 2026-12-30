import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Module 03: String Pool, Immutability, StringBuilder, Text Blocks, and Regex.
 */
public class StringsAndRegexDemo {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");
    private static final Pattern NUMBER_PATTERN = Pattern.compile("\\d+");

    public static void main(String[] args) {
        System.out.println("=== 1. String Pool vs new String() ===");
        String s1 = "java";
        String s2 = "java";
        String s3 = new String("java");
        String s4 = s3.intern();

        System.out.println("s1 == s2       : " + (s1 == s2));      // true (same pool entry)
        System.out.println("s1 == s3       : " + (s1 == s3));      // false (heap copy)
        System.out.println("s1.equals(s3)  : " + s1.equals(s3));   // true (same characters)
        System.out.println("s1 == s3.intern: " + (s1 == s4));      // true

        System.out.println("\n=== 2. Modern String Methods (Java 11+) ===");
        String messy = "  Hello Java 21  ";
        System.out.println("strip()        : '" + messy.strip() + "'");
        System.out.println("isBlank(\"  \")  : " + "  \t  ".isBlank());
        System.out.println("repeat(3)      : " + "Ha".repeat(3));
        System.out.println("join           : " + String.join(" -> ", "Read", "Code", "Repeat"));

        System.out.println("\n=== 3. StringBuilder (O(n) vs O(n^2) concatenation) ===");
        int iterations = 10_000;
        long start = System.nanoTime();
        String s = "";
        for (int i = 0; i < iterations; i++) s += "a";
        long concatMs = (System.nanoTime() - start) / 1_000_000;

        start = System.nanoTime();
        StringBuilder sb = new StringBuilder(iterations);
        for (int i = 0; i < iterations; i++) sb.append('a');
        String built = sb.toString();
        long sbMs = (System.nanoTime() - start) / 1_000_000;

        System.out.printf("String += (%d chars)    : %d ms%n", s.length(), concatMs);
        System.out.printf("StringBuilder (%d chars): %d ms%n", built.length(), sbMs);

        System.out.println("\n=== 4. Text Blocks (Java 15+) ===");
        String json = """
                {
                  "course": "Java 21",
                  "level": "Scratch to Advanced"
                }
                """;
        System.out.print(json);

        System.out.println("\n=== 5. Regex (Pattern & Matcher) ===");
        for (String email : new String[]{"dev@example.com", "bad-email@", "a.b+1@sub.domain.org"}) {
            System.out.printf("%-22s valid? %b%n", email, EMAIL_PATTERN.matcher(email).matches());
        }

        Matcher m = NUMBER_PATTERN.matcher("Order #42 has 3 items totaling 1599 INR");
        System.out.print("Extracted numbers: ");
        while (m.find()) {
            System.out.print(m.group() + " ");
        }
        System.out.println();
    }
}
