import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

/**
 * Module 05: Rich Enums (with fields/methods/abstract ops), EnumSet/EnumMap, and Nested Classes.
 */
public class EnumsAndNestedClassesDemo {
    enum Day {
        MON(true), TUE(true), WED(true), THU(true), FRI(true), SAT(false), SUN(false);

        private final boolean workday;
        Day(boolean workday) { this.workday = workday; }
        boolean isWorkday() { return workday; }
    }

    // Constant-specific method bodies (Strategy pattern inside an enum!)
    enum Operation {
        ADD("+") { @Override double apply(double a, double b) { return a + b; } },
        SUB("-") { @Override double apply(double a, double b) { return a - b; } },
        MUL("*") { @Override double apply(double a, double b) { return a * b; } },
        DIV("/") {
            @Override double apply(double a, double b) {
                if (b == 0) throw new ArithmeticException("Divide by zero");
                return a / b;
            }
        };

        private final String symbol;
        Operation(String symbol) { this.symbol = symbol; }
        abstract double apply(double a, double b);
        @Override public String toString() { return symbol; }
    }

    // Outer class showing static nested vs non-static inner class
    static class Outer {
        private final String tag = "OuterTag";

        // Static nested class: NO implicit reference to Outer (memory-safe default)
        static class StaticHelper {
            String greet() { return "Hello from static nested class!"; }
        }

        // Non-static inner class: CAN access Outer's private fields directly
        class InnerView {
            String describe() { return "InnerView sees outer tag = " + tag; }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Rich Enum & EnumSet/EnumMap ===");
        EnumSet<Day> weekend = EnumSet.of(Day.SAT, Day.SUN);
        System.out.println("Weekend: " + weekend + " | MON workday? " + Day.MON.isWorkday());

        Map<Day, String> schedule = new EnumMap<>(Day.class); // ultra-fast array-backed map!
        schedule.put(Day.MON, "Fundamentals");
        schedule.put(Day.WED, "OOP");
        schedule.put(Day.FRI, "Concurrency");
        System.out.println("Schedule (EnumMap): " + schedule);

        System.out.println("\n=== 2. Enum Operations ===");
        for (Operation op : Operation.values()) {
            System.out.printf("10 %s 4 = %.2f%n", op, op.apply(10, 4));
        }

        System.out.println("\n=== 3. Static Nested vs Inner Class ===");
        Outer.StaticHelper helper = new Outer.StaticHelper();
        Outer outer = new Outer();
        Outer.InnerView view = outer.new InnerView();
        System.out.println(helper.greet());
        System.out.println(view.describe());
    }
}
