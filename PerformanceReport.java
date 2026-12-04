import java.util.ArrayList;

/**
 * PerformanceReport: builds formatted text reports using GradeAnalytics.
 */
public class PerformanceReport {

    private GradeAnalytics analytics;
    private String reportTitle;

    public PerformanceReport(GradeAnalytics analytics) {
        this.analytics = analytics;
        this.reportTitle = "STUDENT PERFORMANCE REPORT";
    }

    /** Overall class summary: total, averages, pass and fail counts. */
    public String summaryReport(ArrayList<Student> students) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== ").append(reportTitle).append(" ==========\n");

        if (students == null || students.isEmpty()) {
            sb.append("No student records available.\n");
            return sb.toString();
        }

        int passCount = analytics.filterPassing(students).size();
        int failCount = analytics.filterFailing(students).size();

        sb.append(String.format("Total students     : %d%n", students.size()));
        sb.append(String.format("Average GPA        : %.2f%n", analytics.averageGpa(students)));
        sb.append(String.format("Average attendance : %.2f%%%n", analytics.averageAttendance(students)));
        sb.append(String.format("Pass threshold     : GPA >= %.2f, attendance >= %.2f%%%n",
                analytics.getPassThreshold(), analytics.getMinAttendance()));
        sb.append(String.format("Passing students   : %d%n", passCount));
        sb.append(String.format("Failing students   : %d%n", failCount));
        return sb.toString();
    }

    /** Individual report for one student. */
    public String studentReport(Student student) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== STUDENT REPORT ==========\n");

        if (student == null) {
            sb.append("Student not found.\n");
            return sb.toString();
        }

        boolean passing = student.getGpa() >= analytics.getPassThreshold()
                && student.getAttendance() >= analytics.getMinAttendance();

        sb.append(student.getDetails()).append("\n");
        sb.append("Status: ").append(passing ? "PASS" : "FAIL").append("\n");
        return sb.toString();
    }

    /** Ranked list of the given top students (already sorted, highest GPA first). */
    public String topStudentsReport(ArrayList<Student> top) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== TOP PERFORMING STUDENTS ==========\n");

        if (top == null || top.isEmpty()) {
            sb.append("No student records available.\n");
            return sb.toString();
        }

        int rank = 1;
        for (Student s : top) {
            sb.append(String.format("%d. %s (ID: %s) - GPA: %.2f, Attendance: %.2f%%%n",
                    rank, s.getName(), s.getId(), s.getGpa(), s.getAttendance()));
            rank++;
        }
        return sb.toString();
    }

    /** Lists passing and failing students separately. */
    public String passFailReport(ArrayList<Student> students) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== PASS / FAIL REPORT ==========\n");

        if (students == null || students.isEmpty()) {
            sb.append("No student records available.\n");
            return sb.toString();
        }

        ArrayList<Student> passing = analytics.filterPassing(students);
        ArrayList<Student> failing = analytics.filterFailing(students);

        sb.append("--- PASSING (").append(passing.size()).append(") ---\n");
        if (passing.isEmpty()) {
            sb.append("None\n");
        }
        for (Student s : passing) {
            sb.append(String.format("%s (ID: %s) - GPA: %.2f, Attendance: %.2f%%%n",
                    s.getName(), s.getId(), s.getGpa(), s.getAttendance()));
        }

        sb.append("--- FAILING (").append(failing.size()).append(") ---\n");
        if (failing.isEmpty()) {
            sb.append("None\n");
        }
        for (Student s : failing) {
            sb.append(String.format("%s (ID: %s) - GPA: %.2f, Attendance: %.2f%%%n",
                    s.getName(), s.getId(), s.getGpa(), s.getAttendance()));
        }
        return sb.toString();
    }
}
