package exam;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TODO-1: Runner.durationSeconds (חיווי כללי)")
class RunnerTest {

    private void expectNotUOE(Runnable r, String todoTag) {
        try {
            r.run();
        } catch (UnsupportedOperationException e) {
            fail(todoTag + ": הפעולה לא מומשה עדיין");
        }
    }

    @Test
    @DisplayName("TODO-1: חיסור בסיסי (בדיקת ערך צפוי)")
    void basicDifference() {
        Runner r = new Runner("A", new Time(1, 20), new Time(3, 5)); // 80 -> 185 => 105
        expectNotUOE(() -> {
            int d = r.durationSeconds();
            assertEquals(105, d, "TODO-1: התוצאה אינה תואמת לציפיות");
        }, "TODO-1");
    }

    @Test
    @DisplayName("TODO-1: start==end → תוצאת 0")
    void zeroWhenEqualTimes() {
        Runner r = new Runner("B", new Time(0, 0), new Time(0, 0));
        expectNotUOE(() -> assertEquals(0, r.durationSeconds(),
                "TODO-1: התוצאה אינה תואמת לציפיות"), "TODO-1");
    }

    @Test
    @DisplayName("TODO-1: מקרה נשיאת שניות (בדיקת עקביות)")
    void secondsBorrow() {
        Runner r = new Runner("C", new Time(1, 50), new Time(2, 10)); // צפוי 20
        expectNotUOE(() -> assertEquals(20, r.durationSeconds(),
                "TODO-1: התוצאה אינה תואמת לציפיות"), "TODO-1");
    }

    @Test
    @DisplayName("TODO-1: הפרש דקה מלאה")
    void minuteOnlyDiff() {
        Runner r = new Runner("D", new Time(0, 10), new Time(1, 10)); // צפוי 60
        expectNotUOE(() -> assertEquals(60, r.durationSeconds(),
                "TODO-1: התוצאה אינה תואמת לציפיות"), "TODO-1");
    }

    @Test
    @DisplayName("TODO-1: מקרה קצה גדול")
    void largeDiff() {
        Runner r = new Runner("E", new Time(0, 0), new Time(59, 59)); // צפוי 3599
        expectNotUOE(() -> assertEquals(3599, r.durationSeconds(),
                "TODO-1: התוצאה אינה תואמת לציפיות"), "TODO-1");
    }

    @Test
    @DisplayName("TODO-1: בדיקת אי-שליליות ותוצאה צפויה")
    void notNegativeIfSwapped() {
        Runner r = new Runner("F", new Time(2, 0), new Time(2, 30)); // צפוי 30
        expectNotUOE(() -> {
            int d = r.durationSeconds();
            assertTrue(d >= 0, "TODO-1: ייתכן שיש בעיה לוגית בחישוב");
            assertEquals(30, d, "TODO-1: התוצאה אינה תואמת לציפיות");
        }, "TODO-1");
    }
}
