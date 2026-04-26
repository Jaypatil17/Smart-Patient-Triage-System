package hospital.triage;

import java.util.Comparator;

public class TriageComparator implements Comparator<Patient> {
    @Override
    public int compare(Patient p1, Patient p2) {
        int priorityCompare = Integer.compare(p1.getTriageLevel().getPriority(), p2.getTriageLevel().getPriority());
        if (priorityCompare != 0) {
            return priorityCompare;
        }
        return p1.getArrivalTime().compareTo(p2.getArrivalTime());
    }
}
