package exam;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * ConciseChecker – runs short checks with no JUnit and no external deps.
 * - Does not modify student code.
 * - Catches common exceptions (UnsupportedOperationException, NullPointerException,
 *   ArithmeticException, ArrayIndexOutOfBoundsException, IllegalArgumentException, etc.)
 *   and prints short, generic feedback only.
 * - If any checks fail, prints: "FAILED: X out of Y checks."
 *   If all pass, prints nothing.
 *
 * Assumptions (must exist in package exam):
 *   - class Time(int minutes, int seconds)
 *   - class Runner(String name, Time startTime, Time endTime) with int durationSeconds()
 *   - class RaceUtils with:
 *       String totalSecond(Runner[] arr)
 *       void   printFastest(Runner[][] groups)
 */
public class ConciseChecker {

    // counters
    private static int totalChecks = 0;
    private static int failedChecks = 0;

    public static void main(String[] args) {
        // ===== check solution-1: Runner.durationSeconds =====
        check_TODO1_basicDifference();
        check_TODO1_zeroWhenEqual();
        check_TODO1_secondsBorrow();
        check_TODO1_minuteOnly();
        check_TODO1_largeDiff();
        check_TODO1_nonNegative();

        // ===== check solution-2: RaceUtils.totalSecond =====
        check_TODO2_picksFastest();
        check_TODO2_nullOrEmpty();
        check_TODO2_ignoreNulls();
        check_TODO2_tieTakesFirst();
        check_TODO2_allNulls();

        // ===== check solution-3: RaceUtils.printFastest =====
        check_TODO3_oneLinePerGroup();
        check_TODO3_groupWithNulls();
        check_TODO3_nullGroups();

        // summary – printed only if there were failures
        if (failedChecks > 0) {
            System.out.println();
            System.out.println("FAILED: " + failedChecks + " out of " + totalChecks + " checks.");
        }
    }

    // --------------------------------------------------------------------
    // ======================  generic feedback helpers  ===================
    // --------------------------------------------------------------------
    private static void ok() { totalChecks++; }

    private static void failMsg(String msg) {
        totalChecks++;
        failedChecks++;
        System.out.println(msg);
    }

    /** map common exceptions to generic messages */
    private static String mapExceptionToMessage(String todoTag, Throwable t) {
        if (t == null) return todoTag + ": error occurred";
        if (t instanceof UnsupportedOperationException) return todoTag + ": not implemented yet";
        if (t instanceof NullPointerException)         return todoTag + ": null-related error";
        if (t instanceof ArithmeticException)          return todoTag + ": arithmetic error";
        if (t instanceof ArrayIndexOutOfBoundsException)return todoTag + ": array bounds error";
        if (t instanceof IllegalArgumentException)     return todoTag + ": invalid argument";
        return todoTag + ": check failed (review your logic)";
    }

    /** generic equality (no hints) */
    private static void expectEquals(String todoTag, Object expected, Object actual) {
        if (expected == null && actual == null) { ok(); return; }
        if (expected != null && expected.equals(actual)) { ok(); return; }
        failMsg(todoTag + ": result does not match expectations");
    }

    /** int equality */
    private static void expectEqualsInt(String todoTag, int expected, int actual) {
        if (expected == actual) { ok(); return; }
        failMsg(todoTag + ": result does not match expectations");
    }

    /** expect non-negative value */
    private static void expectNonNegative(String todoTag, int value, int expectedAlso) {
        if (value < 0) {
            failMsg(todoTag + ": possible logical issue");
            return;
        }
        expectEqualsInt(todoTag, expectedAlso, value);
    }

    // --------------------------------------------------------------------
    // ============================  check and run solution-1  ===============================
    // --------------------------------------------------------------------
    private static Runner run(String name, int sm, int ss, int em, int es) {
        return new Runner(name, new Time(sm, ss), new Time(em, es));
    }

    private static void check_TODO1_basicDifference() {
        final String TAG = "TODO-1";
        try {
            Runner r = run("A", 1, 20, 3, 5); // 80 -> 185 = 105
            int d = r.durationSeconds();
            expectEqualsInt(TAG, 105, d);
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO1_zeroWhenEqual() {
        final String TAG = "TODO-1";
        try {
            Runner r = run("B", 0, 0, 0, 0);
            expectEqualsInt(TAG, 0, r.durationSeconds());
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO1_secondsBorrow() {
        final String TAG = "TODO-1";
        try {
            Runner r = run("C", 1, 50, 2, 10); // expect 20
            expectEqualsInt(TAG, 20, r.durationSeconds());
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO1_minuteOnly() {
        final String TAG = "TODO-1";
        try {
            Runner r = run("D", 0, 10, 1, 10); // expect 60
            expectEqualsInt(TAG, 60, r.durationSeconds());
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO1_largeDiff() {
        final String TAG = "TODO-1";
        try {
            Runner r = run("E", 0, 0, 59, 59); // expect 3599
            expectEqualsInt(TAG, 3599, r.durationSeconds());
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO1_nonNegative() {
        final String TAG = "TODO-1";
        try {
            Runner r = run("F", 2, 0, 2, 30); // expect 30
            int d = r.durationSeconds();
            expectNonNegative(TAG, d, 30);
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    // --------------------------------------------------------------------
    // ============================  check and run solution-2  ===============================
    // --------------------------------------------------------------------
    private static void check_TODO2_picksFastest() {
        final String TAG = "TODO-2";
        try {
            Runner[] arr = new Runner[] {
                    run("Dana", 2,10, 4, 0),  // 110
                    run("Cody", 1,30, 2,20),  // 50  (fastest)
                    run("Bob",  0,10, 1,10)   // 60
            };
            String got = RaceUtils.totalSecond(arr);
            expectEquals(TAG, "Cody", got);
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO2_nullOrEmpty() {
        final String TAG = "TODO-2";
        try {
            String got1 = RaceUtils.totalSecond(null);
            if (got1 != null) failMsg(TAG + ": result does not match expectations"); else ok();

            String got2 = RaceUtils.totalSecond(new Runner[0]);
            if (got2 != null) failMsg(TAG + ": result does not match expectations"); else ok();
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO2_ignoreNulls() {
        final String TAG = "TODO-2";
        try {
            Runner[] arr = new Runner[] {
                    null,
                    run("A", 0,0, 0,30),  // 30
                    null,
                    run("B", 0,0, 0,40)   // 40
            };
            String got = RaceUtils.totalSecond(arr);
            expectEquals(TAG, "A", got);
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO2_tieTakesFirst() {
        final String TAG = "TODO-2";
        try {
            Runner[] arr = new Runner[] {
                    run("First",  0,0, 0,50),  // 50
                    run("Second", 0,0, 0,50)   // 50
            };
            String got = RaceUtils.totalSecond(arr);
            expectEquals(TAG, "First", got);
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    private static void check_TODO2_allNulls() {
        final String TAG = "TODO-2";
        try {
            Runner[] arr = new Runner[] { null, null };
            String got = RaceUtils.totalSecond(arr);
            if (got != null) failMsg(TAG + ": result does not match expectations"); else ok();
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
    }

    // --------------------------------------------------------------------
    // ============================  check and run solution-3  ===============================
    // --------------------------------------------------------------------
    private static void check_TODO3_oneLinePerGroup() {
        final String TAG = "TODO-3";
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        try {
            Runner[] g1 = new Runner[] {
                    run("Alice", 0,30, 1,0),   // 30
                    run("Ben",   0,20, 1,0)    // 40
            }; // expect: Alice

            Runner[] g2 = new Runner[] { }; // expect: null

            Runner[] g3 = new Runner[] {
                    run("Ron",  2,0,  3,0),   // 60
                    run("Avi",  2,0,  2,50)   // 50 (fastest)
            }; // expect: Avi

            System.setOut(new PrintStream(baos));
            RaceUtils.printFastest(new Runner[][] { g1, g2, g3 });

            String[] lines = baos.toString().replace("\r", "").split("\n");
            if (lines.length != 3) {
                failMsg(TAG + ": output does not match expectations");
            } else {
                if (!"Alice".equals(lines[0])) failMsg(TAG + ": output does not match expectations"); else ok();
                if (!"null".equals(lines[1]))  failMsg(TAG + ": output does not match expectations"); else ok();
                if (!"Avi".equals(lines[2]))   failMsg(TAG + ": output does not match expectations"); else ok();
            }
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
        finally { System.setOut(orig); }
    }

    private static void check_TODO3_groupWithNulls() {
        final String TAG = "TODO-3";
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        try {
            Runner[] g1 = new Runner[] { null, run("Zed", 0,0, 0,5), null }; // "Zed"
            Runner[] g2 = new Runner[] { null, null }; // "null"

            System.setOut(new PrintStream(baos));
            RaceUtils.printFastest(new Runner[][] { g1, g2 });

            String[] lines = baos.toString().replace("\r", "").split("\n");
            if (lines.length != 2) {
                failMsg(TAG + ": output does not match expectations");
            } else {
                if (!"Zed".equals(lines[0]))  failMsg(TAG + ": output does not match expectations"); else ok();
                if (!"null".equals(lines[1])) failMsg(TAG + ": output does not match expectations"); else ok();
            }
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
        finally { System.setOut(orig); }
    }

    private static void check_TODO3_nullGroups() {
        final String TAG = "TODO-3";
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        try {
            System.setOut(new PrintStream(baos));
            RaceUtils.printFastest(null);
            String out = baos.toString();
            if (out == null) out = "";
            if (out.length() != 0) {
                failMsg(TAG + ": output does not match expectations");
            } else {
                ok();
            }
        } catch (Throwable t) { failMsg(mapExceptionToMessage(TAG, t)); }
        finally { System.setOut(orig); }
    }
}
