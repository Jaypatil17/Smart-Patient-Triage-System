package hospital.triage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    private static final PriorityQueue<Patient> waitingQueue = new PriorityQueue<>(new TriageComparator());
    private static final PatientRecordManager recordManager = new PatientRecordManager();
    private static final TriageEngine triageEngine = new TriageEngine();
    private static int patientCounter = 1001;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QueueMonitor monitor = new QueueMonitor(waitingQueue);
        monitor.start();

        while (true) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        registerPatient(scanner);
                        break;
                    case "2":
                        viewWaitingQueue();
                        break;
                    case "3":
                        callNextPatient();
                        break;
                    case "4":
                        viewPatientHistory();
                        break;
                    case "5":
                        saveReports();
                        break;
                    case "6":
                        monitor.shutdown();
                        System.out.println("Exiting Smart Patient Triage System...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n========================================");
        System.out.println(" SMART PATIENT TRIAGE SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Register New Patient");
        System.out.println("2. View Waiting Queue");
        System.out.println("3. Call Next Patient");
        System.out.println("4. View Patient History");
        System.out.println("5. Save Reports to File");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }

    private static void registerPatient(Scanner scanner) {
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter gender: ");
        String gender = scanner.nextLine();

        System.out.print("Enter contact number: ");
        String contact = scanner.nextLine();

        System.out.println("Enter symptoms separated by commas");
        System.out.println("Examples: chest pain, shortness of breath, cough, high fever, vomiting, stomach pain, fracture");
        System.out.print("Symptoms: ");
        String symptomInput = scanner.nextLine();
        List<String> symptoms = new ArrayList<>();
        Arrays.stream(symptomInput.split(",")).map(String::trim).filter(s -> !s.isEmpty()).forEach(symptoms::add);

        if (symptoms.isEmpty()) {
            throw new IllegalArgumentException("At least one symptom is required.");
        }

        Patient patient = new Patient(patientCounter++, name, age, gender, symptoms, contact);
        triageEngine.assessPatient(patient);

        synchronized (waitingQueue) {
            waitingQueue.offer(patient);
        }
        recordManager.addPatient(patient);

        System.out.println("\nPatient registered successfully!");
        System.out.println("Triage Level  : " + patient.getTriageLevel() + " (" + patient.getTriageLevel().getColorCode() + ")");
        System.out.println("Department    : " + patient.getDepartment());
        System.out.println("Notes         : " + patient.getNotes());
        System.out.println("Patient ID    : " + patient.getPatientId());
    }

    private static void viewWaitingQueue() {
        synchronized (waitingQueue) {
            if (waitingQueue.isEmpty()) {
                System.out.println("No patients in waiting queue.");
                return;
            }
            System.out.println("\nWAITING QUEUE:");
            waitingQueue.stream().sorted(new TriageComparator()).forEach(patient ->
                    System.out.println(patient.getPatientId() + " | " + patient.getName() + " | " + patient.getTriageLevel() +
                            " | " + patient.getDepartment() + " | " + patient.getArrivalTimeFormatted())
            );
        }
    }

    private static void callNextPatient() {
        synchronized (waitingQueue) {
            Patient next = waitingQueue.poll();
            if (next == null) {
                System.out.println("No patients to call.");
                return;
            }
            System.out.println("\nNEXT PATIENT:");
            System.out.println(next);
        }
    }

    private static void viewPatientHistory() {
        List<Patient> history = recordManager.getPatientHistory();
        if (history.isEmpty()) {
            System.out.println("No patient history available.");
            return;
        }
        System.out.println("\nPATIENT HISTORY:");
        history.forEach(System.out::println);
    }

    private static void saveReports() {
        try {
            String path = "D:\\spos\\smart-patient-triage-system\\src\\hospital\\triage\\Sample.txt";
            recordManager.saveToFile(path);
            System.out.println("Report saved successfully to: " + path);
        } catch (IOException e) {
            System.out.println("Failed to save report: " + e.getMessage());
        }
    }
}
