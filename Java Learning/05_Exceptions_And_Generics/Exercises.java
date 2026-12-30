import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Module 05: Self-Checking Exercises (Generics, Wildcards, Exceptions, Enums).
 */
public class Exercises {
    // 1. Generic immutable Pair<A, B>
    static final class Pair<A, B> {
        final A first;
        final B second;
        Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }
        Pair<B, A> swap() { return new Pair<>(second, first); }
        @Override public boolean equals(Object o) {
            return (o instanceof Pair<?, ?> p) && Objects.equals(first, p.first) && Objects.equals(second, p.second);
        }
        @Override public int hashCode() { return Objects.hash(first, second); }
    }

    // 2. Simple Result<T> type (alternative to throwing for expected failures)
    static final class Result<T> {
        private final T value;
        private final String error;
        private Result(T value, String error) { this.value = value; this.error = error; }
        static <T> Result<T> ok(T value) { return new Result<>(value, null); }
        static <T> Result<T> err(String error) { return new Result<>(null, error); }
        boolean isOk() { return error == null; }
        T getValue() {
            if (!isOk()) throw new IllegalStateException("No value; error=" + error);
            return value;
        }
        String getError() { return error; }
    }

    // 3. Safe integer parser returning Result<Integer>
    static Result<Integer> safeParseInt(String s) {
        if (s == null || s.isBlank()) return Result.err("Blank input");
        try {
            return Result.ok(Integer.parseInt(s.strip()));
        } catch (NumberFormatException ex) {
            return Result.err("Not an integer: " + s);
        }
    }

    // 4. Generic filter method using PECS producer wildcard
    interface Pred<T> { boolean test(T item); }
    static <T> List<T> filter(List<? extends T> source, Pred<? super T> pred) {
        List<T> out = new ArrayList<>();
        for (T item : source) {
            if (pred.test(item)) out.add(item);
        }
        return out;
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Java", 21);
        check("Pair.swap()", p.swap().equals(new Pair<>(21, "Java")));

        Result<Integer> okRes = safeParseInt(" 42 ");
        Result<Integer> badRes = safeParseInt("abc");
        check("safeParseInt(' 42 ') ok", okRes.isOk() && okRes.getValue() == 42);
        check("safeParseInt('abc') err", !badRes.isOk() && badRes.getError().contains("Not an integer"));

        List<Integer> evens = filter(List.of(1, 2, 3, 4, 5, 6), n -> n % 2 == 0);
        check("Generic filter evens", evens.equals(List.of(2, 4, 6)));

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
