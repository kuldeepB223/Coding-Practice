import java.time.*;
import java.time.format.DateTimeFormatter;

/**
 * Module 07: Immutable, Thread-Safe java.time API.
 */
public class DateTimeApiDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. LocalDate, Period, and Formatting ===");
        LocalDate start = LocalDate.of(2026, 12, 30);
        LocalDate target = start.plusWeeks(8);
        Period studyPeriod = Period.between(start, target);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy (EEE)");
        System.out.println("Start  : " + start.format(fmt));
        System.out.println("Target : " + target.format(fmt));
        System.out.println("Period : " + studyPeriod.getMonths() + " month(s), " + studyPeriod.getDays() + " day(s)");

        System.out.println("\n=== 2. Instant & Duration ===");
        Instant t1 = Instant.parse("2026-12-30T10:00:00Z");
        Instant t2 = Instant.parse("2026-12-30T11:35:20Z");
        Duration elapsed = Duration.between(t1, t2);
        System.out.printf("Duration: %d min (%d sec)%n", elapsed.toMinutes(), elapsed.toSeconds());

        System.out.println("\n=== 3. Timezone Conversion (ZonedDateTime) ===");
        ZonedDateTime ist = ZonedDateTime.of(2026, 12, 30, 22, 30, 0, 0, ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utc = ist.withZoneSameInstant(ZoneId.of("UTC"));
        ZonedDateTime ny = ist.withZoneSameInstant(ZoneId.of("America/New_York"));
        DateTimeFormatter fullFmt = DateTimeFormatter.ofPattern("dd MMM HH:mm z");
        System.out.println("IST      : " + ist.format(fullFmt));
        System.out.println("UTC      : " + utc.format(fullFmt));
        System.out.println("New York : " + ny.format(fullFmt));
    }
}
