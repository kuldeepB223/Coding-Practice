import java.util.ArrayList;
import java.util.List;

/**
 * Module 10: Core GoF Design Patterns — Enum Singleton, Builder, Strategy, Observer, Decorator.
 */
public class DesignPatternsAndSolidDemo {
    // 1. Enum Singleton (thread-safe, serialization-safe, reflection-safe!)
    enum AppConfig {
        INSTANCE;
        final String env = "PRODUCTION";
    }

    // 2. Builder Pattern (clean construction with optional fields + validation)
    static final class HttpRequest {
        final String url;
        final String method;
        final int timeoutMs;

        private HttpRequest(Builder b) {
            this.url = b.url;
            this.method = b.method;
            this.timeoutMs = b.timeoutMs;
        }

        static final class Builder {
            private final String url;
            private String method = "GET";
            private int timeoutMs = 3000;

            Builder(String url) {
                if (url == null || url.isBlank()) throw new IllegalArgumentException("URL required");
                this.url = url;
            }
            Builder method(String m) { this.method = m; return this; }
            Builder timeoutMs(int ms) {
                if (ms <= 0) throw new IllegalArgumentException("timeout must be > 0");
                this.timeoutMs = ms;
                return this;
            }
            HttpRequest build() { return new HttpRequest(this); }
        }

        @Override public String toString() {
            return method + " " + url + " (timeout=" + timeoutMs + "ms)";
        }
    }

    // 3. Strategy Pattern (Open/Closed + Dependency Inversion)
    interface DiscountStrategy { double apply(double amount); }

    // 4. Observer Pattern
    interface PriceListener { void onPriceChange(String item, double newPrice); }
    static class PriceTracker {
        private final List<PriceListener> listeners = new ArrayList<>();
        void subscribe(PriceListener l) { listeners.add(l); }
        void updatePrice(String item, double price) {
            listeners.forEach(l -> l.onPriceChange(item, price));
        }
    }

    // 5. Decorator Pattern
    interface Notifier { String format(String msg); }
    static class BaseNotifier implements Notifier {
        @Override public String format(String msg) { return msg; }
    }
    static class TimestampDecorator implements Notifier {
        private final Notifier inner;
        TimestampDecorator(Notifier inner) { this.inner = inner; }
        @Override public String format(String msg) { return "[TS] " + inner.format(msg); }
    }
    static class UpperDecorator implements Notifier {
        private final Notifier inner;
        UpperDecorator(Notifier inner) { this.inner = inner; }
        @Override public String format(String msg) { return inner.format(msg).toUpperCase(); }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Enum Singleton ===");
        System.out.println("Config env: " + AppConfig.INSTANCE.env);

        System.out.println("\n=== 2. Builder ===");
        HttpRequest req = new HttpRequest.Builder("https://api.example.com/users")
                .method("POST")
                .timeoutMs(5000)
                .build();
        System.out.println("Built request: " + req);

        System.out.println("\n=== 3. Strategy ===");
        DiscountStrategy tenPercentOff = price -> price * 0.90;
        DiscountStrategy flat100Off = price -> Math.max(0, price - 100);
        System.out.println("10% off 1000  = " + tenPercentOff.apply(1000));
        System.out.println("Flat 100 off  = " + flat100Off.apply(1000));

        System.out.println("\n=== 4. Observer ===");
        PriceTracker tracker = new PriceTracker();
        tracker.subscribe((item, price) -> System.out.println("  [Email] " + item + " is now ₹" + price));
        tracker.subscribe((item, price) -> System.out.println("  [SMS]   Alert: " + item + " -> ₹" + price));
        tracker.updatePrice("Java Book", 399);

        System.out.println("\n=== 5. Decorator ===");
        Notifier notifier = new TimestampDecorator(new UpperDecorator(new BaseNotifier()));
        System.out.println("Decorated: " + notifier.format("deployment complete"));
    }
}
