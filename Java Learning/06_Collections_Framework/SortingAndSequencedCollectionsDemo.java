import java.util.*;

/**
 * Module 06: Comparable vs Comparator and Java 21 Sequenced Collections.
 */
public class SortingAndSequencedCollectionsDemo {
    static class Student implements Comparable<Student> {
        final String name;
        final int grade;
        final int age;

        Student(String name, int grade, int age) {
            this.name = name;
            this.grade = grade;
            this.age = age;
        }

        // Natural order: highest grade first, then alphabetical name
        @Override
        public int compareTo(Student other) {
            int cmp = Integer.compare(other.grade, this.grade); // descending
            return cmp != 0 ? cmp : this.name.compareTo(other.name);
        }

        @Override
        public String toString() {
            return name + "(g=" + grade + ",a=" + age + ")";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Comparable (Natural Ordering) ===");
        List<Student> students = new ArrayList<>(List.of(
                new Student("Riya", 92, 21),
                new Student("Aman", 88, 20),
                new Student("Kabir", 92, 19),
                new Student("Zoya", 75, 22)
        ));
        Collections.sort(students);
        System.out.println("Natural sort (grade desc, name asc): " + students);

        System.out.println("\n=== 2. Chained Comparator (Custom Ordering) ===");
        students.sort(Comparator.comparingInt((Student s) -> s.age)
                .thenComparing(s -> s.name));
        System.out.println("By age asc, name asc: " + students);

        System.out.println("\n=== 3. Java 21 SequencedCollection ===");
        SequencedCollection<String> seq = new ArrayList<>(List.of("Second", "Third"));
        seq.addFirst("First");
        seq.addLast("Fourth");
        System.out.println("First    : " + seq.getFirst());
        System.out.println("Last     : " + seq.getLast());
        System.out.println("Reversed : " + seq.reversed()); // live view!

        System.out.println("\n=== 4. Java 21 SequencedMap ===");
        SequencedMap<String, Integer> sm = new LinkedHashMap<>();
        sm.putFirst("alpha", 1);
        sm.putLast("beta", 2);
        sm.putLast("gamma", 3);
        System.out.println("firstEntry   : " + sm.firstEntry());
        System.out.println("lastEntry    : " + sm.lastEntry());
        System.out.println("reversed map : " + sm.reversed());
    }
}
