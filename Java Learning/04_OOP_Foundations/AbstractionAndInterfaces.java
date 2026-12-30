/**
 * Module 04: Abstract Classes, Interfaces (default/static/private), and Composition over Inheritance.
 */
public class AbstractionAndInterfaces {
    interface Printable {
        void print();

        // Java 8 default method: adds behavior without breaking existing implementations
        default void printWithBanner(String title) {
            System.out.println(formatBanner(title));
            print();
        }

        // Java 9 private helper method inside interface
        private String formatBanner(String title) {
            return "--- " + title.toUpperCase() + " ---";
        }
    }

    interface Chargeable {
        int batteryPercent();
        default boolean needsCharge() { return batteryPercent() < 20; }
    }

    static abstract class Device {
        private final String model;
        Device(String model) { this.model = model; }
        String getModel() { return model; }
        abstract String bootMessage();
    }

    // Single class inheritance + multiple interface implementations
    static class SmartPrinter extends Device implements Printable, Chargeable {
        private final int battery;

        SmartPrinter(String model, int battery) {
            super(model);
            this.battery = battery;
        }

        @Override String bootMessage() { return getModel() + " booting print engine..."; }
        @Override public void print() { System.out.println("Printing document on " + getModel()); }
        @Override public int batteryPercent() { return battery; }
    }

    // Composition over Inheritance: Car HAS-A Engine (easily swappable!)
    interface Engine { String start(); }
    static class ElectricEngine implements Engine {
        @Override public String start() { return "Silent electric hum..."; }
    }
    static class HybridEngine implements Engine {
        @Override public String start() { return "Quiet hybrid startup."; }
    }
    static class Car {
        private final Engine engine; // injected dependency
        Car(Engine engine) { this.engine = engine; }
        void drive() { System.out.println("Driving: " + engine.start()); }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Abstract Class + Multiple Interfaces ===");
        SmartPrinter printer = new SmartPrinter("PocketJet-21", 15);
        System.out.println(printer.bootMessage());
        printer.printWithBanner("Invoice");
        System.out.println("Needs charge? " + printer.needsCharge() + " (" + printer.batteryPercent() + "%)");

        System.out.println("\n=== 2. Composition over Inheritance ===");
        new Car(new ElectricEngine()).drive();
        new Car(new HybridEngine()).drive();
    }
}
