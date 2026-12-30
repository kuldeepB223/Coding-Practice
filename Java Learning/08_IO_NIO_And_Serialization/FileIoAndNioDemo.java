import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Comparator;
import java.util.stream.Stream;

/**
 * Module 08: NIO.2 Path/Files, UTF-8 Buffered I/O, Streaming Lines, and Directory Walking.
 * Uses a temporary directory and cleans it up in a finally block.
 */
public class FileIoAndNioDemo {
    public static void main(String[] args) throws IOException {
        Path tempDir = Files.createTempDirectory("java-io-demo-");
        try {
            Path notesFile = tempDir.resolve("notes.txt");
            Path subDir = tempDir.resolve("nested");
            Files.createDirectories(subDir);
            Path logFile = subDir.resolve("app.log");

            System.out.println("=== 1. Writing & Reading Small Files (Files API, UTF-8) ===");
            String content = "Line 1: Java NIO.2\nLine 2: Always use UTF-8\nLine 3: Wrap streams in try-with-resources\n";
            Files.writeString(notesFile, content, StandardCharsets.UTF_8);
            System.out.println("Bytes written: " + Files.size(notesFile));
            System.out.print(Files.readString(notesFile, StandardCharsets.UTF_8));

            System.out.println("\n=== 2. Buffered Streaming for Large Files ===");
            try (BufferedWriter writer = Files.newBufferedWriter(logFile, StandardCharsets.UTF_8)) {
                for (int i = 1; i <= 5; i++) {
                    writer.write((i % 2 == 0 ? "ERROR" : "INFO") + " event #" + i);
                    writer.newLine();
                }
            }

            try (Stream<String> lines = Files.lines(logFile, StandardCharsets.UTF_8)) {
                long errorCount = lines.filter(line -> line.startsWith("ERROR")).count();
                System.out.println("ERROR lines counted lazily: " + errorCount);
            }

            try (BufferedReader reader = Files.newBufferedReader(logFile, StandardCharsets.UTF_8)) {
                System.out.println("First log line via BufferedReader: " + reader.readLine());
            }

            System.out.println("\n=== 3. Walking Directory Tree ===");
            try (Stream<Path> paths = Files.walk(tempDir)) {
                paths.sorted().forEach(p -> System.out.println("  " + tempDir.relativize(p)));
            }
        } finally {
            // Recursively delete temp directory (reverse order deletes children before parents)
            try (Stream<Path> paths = Files.walk(tempDir)) {
                paths.sorted(Comparator.reverseOrder()).forEach(p -> {
                    try { Files.deleteIfExists(p); } catch (IOException ignored) {}
                });
            }
            System.out.println("\nCleaned up temp directory cleanly.");
        }
    }
}
