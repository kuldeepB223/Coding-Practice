import java.util.*;
import java.util.stream.Collectors;

/**
 * Module 07: Self-Checking Exercises (Streams, Optional, Records, Sealed Switch).
 */
public class Exercises {
    record Employee(String name, String dept, double salary) {}

    // 1. Average salary per department
    static Map<String, Double> avgSalaryByDept(List<Employee> employees) {
        return employees.stream().collect(Collectors.groupingBy(
                Employee::dept,
                Collectors.averagingDouble(Employee::salary)
        ));
    }

    // 2. Highest paid employee name using Optional
    static Optional<String> highestPaidName(List<Employee> employees) {
        return employees.stream()
                .max(Comparator.comparingDouble(Employee::salary))
                .map(Employee::name);
    }

    // 3. Sealed expression evaluator (AST!) using Java 21 Record Patterns
    sealed interface Expr permits Num, Add, Mul {}
    record Num(int value) implements Expr {}
    record Add(Expr left, Expr right) implements Expr {}
    record Mul(Expr left, Expr right) implements Expr {}

    static int eval(Expr expr) {
        return switch (expr) {
            case Num(var v) -> v;
            case Add(var l, var r) -> eval(l) + eval(r);
            case Mul(var l, var r) -> eval(l) * eval(r);
        };
    }

    // 4. Flatten list of sentences into distinct sorted lowercase words
    static List<String> distinctSortedWords(List<String> sentences) {
        return sentences.stream()
                .flatMap(s -> Arrays.stream(s.toLowerCase().split("\\W+")))
                .filter(w -> !w.isBlank())
                .distinct()
                .sorted()
                .toList();
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) {
        List<Employee> staff = List.of(
                new Employee("A", "Eng", 100),
                new Employee("B", "Eng", 140),
                new Employee("C", "Sales", 80)
        );
        Map<String, Double> avgs = avgSalaryByDept(staff);
        check("avgSalaryByDept Eng == 120", Math.abs(avgs.get("Eng") - 120.0) < 1e-9);
        check("avgSalaryByDept Sales == 80", Math.abs(avgs.get("Sales") - 80.0) < 1e-9);
        check("highestPaidName == B", highestPaidName(staff).equals(Optional.of("B")));
        check("highestPaidName empty", highestPaidName(List.of()).isEmpty());

        // (2 + 3) * 4 = 20
        Expr tree = new Mul(new Add(new Num(2), new Num(3)), new Num(4));
        check("AST eval (2+3)*4 == 20", eval(tree) == 20);

        check("distinctSortedWords",
                distinctSortedWords(List.of("Java is fun!", "Fun with Java 21"))
                        .equals(List.of("21", "fun", "is", "java", "with")));

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
