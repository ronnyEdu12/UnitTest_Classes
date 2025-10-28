package exam;

/**
 * מחלקת עזר לזמני ריצה: דקות ושניות בטווח 0..59.
 */
public class Time {
    private final int minutes; // 0..59
    private final int seconds; // 0..59

    public Time(int minutes, int seconds) {
        if (minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("minutes must be 0..59");
        }
        if (seconds < 0 || seconds > 59) {
            throw new IllegalArgumentException("seconds must be 0..59");
        }
        this.minutes = minutes;
        this.seconds = seconds;
    }

    public int getMinutes() { return minutes; }
    public int getSeconds() { return seconds; }

    /** המרה לשניות כוללות. */
    public int toTotalSeconds() {
        return minutes * 60 + seconds;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", minutes, seconds);
    }
}
