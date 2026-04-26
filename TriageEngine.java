package hospital.triage;

import java.util.List;

public class TriageEngine {

    public void assessPatient(Patient patient) {
        List<String> symptoms = patient.getSymptoms();
        int score = 0;

        for (String symptom : symptoms) {
            switch (symptom.toLowerCase()) {
                case "chest pain":
                case "shortness of breath":
                case "unconscious":
                case "severe bleeding":
                case "seizure":
                    score += 5;
                    break;
                case "high fever":
                case "vomiting":
                case "dehydration":
                case "fracture":
                case "severe headache":
                    score += 3;
                    break;
                case "cough":
                case "cold":
                case "stomach pain":
                case "body pain":
                case "fatigue":
                    score += 1;
                    break;
                default:
                    score += 2;
            }
        }

        if (symptoms.contains("chest pain") && symptoms.contains("shortness of breath")) {
            patient.setTriageLevel(TriageLevel.EMERGENCY);
            patient.setDepartment("Emergency / Cardiology");
            patient.setNotes("Critical cardio-respiratory symptoms detected.");
            return;
        }

        if (symptoms.contains("unconscious") || symptoms.contains("severe bleeding") || score >= 8) {
            patient.setTriageLevel(TriageLevel.EMERGENCY);
            patient.setDepartment("Emergency");
            patient.setNotes("Immediate attention required.");
        } else if (score >= 4) {
            patient.setTriageLevel(TriageLevel.URGENT);
            patient.setDepartment(resolveDepartment(symptoms));
            patient.setNotes("Priority consultation required.");
        } else {
            patient.setTriageLevel(TriageLevel.ROUTINE);
            patient.setDepartment(resolveDepartment(symptoms));
            patient.setNotes("Stable condition, can wait for regular consultation.");
        }
    }

    private String resolveDepartment(List<String> symptoms) {
        if (symptoms.contains("cough") || symptoms.contains("shortness of breath")) {
            return "Pulmonology";
        }
        if (symptoms.contains("stomach pain") || symptoms.contains("vomiting")) {
            return "Gastroenterology";
        }
        if (symptoms.contains("fracture")) {
            return "Orthopedics";
        }
        if (symptoms.contains("severe headache") || symptoms.contains("seizure")) {
            return "Neurology";
        }
        return "General OPD";
    }
}
