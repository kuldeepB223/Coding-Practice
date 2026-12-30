import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Module 04: The Object Contract — equals(), hashCode(), toString().
 */
public class ObjectContractDemo {
    // BROKEN: overrides equals() without hashCode()
    static class BrokenUser {
        final String id;
        BrokenUser(String id) { this.id = id; }

        @Override
        public boolean equals(Object o) {
            return (o instanceof BrokenUser other) && Objects.equals(id, other.id);
        }
        // Missing hashCode()!
    }

    // CORRECT: overrides BOTH equals() and hashCode() consistently
    static class ProperUser {
        final String id;
        final String name;

        ProperUser(String id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ProperUser other)) return false;
            return Objects.equals(id, other.id); // identity by id
        }

        @Override
        public int hashCode() {
            return Objects.hash(id); // uses the exact same field(s) as equals()!
        }

        @Override
        public String toString() {
            return "ProperUser{id='" + id + "', name='" + name + "'}";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Broken equals() without hashCode() ===");
        Set<BrokenUser> brokenSet = new HashSet<>();
        brokenSet.add(new BrokenUser("U1"));
        System.out.println("contains(new BrokenUser(\"U1\")): " + brokenSet.contains(new BrokenUser("U1"))
                + "  <-- BUG! Different hash bucket!");

        System.out.println("\n=== 2. Proper equals() + hashCode() ===");
        Set<ProperUser> properSet = new HashSet<>();
        ProperUser u1 = new ProperUser("U1", "Ananya");
        ProperUser u2 = new ProperUser("U1", "Ananya K.");
        properSet.add(u1);
        System.out.println("u1.equals(u2)      : " + u1.equals(u2));
        System.out.println("same hashCode?     : " + (u1.hashCode() == u2.hashCode()));
        System.out.println("contains(u2)?      : " + properSet.contains(u2));
        System.out.println("toString()         : " + u1);
    }
}
