package hospital.triage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PatientRecordManager {
    private final List<Patient> patientHistory = new ArrayList<>();

    public void addPatient(Patient patient) {
        patientHistory.add(patient);
    }

    public List<Patient> getPatientHistory() {
        return patientHistory;
    }

    public void saveToFile(String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("SMART PATIENT TRIAGE SYSTEM REPORT\n");
            writer.write("=================================\n\n");
            for (Patient patient : patientHistory) {
                writer.write(patient.toString());
                writer.newLine();
            }
        }
    }
}
