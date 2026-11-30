import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * GradeAnalytics: calculates class statistics and filters students
 * based on GPA and attendance thresholds.
 */
public class GradeAnalytics {

    private double passThreshold;
    private double minAttendance;

    public GradeAnalytics(double passThreshold, double minAttendance) {
        this.passThreshold = passThreshold;
        this.minAttendance = minAttendance;
    }

    public double getPassThreshold() {
        return passThreshold;
    }

    public void setPassThreshold(double passThreshold) {
        this.passThreshold = passThreshold;
    }

    public double getMinAttendance() {
        return minAttendance;
    }

    public void setMinAttendance(double minAttendance) {
        this.minAttendance = minAttendance;
    }

    /** Class average GPA. Returns 0 if the list is empty. */
    public double averageGpa(ArrayList<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Student s : students) {
            total += s.getGpa();
        }
        return total / students.size();
    }

    /** Class average attendance percentage. Returns 0 if the list is empty. */
    public double averageAttendance(ArrayList<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Student s : students) {
            total += s.getAttendance();
        }
        return total / students.size();
    }

    /** A student passes if GPA and attendance both meet the thresholds. */
    private boolean isPassing(Student s) {
        return s.getGpa() >= passThreshold && s.getAttendance() >= minAttendance;
    }

    /** Returns students who meet the pass threshold and minimum attendance. */
    public ArrayList<Student> filterPassing(ArrayList<Student> students) {
        ArrayList<Student> result = new ArrayList<>();
        if (students == null) {
            return result;
        }
        for (Student s : students) {
            if (isPassing(s)) {
                result.add(s);
            }
        }
        return result;
    }

    /** Returns students who do not meet the pass threshold or minimum attendance. */
    public ArrayList<Student> filterFailing(ArrayList<Student> students) {
        ArrayList<Student> result = new ArrayList<>();
        if (students == null) {
            return result;
        }
        for (Student s : students) {
            if (!isPassing(s)) {
                result.add(s);
            }
        }
        return result;
    }

    /** Returns the top n students ranked by GPA (highest first). */
    public ArrayList<Student> topStudents(ArrayList<Student> students, int n) {
        ArrayList<Student> sorted = new ArrayList<>();
        if (students == null || n <= 0) {
            return sorted;
        }
        sorted.addAll(students);
        Collections.sort(sorted, new Comparator<Student>() {
            @Override
            public int compare(Student a, Student b) {
                return Double.compare(b.getGpa(), a.getGpa());
            }
        });
        if (n >= sorted.size()) {
            return sorted;
        }
        return new ArrayList<>(sorted.subList(0, n));
    }
}
