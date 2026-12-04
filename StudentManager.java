/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Using 'import java.util.ArrayList;' because we use ArrayList to store the list of Student objects.
import java.util.ArrayList;
/**
 *
 * @author User
 */

// Store 'students' because the program needs to hold all registered student records in a dynamic list.
public class StudentManager {
    private ArrayList<Student> students; 

    // Constructor
    // Create an empty 'students' list by using (this.students = new ArrayList<>();) so we can start adding students when StudentManager is created.
    public StudentManager() {
        this.students = new ArrayList<>();
    }

    // Method addStudent()
    // Check if 'student == null' or if the student ID already exists using getStudentById(student.getId()) != null; if so, return false to prevent null or duplicate records
    // Otherwise, add the student into 'students' list and return true.
    public boolean addStudent(Student student) { 
        if (student == null || getStudentById(student.getId()) != null) {
            return false; // Indicate failure to add
        }
        students.add(student);
        return true;
    }
    
    // Method removeStudent()
    // Search for the student first using getStudentById(id) and store in 'existing'.
    // If 'existing' != null', remove the student from 'students' list and return true; otherwise return false.
    public boolean removeStudent(String id) {
        Student existing = getStudentById(id);
        if (existing != null) {
            students.remove(existing);
            return true;
        }
        return false;
    }
    
    // Method getStudentById()
    // If 'id == null', return null immediately to avoid errors.
    // Loop through each Student 's' in 'students' and compare IDs using equalsIgnoreCase(id) so uppercase or lowercase letters still match; return null if not found.
    public Student getStudentById(String id) {
        if (id == null) {
            return null;
        }
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    // Method searchByName()
    // Create an empty 'matches' list to hold all students whose name contains the search text.
    // If 'name == null', return the empty 'matches' list; otherwise convert both the keyword and student name to lowercase so the search is case-insensitive.
    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> matches = new ArrayList<>();
        if (name == null) {
            return matches;
        }
        String keyword = name.toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(keyword)) {
                matches.add(s);
            }
        }
        return matches;
    }

    // Method updateStudent()
    // Find the existing student by ID using getStudentById(id); if 'existing == null', return false because the student does not exist.
    // Otherwise update name, email, program, gpa, and attendance using setter methods and return true.
    public boolean updateStudent(String id, String name, String email, String program, double gpa, double attendance) {
        Student existing = getStudentById(id);
        if (existing == null) {
            return false;
        }
        existing.setName(name);
        existing.setEmail(email);
        existing.setProgram(program);
        existing.setGpa(gpa);
        existing.setAttendance(attendance);
        return true;
    }
    

    // Method getAllStudents()
    // Return the entire 'sudents' ArrayList so other classes can view or display all student records.
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Method getStudentCount()
    // Return 'students.size()' to show the total number of students currently stored in the list.
    public int getStudentCount() {
        return students.size();
    }

}
