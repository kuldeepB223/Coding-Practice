import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Module 08: Java Serialization, serialVersionUID, and transient Fields.
 */
public class SerializationDemo {
    static class UserSession implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;

        private final String username;
        private final String role;
        private transient String authToken; // skipped during serialization!

        UserSession(String username, String role, String authToken) {
            this.username = username;
            this.role = role;
            this.authToken = authToken;
        }

        @Override
        public String toString() {
            return "UserSession{username='" + username + "', role='" + role + "', authToken=" + authToken + "}";
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Path tempFile = Files.createTempFile("session-", ".ser");
        try {
            UserSession original = new UserSession("priya", "ADMIN", "super-secret-token");
            System.out.println("Before serialize : " + original);

            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(tempFile))) {
                out.writeObject(original);
            }

            UserSession restored;
            try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(tempFile))) {
                restored = (UserSession) in.readObject();
            }

            System.out.println("After deserialize: " + restored + " (transient field became null!)");
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
