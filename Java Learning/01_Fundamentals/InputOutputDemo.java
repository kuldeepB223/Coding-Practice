import java.util.Scanner;

/**
 * Module 01: Formatted Output (printf) and Safe Scanner Input Parsing.
 *
 * Note: This demo feeds a simulated input string to Scanner so you can run it
 * non-interactively and immediately see how Scanner works (including the classic newline trap).
 * To read from the keyboard instead, pass System.in: new Scanner(System.in)
 */
public class InputOutputDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. Formatted Output with printf ===");
        String item = "Java Book";
        int qty = 3;
        double unitPrice = 499.5;
        System.out.printf("%-12s | qty: %3d | unit: ₹%,8.2f | total: ₹%,9.2f%n",
                item, qty, unitPrice, qty * unitPrice);

        System.out.println("\n=== 2. Safe Scanner Parsing (Avoiding the nextInt/nextLine Trap) ===");
        String simulatedUserInput = """
                27
                Aarav Sharma
                94.5
                """;

        try (Scanner scanner = new Scanner(simulatedUserInput)) {
            // Best practice: always read the full line and parse explicitly!
            int age = Integer.parseInt(scanner.nextLine().trim());
            String fullName = scanner.nextLine().trim();
            double score = Double.parseDouble(scanner.nextLine().trim());

            System.out.printf("Parsed -> Name: %s | Age: %d | Score: %.1f%%%n", fullName, age, score);
        }

        System.out.println("\n=== 3. Demonstrating the Classic Newline Trap ===");
        try (Scanner scanner = new Scanner("42\nHello World\n")) {
            int number = scanner.nextInt();          // leaves '\n' sitting in the buffer!
            String empty = scanner.nextLine();       // reads "" up to the leftover '\n'!
            String actualLine = scanner.nextLine();  // reads "Hello World"
            System.out.println("number=" + number + ", rightAfterNextInt=\"" + empty
                    + "\", nextCall=\"" + actualLine + "\"");
        }

        System.out.println("\n=== 4. Command-Line Arguments ===");
        System.out.println("args.length = " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("  args[" + i + "] = " + args[i]);
        }
    }
}
