/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        if (student == null || getStudentById(student.getId()) != null) {
            return false; 
        }
        students.add(student);
        return true;
    }

    public boolean removeStudent(String id) {
        Student existing = getStudentById(id);
        if (existing != null) {
            students.remove(existing);
            return true;
        }
        return false;
    }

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

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public int getStudentCount() {
        return students.size();
    }

}
