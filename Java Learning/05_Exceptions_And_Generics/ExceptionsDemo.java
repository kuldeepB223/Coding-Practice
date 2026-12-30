/**
 * Module 05: Custom Exceptions, try-with-resources, Suppressed Exceptions, and Multi-Catch.
 */
public class ExceptionsDemo {
    // Custom unchecked domain exception preserving cause
    static class InsufficientFundsException extends RuntimeException {
        private final double shortfall;

        InsufficientFundsException(double shortfall) {
            super(String.format("Insufficient funds; shortfall = %.2f", shortfall));
            this.shortfall = shortfall;
        }

        public double getShortfall() { return shortfall; }
    }

    // Custom checked exception
    static class ConfigException extends Exception {
        ConfigException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class FakeResource implements AutoCloseable {
        private final String name;
        private final boolean failOnClose;

        FakeResource(String name, boolean failOnClose) {
            this.name = name;
            this.failOnClose = failOnClose;
            System.out.println("  Opened " + name);
        }

        void work(boolean fail) {
            System.out.println("  Working with " + name);
            if (fail) throw new IllegalStateException("Work failed in " + name);
        }

        @Override
        public void close() {
            System.out.println("  Closing " + name);
            if (failOnClose) throw new RuntimeException("Close failed in " + name);
        }
    }

    static int parsePort(String raw) throws ConfigException {
        try {
            int port = Integer.parseInt(raw);
            if (port < 1 || port > 65535) {
                throw new IllegalArgumentException("Port out of range: " + port);
            }
            return port;
        } catch (IllegalArgumentException ex) {
            throw new ConfigException("Invalid port configuration: '" + raw + "'", ex);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Custom Exception & Cause Chaining ===");
        try {
            System.out.println("Parsed port: " + parsePort("8080"));
            parsePort("not-a-number");
        } catch (ConfigException ex) {
            System.out.println("Caught: " + ex.getMessage());
            System.out.println("Root cause: " + ex.getCause().getClass().getSimpleName()
                    + " -> " + ex.getCause().getMessage());
        }

        System.out.println("\n=== 2. Domain Unchecked Exception ===");
        try {
            double balance = 100.0, withdraw = 250.0;
            if (withdraw > balance) throw new InsufficientFundsException(withdraw - balance);
        } catch (InsufficientFundsException ex) {
            System.out.println("Caught: " + ex.getMessage() + " (shortfall=" + ex.getShortfall() + ")");
        }

        System.out.println("\n=== 3. try-with-resources & Suppressed Exceptions ===");
        try (FakeResource r1 = new FakeResource("DB-Conn", false);
             FakeResource r2 = new FakeResource("Temp-Stream", true)) {
            r1.work(false);
            r2.work(true);
        } catch (IllegalStateException ex) {
            System.out.println("Primary exception: " + ex.getMessage());
            for (Throwable sup : ex.getSuppressed()) {
                System.out.println("  Suppressed: " + sup.getMessage());
            }
        }
    }
}
