import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * FileManager - saves and loads users and students to/from .txt files.
 *
 * File formats (one record per line, fields separated by '|'):
 *   users.txt    -> username|password|role
 *   students.txt -> id|name|email|program|gpa|attendance
 *
 * Author: Ibrahim (Member 5 - File & Main Integrator)
 */
public class FileManager {

    // ===== Attributes =====
    private static final String SEPARATOR = "|";
    private static final String SPLIT_REGEX = "\\|";

    private final String studentFile;
    private final String userFile;

    // ===== Constructors =====ibrhim
    public FileManager() {
        this("students.txt", "users.txt");
    }

    public FileManager(String studentFile, String userFile) {
        this.studentFile = studentFile;
        this.userFile = userFile;
    }

    // ===== Getters =====
    public String getStudentFile() {
        return studentFile;
    }

    public String getUserFile() {
        return userFile;
    }

    // ===== Students =====
    public boolean saveStudents(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(studentFile))) {
            for (Student s : students) {
                writer.write(clean(s.getId()) + SEPARATOR
                        + clean(s.getName()) + SEPARATOR
                        + clean(s.getEmail()) + SEPARATOR
                        + clean(s.getProgram()) + SEPARATOR
                        + s.getGpa() + SEPARATOR
                        + s.getAttendance());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(studentFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(SPLIT_REGEX, -1);
                if (p.length < 6) {
                    System.out.println("Skipped malformed student line: " + line);
                    continue;
                }
                try {
                    double gpa = Double.parseDouble(p[4]);
                    double attendance = Double.parseDouble(p[5]);
                    // Student(id, name, email, program, gpa, attendance)
                    students.add(new Student(p[0], p[1], p[2], p[3], gpa, attendance));
                } catch (NumberFormatException e) {
                    System.out.println("Skipped student line with invalid number: " + line);
                }
            }
        } catch (IOException e) {
            // File not found on first run is normal - start with an empty list.
            System.out.println("No student file found (" + studentFile + "). Starting empty.");
        }
        return students;
    }

    // ===== Users =====
    public boolean saveUsers(ArrayList<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(userFile))) {
            for (User u : users) {
                writer.write(clean(u.getUsername()) + SEPARATOR
                        + clean(u.getPassword()) + SEPARATOR
                        + clean(u.getRole()));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(SPLIT_REGEX, -1);
                if (p.length < 3) {
                    System.out.println("Skipped malformed user line: " + line);
                    continue;
                }
                users.add(new User(p[0], p[1], p[2]));
            }
            //commentss
        } catch (IOException e) {
            System.out.println("No user file found (" + userFile + "). Starting empty.");
        }
        return users;
    }

    // ===== Helper =====
    /** Stops a '|' typed by the user from breaking the file format. */
    private String clean(String text) {
        return text == null ? "" : text.replace(SEPARATOR, "/");
    }
}