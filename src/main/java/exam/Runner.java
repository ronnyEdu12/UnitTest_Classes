package exam;

/**
 * מייצג רץ: שם, זמן התחלה וזמן סיום.
 */
public class Runner {
    private final String name;
    private final Time startTime;
    private final Time endTime;

    /**
     * @param name שם הרץ (לא null/ריק)
     * @param startTime זמן התחלה (לא null)
     * @param endTime זמן סיום (לא null; נניח מאוחר או שווה להתחלה)
     */
    public Runner(String name, Time startTime, Time endTime) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name required");
        }
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("times required");
        }
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getName() { return name; }
    public Time getStartTime() { return startTime; }
    public Time getEndTime() { return endTime; }

    /**
     * TODO (סעיף א׳):
     * חשבו והחזירו את משך הריצה בשניות (end - start).
     * נניח שזמן הסיום אינו קודם לזמן ההתחלה.
     * אין להשתמש בזרמים/ספריות; חשבון פשוט.
     */
    public int durationSeconds() {
        // ===== YOUR CODE  =====
        throw new UnsupportedOperationException("TODO: implement durationSeconds()");
        // ============================
    }
}
