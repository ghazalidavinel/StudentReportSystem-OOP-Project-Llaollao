/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nuhaa
 */
/**
 * Student is a subclass of Person (inheritance).
 * It inherits id, name and email from Person and adds the academic details of a student.
 */
public class Student extends Person {
    // Extra attributes that only a Student has
    private String program;     // e.g. the course the student is enrolled in
    private double gpa;         // stored as a raw number
    private double attendance;  // attendance percentage (0-100)

    // Constructor: passes id, name and email up to the Person constructor,
    // then sets the student's own fields
    public Student(String id, String name, String email, String program, double gpa, double attendance){
        super(id, name, email);  // calls the Person constructor
        this.program = program;
        this.gpa = gpa;
        this.attendance = attendance;
    }

    // Getters: return the value of each attribute
    public String getProgram(){
        return program;
    }
    public double getGpa(){
        return gpa;
    }
    public double getAttendance(){
        return attendance;
    }

    // Setters: allow the student's details to be updated (used when editing a record)
    public void setProgram(String program){
        this.program = program;
    }
    public void setGpa(double gpa){
        this.gpa = gpa;
    }
    public void setAttendance(double attendance){
        this.attendance = attendance;
    }

    // Overrides Person.getDetails() (polymorphism): reuses the parent's text
    // with super.getDetails() and adds the student's own fields
    @Override
    public String getDetails(){
        return super.getDetails() + ", Program: " + program
                + ", GPA: " + gpa + ", Attendance: " + attendance + "%";
    }
}
