package hospital.triage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Patient {
    private final int patientId;
    private final String name;
    private final int age;
    private final String gender;
    private final List<String> symptoms;
    private final String contact;
    private final LocalDateTime arrivalTime;
    private TriageLevel triageLevel;
    private String department;
    private String notes;

    public Patient(int patientId, String name, int age, String gender, List<String> symptoms, String contact) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.symptoms = new ArrayList<>(symptoms);
        this.contact = contact;
        this.arrivalTime = LocalDateTime.now();
        this.triageLevel = TriageLevel.ROUTINE;
        this.department = "General OPD";
        this.notes = "";
    }

    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public List<String> getSymptoms() { return symptoms; }
    public String getContact() { return contact; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public TriageLevel getTriageLevel() { return triageLevel; }
    public String getDepartment() { return department; }
    public String getNotes() { return notes; }

    public void setTriageLevel(TriageLevel triageLevel) { this.triageLevel = triageLevel; }
    public void setDepartment(String department) { this.department = department; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getArrivalTimeFormatted() {
        return arrivalTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    @Override
    public String toString() {
        return "ID=" + patientId +
                ", Name='" + name + '\'' +
                ", Age=" + age +
                ", Gender='" + gender + '\'' +
                ", Symptoms=" + symptoms +
                ", Triage=" + triageLevel +
                ", Department='" + department + '\'' +
                ", Arrival=" + getArrivalTimeFormatted() +
                ", Notes='" + notes + '\'';
    }
}
