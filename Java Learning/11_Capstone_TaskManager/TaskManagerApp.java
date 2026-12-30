import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Module 11 Capstone: Thread-Safe, Persistent, Event-Driven Task Manager (Java 21).
 *
 * Integrates: Records, Sealed Interfaces, Exhaustive Switch, Generics, Custom Exceptions,
 * ConcurrentHashMap, Streams, Optional, java.time, NIO.2 UTF-8 persistence, Virtual Threads,
 * CompletableFuture, Repository + Observer + Strategy patterns, and automated self-tests.
 */
public class TaskManagerApp {
    enum Priority { LOW, MEDIUM, HIGH }
    enum Status { TODO, IN_PROGRESS, DONE }

    // Immutable Record with compact constructor validation (Module 07)
    record Task(long id, String title, Priority priority, Status status, Instant createdAt) {
        Task {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Task title cannot be blank");
            }
            Objects.requireNonNull(priority, "priority");
            Objects.requireNonNull(status, "status");
            Objects.requireNonNull(createdAt, "createdAt");
            title = title.strip();
        }

        Task withStatus(Status newStatus) {
            return new Task(id, title, priority, newStatus, createdAt);
        }
    }

    // Sealed Domain Events for Observer pattern (Module 07 + Module 10)
    sealed interface TaskEvent permits TaskCreated, TaskStatusChanged, TaskDeleted {}
    record TaskCreated(Task task) implements TaskEvent {}
    record TaskStatusChanged(Task task, Status oldStatus) implements TaskEvent {}
    record TaskDeleted(long taskId) implements TaskEvent {}

    interface EventListener { void onEvent(TaskEvent event); }

    // Custom domain exception (Module 05)
    static class TaskNotFoundException extends RuntimeException {
        TaskNotFoundException(long id) { super("Task not found: id=" + id); }
    }

    // Generic Repository interface (Module 04 + Module 05 + DIP from SOLID)
    interface Repository<ID, T> {
        T save(T item);
        Optional<T> findById(ID id);
        List<T> findAll();
        boolean deleteById(ID id);
    }

    // Thread-safe in-memory Repository (Module 06 + Module 09)
    static class InMemoryTaskRepository implements Repository<Long, Task> {
        private final ConcurrentMap<Long, Task> store = new ConcurrentHashMap<>();

        @Override public Task save(Task item) {
            store.put(item.id(), item);
            return item;
        }
        @Override public Optional<Task> findById(Long id) { return Optional.ofNullable(store.get(id)); }
        @Override public List<Task> findAll() { return new ArrayList<>(store.values()); }
        @Override public boolean deleteById(Long id) { return store.remove(id) != null; }
    }

    // Core Service Layer
    static class TaskService {
        private final Repository<Long, Task> repo;
        private final AtomicLong idSeq = new AtomicLong(1);
        private final List<EventListener> listeners = new CopyOnWriteArrayList<>();

        TaskService(Repository<Long, Task> repo) { this.repo = repo; }

        void subscribe(EventListener listener) { listeners.add(listener); }

        private void publish(TaskEvent event) {
            for (EventListener l : listeners) l.onEvent(event);
        }

        Task create(String title, Priority priority) {
            Task task = new Task(idSeq.getAndIncrement(), title, priority, Status.TODO, Instant.now());
            repo.save(task);
            publish(new TaskCreated(task));
            return task;
        }

        Task updateStatus(long id, Status newStatus) {
            Task existing = repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
            Task updated = existing.withStatus(newStatus);
            repo.save(updated);
            publish(new TaskStatusChanged(updated, existing.status()));
            return updated;
        }

        void delete(long id) {
            if (!repo.deleteById(id)) throw new TaskNotFoundException(id);
            publish(new TaskDeleted(id));
        }

        List<Task> query(Comparator<Task> sortOrder) {
            return repo.findAll().stream().sorted(sortOrder).toList();
        }

        Map<Status, Long> countByStatus() {
            return repo.findAll().stream()
                    .collect(Collectors.groupingBy(Task::status, Collectors.counting()));
        }

        // NIO.2 UTF-8 persistence (Module 08)
        void saveToCsv(Path file) throws IOException {
            try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                w.write("id|title|priority|status|createdAt");
                w.newLine();
                for (Task t : query(Comparator.comparingLong(Task::id))) {
                    String safeTitle = t.title().replace("|", " ");
                    w.write(String.join("|",
                            String.valueOf(t.id()),
                            safeTitle,
                            t.priority().name(),
                            t.status().name(),
                            t.createdAt().toString()));
                    w.newLine();
                }
            }
        }

        static TaskService loadFromCsv(Path file) throws IOException {
            InMemoryTaskRepository repo = new InMemoryTaskRepository();
            TaskService svc = new TaskService(repo);
            long maxId = 0;
            try (Stream<String> lines = Files.lines(file, StandardCharsets.UTF_8)) {
                for (String line : lines.skip(1).filter(l -> !l.isBlank()).toList()) {
                    String[] p = line.split("\\|");
                    Task t = new Task(
                            Long.parseLong(p[0]),
                            p[1],
                            Priority.valueOf(p[2]),
                            Status.valueOf(p[3]),
                            Instant.parse(p[4])
                    );
                    repo.save(t);
                    maxId = Math.max(maxId, t.id());
                }
            }
            svc.idSeq.set(maxId + 1);
            return svc;
        }
    }

    // Exhaustive Java 21 pattern matching formatter
    static String formatEvent(TaskEvent event) {
        return switch (event) {
            case TaskCreated(var t) -> "[CREATED] #" + t.id() + " " + t.title() + " (" + t.priority() + ")";
            case TaskStatusChanged(var t, var old) -> "[UPDATED] #" + t.id() + " " + old + " -> " + t.status();
            case TaskDeleted(var id) -> "[DELETED] #" + id;
        };
    }

    public static void main(String[] args) throws Exception {
        TaskService service = new TaskService(new InMemoryTaskRepository());
        List<String> auditLog = Collections.synchronizedList(new ArrayList<>());
        service.subscribe(e -> {
            String msg = formatEvent(e);
            auditLog.add(msg);
            System.out.println("  " + msg);
        });

        System.out.println("=== 1. Creating & Updating Tasks ===");
        Task t1 = service.create("Master Java Fundamentals", Priority.HIGH);
        Task t2 = service.create("Practice Collections & Streams", Priority.MEDIUM);
        Task t3 = service.create("Build Virtual Threads Demo", Priority.HIGH);
        service.updateStatus(t1.id(), Status.DONE);
        service.updateStatus(t2.id(), Status.IN_PROGRESS);

        System.out.println("\n=== 2. Strategy Sorting (High Priority First) ===");
        service.query(Comparator.comparing(Task::priority).reversed().thenComparingLong(Task::id))
                .forEach(t -> System.out.printf("  #%d [%-11s] [%-6s] %s%n",
                        t.id(), t.status(), t.priority(), t.title()));

        System.out.println("\n=== 3. Status Summary ===");
        System.out.println("  " + service.countByStatus());

        System.out.println("\n=== 4. Async Save & Reload via Virtual Threads + NIO.2 ===");
        Path tempCsv = Files.createTempFile("tasks-capstone-", ".csv");
        try (ExecutorService vExec = Executors.newVirtualThreadPerTaskExecutor()) {
            CompletableFuture.runAsync(() -> {
                try { service.saveToCsv(tempCsv); } catch (IOException ex) { throw new RuntimeException(ex); }
            }, vExec).join();

            TaskService reloaded = TaskService.loadFromCsv(tempCsv);
            System.out.println("  Reloaded tasks count: " + reloaded.query(Comparator.comparingLong(Task::id)).size());

            // Verify domain exception on missing task
            boolean notFoundCaught = false;
            try { reloaded.delete(9999); } catch (TaskNotFoundException ex) { notFoundCaught = true; }

            // Delete t3 and verify
            reloaded.delete(t3.id());
            boolean checksOk = reloaded.query(Comparator.comparingLong(Task::id)).size() == 2
                    && notFoundCaught
                    && auditLog.size() == 5;
            System.out.println("\n=== Self-Verification: " + (checksOk ? "ALL PASSED" : "FAILED") + " ===");
            if (!checksOk) System.exit(1);
        } finally {
            Files.deleteIfExists(tempCsv);
        }
    }
}
