/** Tiny assertion helper so every topic's tests run with plain javac, no libraries. */
public final class Check {
    private static int passed = 0;
    private static int failed = 0;

    private Check() {
    }

    public static void that(boolean condition, String name) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void equal(Object expected, Object actual, String name) {
        boolean same = expected == null ? actual == null : expected.equals(actual);
        that(same, same ? name : name + " (expected " + expected + ", got " + actual + ")");
    }

    public static void throwsException(Class<? extends Throwable> type, Runnable action, String name) {
        try {
            action.run();
            that(false, name + " (nothing was thrown)");
        } catch (Throwable t) {
            that(type.isInstance(t), name);
        }
    }

    /** Prints the totals and exits with 1 if anything failed, so CI goes red. */
    public static void finish() {
        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
