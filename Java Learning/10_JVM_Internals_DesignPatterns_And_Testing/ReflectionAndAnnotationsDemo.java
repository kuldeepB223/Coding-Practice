import java.lang.annotation.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Module 10: Custom Annotations + Reflection (How JUnit & Spring Work Under the Hood!).
 */
public class ReflectionAndAnnotationsDemo {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface MiniTest {
        String description() default "";
    }

    static class SampleSuite {
        @MiniTest(description = "Addition sanity check")
        public void testAddition() {
            if (2 + 2 != 4) throw new AssertionError("Expected 4");
        }

        @MiniTest(description = "String reversal check")
        public void testReverse() {
            String rev = new StringBuilder("java").reverse().toString();
            if (!"avaj".equals(rev)) throw new AssertionError("Expected avaj, got " + rev);
        }

        public void helperNotATest() {
            throw new AssertionError("Should never be invoked by runner!");
        }
    }

    static void runSuite(Object suite) throws IllegalAccessException {
        int passed = 0, failed = 0;
        for (Method m : suite.getClass().getDeclaredMethods()) {
            if (m.isAnnotationPresent(MiniTest.class)) {
                MiniTest meta = m.getAnnotation(MiniTest.class);
                try {
                    m.invoke(suite);
                    passed++;
                    System.out.printf("  [PASS] %-15s (%s)%n", m.getName(), meta.description());
                } catch (InvocationTargetException ex) {
                    failed++;
                    System.out.printf("  [FAIL] %-15s -> %s%n", m.getName(), ex.getCause().getMessage());
                }
            }
        }
        System.out.printf("MiniTest summary: %d passed, %d failed%n", passed, failed);
    }

    public static void main(String[] args) throws IllegalAccessException {
        System.out.println("=== Running Custom Annotation-Driven Test Runner ===");
        runSuite(new SampleSuite());
    }
}
