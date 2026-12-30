/**
 * Module 02: if/else, Modern Switch Expressions, Loops, break/continue, and Labeled break.
 */
public class ControlFlowDemo {
    static String gradeFor(int score) {
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    static String describeDay(String day) {
        return switch (day.toUpperCase()) {
            case "MON" -> "Start strong!";
            case "TUE", "WED", "THU" -> "Deep focus midweek";
            case "FRI" -> {
                String msg = "Wrap up & ship";
                yield msg + " (almost weekend!)"; // yield returns from block branch
            }
            case "SAT", "SUN" -> "Rest & recharge";
            default -> throw new IllegalArgumentException("Invalid day: " + day);
        };
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Guard Clauses & if/else ===");
        for (int s : new int[]{95, 82, 67, 45}) {
            System.out.printf("Score %d -> Grade %s%n", s, gradeFor(s));
        }

        System.out.println("\n=== 2. Modern Switch Expressions ===");
        for (String d : new String[]{"MON", "WED", "FRI", "SUN"}) {
            System.out.println(d + ": " + describeDay(d));
        }

        System.out.println("\n=== 3. while vs do-while ===");
        int n = 3;
        while (n > 0) {
            System.out.print(n + " ");
            n--;
        }
        System.out.println("Blastoff!");

        int x = 10;
        do {
            System.out.println("do-while ran once even though x < 5 is " + (x < 5));
        } while (x < 5);

        System.out.println("\n=== 4. continue & Labeled break ===");
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int target = 5;
        int foundRow = -1, foundCol = -1;

        outer:
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (grid[r][c] == target) {
                    foundRow = r;
                    foundCol = c;
                    break outer; // breaks BOTH loops immediately
                }
            }
        }
        System.out.printf("Found %d at [%d][%d]%n", target, foundRow, foundCol);

        System.out.print("Odd numbers 1..9: ");
        for (int i = 1; i <= 9; i++) {
            if (i % 2 == 0) continue;
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
