import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Module 10: Self-Checking Exercises (Runtime Annotation Validator & Decorator Chain).
 */
public class Exercises {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface NotBlank {}

    static class UserForm {
        @NotBlank final String username;
        @NotBlank final String email;
        final String bio; // optional — no annotation

        UserForm(String username, String email, String bio) {
            this.username = username;
            this.email = email;
            this.bio = bio;
        }
    }

    // Simple Bean-Validation-style processor using Reflection
    static List<String> validate(Object target) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        for (Field f : target.getClass().getDeclaredFields()) {
            if (f.isAnnotationPresent(NotBlank.class)) {
                f.setAccessible(true);
                Object val = f.get(target);
                if (!(val instanceof String s) || s.isBlank()) {
                    errors.add(f.getName() + " must not be blank");
                }
            }
        }
        return errors;
    }

    // Decorator chain for text formatting
    interface TextTransform { String apply(String input); }
    static TextTransform compose(List<TextTransform> transforms) {
        return input -> {
            String current = input;
            for (TextTransform t : transforms) current = t.apply(current);
            return current;
        };
    }

    private static int passed = 0, failed = 0;
    private static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) throws IllegalAccessException {
        check("Valid UserForm has 0 errors", validate(new UserForm("aarav", "a@b.com", "")).isEmpty());
        List<String> errs = validate(new UserForm("  ", null, "hi"));
        check("Invalid UserForm catches 2 @NotBlank errors", errs.size() == 2);

        TextTransform pipeline = compose(List.of(String::strip, String::toLowerCase, s -> "[" + s + "]"));
        check("Decorator pipeline", "[java 21]".equals(pipeline.apply("  Java 21  ")));

        System.out.printf("%nSummary: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
