package hospital.triage;

public enum TriageLevel {
    EMERGENCY(1, "Red"),
    URGENT(2, "Yellow"),
    ROUTINE(3, "Green");

    private final int priority;
    private final String colorCode;

    TriageLevel(int priority, String colorCode) {
        this.priority = priority;
        this.colorCode = colorCode;
    }

    public int getPriority() {
        return priority;
    }

    public String getColorCode() {
        return colorCode;
    }
}
