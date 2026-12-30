import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

/**
 * Module 08: Self-Checking NIO.2 File Processing Exercises.
 */
public class Exercises {
    record Product(String name, double price) {}

    // 1. Parse CSV lines (skipping header) into Product records
    static List<Product> parseProductsCsv(Path csvFile) throws IOException {
        try (Stream<String> lines = Files.lines(csvFile, StandardCharsets.UTF_8)) {
            return lines.skip(1)
                    .filter(l -> !l.isBlank())
                    .map(l -> l.split(","))
                    .map(parts -> new Product(parts[0].strip(), Double.parseDouble(parts[1].strip())))
                    .toList();
        }
    }

    // 2. Count word frequencies in a UTF-8 text file
    static Map<String, Integer> wordCount(Path file) throws IOException {
        Map<String, Integer> counts = new HashMap<>();
        try (Stream<String> lines = Files.lines(file, StandardCharsets.UTF_8)) {
            lines.flatMap(l -> Arrays.stream(l.toLowerCase().split("\\W+")))
                    .filter(w -> !w.isBlank())
                    .forEach(w -> counts.merge(w, 1, Integer::sum));
        }
        return counts;
    }

    // 3. Calculate total byte size of all regular files in a directory tree
    static long directorySizeBytes(Path dir) throws IOException {
        try (Stream<Path> paths = Files.walk(dir)) {
            long total = 0;
            for (Path p : paths.toList()) {
                if (Files.isRegularFile(p)) total += Files.size(p);
            }
            return total;
        }
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("java-io-ex-");
        try {
            Path csv = dir.resolve("products.csv");
            Files.writeString(csv, "name,price\nKeyboard,1500.5\nMouse,750.0\n", StandardCharsets.UTF_8);
            List<Product> products = parseProductsCsv(csv);
            check("parseProductsCsv size == 2", products.size() == 2);
            check("parseProductsCsv first item", products.get(0).equals(new Product("Keyboard", 1500.5)));

            Path txt = dir.resolve("sample.txt");
            Files.writeString(txt, "Java NIO Java\nStreams and Java!", StandardCharsets.UTF_8);
            Map<String, Integer> wc = wordCount(txt);
            check("wordCount('java') == 3", wc.getOrDefault("java", 0) == 3);
            check("wordCount('nio') == 1", wc.getOrDefault("nio", 0) == 1);

            long expectedSize = Files.size(csv) + Files.size(txt);
            check("directorySizeBytes", directorySizeBytes(dir) == expectedSize);
        } finally {
            try (Stream<Path> paths = Files.walk(dir)) {
                paths.sorted(Comparator.reverseOrder()).forEach(p -> {
                    try { Files.deleteIfExists(p); } catch (IOException ignored) {}
                });
            }
        }
        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
