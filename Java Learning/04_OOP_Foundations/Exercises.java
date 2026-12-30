import java.util.List;
import java.util.Objects;

/**
 * Module 04: Self-Checking OOP Exercises.
 */
public class Exercises {
    // 1. Polymorphic Shape hierarchy
    interface Shape {
        double area();
        double perimeter();
    }

    static class Circle implements Shape {
        private final double radius;
        Circle(double radius) {
            if (radius < 0) throw new IllegalArgumentException("Negative radius");
            this.radius = radius;
        }
        @Override public double area() { return Math.PI * radius * radius; }
        @Override public double perimeter() { return 2 * Math.PI * radius; }
    }

    static class Rectangle implements Shape {
        private final double w, h;
        Rectangle(double w, double h) {
            if (w < 0 || h < 0) throw new IllegalArgumentException("Negative dimension");
            this.w = w;
            this.h = h;
        }
        @Override public double area() { return w * h; }
        @Override public double perimeter() { return 2 * (w + h); }
    }

    static double totalArea(List<Shape> shapes) {
        double sum = 0;
        for (Shape s : shapes) sum += s.area();
        return sum;
    }

    // 2. Immutable Value Object with proper equals/hashCode/toString
    static final class Money {
        private final long paise; // store smallest integer unit to avoid floating point bugs!
        private final String currency;

        Money(long paise, String currency) {
            this.paise = paise;
            this.currency = Objects.requireNonNull(currency).toUpperCase();
        }

        Money add(Money other) {
            if (!currency.equals(other.currency)) {
                throw new IllegalArgumentException("Currency mismatch: " + currency + " vs " + other.currency);
            }
            return new Money(this.paise + other.paise, this.currency);
        }

        @Override public boolean equals(Object o) {
            return (o instanceof Money m) && paise == m.paise && currency.equals(m.currency);
        }
        @Override public int hashCode() { return Objects.hash(paise, currency); }
        @Override public String toString() { return currency + " " + (paise / 100) + "." + String.format("%02d", Math.abs(paise % 100)); }
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) {
        Shape rect = new Rectangle(3, 4);
        check("Rectangle area == 12", Math.abs(rect.area() - 12.0) < 1e-9);
        check("Rectangle perimeter == 14", Math.abs(rect.perimeter() - 14.0) < 1e-9);
        check("totalArea polymorphism", Math.abs(totalArea(List.of(rect, new Circle(1))) - (12 + Math.PI)) < 1e-9);

        Money m1 = new Money(15050, "INR");
        Money m2 = new Money(4950, "inr");
        Money sum = m1.add(m2);
        check("Money immutable add", sum.equals(new Money(20000, "INR")));
        check("Money hashCode consistency", sum.hashCode() == new Money(20000, "INR").hashCode());
        check("Money original unchanged", m1.toString().equals("INR 150.50"));

        boolean mismatchThrown = false;
        try { m1.add(new Money(100, "USD")); } catch (IllegalArgumentException ex) { mismatchThrown = true; }
        check("Money rejects currency mismatch", mismatchThrown);

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
