package exam;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for RaceUtils.
 * - English-only messages (ASCII).
 * - Generic feedback that does not reveal the exact solution.
 * - Assumes the following exist in package exam:
 *     Time(int minutes, int seconds)
 *     Runner(String name, Time startTime, Time endTime) with int durationSeconds()
 *     RaceUtils.totalSecond(Runner[] arr) -> String (fastest name or null)
 *     RaceUtils.printFastest(Runner[][] groups) -> prints one line per group
 */
@DisplayName("TODO-2/3: RaceUtils (General Feedback)")
class RaceUtilsTest {

    private Runner run(String name, int sm, int ss, int em, int es) {
        return new Runner(name, new Time(sm, ss), new Time(em, es));
    }

    /** Ensure the tested callable does not throw UnsupportedOperationException. */
    private void expectNotUOE(Runnable r, String todoTag) {
        try {
            r.run();
        } catch (UnsupportedOperationException e) {
            fail(todoTag + ": method not implemented yet");
        }
    }

    // ===== TODO-2: totalSecond =====

    @Test
    @DisplayName("TODO-2: choose correct fastest name")
    void picksFastestName() {
        Runner[] arr = new Runner[] {
                run("Dana",  2, 10, 4,  0),  // 110
                run("Cody",  1, 30, 2, 20),  // 50 (fastest)
                run("Bob",   0, 10, 1, 10)   // 60
        };
        expectNotUOE(() ->
                assertEquals("Cody", RaceUtils.totalSecond(arr),
                        "TODO-2: result does not match expectations"), "TODO-2");
    }

    @Test
    @DisplayName("TODO-2: null or empty -> expected null")
    void nullOrEmpty() {
        expectNotUOE(() -> {
            assertNull(RaceUtils.totalSecond(null), "TODO-2: result does not match expectations");
            assertNull(RaceUtils.totalSecond(new Runner[0]), "TODO-2: result does not match expectations");
        }, "TODO-2");
    }

    @Test
    @DisplayName("TODO-2: handle null elements inside array")
    void ignoreNullElements() {
        Runner[] arr = new Runner[] {
                null,
                run("A", 0, 0, 0, 30),  // 30
                null,
                run("B", 0, 0, 0, 40)   // 40
        };
        expectNotUOE(() ->
                assertEquals("A", RaceUtils.totalSecond(arr),
                        "TODO-2: result does not match expectations"), "TODO-2");
    }

    @Test
    @DisplayName("TODO-2: tie -> keep first occurrence")
    void tieTakesFirst() {
        Runner[] arr = new Runner[] {
                run("First",  0, 0, 0, 50),
                run("Second", 0, 0, 0, 50)
        };
        expectNotUOE(() ->
                assertEquals("First", RaceUtils.totalSecond(arr),
                        "TODO-2: result does not match expectations"), "TODO-2");
    }

    @Test
    @DisplayName("TODO-2: all nulls -> expected null")
    void allNulls() {
        Runner[] arr = new Runner[] { null, null };
        expectNotUOE(() ->
                assertNull(RaceUtils.totalSecond(arr),
                        "TODO-2: result does not match expectations"), "TODO-2");
    }

    // ===== TODO-3: printFastest =====

    @Test
    @DisplayName("TODO-3: one line per group (including 'null' for empty group)")
    void oneLinePerGroup() {
        Runner[] g1 = new Runner[] {
                run("Alice", 0, 30, 1,  0),  // 30
                run("Ben",   0, 20, 1,  0)   // 40
        }; // expected: Alice

        Runner[] g2 = new Runner[] { }; // expected: null

        Runner[] g3 = new Runner[] {
                run("Ron",  2,  0, 3,  0),  // 60
                run("Avi",  2,  0, 2, 50)   // 50 (fastest)
        }; // expected: Avi

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        System.setOut(new PrintStream(baos));
        try {
            expectNotUOE(() ->
                    RaceUtils.printFastest(new Runner[][] { g1, g2, g3 }), "TODO-3");
        } finally {
            System.setOut(orig);
        }

        String[] lines = baos.toString().replace("\r", "").split("\n");
        assertEquals(3, lines.length, "TODO-3: output does not match expectations");
        assertEquals("Alice", lines[0], "TODO-3: output does not match expectations");
        assertEquals("null",  lines[1], "TODO-3: output does not match expectations");
        assertEquals("Avi",   lines[2], "TODO-3: output does not match expectations");
    }

    @Test
    @DisplayName("TODO-3: groups with null elements")
    void groupWithNulls() {
        Runner[] g1 = new Runner[] { null, run("Zed", 0, 0, 0, 5), null }; // expected: Zed
        Runner[] g2 = new Runner[] { null, null }; // expected: null

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        System.setOut(new PrintStream(baos));
        try {
            expectNotUOE(() ->
                    RaceUtils.printFastest(new Runner[][] { g1, g2 }), "TODO-3");
        } finally {
            System.setOut(orig);
        }

        String[] lines = baos.toString().replace("\r", "").split("\n");
        assertEquals(2, lines.length, "TODO-3: output does not match expectations");
        assertEquals("Zed",  lines[0], "TODO-3: output does not match expectations");
        assertEquals("null", lines[1], "TODO-3: output does not match expectations");
    }

    @Test
    @DisplayName("TODO-3: groups == null -> no output")
    void nullGroups() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        System.setOut(new PrintStream(baos));
        try {
            expectNotUOE(() ->
                    RaceUtils.printFastest(null), "TODO-3");
        } finally {
            System.setOut(orig);
        }

        String out = baos.toString();
        assertEquals("", out, "TODO-3: output does not match expectations");
    }
}
